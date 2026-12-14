
/*
Name : Vikasitha Sathsara
UOW Number : w1871320
IIT Number : 20212024
*/

// This class for 2D grid map with start and finish coordinates.
public class Map {
    private String[][] map;
    private int startY, startX, finishY, finishX;

    public Map(String[][] map, int startY, int startX, int finishY, int finishX) {
        this.map = map;
        this.startY = startY;
        this.startX = startX;
        this.finishY = finishY;
        this.finishX = finishX;
    }

    public String[][] getMap() {
        return map;
    }

    public int getStartY() {
        return startY;
    }

    public int getStartX() {
        return startX;
    }

    public int getFinishY() {
        return finishY;
    }

    public int getFinishX() {
        return finishX;
    }

}
