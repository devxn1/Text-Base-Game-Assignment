import java.sql.*;
import java.util.*;


public class Game {
    private static final String db = "jdbc:sqlite:./data/game.db";
    private final Map<Integer, Room> roomsMap = new HashMap<>();
    private final Set<Integer> visited = new HashSet<>();
    private int startingRoom = 1;

    private boolean startConnection() {
        try (Connection conn = DriverManager.getConnection(db)) {
            // to send sql statements to the DB
            try (Statement sql = conn.createStatement()) {
                sql.execute("PRAGMA foreign_keys = ON;");
            }
            getRoomTable(conn);
            getConnectionsTable(conn);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void userView() {
        if (!startConnection()) { //Doesn't start if connection is not made
            System.out.println("Database error");
            return;
        }
        Scanner userInput = new Scanner(System.in);

        while (true) {
            currentRoomInfo();
            String direction = "";
            //int beforeRepeat = 0;

            
            while (true) {

                direction = userInput.nextLine().trim().toUpperCase();

                if (direction.equals("N") || direction.equals("E") ||
                        direction.equals("S") || direction.equals("W")) break;
                else System.out.println("WHICH DIRECTION??. Please type N, E, S, W");




                /*
                if (direction.equals("N") || direction.equals("E") ||
                        direction.equals("S") || direction.equals("W")) {
                    break;
                } else if (beforeRepeat < 3) {
                    beforeRepeat++;
                    System.out.println("WHICH DIRECTION??. Please type N, E, S, W");
                } else
                    currentRoomInfo();
                    System.out.println("What direction do you want to go (N, E, S, W)");
                */
            }

            Room r = roomsMap.get(startingRoom);
            Integer next = r.exits.get(direction);
            //If the
            if (next == null || next <= 0)
                System.out.println("You can't go this way, that's a wall");
            else startingRoom = next;

        }
    }


    //gets the rows from the DB in the "room" table and inserts into roomsMap hashmap
    private void getRoomTable(Connection conn) throws SQLException {
        String sql = "SELECT roomNum, name, description FROM room ORDER BY roomNum";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) { //Used to read a row
            while (rs.next()) { // moves to the next row
                int roomNum = rs.getInt("roomNum");
                String name = rs.getString("name");
                String description = rs.getString("description");
                roomsMap.put(roomNum, new Room(roomNum, name, description));
            }
        }
    }

    //gets the rows from the DB in the "connections" table and inserts into exits hashmap
    private void getConnectionsTable(Connection conn) throws SQLException {
        String sqlCommand = "SELECT roomNum, north, east, south, west FROM connections";
        try (PreparedStatement ps = conn.prepareStatement(sqlCommand);
             ResultSet rs = ps.executeQuery()) { //Used to read a row
            while (rs.next()) { // moves to the next row
                int roomNum = rs.getInt("roomNum");
                Room r = roomsMap.get(roomNum);
                if (r == null) continue;

                int northDirection = rs.getInt("north");
                int eastDirection = rs.getInt("east");
                int southDirection = rs.getInt("south");
                int westDirection = rs.getInt("west");

                if (r.exits == null) r.exits = new HashMap<>();
                if (northDirection > 0) r.exits.put("N", northDirection);
                if (eastDirection > 0) r.exits.put("E", eastDirection);
                if (southDirection > 0) r.exits.put("S", southDirection);
                if (westDirection > 0) r.exits.put("W", westDirection);
            }
        }
    }

    private void currentRoomInfo() {
        Room room = roomsMap.get(startingRoom); //based on key
        if (room == null) {
            System.out.println("Finding room error");
            return;
        }

        System.out.println("\nRoom " + room.roomNum + " — " + room.name);

        /*
        Checks if the user been in this room before by
        checking if room is in the visited set,
        if not it add the room to the set
         */
        if (visited.contains(room.roomNum)) {
            System.out.println(room.description);
            System.out.println(room.getExits().keySet());
            System.out.println("You have been here before");  // displays the only possible directions of the room

        } else {
            System.out.println(room.description);
            System.out.println(room.getExits().keySet()); // displays the only possible directions of the room
            System.out.println("What direction do you want to go (N, E, S, W)");
            visited.add(room.roomNum); // add rooms to the hashset making sure is not added again
        }

    }

    public static void main(String[] args) {
        try {
            Game game = new Game();
            game.userView();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
