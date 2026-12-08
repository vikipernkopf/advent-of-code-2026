package at.htlleonding.Day06;

public class Coordinates { 
	public int x;
	public int y;
	
	public Coordinates(int i, int j) {
		x = i;
		y = j;
	}
	
	public Coordinates add(Coordinates other) {
		return new Coordinates(x + other.x, y + other.y);
	}
	
	public Coordinates subtract(Coordinates other) {
		return new Coordinates(x - other.x, y - other.y);
	}
	
	public boolean equals(Coordinates other) {
		return x == other.x && y == other.y;
	}
}
