package at.htlleonding.Day05;

public class Replace implements IOperation {
	private final int mValue1;
	private final int mValue2;

	public Replace(int value1, int value2) {
		mValue1 = value1;
		mValue2 = value2;
	}

	@Override
	public long apply(long value) {
		String str = String.valueOf(value);
		str = str.replace(String.valueOf(mValue1), String.valueOf(mValue2));
		
		return Long.parseLong(str);
	}
}
