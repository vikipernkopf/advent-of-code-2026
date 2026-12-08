package at.htlleonding.Day01;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class DustyShedProcessor implements IProcessor {	
	@Override
	public long calculatePartOne(Path path) {
		List<Integer> input = parseInput(path);
		
		if (input.isEmpty()) {
			return 0;
		} else {
			List<Integer> distinctIds = input.stream().distinct().toList();
			List<Integer[]> idCounts = new ArrayList<>();
			
			distinctIds.forEach(id -> {
				idCounts.add(new Integer[] { id, (int) input.stream().filter(in -> Objects.equals(in, id)).count() });
			});
			
			idCounts.sort((a, b) -> Integer.compare(b[1], a[1]));
			
			return (long) idCounts.get(0)[0] * idCounts.get(1)[0] * idCounts.get(2)[0];
		}
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		List<Integer> input = parseInput(path);
		
		if (input.isEmpty()) {
			return 0;
		} else {
			List<Integer> distinctIds = input.stream().distinct().toList();
			List<Integer[]> idCounts = new ArrayList<>();
			
			distinctIds.forEach(id -> {
				idCounts.add(new Integer[] { id, (int) input.stream().filter(in -> Objects.equals(in, id)).count() });
			});
			
			idCounts.sort((a, b) -> Integer.compare(a[1], b[1]));
			
			return (long) idCounts.get(0)[0] * idCounts.get(1)[0] * idCounts.get(2)[0];
		}
	}
	
	private static List<Integer> parseInput(Path path) {
		try {
			List<String> lines = Files.readAllLines(path);
			
			return lines.stream().map(Integer::parseInt).toList();
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new ArrayList<>();
		}
	}
}
