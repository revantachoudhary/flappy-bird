package logic;

import database.DatabaseManager;
import entities.Bird;
import entities.Pipe;
import java.util.ArrayList;

import assets.AssetLoader;

public class GameLogic {

	public int boardHeight;

	public Bird bird;
	public int velocityX = -4; // Speed of moving pipes to the left (Or bird moving right)
	public int velocityY = 0;
	public int gravity = 1;
	public double angle = 0;

	public ArrayList<Pipe> pipes;
	public boolean gameOver = false;
	public double score = 0;
	public boolean scoreSaved = false;
	public long startTime;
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

		// Bird

		velocityY += gravity;
		bird.y += velocityY;
		bird.y = Math.max(bird.y, 0);

		if (velocityY < 0) {
			angle = Math.max(angle - 4, -25); // tilt up
		} else {
			angle = Math.min(angle + 3, 90); // gradually tilt down
		}

		// Pipes

		for (int i = 0; i < pipes.size(); i++) {
			Pipe pipe = pipes.get(i);
			pipe.x += velocityX;

			if (!pipe.passed && bird.x > pipe.x + pipe.width) {
				pipe.passed = true;
				score += 0.5; // 0.5 for bottom pipe and 0.5 for top pipe = 1.0
			}

			if (collision(bird, pipe)) {
				gameOver = true;
			}

			if (gameOver && !scoreSaved) {
				System.out.println("Saving score: " + (int) score); // debug
				double duration = Math.round(((System.currentTimeMillis() - startTime) / 1000.0) * 100.0) / 100.0;
				DatabaseManager.insertScore((int) score, duration);
				scoreSaved = true;
			}
		}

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
