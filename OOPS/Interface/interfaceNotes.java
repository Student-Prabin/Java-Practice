/*
 * What is an Interface?
 * - A blueprint/contract of a class that defines WHAT a class must do, not HOW it does it.
 * - Contains abstract methods (no body) by default; variables are implicitly public, static, and final.
 * - Supports multiple inheritance in Java (a class can implement multiple interfaces).
 * - Achieves loose coupling: code depends on the interface contract rather than a specific implementation.
 * -------------------------------------------------------------------------
 * Servlet Concept
 * -------------------------------------------------------------------------
 * - Acts kinda like an API/controller on the server side that handles HTTP requests and sends back responses.
 * - Built on the `Servlet` interface (e.g., `jakarta.servlet.Servlet`), which defines lifecycle methods:
 *     1. init()    -> initializes the servlet once
 *     2. service() -> handles each client request (doGet, doPost, etc.)
 *     3. destroy() -> cleans up resources before shutting down
 * - Lets us switch between different servers (Tomcat, Jetty, GlassFish, WildFly) without rewriting code:
 *     because all servlet containers follow the same Servlet interface specification,
 *     your code only talks to the interface, not the server's internal code.
 *
 * -------------------------------------------------------------------------
 * JDBC Concept (Java Database Connectivity)
 * -------------------------------------------------------------------------
 * - Standard Java API that lets your Java app talk to relational databases (MySQL, PostgreSQL, Oracle, etc.).
 * - Works through interfaces (`Connection`, `Statement`, `PreparedStatement`, `ResultSet`, `Driver`).
 * - Why it matters:
 *     Each database vendor provides its own driver (implementation) of those JDBC interfaces.
 *     Because your code calls the JDBC interfaces instead of vendor-specific code,
 *     you can switch databases (e.g., from MySQL to PostgreSQL) by just changing the driver JAR
 *     and connection URL—without rewriting your core query logic.
 * - Typical JDBC flow:
 *     1. Load/register the Driver (handled automatically in modern JDBC 4+)
 *     2. Open a Connection -> DriverManager.getConnection(url, user, pass)
 *     3. Create a Statement / PreparedStatement
 *     4. Execute query -> executeQuery() for SELECT, executeUpdate() for INSERT/UPDATE/DELETE
 *     5. Process the ResultSet
 *     6. Close resources (or use try-with-resources)
 
 
 NOTE
 clas to class = extends
 class to interface = implement
 interface to interface = 
 
 abstraction can be achieved by using interface because it has 100% abstraction method
 interface ma by default abstract hunxa
 
 
 
 */
