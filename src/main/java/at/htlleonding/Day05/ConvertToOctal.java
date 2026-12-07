package at.htlleonding.Day05;

public class ConvertToOctal implements IOperation {
	@Override
	public long apply(long value) {
		return Long.parseLong(Long.toOctalString(value));
	}
}
