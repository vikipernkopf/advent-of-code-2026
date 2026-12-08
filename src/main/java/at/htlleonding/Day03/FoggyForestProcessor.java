package at.htlleonding.Day03;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FoggyForestProcessor implements IProcessor {
	private static final char TRUE = '#';
	
	@Override
	public long calculatePartOne(Path path) {
		boolean[][] map = readInput(path);
		int count = 0;
		
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[i].length; j++) {
				if (map[i][j]) {
					List<Integer> edgeIndices = getEdgeIndicesOfRow(i, j, map);
					
					for (int edgeIndex : edgeIndices) {
						int sideLength = edgeIndex - j;
						
						if (i + sideLength < map.length && map[i + sideLength][edgeIndex] && map[i + sideLength][j]) {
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
		boolean[][] map = readInput(path);
		int count = 0;
		
		for (int i = 0; i < map.length; i++) {
			for (int j = 0; j < map[i].length; j++) {
				if (map[i][j]) {
					var combinations = getAllCombinations(new ValuePair(i, j), map);
					
					for (ValuePair combination : combinations) {
						ValuePair current = new ValuePair(i, j);
						ValuePair distance = getDistance(current, combination);
						
						ValuePair reverseDistance = new ValuePair(distance.y(), - distance.x());
						ValuePair bottomLeft = current.add(reverseDistance);
						ValuePair bottomRight = combination.add(reverseDistance);
						
						if (isValid(bottomLeft, map) && isValid(bottomRight, map) 
						    && map[bottomLeft.x()][bottomLeft.y()] && map[bottomRight.x()][bottomRight.y()]
							&& bottomLeft.x() > current.x()) {
							count++;
						}
					}
				}
			}
		}
			
		return count / 2 + calculatePartOne(path);
	}
	
	private static boolean[][] readInput(Path path) {
		List<String> lines;
		
		try {
			lines = Files.readAllLines(path);
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new boolean[0][0];
		}
		
		boolean[][] result = new boolean[lines.size()][lines.getFirst().length()];
		
		for (int i = 0; i < lines.size(); i++) {
			String line = lines.get(i);
			
			for (int j = 0; j < line.length(); j++) {
				result[i][j] = line.charAt(j) == TRUE;
			}
		}
		
		return result;
	}
	
	private static List<Integer> getEdgeIndicesOfRow(int x, int y, boolean[][] map) {
		List<Integer> result = new ArrayList<>();
		
		for (int i = y + 1; i < map[x].length; i++) {
			if (map[x][i]) {
				result.add(i);
			}
		}
		
		return result;
	}
	
	private static List<ValuePair> getAllCombinations(ValuePair current, boolean[][] map) {
		List<ValuePair> result = new ArrayList<>();
		
		for (int i = 0; i < map.length; i++) {
			if (i != current.x()) {
				for (int j = current.y() + 1; j < map[i].length; j++) {
					if (map[i][j]) {
						result.add(new ValuePair(i, j));
					}
				}
			}
		}
		
		return result;
	}
	
	private static ValuePair getDistance(ValuePair a, ValuePair b) {
		return new ValuePair(b.x() - a.x(), b.y() - a.y());
	}
	
	private static boolean isValid(ValuePair valuePair, boolean[][] map) {
		return valuePair.x() >= 0 && valuePair.x() < map.length
		       && valuePair.y() >= 0 && valuePair.y() < map[valuePair.x()].length;
	}
}
