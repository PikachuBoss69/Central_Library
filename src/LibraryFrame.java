import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Label;
import java.awt.Panel;
import java.awt.ScrollPane;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * LibraryFrame.java - Main desktop window for Central Library OPAC.
 * Replaces the web search interface (index.html + LibraryServlet).
 */
public class LibraryFrame extends Frame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private static final String[] TABLE_HEADERS = {
            "ID", "Title", "Author", "ISBN", "Available", "Action"
    };

    private TextField titleField;
    private Button searchButton;
    private Label statusLabel;
    private Panel tablePanel;
    private ScrollPane tableScrollPane;

    public LibraryFrame() {
        super("Central Library OPAC");

        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(240, 244, 248));
        setMinimumSize(new Dimension(900, 600));

        add(buildHeaderPanel(), BorderLayout.NORTH);
        add(buildSearchPanel(), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });
    }

    private Panel buildHeaderPanel() {
        Panel header = new Panel(new BorderLayout(0, 8));
        header.setBackground(new Color(30, 58, 95));

        Label titleLabel = new Label("Central Library OPAC", Label.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);

        Label subtitleLabel = new Label(
                "Online Public Access Catalog — Search books by title",
                Label.CENTER);
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(220, 220, 220));

        Panel titleWrap = new Panel(new BorderLayout());
        titleWrap.setBackground(new Color(30, 58, 95));
        titleWrap.add(titleLabel, BorderLayout.NORTH);
        titleWrap.add(subtitleLabel, BorderLayout.SOUTH);

        header.add(titleWrap, BorderLayout.CENTER);
        return header;
    }

    private Panel buildSearchPanel() {
        Panel main = new Panel(new BorderLayout(10, 10));
        main.setBackground(new Color(240, 244, 248));

        Panel searchBar = new Panel(new FlowLayout(FlowLayout.LEFT, 12, 12));
        searchBar.setBackground(Color.WHITE);

        Label searchLabel = new Label("Book Title:");
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        titleField = new TextField(40);
        titleField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        searchButton = new Button("Search");
        searchButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        searchButton.addActionListener(this);

        searchBar.add(searchLabel);
        searchBar.add(titleField);
        searchBar.add(searchButton);

        statusLabel = new Label("Enter a book title and click Search.");
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        statusLabel.setForeground(new Color(100, 116, 139));

        tablePanel = new Panel();
        tablePanel.setLayout(new GridBagLayout());
        tablePanel.setBackground(Color.WHITE);

        tableScrollPane = new ScrollPane(ScrollPane.SCROLLBARS_AS_NEEDED);
        tableScrollPane.add(tablePanel);
        tableScrollPane.setPreferredSize(new Dimension(860, 380));

        Panel statusWrap = new Panel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        statusWrap.setBackground(new Color(240, 244, 248));
        statusWrap.add(statusLabel);

        main.add(searchBar, BorderLayout.NORTH);
        main.add(tableScrollPane, BorderLayout.CENTER);
        main.add(statusWrap, BorderLayout.SOUTH);

        return main;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchButton) {
            performSearch();
        } else if (e.getSource() instanceof Button) {
            Button source = (Button) e.getSource();
            if ("View Details".equals(source.getLabel())) {
                int bookId = Integer.parseInt(source.getActionCommand());
                new BookDetailsFrame(this, bookId);
            }
        }
    }

    private void performSearch() {
        String title = titleField.getText();

        clearTable();

        if (title == null || title.trim().isEmpty()) {
            statusLabel.setText("Please enter a book title to search the catalog.");
            statusLabel.setForeground(new Color(220, 38, 38));
            return;
        }

        String query = title.trim();
        statusLabel.setText("Searching for \"" + query + "\"...");
        statusLabel.setForeground(new Color(44, 82, 130));

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnection.getConnection();

            String sql =
                    "SELECT id, title, author, isbn, available " +
                    "FROM books WHERE title LIKE ?";

            ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + query + "%");
            rs = ps.executeQuery();

            ArrayList<Book> bookList = new ArrayList<Book>();

            while (rs.next()) {
                Book book = new Book();
                book.setId(rs.getInt("id"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setIsbn(rs.getString("isbn"));
                book.setAvailable(rs.getInt("available"));
                bookList.add(book);
            }

            if (bookList.isEmpty()) {
                statusLabel.setText("No books found for title: " + query);
                statusLabel.setForeground(new Color(100, 116, 139));
                return;
            }

            displayResults(bookList, query);

        } catch (Exception ex) {
            statusLabel.setText("Error: " + ex.getMessage());
            statusLabel.setForeground(new Color(220, 38, 38));
        } finally {
            closeQuietly(rs, ps, conn);
        }
    }

    private void displayResults(ArrayList<Book> bookList, String query) {
        addTableHeaderRow();

        int row = 1;
        for (Book book : bookList) {
            addBookRow(book, row);
            row++;
        }

        statusLabel.setText(bookList.size() + " result(s) found for \"" + query + "\".");
        statusLabel.setForeground(new Color(5, 150, 105));

        tablePanel.validate();
        tableScrollPane.validate();
    }

    private void addTableHeaderRow() {
        GridBagConstraints gbc = createCellConstraints(0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;

        for (int col = 0; col < TABLE_HEADERS.length; col++) {
            gbc.gridx = col;
            gbc.gridy = 0;
            gbc.weightx = col == 1 ? 2.0 : (col == 5 ? 0.8 : 1.0);

            Label header = new Label(TABLE_HEADERS[col], Label.CENTER);
            header.setFont(new Font("SansSerif", Font.BOLD, 13));
            header.setBackground(new Color(30, 58, 95));
            header.setForeground(Color.WHITE);

            Panel cell = new Panel(new FlowLayout(FlowLayout.CENTER, 4, 8));
            cell.setBackground(new Color(30, 58, 95));
            cell.add(header);

            tablePanel.add(cell, gbc);
        }
    }

    private void addBookRow(Book book, int row) {
        GridBagConstraints gbc = createCellConstraints(row);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String availability = book.getAvailable() > 0
                ? book.getAvailable() + " copies"
                : "Out of stock";

        String[] values = {
                String.valueOf(book.getId()),
                safe(book.getTitle()),
                safe(book.getAuthor()),
                safe(book.getIsbn()),
                availability,
                ""
        };

        for (int col = 0; col < values.length; col++) {
            gbc.gridx = col;
            gbc.gridy = row;
            gbc.weightx = col == 1 ? 2.0 : (col == 5 ? 0.8 : 1.0);

            Panel cell = new Panel(new FlowLayout(
                    col == 0 || col == 4 || col == 5 ? FlowLayout.CENTER : FlowLayout.LEFT,
                    6, 6));
            cell.setBackground(row % 2 == 0 ? new Color(248, 250, 252) : Color.WHITE);

            if (col == 5) {
                Button detailsButton = new Button("View Details");
                detailsButton.setActionCommand(String.valueOf(book.getId()));
                detailsButton.addActionListener(this);
                cell.add(detailsButton);
            } else {
                Label valueLabel = new Label(values[col]);
                valueLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
                if (col == 1) {
                    valueLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
                }
                if (col == 4) {
                    valueLabel.setForeground(book.getAvailable() > 0
                            ? new Color(5, 150, 105)
                            : new Color(220, 38, 38));
                }
                cell.add(valueLabel);
            }

            tablePanel.add(cell, gbc);
        }
    }

    private GridBagConstraints createCellConstraints(int row) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(1, 1, 1, 1);
        gbc.anchor = GridBagConstraints.WEST;
        return gbc;
    }

    private void clearTable() {
        tablePanel.removeAll();
        tablePanel.validate();
        tablePanel.repaint();
    }

    private String safe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "N/A";
        }
        return value;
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
            // Cleanup failure after results are already shown or error reported.
        }
    }

    public static void main(String[] args) {
        new LibraryFrame();
    }
}
