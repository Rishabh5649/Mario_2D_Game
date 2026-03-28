
import java.awt.*;
import javax.swing.ImageIcon;
import java.util.Iterator;

public class Player {
    private int x, y, width, height;
    private boolean left, right, jumping, falling;
    private int dx, dy;
    private int jumpStrength = 15;
    private int gravity = 1;
    private int maxFallSpeed = 10;
    private Level level;

    private static final ImageIcon PLAYER_GIF;

    static {
        PLAYER_GIF = new ImageIcon(Player.class.getClassLoader().getResource("assets/player.gif"));
    }

    public Player(int x, int y, int w, int h, Level level) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        this.level = level;
    }

    public void setPosition(int x, int intY) {
        this.x = x;
        this.y = intY;
        this.dx = 0;
        this.dy = 0;
    }

    public void update() {
        dx = 0;
        if (left) dx = -5;
        if (right) dx = 5;

        if (jumping && !falling) {
            dy = -jumpStrength;
            falling = true;
        }

        if (falling) {
            dy += gravity;
            if (dy > maxFallSpeed) dy = maxFallSpeed;
        }

        checkCollisions();
        collectCoins();
        checkEnemyCollision();
    }

    private void collectCoins() {
        Iterator<Coin> it = level.getCoins().iterator();
        Rectangle playerBounds = getBounds();
        while (it.hasNext()) {
            Coin coin = it.next();
            if (playerBounds.intersects(coin.getBounds())) {
                it.remove();
            }
        }
    }

    private void checkEnemyCollision() {
        for (Enemy enemy : level.getEnemies()) {
            if (getBounds().intersects(enemy.getBounds())) {
                x = level.getPlayerStartX();
                y = level.getPlayerStartY();
                dx = dy = 0;
                break;
            }
        }
    }

    private void checkCollisions() {
        x += dx;
        Rectangle boundsX = getBounds();
        for (Tile tile : level.getTiles()) {
            Rectangle tileBounds = tile.getBounds();
            if (boundsX.intersects(tileBounds)) {
                if (dx > 0) x = tileBounds.x - width;
                else if (dx < 0) x = tileBounds.x + tileBounds.width;
                dx = 0;
            }
        }

        y += dy;
        Rectangle boundsY = getBounds();
        falling = true;
        for (Tile tile : level.getTiles()) {
            Rectangle tileBounds = tile.getBounds();
            if (boundsY.intersects(tileBounds)) {
                if (dy > 0) {
                    y = tileBounds.y - height;
                    dy = 0;
                    falling = false;
                    jumping = false;
                } else if (dy < 0) {
                    y = tileBounds.y + tileBounds.height;
                    dy = 0;
                }
            }
        }
    }

    public void jump() {
        if (!falling) jumping = true;
    }

    public void setLeft(boolean b) { left = b; }
    public void setRight(boolean b) { right = b; }

    public void draw(Graphics g) {
        g.drawImage(PLAYER_GIF.getImage(), x, y, width, height, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
