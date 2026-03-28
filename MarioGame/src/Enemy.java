
import java.awt.*;
import java.util.ArrayList;
import javax.swing.ImageIcon;

public class Enemy {
    private int x, y, size, dx = 2;
    private static final ImageIcon ENEMY_GIF;

    static {
        ENEMY_GIF = new ImageIcon(Enemy.class.getClassLoader().getResource("assets/enemy.gif"));
    }

    public Enemy(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void update(ArrayList<Tile> tiles) {
        int nextX = x + dx;
        Rectangle nextBounds = new Rectangle(nextX, y, size, size);

        boolean collided = false;
        for (Tile tile : tiles) {
            if (nextBounds.intersects(tile.getBounds())) {
                dx = -dx;
                collided = true;
                break;
            }
        }

        if (!collided) x += dx;
    }

    public void draw(Graphics g) {
        g.drawImage(ENEMY_GIF.getImage(), x, y, size, size, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }
}
