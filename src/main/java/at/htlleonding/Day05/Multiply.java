package at.htlleonding.Day05;

public class Multiply implements IOperation {
	private final int mValue;

	public Multiply(int value) {
		mValue = value;
	}

	@Override
	public long apply(long value) {
		return value * mValue;
	}
}
