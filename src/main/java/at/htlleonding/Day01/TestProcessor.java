package at.htlleonding.Day01;

import at.htlleonding.IProcessor;

import java.nio.file.Path;

public class TestProcessor implements IProcessor {	
	@Override
	public long calculatePartOne(Path path) {
		return 10;
	}
	
	@Override
	public long calculatePartTwo(Path path) {
		return 20;
	}
}
