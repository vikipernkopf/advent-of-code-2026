package at.htlleonding.Day07;

import lombok.Getter;

public class Between extends Location {
	@Getter
	private final String mBetween1;
	
	@Getter
	private final String mBetween2;
	
	public Between(String name, String between1, String between2) { // 1 name 2
		super(name);
		
		mBetween1 = between1;
		mBetween2 = between2;
	}
	
	public static Between parseString(String line) {
		String[] parts = line.split(" is between ");
		String[] parts2 = parts[1].split(" and ");
		
		return new Between(parts[0], parts2[0], parts2[1]);
	}
	
	public Coordinates getBy(String name, Coordinates other1, Coordinates other2) { //other1 is always "edge"
		if (other1 == null || other2 == null) {
			return null;
		}
		
		if (name.equals(getMName())) {
			return other1.center(other2);
		}
		
		if (name.equals(mBetween1)) {
			return other2.subtract(other1.subtract(other2));
		}
		
		if (name.equals(mBetween2)) {
			return other2.add(other2.subtract(other1));
		}
		
		return null;
	}
}
