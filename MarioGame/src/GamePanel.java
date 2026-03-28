import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.swing.*;


public class GamePanel extends JPanel implements ActionListener, KeyListener {

    private Timer timer;
    private Player player;
    private ArrayList<Tile> tiles;
    private ArrayList<Coin> coins;
    private ArrayList<Enemy> enemies;
    private Level level;
    private BufferedImage background;


    private int levelIndex = 1;
    private final int maxLevels = 4;

    public static final int TILE_SIZE = 32;
    public static final int WIDTH = 640;
    public static final int HEIGHT = 480;

    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setFocusable(true);
        setBackground(Color.lightGray);
        requestFocus();
        addKeyListener(this);
        loadLevel(levelIndex);
        try {
        background = ImageIO.read(getClass().getClassLoader().getResourceAsStream("assets/background.png"));
        } catch (IOException e) {
        System.err.println("Background image not found!");
        e.printStackTrace();
}



        timer = new Timer(16, this);
        timer.start();
    }

    private void loadLevel(int index) {
        
        String levelPath = "assets/level" + index + ".txt";
        level = new Level(levelPath);
        int PLAYER_SIZE = 32;
        player = new Player(level.getPlayerStartX(), level.getPlayerStartY(), TILE_SIZE, TILE_SIZE, level);
        tiles = level.getTiles();
        coins = level.getCoins();
        enemies = level.getEnemies();
    }

    public void actionPerformed(ActionEvent e) {
        player.update();

        for (Enemy enemy : enemies) {
            enemy.update(tiles);
        }

        Iterator<Coin> coinIt = coins.iterator();
        while (coinIt.hasNext()) {
            Coin coin = coinIt.next();
            if (player.getBounds().intersects(coin.getBounds())) {
                coinIt.remove();
            }
        }

        if (coins.isEmpty()) {
            if (levelIndex < maxLevels) {
                levelIndex++;
                loadLevel(levelIndex);
            } else {
                JOptionPane.showMessageDialog(this, "You Win!");
                System.exit(0);
            }
        }

        for (Enemy enemy : enemies) {
            if (player.getBounds().intersects(enemy.getBounds())) {
                player.setPosition(level.getPlayerStartX(), level.getPlayerStartY());
                break;
            }
        }

        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (background != null) {
        g.drawImage(background, 0, 0, WIDTH, HEIGHT, null);
        } else {
        setBackground(Color.CYAN); // fallback if image fails
        }

        for (Tile tile : tiles) tile.draw(g);
        for (Coin coin : coins) coin.draw(g);
        for (Enemy enemy : enemies) enemy.draw(g);
        player.draw(g);
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) player.setLeft(true);
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) player.setRight(true);
        if (e.getKeyCode() == KeyEvent.VK_SPACE) player.jump();
    }

    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) player.setLeft(false);
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) player.setRight(false);
    }

    public void keyTyped(KeyEvent e) {}
}