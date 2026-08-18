package entities;

import java.awt.Image;

public class Bird {
    public int x, y, width, height;
    public Image img;

    public Bird(Image img) {
        this.img = img;

        this.x = 50;      // adjust if needed
        this.y = 300;
        this.width = 34;
        this.height = 24;
    }
}
