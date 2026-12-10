package at.htlleonding.Day07;

import lombok.Getter;

public class At extends Location {
	@Getter
	private final Coordinates mCoordinates;
	
	public At(String name, Coordinates coordinates) {
		super(name);
		
		mCoordinates = coordinates;
	}
	
	public static At parseString(String line) {
		String[] parts = line.split(" is at ");
		String[] coordinates = parts[1].split(",");

		return new At(parts[0],
			new Coordinates(Integer.parseInt(coordinates[0]), Integer.parseInt(coordinates[1])));
	}
}
