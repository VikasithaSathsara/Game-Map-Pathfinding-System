
/*
Name : Vikasitha Sathsara
UOW Number : w1871320
IIT Number : 20212024
*/

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

//This class reads the map from the file and converts it into a Map object.
class Parser {

    // Reads the map from the given file and returns a Map object.
    public static Map readMap(String fileName) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName));

        int mapHeight = 0;
        int mapWidth = 0;
        int startY = 0, startX = 0, finishY = 0, finishX = 0;

        String mapRow;
        while ((mapRow = bufferedReader.readLine()) != null) {
            if (mapHeight == 0) {
                mapWidth = mapRow.length();
            }
            for (int colX = 0; colX < mapWidth; colX++) {
                if (mapRow.charAt(colX) == 'S') {
                    startY = mapHeight;
                    startX = colX;
                } else if (mapRow.charAt(colX) == 'F') {
                    finishY = mapHeight;
                    finishX = colX;
                }
            }
            mapHeight++;
        }

        String[][] puzzleArray = new String[mapHeight][mapWidth];
        bufferedReader = new BufferedReader(new FileReader(fileName));
        int rowY = 0;
        while ((mapRow = bufferedReader.readLine()) != null) {
            for (int colX = 0; colX < mapWidth; colX++) {
                puzzleArray[rowY][colX] = String.valueOf(mapRow.charAt(colX));
            }
            rowY++;
        }

        return new Map(puzzleArray, startY, startX, finishY, finishX);
    }
}