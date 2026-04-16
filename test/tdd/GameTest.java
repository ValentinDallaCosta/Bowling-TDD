package tdd;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

public class GameTest {
	Game game;
	
	@BeforeEach
	void init() {
		game = new Game();
	}
	
	// NIVEAU 1
	@Test
	void test_aucune_quille() {
		for (int i = 0; i < 20; i++) {
			game.roll(0);
		}
		assertEquals(0, game.score());
	}
	
	@Test
	void debut() {
		assertEquals(0, game.score());
	}
	
	@Test
	void roll20fois0() {
		for (int i = 0; i < 20; i++) {
			game.roll(0);
		}
		assertEquals(0, game.score());
	}
	
	@Test
	void roll20fois1() {
		for (int i = 0; i < 20; i++) {
			game.roll(1);
		}
		assertEquals(20, game.score());
	}
	
	@Test 
	void roll10fois1et10fois2() {
		for (int i = 0; i < 10; i++) {
			game.roll(1);
		}
		for (int i = 0; i < 10; i++) {
			game.roll(2);
		}
		assertEquals(30, game.score());
	}
}
