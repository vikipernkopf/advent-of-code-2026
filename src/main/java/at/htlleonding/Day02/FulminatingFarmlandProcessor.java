package at.htlleonding.Day02;

import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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
        return 0;
    }
    
    private static char[] parseInput(Path path) {
        try {
            return Files.readString(path).toCharArray();
        } catch (IOException e) {
            System.err.println("Error reading input file: " + e.getMessage());
            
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
}
