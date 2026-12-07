package at.htlleonding.Day05;

public class Divide implements IOperation {
	private final int mValue;

	public Divide(int value) {
		mValue = value;
	}

	@Override
	public long apply(long value) {
		return value / mValue;
	}
}
