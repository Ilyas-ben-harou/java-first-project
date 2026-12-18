
import com.sun.net.httpserver.HttpServer;

import models.Company;
import models.Employee;

import com.sun.net.httpserver.HttpExchange;
import java.nio.file.Files;
import java.nio.file.Path;

import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class WebServer {

    public static void main(String[] args) throws Exception {

        // Create companies
        var company1 = new Company(
                "Twily",
                "A leading technology company");

        var company2 = new Company(
                "TechCorp",
                "Innovative solutions for modern problems");

        // Create employees
        var employee1 = new Employee(
                "Alice", 30, "alice@twily.com",
                "Software Engineer", 75000.0);

        var employee2 = new Employee(
                "Bob", 25, "bob@techcorp.com",
                "Data Analyst", 60000.0);

        var employee3 = new Employee(
                "Charlie", 28, "charlie@twily.com",
                "Product Manager", 80000.0);

        var employee4 = new Employee(
                "Diana", 32, "diana@techcorp.com",
                "HR Specialist", 55000.0);

        var employee5 = new Employee(
                "Ethan", 29, "ethan@twily.com",
                "Marketing Coordinator", 50000.0);

        // Add employees to companies
        company1.addEmployee(employee1);
        company2.addEmployee(employee2);
        company1.addEmployee(employee3);
        company2.addEmployee(employee4);
        company1.addEmployee(employee5);

        // Create HTTP server
        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        // Serve CSS file
        server.createContext("/styles.css", exchange -> {

            byte[] css = Files.readAllBytes(Path.of("src/styles.css"));

            exchange.getResponseHeaders().set(
                    "Content-Type", "text/css; charset=UTF-8");

            exchange.sendResponseHeaders(200, css.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(css);
            }
        });

        // Homepage
        server.createContext("/", exchange -> {

            StringBuilder html = new StringBuilder();

            html.append(pageStart("Home"));

            html.append("""
                    <div class="card">
                        <h1>Welcome to our company management system</h1>

                        <p>
                            Manage your companies and employees from one place.
                        </p>

                        <div class="company-links">

                            <a class="company-link" href="/TechCorp">
                                View TechCorp Employees →
                            </a>

                            <a class="company-link" href="/twily">
                                View Twily Employees →
                            </a>

                        </div>
                    </div>
                    """);

            html.append(pageEnd());

            sendResponse(exchange, html.toString());
        });

        // TechCorp dashboard
        server.createContext("/TechCorp", exchange -> {

            StringBuilder html = new StringBuilder();

            html.append(pageStart("TechCorp Dashboard"));

            html.append("""
                    <a href="/" class="back-link">
                        ← Back to Home
                    </a>

                    <div class="card">
                    """);

            html.append("<h1>Company Dashboard</h1>");

            html.append(
                    "<p>" + company2.getDescription() + "</p>");

            html.append(
                    "<h2>Employees of " + company2.getName() + "</h2>");

            html.append(employeeTable(company2.getEmployees()));

            html.append("</div>");

            html.append("""
                    <a href="/twily" class="next-link">
                        View Twily Employees →
                    </a>
                    """);

            html.append(pageEnd());

            sendResponse(exchange, html.toString());
        });

        // Twily dashboard
        server.createContext("/twily", exchange -> {

            StringBuilder html = new StringBuilder();

            html.append(pageStart("Twily Dashboard"));

            html.append("""
                    <a href="/" class="back-link">
                        ← Back to Home
                    </a>

                    <div class="card">
                    """);

            html.append("<h1>Company Dashboard</h1>");

            html.append(
                    "<p>" + company1.getDescription() + "</p>");

            html.append(
                    "<h2>Employees of " + company1.getName() + "</h2>");

            html.append(employeeTable(company1.getEmployees()));

            html.append("</div>");

            html.append("""
                    <a href="/TechCorp" class="next-link">
                        View TechCorp Employees →
                    </a>
                    """);

            html.append(pageEnd());

            sendResponse(exchange, html.toString());
        });

        // Start server
        server.start();

        System.out.println(
                "Server running at http://localhost:8080");
    }

    // Generate employee HTML table
    public static String employeeTable(List<Employee> employees) {

        StringBuilder html = new StringBuilder();

        html.append("""
                <table>
                    <thead>
                        <tr>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Position</th>
                            <th>Salary</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                """);

        for (Employee em : employees) {

            html.append("<tr>");

            html.append("<td>")
                    .append(em.getName())
                    .append("</td>");

            html.append("<td>")
                    .append(em.getEmail())
                    .append("</td>");

            html.append("<td>")
                    .append(em.getPosition())
                    .append("</td>");

            html.append("<td>$")
                    .append(em.getSalary())
                    .append("</td>");

            html.append("""
                    <td>
                        <button class="delete-btn">
                            Delete
                        </button>
                    </td>
                    """);

            html.append("</tr>");
        }

        html.append("""
                    </tbody>
                </table>
                """);

        return html.toString();
    }

    // Generate HTML page header and CSS
    public static String pageStart(String title) {

        return """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">

                    <meta name="viewport"
                          content="width=device-width, initial-scale=1">
                    <title>PAGE_TITLE</title>

                    <link rel="stylesheet" href="/styles.css">
                </head>

                <body>
                    <main class="container">
                """.replace("PAGE_TITLE", title);
    }

    // Close HTML page
    public static String pageEnd() {

        return """
                    </main>
                </body>
                </html>
                """;
    }

    // Send HTTP response
    public static void sendResponse(
            HttpExchange exchange,
            String html) throws java.io.IOException {

        byte[] response = html.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type",
                "text/html; charset=UTF-8");

        exchange.sendResponseHeaders(200, response.length);

        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response);
        }
    }
}
