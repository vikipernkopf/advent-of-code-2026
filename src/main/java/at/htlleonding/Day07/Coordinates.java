package at.htlleonding.Day07;

public record Coordinates(int x, int y) {
	
	public Coordinates add(Coordinates other) {
		return new Coordinates(x + other.x, y + other.y);
	}
	
	public Coordinates subtract(Coordinates other) {
		return new Coordinates(x - other.x, y - other.y);
	}
	
	public Coordinates center(Coordinates other) {
		return new Coordinates(Math.abs(x + other.x) / 2, Math.abs(y + other.y) / 2);
	}
}
