import java.io.*;
import java.util.*;

public class Level {
    private ArrayList<Tile> tiles = new ArrayList<>();
    private ArrayList<Coin> coins = new ArrayList<>();
    private ArrayList<Enemy> enemies = new ArrayList<>();
    private int playerStartX = 0, playerStartY = 0;

    public Level(String filename) {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(filename);
             BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            
            if (is == null) {
                throw new FileNotFoundException("Could not find file: " + filename);
            }

            String line;
            int row = 0;
            while ((line = br.readLine()) != null) {
                for (int col = 0; col < line.length(); col++) {
                    char c = line.charAt(col);
                    int x = col * GamePanel.TILE_SIZE;
                    int y = row * GamePanel.TILE_SIZE;
                    switch (c) {
                        case '#': tiles.add(new Tile(x, y, GamePanel.TILE_SIZE)); break;
                        case 'C': coins.add(new Coin(x + 8, y + 8, 18)); break;
                        case 'E': enemies.add(new Enemy(x, y, 32)); break;
                        case '@': playerStartX = x; playerStartY = y; break;
                    }
                }
                row++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Tile> getTiles() { return tiles; }
    public ArrayList<Coin> getCoins() { return coins; }
    public ArrayList<Enemy> getEnemies() { return enemies; }
    public int getPlayerStartX() { return playerStartX; }
    public int getPlayerStartY() { return playerStartY; }
}
