import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Coin {
    private int x, y, size;
    private static BufferedImage coinImage;

    static {
        try {
            coinImage = ImageIO.read(Coin.class.getClassLoader().getResourceAsStream("assets/coin.png"));
        } catch (IOException | IllegalArgumentException e) {
            System.err.println("Coin image not found!");
            e.printStackTrace();
        }
    }

    public Coin(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void draw(Graphics g) {
        if (coinImage != null) {
            g.drawImage(coinImage, x, y, size, size, null);
        } else {
            g.setColor(Color.YELLOW); // fallback
            g.fillOval(x, y, size, size);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}
