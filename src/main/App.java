package main;

import database.DatabaseManager;
import game.GamePanel;
import java.awt.Component;
import javax.swing.*;

public class App {

	public static void main(String[] args) throws Exception {
		DatabaseManager.createTable();
		short var1 = 260;
		short var2 = 640;
		JFrame frame = new JFrame("Flappy Bird");
		frame.setSize(var1, var2);
		frame.setLocationRelativeTo((Component) null);
		frame.setResizable(false);
		frame.setDefaultCloseOperation(3);
		GamePanel game = new GamePanel();
		frame.add(game);
		frame.setTitle("Flappy Bird");
		frame.setIconImage(new ImageIcon("src/assets/images/flappybird.png").getImage());
		frame.pack();
		game.setFocusable(true);
		game.addKeyListener(game);
		game.requestFocusInWindow();
		frame.setVisible(true);
	}
}
