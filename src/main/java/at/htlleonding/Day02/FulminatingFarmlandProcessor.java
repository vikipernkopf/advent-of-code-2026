package at.htlleonding.Day02;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.List;

public class FulminatingFarmlandProcessor implements IProcessor {
    private static final char START = 'r';
    private static final List<Character> mWaypoints = List.of(START, 'o', 'y', 'g', 'b', 'v');
    
    @Override
    public long calculatePartOne(Path path) {
        char[] input = parseInput(path);
        char current = START;
        int distance = 0;

        for (char next : input) {
            distance += calculateDistance(current, next);
            current = next;
        }
        
        return distance;
    }

    @Override
    public long calculatePartTwo(Path path) {
        char[] input = parseInput(path);
        Dictionary<Character, Integer> waypointCounts = new Hashtable<>();
        
        for (char c : input) {
            Integer value = waypointCounts.get(c);
            
            waypointCounts.put(c, value == null ? 1 : value + 1);
        }
        
        char current = START;
        int distance = 0;
        
        for (int i = 0; i < input.length; i++) {
            char[] farthestWaypoints = getFarthestWaypoints(current);

            for (char farthest : farthestWaypoints) {
                Integer count = waypointCounts.get(farthest);
                
                if (count != null && count > 0) {
                    distance += calculateDistance(current, farthest);
                    current = farthest;
                    waypointCounts.put(farthest, waypointCounts.get(farthest) - 1);
                    
                    break;
                }
            }
        }
        
        return distance;
    }
    
    private static char[] parseInput(Path path) {
        try {
            return Files.readString(path).toCharArray();
        } catch (IOException e) {
            System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
            
            return new char[0];
        }
    }
    
    private static int calculateDistance(char a, char b) {
        int indexA = mWaypoints.indexOf(a);
        int indexB = mWaypoints.indexOf(b);
        
        if (indexB <= indexA) {
            indexB += mWaypoints.size();
        }

        return indexB - indexA;
    }
    
    private static char[] getFarthestWaypoints(char c) {
        int index = mWaypoints.indexOf(c);
        char[] result = new char[6];
        
        for (int i = 0; i < result.length; i++) {
            result[i] = mWaypoints.get((index - i + 6) % 6);
        }
        
        return result;
    }
}
