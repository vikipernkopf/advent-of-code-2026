package at.htlleonding;

import java.nio.file.Path;
import java.util.List;

public class BaseClass {
	private static final String FOLDER_PREFIX = "src/main/resources/Day";
	private static final String PART_PREFIX = "Part";
	private static final List<String> PATHS = List.of("test.txt", "input.txt");
	private final int mDay;
	private final IProcessor mProcessor;
	public static final String ERROR_READING_INPUT_FILE = "Error reading input file: ";
	
	public BaseClass(IProcessor processor) {
		mProcessor = processor;
		
		Package pkg = getClass().getPackage();
		String pkgName = pkg.getName();
		@SuppressWarnings("MagicCharacter")
		int start = pkgName.indexOf('0');
		mDay = Integer.parseInt(pkgName.substring(start, start + 2));
	}
	
	public void run() {
		System.out.printf("day %02d%n", mDay);
		System.out.println("======");
		System.out.println();
		
		runPart(1);
		runPart(2);
		
		System.out.println();
	}
	
	private void runPart(int index) {
		long result;
		
		if (index == 1) {
			result = mProcessor.calculatePartOne(Path.of(String.format("%s%02d/%s01/%s", FOLDER_PREFIX, mDay, 
				PART_PREFIX, PATHS.getLast())));
		} else {
			result = mProcessor.calculatePartTwo(Path.of(String.format("%s%02d/%s02/%s", FOLDER_PREFIX, mDay, 
				PART_PREFIX, PATHS.getLast())));
		}
		
		System.out.printf("part %d: %d%n", index, result);
	}
	
	public void runTest(int index) {
		long result;
		
		if (index == 1) {
			result = mProcessor.calculatePartOne(Path.of(String.format("%s%02d/%s01/%s", FOLDER_PREFIX, mDay, 
				PART_PREFIX, PATHS.getFirst())));
		} else {
			result = mProcessor.calculatePartTwo(Path.of(String.format("%s%02d/%s02/%s", FOLDER_PREFIX, mDay, 
				PART_PREFIX, PATHS.getFirst())));
		}
		
		System.out.printf("part %d test: %d%n", index, result);
	}
	
	public void runAny(int index, Path path) {
		long result;
		
		if (index == 1) {
			result = mProcessor.calculatePartOne(path);
		} else {
			result = mProcessor.calculatePartTwo(path);
		}
		
		System.out.printf("part %d at path %s: %d%n", index, path.toString(), result);
	}
}
