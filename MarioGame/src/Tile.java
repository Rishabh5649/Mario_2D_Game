import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Tile {
    private int x, y, size;
    private static BufferedImage wallImg;

    static {
        try {
            wallImg = ImageIO.read(Tile.class.getClassLoader().getResourceAsStream("assets/wall.png"));
        } catch (IOException e) {
            System.err.println("Wall image not found!");
            e.printStackTrace();
        }
    }

    public Tile(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void draw(Graphics g) {
        if (wallImg != null) {
            g.drawImage(wallImg, x, y, size, size, null);
        } else {
            g.setColor(Color.DARK_GRAY);
            g.fillRect(x, y, size, size);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}
