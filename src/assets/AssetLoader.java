package assets;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.swing.*;

public class AssetLoader {

    public static Image backgroundImg;
    public static Image birdImg;
    public static Image topPipeImg;
    public static Image bottomPipeImg;

    public static Font titleFont;
    public static Font subtitleFont;
    public static Font scoreFont;

    public static void load() {
        // Images
        backgroundImg = new ImageIcon("src/assets/images/flappybirdbg.png").getImage();
        birdImg = new ImageIcon("src/assets/images/flappybird.png").getImage();
        topPipeImg = new ImageIcon("src/assets/images/toppipe.png").getImage();
        bottomPipeImg = new ImageIcon("src/assets/images/bottompipe.png").getImage();

        // Fonts
        try {
            File fontFile = new File("src/assets/fonts/CookieCrisp-L36ly.ttf");
            Font base = Font.createFont(Font.TRUETYPE_FONT, fontFile);

            titleFont = base.deriveFont(60f);
            subtitleFont = base.deriveFont(40f);
            scoreFont = base.deriveFont(35f);

        } catch (FontFormatException | IOException e) {
            titleFont = new Font("Arial", Font.BOLD, 60);
            subtitleFont = new Font("Arial", Font.BOLD, 40);
            scoreFont = new Font("Arial", Font.PLAIN, 35);
        }
    }
}
