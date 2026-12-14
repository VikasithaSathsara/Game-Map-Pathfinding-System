
/*
Name : Vikasitha Sathsara
UOW Number : w1871320
IIT Number : 20212024
*/

// This class for node with coordinates, total length, and heuristic value.
public class Node {
    private int x;
    private int y;
    private long totalLength;
    private long heuristicValue;

    public Node(int x, int y) {
        this.x = x;
        this.y = y;
        this.totalLength = 0;
        this.heuristicValue = 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setTotalLength(long length) {
        this.totalLength = length;
    }

    public long getTotalLength() {
        return totalLength + heuristicValue;
    }

    public void setHeuristicValue(long heuristicValue) {
        this.heuristicValue = heuristicValue;
    }

    @Override
    public String toString() {
        return ("(" + (x + 1) + "," + (y + 1) + ")");
    }

}