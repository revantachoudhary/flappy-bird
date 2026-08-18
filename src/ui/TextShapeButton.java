package ui;

import java.awt.*;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;

public class TextShapeButton {
	String text;
	int x, y;
	Shape shape;
	public boolean hovered = false;

	Font customFont;

	public TextShapeButton(String text, Font font, int x, int y) {
		this.text = text;
		this.customFont = font;
		this.x = x;
		this.y = y;
	}

	public void updateShape(Graphics2D g2d) {
		if (customFont == null || text == null)
			return;
		GlyphVector gv = customFont.createGlyphVector(
				g2d.getFontRenderContext(), text);

		Shape baseShape = gv.getOutline();

		// CENTERED positioning
		Rectangle bounds = baseShape.getBounds();

		AffineTransform at = new AffineTransform();
		at.translate(x - bounds.width / 2.0, y + bounds.height / 2.0);

		shape = at.createTransformedShape(baseShape);

		// IMPORTANT: update bounds AFTER transform
	}

	Shape paddedShape;

	public void applyPadding(float padding) {
		if (shape == null)
			return;

		BasicStroke stroke = new BasicStroke(
				padding * 2,
				BasicStroke.CAP_ROUND,
				BasicStroke.JOIN_ROUND);

		paddedShape = stroke.createStrokedShape(shape);
	}

	public Rectangle getBounds() {
		if (paddedShape != null) {
			return paddedShape.getBounds();
		} else if (shape != null) {
			return shape.getBounds();
		}
		return new Rectangle(0, 0, 0, 0);
	}

	public void setPosition(int centerX, int centerY) {
		this.x = centerX;
		this.y = centerY;
	}

	public int getHeight() {
		return getBounds().height;
	}

	public int getWidth() {
		return getBounds().width;
	}

	public void draw(Graphics2D g2d) {
		updateShape(g2d);
		applyPadding(8);

		// Fill
		g2d.setColor(hovered ? new Color(255, 200, 100) : new Color(255, 255, 200));

		// Fill inner text shape
		g2d.setColor(new Color(255, 255, 200));
		g2d.fill(shape);

		// Draw outer border separately
		g2d.setStroke(new BasicStroke(4));
		g2d.setColor(new Color(255, 127, 0));
		g2d.draw(paddedShape);

		// Border
		g2d.setColor(Color.ORANGE);
		g2d.setStroke(new BasicStroke(2));
		g2d.draw(paddedShape);

		// Text
		g2d.setFont(customFont);
		g2d.setColor(Color.BLACK);

		FontMetrics fm = g2d.getFontMetrics();

		int textX = x - fm.stringWidth(text) / 2;
		int textY = y + fm.getAscent() / 2;

		g2d.drawString(text, textX, textY);
	}

	public boolean contains(int mx, int my) {
		return paddedShape != null && paddedShape.contains(mx, my);
	}
}
