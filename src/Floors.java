import java.util.HashMap;

public class Floors {
    private HashMap<String, int[]> floorMap;

    public Floors() {
        this.floorMap = new HashMap<>();
    }

    public void addInformationOfFloors(String city, int floor) {
        if (floor < 1 || floor > 5) return;
        int numOfFloor = floor;
        if (!floorMap.containsKey(city)) {
            int[] floorArray = {0, 0, 0, 0, 0};
            floorArray[floor - 1]++;
            this.floorMap.put(city, floorArray);
        }
        else {
            int[] floorArr = this.floorMap.get(city);
            floorArr[floor - 1]++;
            this.floorMap.put(city, floorArr);
        }
    }

    public HashMap<String, int[]> getFloorMap() {
        return this.floorMap;
    }
}
