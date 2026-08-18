package ui;

import game.GamePanel;
import java.awt.*;

public class MenuRenderer {

    public void drawMenu(Graphics2D g2d, GamePanel panel) {

		//Background

		g2d.drawImage(panel.backgroundImg, 0, 0, panel.boardWidth, panel.boardHeight, null);

		// Bird (from GameLogic)

		g2d.drawImage(panel.logic.bird.img, panel.logic.bird.x, panel.logic.bird.y, panel.logic.bird.width, panel.logic.bird.height, null);
		
		// Title

		g2d.setColor(new Color(255, 127, 0));
		g2d.setFont(panel.titleFont);
		
		FontMetrics fm = g2d.getFontMetrics();
		String text = "Flappy Bird";
		int x = panel.boardWidth / 2 - fm.stringWidth(text) / 2;
		g2d.drawString(text, x, panel.boardHeight / 5);
		
		// Buttons
		
		panel.fancyStartButton.draw(g2d);
		panel.fancyAttemptsButton.draw(g2d);
		panel.fancySettingsButton.draw(g2d);
		panel.fancyShopButton.draw(g2d);
	}
}
