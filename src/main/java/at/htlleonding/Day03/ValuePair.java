package at.htlleonding.Day03;

record ValuePair(int x, int y) {
	public ValuePair add(ValuePair other) {
		return new ValuePair(x + other.x, y + other.y);
	}
}
