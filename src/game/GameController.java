package game;

import javax.swing.Timer;

import logic.GameLogic;
import logic.PipesSpawner;

public class GameController {

	private final GameLogic logic;
	private final PipesSpawner pipesSpawner;

	private GameState state;

	private Timer gameLoop;
	private Timer pipesTimer;

	public GameController(int boardHeight) {

		logic = new GameLogic(boardHeight);
		pipesSpawner = new PipesSpawner(360, boardHeight);

		state = GameState.MENU;
	}

	public GameLogic getLogic() {
		return logic;
	}

	public GameState getState() {
		return state;
	}

	public void setState(GameState state) {
		this.state = state;
	}

	public void startGame() {
		state = GameState.PLAYING;

		startTimers();
	}

	public void update() {

		if (state != GameState.PLAYING) {
			return;
		}

		logic.update();

		if (logic.gameOver) {
			state = GameState.GAME_OVER;
			stopTimers();
		}
	}

	public void jump() {

		if (!logic.gameOver) {
			logic.velocityY = -9;
		}
	}

	public void resetGame() {

		stopTimers();

		logic.resetGame();

		startTimers();
	}

	private void startTimers() {

		if (gameLoop == null) {
			gameLoop = new Timer(1000 / 60, e -> update());
		}

		if (pipesTimer == null) {
			pipesTimer = new Timer(1500, e -> {
				if (state == GameState.PLAYING) {
					pipesSpawner.spawn(logic);
				}
			});
		}

		gameLoop.start();
		pipesTimer.start();
	}

	private void stopTimers() {

		if (gameLoop != null) {
			gameLoop.stop();
		}

		if (pipesTimer != null) {
			pipesTimer.stop();
		}
	}
}
