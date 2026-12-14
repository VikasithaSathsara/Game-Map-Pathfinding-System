
/*
Name : Vikasitha Sathsara
UOW Number : w1871320
IIT Number : 20212024
*/

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

//This class calculates the shortest path in the given map using A* algorithm.
public class ShortestPath {
    // Calculates the shortest path in the map using A* algorithm.
    public static long shortestPath(Map map) {
        Instant start = Instant.now();

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingLong(Node::getTotalLength));
        Node[][] mapNode = new Node[map.getMap().length][map.getMap()[0].length];

        // Calculate Manhattan distance heuristic for each node and set it
        Node goalNode = new Node(map.getFinishX(), map.getFinishY());
        for (int i = 0; i < mapNode.length; i++) {
            for (int j = 0; j < mapNode[i].length; j++) {
                if (map.getMap()[i][j].equals("0")) continue;
                Node currentNode = new Node(j, i);
                long heuristicValue = calculateManhattanDistance(currentNode, goalNode);
                currentNode.setHeuristicValue(heuristicValue);
            }
        }

        queue.add(new Node(map.getStartX(), map.getStartY()));
        mapNode[map.getStartY()][map.getStartX()] = new Node(map.getStartX(), map.getStartY());
        ArrayList<Node> path = new ArrayList<>();

        boolean isSliding = true;

        while (!queue.isEmpty() && isSliding) {
            Node currIndex = queue.poll();

            for (Direction direction : Direction.values()) {
                Node nextIndex = move(map.getMap(), mapNode, currIndex, direction, map.getFinishY(), map.getFinishX());

                if (nextIndex != null) {
                    queue.add(nextIndex);
                    mapNode[nextIndex.getY()][nextIndex.getX()] = new Node(currIndex.getX(), currIndex.getY());
                    if (nextIndex.getY() == map.getFinishY() && nextIndex.getX() == map.getFinishX()) {

                        Node temp = nextIndex;
                        while (!temp.equals(mapNode[temp.getY()][temp.getX()])) {
                            path.add(0, temp);
                            temp = mapNode[temp.getY()][temp.getX()];
                        }
                        isSliding = false;
                        break;
                    }
                }
            }
        }

        path.add(new Node(map.getFinishX(), map.getFinishY()));

        System.out.println("=====================================");
        System.out.println("|\t\t SLIDING PUZZLES \t\t\t|");
        System.out.println("=====================================");
        for (int x = 0; x < path.size(); x++) {
            if (x != 0) {
                if (path.get(x - 1).getX() < path.get(x).getX()) {
                    System.out.println("\t Move right to  " + path.get(x));
                } else if (path.get(x - 1).getX() > path.get(x).getX()) {
                    System.out.println("\t Move left to   " + path.get(x));
                } else if (path.get(x - 1).getY() < path.get(x).getY()) {
                    System.out.println("\t Move down to   " + path.get(x));
                } else if (path.get(x - 1).getY() > path.get(x).getY()) {
                    System.out.println("\t Move up to     " + path.get(x));
                }
            } else {
                System.out.println("\t Start at       " + path.get(x));
            }

        }
        System.out.println("\t Done!");

        Instant finish = Instant.now();
        long timeElapsed = Duration.between(start, finish).toMillis();

        return timeElapsed;
    }


    // Moves the current node in the specified direction on the map.
    public static Node move(String[][] map, Node[][] mapNode, Node currIndex, Direction direction, int finishY, int finishX) {
        int x = currIndex.getX();
        int y = currIndex.getY();

        int compX = (direction == Direction.LEFT ? -1 : (direction == Direction.RIGHT ? 1 : 0));
        int compY = (direction == Direction.UP ? -1 : (direction == Direction.DOWN ? 1 : 0));

        int i = 1;
        while (x + i * compX >= 0 && x + i * compX < map[0].length && y + i * compY >= 0
                && y + i * compY < map.length && !map[y + i * compY][x + i * compX].equals("0")) {

            if (map[y + i * compY][x + i * compX].equals("F")) {
                return new Node(finishX, finishY);
            }
            i++;
        }

        i--;

        if (mapNode[y + i * compY][x + i * compX] != null) {

            return null;
        }

        return new Node(x + i * compX, y + i * compY);
    }


    // Calculates the Manhattan distance between two nodes.
    public static long calculateManhattanDistance(Node node1, Node node2) {
        return Math.abs(node1.getX() - node2.getX()) + Math.abs(node1.getY() - node2.getY());
    }

    //  Read, clculate and prints the path.
    public void printPath(String fileName) throws IOException {
        Map map = Parser.readMap(fileName);
        long time = ShortestPath.shortestPath(map);
        System.out.println("\nTime taken: " + time + " milliseconds");
    }
}
