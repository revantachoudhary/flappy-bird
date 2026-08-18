package entities;

import java.awt.Image;

public class Pipe {

    public int x;
    public int y;

    public int width = 64;
    public int height = 512;

    public boolean passed = false;

    public Image img;

    public Pipe(Image img) {
        this.img = img;
    }
}
