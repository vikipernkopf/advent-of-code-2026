package at.htlleonding.Day07;

import lombok.Getter;

public class From extends Location {
	@Getter
	private final Coordinates mDistance;
	
	@Getter
	private final String mFrom;
	
	public From(String name, Coordinates distance, String from) {
		super(name);
		
		mDistance = distance;
		mFrom = from;
	}
	
	public static From parseString(String line) {
		String[] parts = line.split(" is ");
		String[] parts2 = parts[1].split(" from ");
		
		String[] coordinates = parts2[0].split(",");
		
		return new From(parts[0],
			new Coordinates(Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1])),
			parts2[1]);
	}
	
	public Coordinates getBy(String name, Coordinates other) {
		if (other == null) {
			return null;
		}
		
		return name.equals(getMName()) ? other.add(mDistance) : other.subtract(mDistance);
	}
}
