package ui;

import java.awt.*;

public class UIButton {
	String text;
	int x, y, width, height;
	public boolean hovered = false;
	Font subtitleFont = new Font("Arial", Font.BOLD, 20);

	public UIButton(String text, int width, int height) {
		this.text = text;
		this.width = width;
		this.height = height;
	}

	public void setPosition(int centerX, int centerY) {
		this.x = centerX - width / 2;
		this.y = centerY - height / 2;
	}

	public void draw(Graphics2D g2d) {

		// Background
		g2d.setColor(hovered ? new Color(219, 219, 103) : new Color(255, 255, 143));
		g2d.fillRoundRect(x, y, width, height, 40, 40);

		// Border
		g2d.setColor(new Color(255, 127, 0));
		g2d.setStroke(new BasicStroke(3));
		g2d.drawRoundRect(x, y, width, height, 40, 40);
		
		// Text (centered)
		g2d.setFont(subtitleFont);
		FontMetrics fm = g2d.getFontMetrics();
		int textX = x + (width - fm.stringWidth(text)) / 2;
		int textY = y + ((height - fm.getHeight()) / 2) + fm.getAscent();

		g2d.drawString(text, textX, textY);
	}

	public boolean contains(int mx, int my) {
		return mx >= x && mx <= x + width && my >= y && my <= y + height;
	}
}
