 // or whatever your package is

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:sqlite:./data/game.db";



        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {


            stmt.execute("PRAGMA foreign_keys = ON;");

            String sql = "SELECT * FROM room;";
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("roomNum");
                String name = rs.getString("name");
                String desc = rs.getString("description");
                int visited = rs.getInt("visited");

                System.out.println(id + ": " + name);
                System.out.println("   " + desc);
                System.out.println("   Visited? " + visited);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
