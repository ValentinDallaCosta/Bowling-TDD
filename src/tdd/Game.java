package tdd;

public class Game {
	private int score = 0;
	private int rolls = 0;
	
	public void roll(int nb) {
		score += nb;
		rolls++;
	}
	
	public int score() {
		return score;
	}
}
