import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * BookDetailsFrame.java - Desktop details window for a single book.
 * Replaces BookDetailsServlet.
 */
public class BookDetailsFrame extends Frame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private static final String DEFAULT_COVER = "images/covers/default.svg";

    private final Frame parentFrame;

    public BookDetailsFrame(Frame parent, int bookId) {
        super("Book Details");
        this.parentFrame = parent;

        setLayout(new BorderLayout(12, 12));
        setBackground(new Color(240, 244, 248));
        setMinimumSize(new Dimension(780, 520));

        loadBookDetails(bookId);

        pack();
        setLocationRelativeTo(parentFrame);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
                if (parentFrame != null) {
                    parentFrame.setEnabled(true);
                }
            }
        });

        if (parentFrame != null) {
            parentFrame.setEnabled(false);
        }
    }

    private void loadBookDetails(int bookId) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            String sql =
                    "SELECT id, title, author, isbn, publisher, edition, " +
                    "category, description, cover_image, available " +
                    "FROM books WHERE id = ?";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, bookId);
            rs = ps.executeQuery();

            if (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setIsbn(rs.getString("isbn"));
                book.setPublisher(rs.getString("publisher"));
                book.setEdition(rs.getString("edition"));
                book.setCategory(rs.getString("category"));
                book.setDescription(rs.getString("description"));
                book.setCoverImage(rs.getString("cover_image"));
                book.setAvailable(rs.getInt("available"));

                buildDetailsView(book);
            } else {
                showError("No book found with ID " + bookId + ".");
            }

        } catch (Exception ex) {
            showError("Error loading book details: " + ex.getMessage());
        } finally {
            closeQuietly(rs, ps, conn);
        }
    }

    private void buildDetailsView(Book book) {
        Panel header = new Panel(new BorderLayout());
        header.setBackground(new Color(30, 58, 95));

        Label titleLabel = new Label(safe(book.getTitle()), Label.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 22));
        titleLabel.setForeground(Color.WHITE);

        Label authorLabel = new Label("by " + safe(book.getAuthor()), Label.CENTER);
        authorLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        authorLabel.setForeground(new Color(220, 220, 220));

        header.add(titleLabel, BorderLayout.NORTH);
        header.add(authorLabel, BorderLayout.SOUTH);

        Panel content = new Panel(new BorderLayout(16, 16));
        content.setBackground(Color.WHITE);

        CoverCanvas coverCanvas = new CoverCanvas(resolveCoverPath(book.getCoverImage()));
        coverCanvas.setPreferredSize(new Dimension(220, 300));
        coverCanvas.setBackground(new Color(240, 244, 248));

        Panel detailsPanel = new Panel(new GridBagLayout());
        detailsPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        String availability = book.getAvailable() > 0
                ? book.getAvailable() + " copies in stock"
                : "Currently unavailable";

        addDetailRow(detailsPanel, gbc, 0, "Title", safe(book.getTitle()));
        addDetailRow(detailsPanel, gbc, 1, "Author", safe(book.getAuthor()));
        addDetailRow(detailsPanel, gbc, 2, "ISBN", safe(book.getIsbn()));
        addDetailRow(detailsPanel, gbc, 3, "Publisher", safe(book.getPublisher()));
        addDetailRow(detailsPanel, gbc, 4, "Edition", safe(book.getEdition()));
        addDetailRow(detailsPanel, gbc, 5, "Category", safe(book.getCategory()));
        addDetailRow(detailsPanel, gbc, 6, "Availability", availability);

        Label descriptionHeading = new Label("Description");
        descriptionHeading.setFont(new Font("SansSerif", Font.BOLD, 14));

        TextArea descriptionArea = new TextArea(safe(book.getDescription()), 6, 40,
                TextArea.SCROLLBARS_VERTICAL_ONLY);
        descriptionArea.setEditable(false);
        descriptionArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        descriptionArea.setBackground(new Color(248, 250, 252));

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        detailsPanel.add(descriptionHeading, gbc);

        gbc.gridy = 8;
        detailsPanel.add(descriptionArea, gbc);

        Panel coverWrap = new Panel(new FlowLayout(FlowLayout.CENTER));
        coverWrap.setBackground(Color.WHITE);
        coverWrap.add(coverCanvas);

        content.add(coverWrap, BorderLayout.WEST);
        content.add(detailsPanel, BorderLayout.CENTER);

        Panel footer = new Panel(new FlowLayout(FlowLayout.CENTER, 12, 10));
        footer.setBackground(new Color(240, 244, 248));

        Button closeButton = new Button("Close");
        closeButton.addActionListener(this);
        footer.add(closeButton);

        Panel paddedContent = new Panel(new BorderLayout());
        paddedContent.setBackground(Color.WHITE);
        paddedContent.add(content, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
        add(paddedContent, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private void addDetailRow(Panel panel, GridBagConstraints gbc, int row,
                              String labelText, String valueText) {
        Label fieldLabel = new Label(labelText + ":");
        fieldLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        fieldLabel.setForeground(new Color(100, 116, 139));

        Label fieldValue = new Label(valueText);
        fieldValue.setFont(new Font("SansSerif", Font.PLAIN, 13));

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(fieldLabel, gbc);

        gbc.gridx = 1;
        panel.add(fieldValue, gbc);
    }

    private void showError(String message) {
        removeAll();

        Panel errorPanel = new Panel(new BorderLayout());
        errorPanel.setBackground(Color.WHITE);

        Label errorLabel = new Label(message, Label.CENTER);
        errorLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        errorLabel.setForeground(new Color(220, 38, 38));

        Button closeButton = new Button("Close");
        closeButton.addActionListener(this);

        Panel footer = new Panel(new FlowLayout(FlowLayout.CENTER));
        footer.add(closeButton);

        errorPanel.add(errorLabel, BorderLayout.CENTER);
        add(errorPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        dispose();
        if (parentFrame != null) {
            parentFrame.setEnabled(true);
        }
    }

    private String safe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }
        return value;
    }

    private String resolveCoverPath(String coverImage) {
        if (coverImage == null || coverImage.trim().isEmpty()) {
            return DEFAULT_COVER;
        }
        return coverImage.trim();
    }

    private void closeQuietly(ResultSet rs, PreparedStatement ps, Connection conn) {
        try {
            if (rs != null) {
                rs.close();
            }
            if (ps != null) {
                ps.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (Exception ignored) {
            // Cleanup failure after details are already shown or error reported.
        }
    }

    /**
     * AWT Canvas used to display book cover images (PNG/JPG/GIF).
     * SVG files are not supported by AWT and show a placeholder instead.
     */
    private static class CoverCanvas extends Canvas {

        private static final long serialVersionUID = 1L;

        private Image coverImage;
        private boolean imageLoaded;
        private boolean loadFailed;

        CoverCanvas(String coverPath) {
            loadImage(coverPath);
        }

        private void loadImage(String coverPath) {
            if (coverPath.toLowerCase().endsWith(".svg")) {
                loadFailed = true;
                return;
            }

            File imageFile = new File(coverPath);
            if (!imageFile.isFile()) {
                imageFile = new File(DEFAULT_COVER);
            }

            if (!imageFile.isFile() || imageFile.getName().toLowerCase().endsWith(".svg")) {
                loadFailed = true;
                return;
            }

            coverImage = Toolkit.getDefaultToolkit().getImage(imageFile.getAbsolutePath());
            prepareImage(coverImage, this);
            imageLoaded = true;
        }

        @Override
        public void paint(java.awt.Graphics g) {
            int width = getWidth();
            int height = getHeight();

            g.setColor(getBackground());
            g.fillRect(0, 0, width, height);

            if (imageLoaded && coverImage != null) {
                g.drawImage(coverImage, 4, 4, width - 8, height - 8, this);
                g.setColor(new Color(226, 232, 240));
                g.drawRect(4, 4, width - 9, height - 9);
            } else {
                g.setColor(new Color(100, 116, 139));
                g.setFont(new Font("SansSerif", Font.PLAIN, 13));
                String message = loadFailed ? "Cover preview unavailable" : "Loading cover...";
                int textWidth = g.getFontMetrics().stringWidth(message);
                g.drawString(message, Math.max(8, (width - textWidth) / 2), height / 2);
            }
        }

        @Override
        public void update(java.awt.Graphics g) {
            paint(g);
        }
    }
}
