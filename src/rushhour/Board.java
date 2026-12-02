package rushhour;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Board {
    public static final int SIZE = 6;
    char[][] grid = new char[SIZE][SIZE];

    public Board(String fileName) throws FileNotFoundException {
        Scanner reader = new Scanner(new File(fileName));
        for (int row = 0; row < SIZE; row++) {
            String line = reader.nextLine();
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = line.charAt(col);
            }
        }
        reader.close();
    }

    public int[] FindX(){
        for(int i = 0; i<SIZE; i++){
            for(int j=0; j<SIZE; j++){
                if(grid[i][j] == 'X'){
                    return new int[] {i,j+1};

                }
            }
        }
        throw new IllegalStateException("No X car on the board");

    }

    public int BlockerCount(){ //possibly could be used for heuristics to make the queue a priorioty queue to save time
        int count = 0;

        int[] XPos = FindX();
        int row = XPos[0];
        int col = XPos[1];

        Set<Character> seen = new HashSet<>();

        for(int i = col; i< SIZE; i++){
            if(grid[row][i] != '.' || seen.contains(grid[row][i])){
                count++;
                seen.add(grid[row][i]);
            }
        }
        
        return count;


    }


}

