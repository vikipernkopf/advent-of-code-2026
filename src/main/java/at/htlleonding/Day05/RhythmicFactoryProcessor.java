package at.htlleonding.Day05;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class RhythmicFactoryProcessor implements IProcessor {
	@Override
	public long calculatePartOne(Path path) {
		List<IOperation> operations = parseInput(path);
		List<Long> results = new ArrayList<>();
		long value = 0;
		results.add(value);
		
		for (IOperation operation1 : operations) {
			long value1 = operation1.apply(value);
			results.add(value1);
			
			for (IOperation operation2 : operations) {
				long value2 = operation2.apply(value1);
				results.add(value2);
				
				for (IOperation operation3 : operations) {
					long value3 = operation3.apply(value2);
					results.add(value3);
				}
			}
		}
		
		return results.stream().distinct().reduce(0L, Long::sum);
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		List<IOperation> operations = parseInput(path);
		List<Long> results = new ArrayList<>();
		long value = 0;
		
		getResult(value, operations, results);
		
		return results.stream().distinct().reduce(0L, Long::sum);
	}
	
	@SuppressWarnings("MagicCharacter")
	private static List<IOperation> parseInput(Path path) {
		String line;
		
		try {
			line = Files.readString(path);
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new ArrayList<>();
		}
		
		String[] parts = line.split(" ");
		List<IOperation> operations = new ArrayList<>();
		
		for (String s : parts) {
			String part = s.substring(1, s.length() - 1);
			
			if (part.length() == 1) {
				operations.add(new Append(Integer.parseInt(part)));
			} else if (part.charAt(0) == '*') {
				operations.add(new Multiply(Integer.parseInt(part.substring(1))));
			} else if (part.charAt(0) == '/') {
				operations.add(new Divide(Integer.parseInt(part.substring(1))));
			} else if (part.equals("oct")) {
				operations.add(new ConvertToOctal());
			} else if (part.equals("bksp")) {
				operations.add(new Backspace());
			} else {
				operations.add(new Replace(Integer.parseInt(part.substring(0, 1)), 
					Integer.parseInt(part.substring(3, 4))));
			}
		}
		
		return operations;
	}
	
	private static boolean isValidResult(long value, List<Long> results) {
		return value < 10_000L && !results.contains(value);
	}
	
	@SuppressWarnings("BoundedWildcard")
	private static void getResult(long value, List<IOperation> operations, List<Long> results) {
		if (!isValidResult(value, results)) {
			return;
		}
		
		results.add(value);
		
		for (IOperation operation : operations) {
			getResult(operation.apply(value), operations, results);
		}
	}
}
