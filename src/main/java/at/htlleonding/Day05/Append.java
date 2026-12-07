package at.htlleonding.Day05;

public class Append implements IOperation {
	private final int mValue;

	public Append(int value) {
		mValue = value;
	}
	
	@Override
	public long apply(long value) {
		return value * 10 + mValue;
	}
}
