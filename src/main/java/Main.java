import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class Main {
    private static void  checkInterval(String label, String connURL) throws Exception {
        System.out.println("=== " + label + " ===");

        try (Connection conn = DriverManager.getConnection(connURL);
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT CAST('8 hours' AS interval) AS interval");
            ResultSetMetaData metadata = rs.getMetaData();

            while (rs.next()) {
                int type = metadata.getColumnType(1);
                System.out.println("getColumnType() := " + type);

                String string = rs.getString("interval");
                System.out.println("getString() := " + string);

                Object object = rs.getObject("interval");
                System.out.println("getObject() := " + object);

                Class<?> clazz = object.getClass();
                System.out.println("getClass() := " + clazz);
            }
        }

        System.out.println();
    }

    public static void main(String[] args) throws Exception {
        checkInterval("DuckDB", "jdbc:duckdb:");

        String pgUrl = System.getenv().getOrDefault("PG_URL", "jdbc:postgresql://localhost:5432/postgres");
        checkInterval("PostgreSQL", pgUrl);
    }
}
