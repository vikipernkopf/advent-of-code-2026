package at.htlleonding.Day05;

public class Backspace implements IOperation {
	@Override
	public long apply(long value) {
		return value / 10;
	}
}
