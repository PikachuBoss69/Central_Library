# Central Library OPAC (Book Search)

A simple college-level project using **Java Applet**, **Java Servlet**, **JDBC**, and **MySQL**.

---

## Project Folder Structure

```
LibraryOPAC/
│
├── src/                          # Java source files
│   ├── Book.java                 # Model class
│   ├── DBConnection.java         # JDBC connection
│   ├── LibraryServlet.java       # Servlet (server side)
│   └── LibraryApplet.java        # Applet (client side)
│
├── WebContent/                   # Web application files
│   ├── index.html                # Applet host page
│   └── WEB-INF/
│       ├── web.xml               # Servlet configuration
│       └── lib/                  # Place JAR files here
│           └── mysql-connector-j-8.x.x.jar
│
├── sql/
│   └── create_database.sql       # MySQL table script
│
└── README.md                     # This file
```

**After compilation, deployed structure inside Tomcat:**

```
tomcat/webapps/LibraryOPAC/
├── index.html
├── LibraryApplet.class
├── WEB-INF/
│   ├── web.xml
│   ├── classes/
│   │   ├── Book.class
│   │   ├── DBConnection.class
│   │   ├── LibraryServlet.class
│   │   └── LibraryApplet.class
│   └── lib/
│       └── mysql-connector-j-8.x.x.jar
```

---

## Workflow

1. User enters book title in **LibraryApplet**
2. Applet sends HTTP GET request to **LibraryServlet**
3. Servlet uses **JDBC** (via **DBConnection**) to search **MySQL**
4. Servlet returns book details as plain text
5. Applet displays the result

---

## Prerequisites

| Software | Purpose |
|----------|---------|
| JDK 8 | Compile Java (Applet support) |
| Apache Tomcat 9 | Deploy Servlet |
| MySQL Server | Database |
| mysql-connector-j.jar | JDBC driver |

> **Note:** Java Applets are deprecated in newer JDK versions. For exam/demo, use **JDK 8** with a browser that supports applets, or run the applet using `appletviewer`.

---

## Step 1: Setup MySQL Database

1. Start MySQL Server.
2. Open MySQL command line or Workbench.
3. Run the script:

```sql
source C:/path/to/LibraryOPAC/sql/create_database.sql
```

4. Update username/password in `DBConnection.java` if needed (default: `root` / `root`).

---

## Step 2: Download MySQL Connector JAR

1. Download **mysql-connector-j** from [MySQL Downloads](https://dev.mysql.com/downloads/connector/j/).
2. Copy the JAR file to:

```
LibraryOPAC/WebContent/WEB-INF/lib/
```

---

## Step 3: Compile Java Files

Open Command Prompt in the `src` folder:

```bat
cd C:\Users\negis\OneDrive\Desktop\JavaProject\LibraryOPAC\src

javac -cp ".;..\WebContent\WEB-INF\lib\mysql-connector-j-8.4.0.jar;%CATALINA_HOME%\lib\servlet-api.jar" *.java
```

- Replace `mysql-connector-j-8.4.0.jar` with your actual JAR name.
- `%CATALINA_HOME%` is your Tomcat installation folder (e.g. `C:\apache-tomcat-9.0.xx`).

---

## Step 4: Deploy to Apache Tomcat

### Option A: Manual Deployment

1. Create folder:

```
%CATALINA_HOME%\webapps\LibraryOPAC\
```

2. Copy files:

| From | To |
|------|-----|
| `WebContent\index.html` | `webapps\LibraryOPAC\index.html` |
| `WebContent\WEB-INF\web.xml` | `webapps\LibraryOPAC\WEB-INF\web.xml` |
| `WebContent\WEB-INF\lib\*.jar` | `webapps\LibraryOPAC\WEB-INF\lib\` |
| All `*.class` from `src\` | `webapps\LibraryOPAC\WEB-INF\classes\` |
| `LibraryApplet.class` | `webapps\LibraryOPAC\` (also copy to root for applet) |

3. Final structure should match the deployed structure shown above.

### Option B: Using Eclipse / NetBeans

1. Create **Dynamic Web Project** named `LibraryOPAC`.
2. Copy source files into `src` and web files into `WebContent`.
3. Add MySQL connector JAR to `WEB-INF/lib`.
4. Right-click project → **Run on Server** → select Tomcat.

---

## Step 5: Start Tomcat

```bat
cd %CATALINA_HOME%\bin
startup.bat
```

Wait until Tomcat starts (check `http://localhost:8080`).

---

## Step 6: Run the Application

### Method 1: Browser (if applet supported)

Open:

```
http://localhost:8080/LibraryOPAC/
```

### Method 2: Applet Viewer (recommended for exam demo)

```bat
cd %CATALINA_HOME%\webapps\LibraryOPAC
appletviewer index.html
```

### Method 3: Test Servlet directly

Open in browser:

```
http://localhost:8080/LibraryOPAC/LibraryServlet?title=Java
```

Expected output:

```
1|Java Programming|Balagurusamy|978-9351343200|5
```

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| ClassNotFoundException (driver) | Add `mysql-connector-j.jar` to `WEB-INF/lib` |
| 404 Servlet not found | Check `web.xml` mapping and class files in `WEB-INF/classes` |
| Database connection error | Verify MySQL is running, database exists, credentials in `DBConnection.java` |
| Applet cannot connect to servlet | Ensure servlet URL in `index.html` matches Tomcat port and context path |
| Applet not displayed | Use JDK 8 and `appletviewer`, or Internet Explorer with Java plugin |

---

## Exam Viva Points

- **Applet** = client-side Java program running in browser
- **Servlet** = server-side Java program handling HTTP requests
- **JDBC** = Java API to connect and query databases
- **web.xml** = maps servlet class to URL pattern
- **PreparedStatement** = prevents SQL injection (used with `LIKE ?`)
