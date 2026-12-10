package at.htlleonding.Day07;

import lombok.Getter;

public class Location {
	@Getter
	private final String mName;
	
	public Location(String name) {
		mName = name;
	}
	
	public static Location parseString(String line) {
		return new Location("default");
	}
}
