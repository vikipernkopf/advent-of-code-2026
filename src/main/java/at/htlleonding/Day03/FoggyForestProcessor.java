package at.htlleonding.Day03;

import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FoggyForestProcessor implements IProcessor {
    @Override
    public long calculatePartOne(Path path) {
        boolean[][] map = readInput(path);
        int count = 0;
        
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j]) {
                    List<Integer> edgeIndices = getEdgeIndices(i, j, map);
                    
                    for (int edgeIndex : edgeIndices) {
                        int sideLength = edgeIndex - j;

                        if (i + sideLength < map.length
                                && map[i + sideLength][edgeIndex]
                                && map[i + sideLength][j]) {
                            count++;
                        }
                    }
                }
            }
        }
        
        return count;
    }

    @Override
    public long calculatePartTwo(Path path) {
        return 0;
    }
    
    private static boolean[][] readInput(Path path) {
        List<String> lines = new ArrayList<>();
        
        try {
             lines = Files.readAllLines(path);
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());

            return new boolean[0][0];
        }
        
        boolean[][] result = new boolean[lines.size()][lines.get(0).length()];
        
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            
            for (int j = 0; j < line.length(); j++) {
                result[i][j] = line.charAt(j) == '#';
            }
        }
        
        return result;
    }
    
    private static List<Integer> getEdgeIndices(int x, int y, boolean[][] map) {
        List<Integer> result = new ArrayList<>();
        
        for (int i = y + 1; i < map[x].length; i++) {
            if (map[x][i]) {
                result.add(i);
            }
        }

        return result;
    }
}
