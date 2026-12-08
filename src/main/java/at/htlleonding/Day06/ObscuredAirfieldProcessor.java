package at.htlleonding.Day06;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ObscuredAirfieldProcessor implements IProcessor {
	@Override
	public long calculatePartOne(Path path) {
		Map<Integer, List<Integer>> connections = parseInput(path);
		
		Map<Integer, List<Integer>> corners = connections.entrySet().stream()
			.filter(entry -> entry.getValue().size() == 2)
			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		//noinspection NumericCastThatLosesPrecision
		int length = (int) Math.sqrt(connections.size());
		int center = (length / 2) + 1;
		int[][] grid = new int[center][length]; //to eliminate both connections from center piece
		
		int first = corners.keySet().stream().findFirst().get();
		grid[0][0] = first;
		int current = first;
		
		for (int i = 1; i < length; i++) { //building first row
			int current2 = current;
			int next = connections.entrySet().stream()
				.filter(entry -> entry.getValue().size() != 4 && entry.getValue().contains(current2))
				.findFirst().get().getKey();
			
			connections.get(current).remove(Integer.valueOf(next));
			connections.get(next).remove(Integer.valueOf(current));
			grid[0][i] = next;
			
			if (i + 1 != length) {
				current = next;
			}
		}
		
		for (int i = 1; i < center; i++) {
			int[] previousLine = grid[i - 1];
			current = connections.get(previousLine[0]).getFirst();
			grid[i][0] = current;
			
			connections.get(current).remove(Integer.valueOf(previousLine[0]));
			connections.get(previousLine[0]).remove(Integer.valueOf(current));
			
			for (int j = 1; j < length; j++) {
				current = connections.get(previousLine[j]).getFirst();
				grid[i][j] = current;
				
				connections.get(current).remove(Integer.valueOf(previousLine[j]));
				connections.get(previousLine[j]).remove(Integer.valueOf(current));
				
				connections.get(current).remove(Integer.valueOf(grid[i][j - 1]));
				connections.get(grid[i][j - 1]).remove(Integer.valueOf(current));
			}
		}
		
		return grid[center - 1][center - 1];
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		Map<Integer, List<Integer>> connections = parseInput(path);
		
		Map<Integer, List<Integer>> corners = connections.entrySet().stream()
			.filter(entry -> entry.getValue().size() == 2)
			.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		//noinspection NumericCastThatLosesPrecision
		int length = (int) Math.sqrt(connections.size());
		int center = (length / 2) + 1;
		int[][] grid = new int[length][length]; //to eliminate both connections from center piece
		
		int first = corners.keySet().stream().findFirst().get();
		grid[0][0] = first;
		int current = first;
		
		for (int i = 1; i < length; i++) { //building first row
			int current2 = current;
			int next = connections.entrySet().stream()
				.filter(entry -> entry.getValue().size() != 4 && entry.getValue().contains(current2))
				.findFirst().get().getKey();
			
			connections.get(current).remove(Integer.valueOf(next));
			connections.get(next).remove(Integer.valueOf(current));
			grid[0][i] = next;
			
			if (i + 1 != length) {
				current = next;
			}
		}
		
		for (int i = 1; i < length; i++) {
			int[] previousLine = grid[i - 1];
			current = connections.get(previousLine[0]).getFirst();
			grid[i][0] = current;
			
			connections.get(current).remove(Integer.valueOf(previousLine[0]));
			connections.get(previousLine[0]).remove(Integer.valueOf(current));
			
			for (int j = 1; j < length; j++) {
				current = connections.get(previousLine[j]).getFirst();
				grid[i][j] = current;
				
				connections.get(current).remove(Integer.valueOf(previousLine[j]));
				connections.get(previousLine[j]).remove(Integer.valueOf(current));
				
				connections.get(current).remove(Integer.valueOf(grid[i][j - 1]));
				connections.get(grid[i][j - 1]).remove(Integer.valueOf(current));
			}
		}
		
		Coordinates one = findCoordinates(grid, 1);
		Coordinates two = findCoordinates(grid, 2);
		Coordinates three = findCoordinates(grid, 3);
		Coordinates twentyTwentySix = findCoordinates(grid, 2026);
		
		Coordinates oneNew = new Coordinates(47, 30);
		Coordinates distance = oneNew.subtract(one);
		
		two = two.add(distance);
		three = three.add(distance);
		twentyTwentySix = twentyTwentySix.add(distance);
		
		Coordinates twoNew = new Coordinates(29, 59);
		Coordinates threeNew = new Coordinates(56, 35);
		
		//noinspection StatementWithEmptyBody
		if (!two.equals(twoNew) || !three.equals(threeNew)) {
			//rotate square?
		}
		
		return twentyTwentySix.x * 100L + twentyTwentySix.y;
	}
	
	private static Map<Integer, List<Integer>> parseInput(Path path) {
		List<String> lines;
		
		try {
			lines = Files.readAllLines(path);
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new HashMap<>();
		}
		
		Map<Integer, List<Integer>> connections = new HashMap<>();
		
		for (String line : lines) {
			String[] parts = line.split("-");
			
			int left = Integer.parseInt(parts[0]);
			String[] right = parts[1].split(",");
			
			for (String c : right) {
				int current = Integer.parseInt(c);
				
				connections.putIfAbsent(left, new ArrayList<>());
				connections.get(left).add(current);
				connections.putIfAbsent(current, new ArrayList<>());
				connections.get(current).add(left);
			}
		}
		
		return connections;
	}
	
	private static Coordinates findCoordinates(int[][] grid, int number) {
		for (int i = 0; i < grid.length; i++) {
			for (int j = 0; j < grid[i].length; j++) {
				if (grid[i][j] == number) {
					return new Coordinates(i, j);
				}
			}
		}
		
		return new Coordinates(-1, -1);
	}
}
