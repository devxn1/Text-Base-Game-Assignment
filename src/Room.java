import java.util.HashMap;
import java.util.Map;

public class Room {
    public int roomNum;
    public String name;
    public String description;
    public Map<String, Integer> exits;

    public Room(int roomNum, String name, String description) {
        this.roomNum = roomNum;
        this.name = name;
        this.description = description;
        this.exits = new HashMap<>();

    }

    public int getRoomNum() {
        return roomNum;
    }

    public void setRoomNum(int roomNum) {
        this.roomNum = roomNum;
    }

    public String getName() {
        return name;
    }

    public void setName(String ame) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Map<String, Integer> getExits() {
        return exits;
    }

    public void setExits(Map<String, Integer> exits) {
        this.exits = exits;
    }


    @Override
    public String toString() {
        return "\nRoom " + roomNum + " — " + name;
    }

}