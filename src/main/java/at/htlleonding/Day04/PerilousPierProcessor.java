package at.htlleonding.Day04;

import at.htlleonding.BaseClass;
import at.htlleonding.IProcessor;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PerilousPierProcessor implements IProcessor {
	private static final char UNKNOWN = '?';
	
	@Override
	public long calculatePartOne(Path path) {
		List<String> input = parseInput(path);
		
		long count = 0;
		
		for (String line : input) {
			long successful = getSuccessfulCount(line);
			count += successful == 0 ? line.length() : successful; //if no substring was successful, take full length
		}
		
		return count;
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		String input = String.join("", parseInput(path));
		
		return getSuccessfulCount(input);
	}
	
	private static List<String> parseInput(Path path) {
		List<String> lines;
		
		try {
			 lines = Files.readAllLines(path);
		} catch (IOException e) {
			System.err.println(BaseClass.ERROR_READING_INPUT_FILE + e.getMessage());
			
			return new ArrayList<>();
		}
		
		return lines;
	}
	
	private static long getSuccessfulCount(String line) {
		int successful = 0;
		
		for (int i = 1; i < line.length() && successful == 0; i++) { //substring length
			String substring = line.substring(0, i);
			
			for (int j = i; j < line.length(); j += i) { //starting from 2nd substring
				String current;
				boolean valid = true;
				
				if (j + i > line.length()) { //last iteration
					current = line.substring(j);
					
					for (int k = 0; k < current.length(); k++) {
						if (current.charAt(k) != substring.charAt(k)
						    && substring.charAt(k) != UNKNOWN
						    && current.charAt(k) != UNKNOWN) {
							valid = false;
							
							break;
						}
					}
					
					if (valid) {
						successful = i;
					}
				} else {
					current = line.substring(j, j + i);
					
					for (int k = 0; k < current.length(); k++) {
						if (current.charAt(k) != substring.charAt(k)
						    && current.charAt(k) != UNKNOWN) {
							if (substring.charAt(k) == UNKNOWN) { //add current character instead of unknown
								StringBuilder newSubstring = new StringBuilder(substring);
								newSubstring.setCharAt(k, current.charAt(k));
								substring = newSubstring.toString();
							} else { //characters are both not unknown and not equal
								valid = false;
								
								break;
							}
						}
					}
					
					if (valid && j + i == line.length()) { //last iteration
						successful = i;
					}
				}
				
				if (!valid) {
					break;
				}
			}
		}
		
		return successful;
	}
}
