package game;

import assets.AssetLoader;
import entities.Pipe;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.AffineTransform;
import javax.swing.*;
import logic.GameLogic;
import ui.MenuRenderer;
import ui.TextShapeButton;
import ui.UIButton;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
	public int boardWidth = 360;
	public int boardHeight = 640;
	public long startTime;
	public Timer gameLoop;
	public Timer placePipesTimer;
	public GameLogic logic;
	public MenuRenderer menuRenderer;

	public GameState state = GameState.MENU;

	public Image backgroundImg;
	public Image birdImg;
	public Image topPipeImg;
	public Image bottomPipeImg;

	// Fonts
	public Font titleFont;
	public Font subtitleFont;
	public Font scoreFont;

	// Buttons

	private boolean layoutInitialized = false;
	public TextShapeButton[] allButtons;
	public TextShapeButton fancyStartButton;
	public TextShapeButton fancyAttemptsButton;
	public TextShapeButton fancySettingsButton;
	public TextShapeButton fancyShopButton;
	public TextShapeButton fancyRestartButton;
	public TextShapeButton fancyBackButton;
	public TextShapeButton fancyBrightnessButton;
	public TextShapeButton fancyVolumeButton;
	public TextShapeButton fancyControlsButton;
	public TextShapeButton fancySkinsButton;
	public TextShapeButton fancyBackgroundsButton;
	public TextShapeButton fancyCoinsButton;
	public UIButton startButton;
	public UIButton attemptsButton;
	public UIButton settingsButton;
	public UIButton shopButton;
	public UIButton restartButton;
	public UIButton backButton;
	public UIButton brightnessButton;
	public UIButton volumeButton;
	public UIButton controlsButton;
	public UIButton skinsButton;
	public UIButton backgroundsButton;
	public UIButton coinsButton;

	// Constructor

	public GamePanel() {

		AssetLoader.load();

		backgroundImg = AssetLoader.backgroundImg;
		birdImg = AssetLoader.birdImg;
		topPipeImg = AssetLoader.topPipeImg;
		bottomPipeImg = AssetLoader.bottomPipeImg;

		titleFont = AssetLoader.titleFont;
		subtitleFont = AssetLoader.subtitleFont;
		scoreFont = AssetLoader.scoreFont;

		startTime = System.currentTimeMillis();
		setPreferredSize(new Dimension(boardWidth, boardHeight));

		logic = new GameLogic(boardHeight);
		menuRenderer = new MenuRenderer();

		addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				requestFocusInWindow(); // regain focus

				switch (state) {
					case GameState.MENU -> handleMenuClick(e.getX(), e.getY());
					case GameState.PLAYING -> handleInput();
					case GameState.GAME_OVER -> handleGameOverClick(e.getX(), e.getY());
					case GameState.ATTEMPTS -> handleAttemptsClick(e.getX(), e.getY());
					case GameState.SETTINGS -> handleSettingsClick(e.getX(), e.getY());
					case GameState.SHOP -> handleShopClick(e.getX(), e.getY());
				}
			}
		});

		addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseMoved(MouseEvent e) {
				int mx = e.getX();
				int my = e.getY();

				if (null != state)
					switch (state) {
						case MENU -> {
							fancyStartButton.hovered = fancyStartButton.contains(mx, my);
							fancyAttemptsButton.hovered = fancyAttemptsButton.contains(mx, my);
							fancySettingsButton.hovered = fancySettingsButton.contains(mx, my);
							fancyShopButton.hovered = fancyShopButton.contains(mx, my);
						}
						case ATTEMPTS -> fancyBackButton.hovered = fancyBackButton.contains(mx, my);
						case GAME_OVER -> {
							fancyRestartButton.hovered = fancyRestartButton.contains(mx, my);
							fancyBackButton.hovered = fancyBackButton.contains(mx, my);
						}
						case SETTINGS -> {
							fancyBackButton.hovered = fancyBackButton.contains(mx, my);
							fancyBrightnessButton.hovered = fancyBrightnessButton.contains(mx, my);
							fancyVolumeButton.hovered = fancyVolumeButton.contains(mx, my);
							fancyControlsButton.hovered = fancyControlsButton.contains(mx, my);
						}
						case SHOP -> {
							fancyBackButton.hovered = fancyBackButton.contains(mx, my);
							fancySkinsButton.hovered = fancySkinsButton.contains(mx, my);
							fancyBackgroundsButton.hovered = fancyBackgroundsButton.contains(mx, my);
							fancyCoinsButton.hovered = fancyCoinsButton.contains(mx, my);
						}
						default -> {
						}
					}

				boolean hoveringAny = false;

				// check buttons

				if (fancyStartButton.contains(mx, my) ||
						fancyAttemptsButton.contains(mx, my) ||
						fancySettingsButton.contains(mx, my) ||
						fancyShopButton.contains(mx, my)) {
					hoveringAny = true;
				}

				if (hoveringAny) {
					setCursor(new Cursor(Cursor.HAND_CURSOR));
				} else {
					setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
				}
			}
		});

		// Buttons

		fancyStartButton = new TextShapeButton("Start", titleFont, boardWidth / 2, boardHeight / 3);
		fancyAttemptsButton = new TextShapeButton("Attempts", titleFont, boardWidth / 2, boardHeight / 3);
		fancySettingsButton = new TextShapeButton("Settings", titleFont, boardWidth / 2, boardHeight / 3);
		fancyShopButton = new TextShapeButton("Shop", titleFont, boardWidth / 2, boardHeight / 3);
		fancyRestartButton = new TextShapeButton("Restart", titleFont, boardWidth / 2, boardHeight / 3);
		fancyBackButton = new TextShapeButton("Back", titleFont, boardWidth / 2, boardHeight / 3);
		fancyBrightnessButton = new TextShapeButton("Brightness", titleFont, boardWidth / 2, boardHeight / 3);
		fancyVolumeButton = new TextShapeButton("Volume", titleFont, boardWidth / 2, boardHeight / 3);
		fancyControlsButton = new TextShapeButton("Controls", titleFont, boardWidth / 2, boardHeight / 3);
		fancySkinsButton = new TextShapeButton("Skins", titleFont, boardWidth / 2, boardHeight / 3);
		fancyBackgroundsButton = new TextShapeButton("Backgrounds", titleFont, boardWidth / 2, boardHeight / 3);
		fancyCoinsButton = new TextShapeButton("Coins", titleFont, boardWidth / 2, boardHeight / 3);
		startButton = new UIButton("Start", 200, 50);
		attemptsButton = new UIButton("Attempts", 200, 50);
		settingsButton = new UIButton("Settings", 200, 50);
		shopButton = new UIButton("Shop", 200, 50);
		restartButton = new UIButton("Restart", 200, 50);
		backButton = new UIButton("Back", 200, 50);
		brightnessButton = new UIButton("Brightness", 200, 50);
		volumeButton = new UIButton("Volume", 200, 50);
		controlsButton = new UIButton("Controls", 200, 50);
		skinsButton = new UIButton("Skins", 200, 50);
		backgroundsButton = new UIButton("Backgrounds", 200, 50);
		coinsButton = new UIButton("Coins", 200, 50);

		layoutMenuButtons();
		layoutGameOverButtons();
		layoutAttemptsButtons();
		layoutSettingsButtons();
		layoutShopButtons();
		layoutGame();
		layoutGameOver();
		layoutAttempts();
		layoutSettings();
		layoutShop();

		allButtons = new TextShapeButton[] {
				fancyStartButton,
				fancyAttemptsButton,
				fancySettingsButton,
				fancyShopButton,
				fancyRestartButton,
				fancyBackButton,
				fancyBrightnessButton,
				fancyVolumeButton,
				fancyControlsButton,
				fancySkinsButton,
				fancyBackgroundsButton,
				fancyCoinsButton
		};

		// Placed Pipes Timer
		placePipesTimer = new Timer(1500, e -> {
			if (state == GameState.PLAYING) {
				placePipes();
			}
		});

		placePipesTimer.start();

		// Game Timer
		gameLoop = new Timer(1000 / 60, e -> {
			if (state == GameState.PLAYING) {
				logic.update();

				if (logic.gameOver) {
					state = GameState.GAME_OVER;
					placePipesTimer.stop();
					gameLoop.stop();
				}
			}
			repaint();
		});
		gameLoop.start();
	}

	public void placePipes() {

		int pipeHeight = 512; // same as Pipe class
		int randomPipeY = (int) (0 - pipeHeight / 4 - Math.random() * (pipeHeight / 2));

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

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D g2d = (Graphics2D) g;

		if (!layoutInitialized) {
			for (TextShapeButton btn : allButtons) {
				if (btn == null) {
					System.out.println("NULL BUTTON DETECTED");
					continue;
				}
				btn.updateShape(g2d);
				btn.applyPadding(8);
			}

			layoutMenuButtons();
			layoutGameOverButtons();
			layoutAttemptsButtons();
			layoutSettingsButtons();
			layoutShopButtons();

			layoutInitialized = true;
		}

		g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		draw(g2d);
	}

	public void draw(Graphics2D g2d) {
		switch (state) {
			case GameState.MENU -> menuRenderer.drawMenu(g2d, this);
			case GameState.PLAYING -> drawGame(g2d);
			case GameState.GAME_OVER -> drawGameOver(g2d);
			case GameState.ATTEMPTS -> drawAttempts(g2d);
			case GameState.SETTINGS -> drawSettings(g2d);
			case GameState.SHOP -> drawShop(g2d);
		}
	}

	// Menu

	private void layoutVertically(TextShapeButton[] buttons, int topOffset) {
		int totalButtons = buttons.length;

		int totalButtonHeight = 0;
		for (TextShapeButton btn : buttons) {
			totalButtonHeight += btn.getHeight();
		}

		// Only use space BELOW the title
		int usableHeight = boardHeight - topOffset;

		int totalGapSpace = usableHeight - totalButtonHeight;

		int gap = totalGapSpace / (totalButtons + 1);

		int y = topOffset + gap;

		for (TextShapeButton btn : buttons) {
			btn.setPosition(boardWidth / 2, y + btn.getHeight() / 2);
			y += btn.getHeight() + gap;
		}
	}

	public TextShapeButton[] menuButtons;
	public TextShapeButton[] gameOverButtons;
	public TextShapeButton[] attemptsButtons;
	public TextShapeButton[] settingsButtons;
	public TextShapeButton[] shopButtons;

	private void layoutMenuButtons() {
		TextShapeButton[] menuButtons = {
				fancyStartButton,
				fancyAttemptsButton,
				fancySettingsButton,
				fancyShopButton
		};

		layoutVertically(menuButtons, boardHeight / 5);
	}

	private void layoutGameOverButtons() {
		TextShapeButton[] gameOverButtons = {
				fancyRestartButton,
				fancyBackButton
		};

		layoutVertically(gameOverButtons, boardHeight / 3);
	}

	private void layoutAttemptsButtons() {
		TextShapeButton[] attemptsButtons = {
				fancyBackButton
		};

		layoutVertically(attemptsButtons, boardHeight / 4);
	}

	private void layoutSettingsButtons() {
		TextShapeButton[] settingsButtons = {
				fancyBackButton,
				fancyBrightnessButton,
				fancyVolumeButton,
				fancyControlsButton
		};

		layoutVertically(settingsButtons, boardHeight / 4);
	}

	private void layoutShopButtons() {
		TextShapeButton[] shopButtons = {
				fancyBackButton,
				fancySkinsButton,
				fancyBackgroundsButton,
				fancyCoinsButton
		};

		layoutVertically(shopButtons, boardHeight / 4);
	}

	public void handleMenuClick(int mx, int my) {

		if (fancyStartButton.contains(mx, my)) { // Start
			state = GameState.PLAYING;
			resetGame();
		} else if (fancyAttemptsButton.contains(mx, my)) { // Attempts
			state = GameState.ATTEMPTS;
		} else if (fancySettingsButton.contains(mx, my)) { // Settings
			state = GameState.SETTINGS;
		} else if (fancyShopButton.contains(mx, my)) { // Shop
			state = GameState.SHOP;
		}
	}

	// Game

	private void layoutGame() {
	}

	public void drawGame(Graphics2D g2d) {

		// Background

		g2d.drawImage(backgroundImg, 0, 0, boardWidth, boardHeight, null);

		// Bird

		AffineTransform old = g2d.getTransform();
		g2d.rotate(Math.toRadians(logic.angle), logic.bird.x + logic.bird.width / 2,
				logic.bird.y + logic.bird.height / 2);
		g2d.drawImage(logic.bird.img, logic.bird.x, logic.bird.y, logic.bird.width, logic.bird.height, null);
		g2d.setTransform(old);

		// Pipes

		for (int i = 0; i < logic.pipes.size(); i++) {
			Pipe pipe = logic.pipes.get(i);
			g2d.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
		}

		// Score

		g2d.setColor(new Color(255, 127, 0));
		g2d.setFont(scoreFont);
		if (logic.gameOver) {
			g2d.drawString("Final Score: " + String.valueOf((int) logic.score), 80, 35);
		} else {
			g2d.drawString(String.valueOf((int) logic.score), 170, 35);
		}
	}

	// Game Over

	private void layoutGameOver() {
		int centerX = boardWidth / 2;
		int startY = boardHeight / 2;
		int spacing = 70;

		restartButton.setPosition(centerX, startY);
		backButton.setPosition(centerX, startY + spacing);
	}

	public void drawGameOver(Graphics2D g2d) {

		// Drawing background first
		g2d.drawImage(backgroundImg, 0, 0, boardWidth, boardHeight, null);

		// Drawing last game state (pipes + bird)
		for (Pipe pipe : logic.pipes) {
			g2d.drawImage(pipe.img, pipe.x, pipe.y, pipe.width, pipe.height, null);
		}

		g2d.drawImage(
				logic.bird.img,
				logic.bird.x,
				logic.bird.y,
				logic.bird.width,
				logic.bird.height,
				null);

		// Dark Overlay
		g2d.setColor(new Color(0, 0, 0, 150));
		g2d.fillRect(0, 0, boardWidth, boardHeight);

		// Text
		g2d.setFont(titleFont);
		g2d.setColor(Color.RED);
		drawCenteredText(g2d, "Game Over!", boardWidth / 2, boardHeight / 4);

		// Buttons
		fancyRestartButton.draw(g2d);
		fancyBackButton.draw(g2d);
	}

	public void handleGameOverClick(int mx, int my) {

		if (fancyRestartButton.contains(mx, my)) { // Restart
			state = GameState.PLAYING;
			resetGame();
		} else if (fancyBackButton.contains(mx, my)) { // Back to Menu
			state = GameState.MENU;
			resetGame();
		}
	}

	// Attempts

	private void layoutAttempts() {
	}

	public void drawAttempts(Graphics2D g2d) {

		int centerX = boardWidth / 2;
		int startY = boardHeight / 2;

		g2d.setColor(Color.BLACK);
		g2d.fillRect(0, 0, boardWidth, boardHeight);

		backButton.setPosition(centerX, startY);
		fancyBackButton.draw(g2d);
	}

	public void handleAttemptsClick(int mx, int my) {

		if (fancyBackButton.contains(mx, my)) { // Back to Menu
			state = GameState.MENU;
		}
	}

	// Settings

	private void layoutSettings() {
	}

	public void drawSettings(Graphics2D g2d) {
		int centerX = boardWidth / 2;
		int startY = boardHeight / 2;
		int spacing = 70;

		backButton.setPosition(centerX, startY);
		brightnessButton.setPosition(centerX, startY + spacing);
		volumeButton.setPosition(centerX, startY + spacing * 2);
		controlsButton.setPosition(centerX, startY + spacing * 3);

		g2d.setColor(Color.BLACK);
		g2d.fillRect(0, 0, boardWidth, boardHeight);

		fancyBackButton.draw(g2d);
		fancyBrightnessButton.draw(g2d);
		fancyVolumeButton.draw(g2d);
		fancyControlsButton.draw(g2d);

	}

	public void handleSettingsClick(int mx, int my) {

		if (fancyBackButton.contains(mx, my)) { // Back to Menu
			state = GameState.MENU;
		} else if (fancyBrightnessButton.contains(mx, my)) { // Brightness
			state = GameState.SETTINGS;
		} else if (fancyVolumeButton.contains(mx, my)) { // Volume
			state = GameState.SETTINGS;
		} else if (fancyControlsButton.contains(mx, my)) { // Controls
			state = GameState.SETTINGS;
		}
	}

	// Shop

	private void layoutShop() {
	}

	public void drawShop(Graphics2D g2d) {
		int centerX = boardWidth / 2;
		int startY = boardHeight / 2;
		int spacing = 70;

		backButton.setPosition(centerX, startY);
		skinsButton.setPosition(centerX, startY + spacing);
		backgroundsButton.setPosition(centerX, startY + spacing * 2);
		coinsButton.setPosition(centerX, startY + spacing * 3);

		g2d.setColor(Color.BLACK);
		g2d.fillRect(0, 0, boardWidth, boardHeight);

		fancyBackButton.draw(g2d);
		fancySkinsButton.draw(g2d);
		fancyBackgroundsButton.draw(g2d);
		fancyCoinsButton.draw(g2d);

	}

	public void handleShopClick(int mx, int my) {

		if (fancyBackButton.contains(mx, my)) { // Back to Menu
			state = GameState.MENU;
		} else if (fancySkinsButton.contains(mx, my)) { // Skins
			state = GameState.SHOP;
		} else if (fancyBackgroundsButton.contains(mx, my)) { // Backgrounds
			state = GameState.SHOP;
		} else if (fancyCoinsButton.contains(mx, my)) { // Coins
			state = GameState.SHOP;
		}
	}

	void drawCenteredText(Graphics2D g2d, String text, int centerX, int y) {
		FontMetrics fm = g2d.getFontMetrics();
		int x = centerX - fm.stringWidth(text) / 2;

		// Shadow
		g2d.setColor(Color.BLACK);
		g2d.drawString(text, x + 2, y + 2);

		// Main text
		g2d.setColor(new Color(255, 127, 0));
		g2d.drawString(text, x, y);
	}

	public void jump() {
		if (!logic.gameOver) {
			logic.velocityY = -9;
		}
	}

	@Override
	public void actionPerformed(ActionEvent e) {
	}

	public void handleInput() {
		long currentTime = System.currentTimeMillis();

		if (currentTime - logic.lastJumpTime > 150) { // 150ms cooldown
			jump();
			logic.lastJumpTime = currentTime;
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyPressed(KeyEvent e) {

		// Input for jumping (only when playing)

		if (state == GameState.PLAYING) {
			if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_UP
					|| e.getKeyCode() == KeyEvent.VK_W) {
				handleInput();
			}
		}

		// Restart using keyboard (optional but useful)

		if (state == GameState.GAME_OVER) {
			if (e.getKeyCode() == KeyEvent.VK_SPACE || e.getKeyCode() == KeyEvent.VK_UP
					|| e.getKeyCode() == KeyEvent.VK_W) {
				state = GameState.PLAYING;
				logic.resetGame();
			}
		}

		// Go back to menu from other screens

		if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
			state = GameState.MENU;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
	}

	public void resetGame() {
		gameLoop.stop();
		placePipesTimer.stop();

		logic.resetGame();

		gameLoop.start();
		placePipesTimer.start();
	}
}
