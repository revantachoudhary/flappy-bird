package logic;

import entities.Bird;
import entities.Pipe;

import java.util.ArrayList;

import assets.AssetLoader;

public class GameLogic {

	private final int boardHeight;

	public Bird bird;
	public ArrayList<Pipe> pipes;

	// Bird physics
	public int velocityY = 0;
	public int gravity = 1;

	// Pipe movement
	public int velocityX = -4;

	// Bird rotation
	public double angle = 0;

	// Game state
	public boolean gameOver = false;

	// Score
	public double score = 0;

	// Used to prevent repeated score saving
	// This will eventually move elsewhere.
	public boolean scoreSaved = false;

	// Used for game duration
	public long startTime = 0;

	// Used by input cooldown
	public long lastJumpTime = 0;

	public GameLogic(int boardHeight) {

		this.boardHeight = boardHeight;

		bird = new Bird(AssetLoader.birdImg);

		pipes = new ArrayList<>();
	}

	private boolean collision(Bird a, Pipe b) {

		return a.x < b.x + b.width &&
				a.x + a.width > b.x &&
				a.y < b.y + b.height &&
				a.y + a.height > b.y;
	}

	public void update() {

		// -------------------------
		// Bird
		// -------------------------

		velocityY += gravity;

		bird.y += velocityY;

		bird.y = Math.max(bird.y, 0);

		// Bird rotation

		if (velocityY < 0) {

			angle = Math.max(angle - 4, -25);

		} else {

			angle = Math.min(angle + 3, 90);
		}

		// -------------------------
		// Pipes
		// -------------------------

		for (Pipe pipe : pipes) {

			pipe.x += velocityX;

			// Score

			if (!pipe.passed && bird.x > pipe.x + pipe.width) {

				pipe.passed = true;

				score += 0.5;
			}

			// Collision

			if (collision(bird, pipe)) {

				gameOver = true;
			}
		}

		// -------------------------
		// Bottom boundary
		// -------------------------

		if (bird.y > boardHeight) {

			gameOver = true;
		}
	}

	public void resetGame() {

		scoreSaved = false;

		startTime = System.currentTimeMillis();

		bird.y = boardHeight / 2;
		velocityY = 0;
		angle = 0;

		pipes.clear();

		score = 0;

		gameOver = false;
	}
}
