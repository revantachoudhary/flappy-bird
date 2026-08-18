package logic;

import assets.AssetLoader;
import entities.Pipe;

public class PipesSpawner {

	private final int boardWidth;
	private final int boardHeight;

	public PipesSpawner(int boardWidth, int boardHeight) {

		this.boardWidth = boardWidth;
		this.boardHeight = boardHeight;
	}

	public void spawn(GameLogic logic) {

		int pipeHeight = 512;

		int randomPipeY = (int) (0 - pipeHeight / 4
				- Math.random() * (pipeHeight / 2));

		int openingSpace = boardHeight / 4;

		Pipe topPipe = new Pipe(AssetLoader.topPipeImg);

		topPipe.x = boardWidth;
		topPipe.y = randomPipeY;

		logic.pipes.add(topPipe);

		Pipe bottomPipe = new Pipe(AssetLoader.bottomPipeImg);

		bottomPipe.x = boardWidth;
		bottomPipe.y = topPipe.y + pipeHeight + openingSpace;

		logic.pipes.add(bottomPipe);
	}
}
