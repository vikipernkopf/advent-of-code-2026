package at.htlleonding.Day07;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LavaFlowsProcessor implements IProcessor {
	@Override
	public long calculatePartOne(Path path) {
		List<Location> locations = parseInput(path);
		
		Map<String, Coordinates> coordinatesMap = new HashMap<>();
		List<From> fromList = new ArrayList<>();
		List<Between> betweenList = new ArrayList<>();
		
		for (Location location : locations) {
			if (location.getClass() == At.class) {
				coordinatesMap.put(location.getMName(), ((At) location).getMCoordinates());
			} else if (location.getClass() == From.class) {
				fromList.add((From) location);
			} else if (location.getClass() == Between.class) {
				betweenList.add((Between) location);
			}
		}
		
		Coordinates shovel = getCoordinates("SHOVEL", coordinatesMap, fromList, betweenList, new ArrayList<>());
		
		return Long.parseLong(shovel.x() + "" + shovel.y());
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		return 0;
	}
	
	private static List<Location> parseInput(Path path) {
		List<String> lines;
		
		try {
			lines = Files.readAllLines(path);
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new ArrayList<>();
		}
		
		List<Location> locations = new ArrayList<>();
		
		for (String line : lines) {
			if (line.contains("at")) {
				locations.add(At.parseString(line));
			} else if (line.contains("from")) {
				locations.add(From.parseString(line));
			} else if (line.contains("between")) {
				locations.add(Between.parseString(line));
			}
		}
		
		return locations;
	}
	
	private static Coordinates getCoordinates(String name, Map<String, Coordinates> coordinatesMap,
		List<From> fromList, List<Between> betweenList, List<String> visited) {
		if (coordinatesMap.containsKey(name)) {
			return coordinatesMap.get(name);
		}
		
		if (visited.contains(name)) {
			return null;
		}
		
		visited.add(name);
		
		List<From> fromMatches = fromList.stream()
			.filter(from -> from.getMFrom().equals(name) || from.getMName().equals(name)).toList();
		
		for (From from : fromMatches) {
			Coordinates coordinates = from.getBy(name, getCoordinates(name.equals(from.getMName())
					? from.getMFrom()
					: from.getMName(),
				coordinatesMap, fromList, betweenList, visited));
			
			if (coordinates != null) {
				coordinatesMap.put(name, coordinates);
				
				return coordinates;
			}
		}
		
		List<Between> betweenMatches = betweenList.stream()
			.filter(between -> between.getMBetween1().equals(name) || between.getMBetween2().equals(name)
				|| between.getMName().equals(name)).toList();
		
		for (Between between : betweenMatches) {
			String match = name.equals(between.getMName())
				? "name"
				: name.equals(between.getMBetween1())
					? "between1"
					: "between2";
			
			Coordinates coordinates;
			
			if (match.equals("name")) {
				coordinates = between.getBy(name, getCoordinates(between.getMBetween1(), coordinatesMap, fromList,
					betweenList, visited), getCoordinates(between.getMBetween2(), coordinatesMap, fromList,
					betweenList,
					visited));
			} else if (match.equals("between1")) {
				coordinates = between.getBy(name, getCoordinates(between.getMBetween2(), coordinatesMap, fromList,
					betweenList, visited), getCoordinates(between.getMName(), coordinatesMap, fromList, betweenList,
					visited));
			} else {
				coordinates = between.getBy(name, getCoordinates(between.getMBetween1(), coordinatesMap, fromList,
					betweenList, visited),  getCoordinates(between.getMName(), coordinatesMap, fromList, betweenList,
					visited));
			}
			
			if (coordinates != null) {
				coordinatesMap.put(name, coordinates);
				
				return coordinates;
			}
		}
		
		return null;
	}
}
