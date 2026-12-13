package demo;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.testcontainers.junit.jupiter.*;
import org.testcontainers.postgresql.PostgreSQLContainer;
import java.sql.*;

@Testcontainers
class PostgresTest {
    @Container static PostgreSQLContainer postgres =
        new PostgreSQLContainer("postgres:18")
            .withDatabaseName("theater_db")
            .withUsername("theater")
            .withPassword("password")
            .withInitScript("init.sql");
    @Test void databaseIsReady() throws SQLException {
        try (var conn = DriverManager.getConnection(
                postgres.getJdbcUrl(), postgres.getUsername(),
                postgres.getPassword())) {
            assertTrue(conn.isValid(2));
        }
    }
}
