import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Collision2 {
    private final List<Rectangle> walls;
    private final List<InteractableRock> rock1List;
    private final List<InteractableRock> rock2List;
    
    // Cave tile settings - MUST match Map2!
    private static final int T = 32; // Tile size (32x32 for cave tiles)
    
    // Player collision box (smaller hitbox for better navigation)
// Hitbox only for the feet
private static final int PLAYER_HITBOX_WIDTH_INSET = 20;    // slightly narrower than body
private static final int PLAYER_HITBOX_HEIGHT_FEET = 10; // leave a tiny gap at feet


    
    // Spatial grid for optimization
    private static final int GRID_SIZE = 64;
    private final Map<String, List<Rectangle>> spatialGrid;
    private final Map<String, List<InteractableRock>> rockGrid;

    // Inner class to represent interactable rocks
    public static class InteractableRock {
        public Rectangle bounds;
        public String type;
        public int health;
        
        public InteractableRock(int x, int y, int w, int h, String type) {
            this.bounds = new Rectangle(x, y, w, h);
            this.type = type;
            this.health = type.equals("rock1") ? 3 : 5;
        }
    }

    public Collision2() {
        walls = new ArrayList<>();
        rock1List = new ArrayList<>();
        rock2List = new ArrayList<>();
        spatialGrid = new HashMap<>();
        rockGrid = new HashMap<>();
        initializeCollisions();
        buildSpatialGrid();
    }

    private void initializeCollisions() {
        // Based on Map2.java tile layout
        // T = 32 pixels per tile
        
        // ===== TOP WALL (y=0) =====
        // Skip ladder at x=864
        for (int x = 0; x <= 832; x += T) add(x, 0);
        for (int x = 896; x <= 992; x += T) add(x, 0);

        // ===== LEFT WALL (x=0) =====
        add(0, 0);
        for (int y = 32; y <= 512; y += T) add(0, y);

        // ===== BOTTOM WALL (y=512) =====
        // Skip ladder at x=64
        add(0, 512);
        add(32, 512);
        for (int x = 96; x <= 992; x += T) add(x, 512);

        // ===== RIGHT WALL (x=992) =====
        for (int y = 0; y <= 512; y += T) add(992, y);

        // ===== INNER CAVE WALLS =====
        
       
        // x=928 column
        int[] y928 = {0, 32, 64, 160, 192, 224, 256, 448, 512};
        for (int y : y928) add(928, y);
        
        // x=896 column
        int[] y896 = {0, 64, 160, 256, 288, 352, 448, 512};
        for (int y : y896) add(896, y);
        
        // x=864 column (skip ladder at 0)
        int[] y864 = {64, 96, 160, 224, 256, 352, 448, 512};
        for (int y : y864) add(864, y);
        
        // x=832 column
        int[] y832 = {0, 64, 160, 224, 352, 448, 512};
        for (int y : y832) add(832, y);
        
        // x=800 column
        int[] y800 = {0, 64, 160, 224, 256, 320, 352, 448, 480, 512};
        for (int y : y800) add(800, y);
        
        // x=768 column
        int[] y768 = {0, 64, 160, 256, 352, 512};
        for (int y : y768) add(768, y);
        
        // x=736 column
        int[] y736 = {0, 64, 96, 128, 160, 224, 256, 288, 352, 416, 512};
        for (int y : y736) add(736, y);
        
        // x=704 column
        int[] y704 = {0, 352, 416, 512};
        for (int y : y704) add(704, y);
        
        // x=672 column
        int[] y672 = {0, 64, 128, 160, 192, 224, 288, 352, 416, 512};
        for (int y : y672) add(672, y);
        
        // x=640 column
        int[] y640 = {0, 64, 224, 288, 352, 416, 512};
        for (int y : y640) add(640, y);
        
        // x=608 column (has rocks)
        add(608, 0);
        add(608, 64);
        
        add(608, 160);
        add(608, 224);
        add(608, 288);
        add(608, 352);
       
        add(608, 416);
        add(608, 512);
        
        // x=576 column
        int[] y576 = {0, 64, 96, 128, 160, 224, 288, 320, 352, 384, 416, 512};
        for (int y : y576) add(576, y);
        
        // x=544 column
        add(544, 0);
        
        add(544, 512);
        
        // ===== CENTER DIVIDER (x=512) =====
        add(512, 0);
        for (int y = 32; y <= 448; y += T) add(512, y);
        add(512, 512);
        
        // ===== LEFT SIDE OF MAP =====
        
        // x=480 column
        int[] y480 = {0, 32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448, 512};
        for (int y : y480) add(480, y);
        
        // x=448 column
        add(448, 0);
        add(448, 512);
        
        // x=416 column (has rock)
        add(416, 0);
        add(416, 32);
        add(416, 64);
        
        int[] y416 = {160, 192, 224, 256, 448, 512};
        for (int y : y416) add(416, y);
        
        // x=384 column
        int[] y384 = {0, 64, 160, 256, 288, 448, 512};
        for (int y : y384) add(384, y);
        
        // x=352 column
        int[] y352 = {0, 64, 96, 160, 224, 256, 448, 512};
        for (int y : y352) add(352, y);
        
        // x=320 column
        int[] y320 = {0, 64, 160, 224, 448, 512};
        for (int y : y320) add(320, y);
        
        // x=288 column
        int[] y288 = {0, 64, 160, 224, 256, 448, 480, 512};
        for (int y : y288) add(288, y);
        
        // x=256 column
        int[] y256 = {0, 64, 160, 256, 512};
        for (int y : y256) add(256, y);
        
        // x=224 column (has rock)
        add(224, 0);
        add(224, 64);
        add(224, 96);
        add(224, 128);
        add(224, 160);
        add(224, 224);
        add(224, 256);
        add(224, 288);
        
       
        add(224, 512);
        
        // x=192 column
        int[] y192 = {0, 416, 512};
        for (int y : y192) add(192, y);
        
        // x=160 column
        int[] y160 = {0, 64, 128, 160, 192, 224, 288, 416};
        for (int y : y160) add(160, y);
        
        // x=128 column (has rock)
        add(128, 0);
        add(128, 64);
        add(128, 224);
        add(128, 288);
       
        add(128, 416);
        add(128, 512);
        
        // x=96 column (has rock)
        add(96, 0);
        add(96, 64);
        add(96, 160);
        
        add(96, 224);
        add(96, 288);
        add(96, 416);
        
        // x=64 column (skip ladder at 512)
        int[] y64 = {0, 64, 96, 128, 160, 224, 288, 320, 352, 384, 416};
        for (int y : y64) add(64, y);
        
     
        
    }

    private void add(int x, int y) {
        walls.add(new Rectangle(x, y, T, T));
    }

    // Build spatial grid for fast collision lookup
    private void buildSpatialGrid() {
        spatialGrid.clear();
        rockGrid.clear();
        
        for (Rectangle wall : walls) {
            String key = getGridKey(wall.x, wall.y);
            spatialGrid.computeIfAbsent(key, k -> new ArrayList<>()).add(wall);
        }
        
        for (InteractableRock rock : rock1List) {
            String key = getGridKey(rock.bounds.x, rock.bounds.y);
            rockGrid.computeIfAbsent(key, k -> new ArrayList<>()).add(rock);
        }
        
        for (InteractableRock rock : rock2List) {
            String key = getGridKey(rock.bounds.x, rock.bounds.y);
            rockGrid.computeIfAbsent(key, k -> new ArrayList<>()).add(rock);
        }
    }

    public void printCollisionInfo() {
        System.out.println("=== MAP2 COLLISION DEBUG INFO ===");
        System.out.println("Tile Size (T): " + T + "px");
        System.out.println("Total Walls: " + walls.size());
        System.out.println("Total Rock1 (weak): " + rock1List.size());
        System.out.println("Total Rock2 (strong): " + rock2List.size());
        System.out.println("Grid Cells Used: " + spatialGrid.size());
        System.out.println("Player Hitbox Inset: " + PLAYER_HITBOX_WIDTH_INSET + "px");
        
        if (!walls.isEmpty()) {
            Rectangle first = walls.get(0);
            System.out.println("First wall: x=" + first.x + " y=" + first.y + " w=" + first.width + " h=" + first.height);
        }
    }

    private String getGridKey(int x, int y) {
        return (x / GRID_SIZE) + "," + (y / GRID_SIZE);
    }

    private List<String> getNearbyGridKeys(int x, int y, int width, int height) {
        List<String> keys = new ArrayList<>();
        int minGridX = Math.max(0, x / GRID_SIZE);
        int maxGridX = (x + width) / GRID_SIZE;
        int minGridY = Math.max(0, y / GRID_SIZE);
        int maxGridY = (y + height) / GRID_SIZE;
        
        for (int gx = minGridX; gx <= maxGridX; gx++) {
            for (int gy = minGridY; gy <= maxGridY; gy++) {
                keys.add(gx + "," + gy);
            }
        }
        return keys;
    }

    public boolean checkCollision(int x, int y, int width, int height) {
        Rectangle player = getPlayerHitbox(x, y, width, height);
        List<String> nearbyKeys = getNearbyGridKeys(player.x, player.y, player.width, player.height);
        
        for (String key : nearbyKeys) {
            List<Rectangle> nearbyWalls = spatialGrid.get(key);
            if (nearbyWalls != null) {
                for (Rectangle wall : nearbyWalls) {
                    if (player.intersects(wall)) return true;
                }
            }
            
            List<InteractableRock> nearbyRocks = rockGrid.get(key);
            if (nearbyRocks != null) {
                for (InteractableRock rock : nearbyRocks) {
                    if (player.intersects(rock.bounds)) return true;
                }
            }
        }
        
        return false;
    }

   
private Rectangle getPlayerHitbox(int x, int y, int width, int height) {
    return new Rectangle(
        x + PLAYER_HITBOX_WIDTH_INSET,
        y + height - PLAYER_HITBOX_HEIGHT_FEET,  // bottom part only
        width - (PLAYER_HITBOX_WIDTH_INSET * 2),
        PLAYER_HITBOX_HEIGHT_FEET
    );
}



    public boolean wouldCollide(int x, int y, int width, int height) {
        Rectangle testBox = new Rectangle(x, y, width, height);
        List<String> nearbyKeys = getNearbyGridKeys(x, y, width, height);
        
        for (String key : nearbyKeys) {
            List<Rectangle> nearbyWalls = spatialGrid.get(key);
            if (nearbyWalls != null) {
                for (Rectangle wall : nearbyWalls) {
                    if (testBox.intersects(wall)) return true;
                }
            }
            
            List<InteractableRock> nearbyRocks = rockGrid.get(key);
            if (nearbyRocks != null) {
                for (InteractableRock rock : nearbyRocks) {
                    if (testBox.intersects(rock.bounds)) return true;
                }
            }
        }
        
        return false;
    }

    public Point getValidPosition(int oldX, int oldY, int newX, int newY, int width, int height) {
        if (!checkCollision(newX, newY, width, height)) {
            return new Point(newX, newY);
        }
        
        boolean xValid = !checkCollision(newX, oldY, width, height);
        boolean yValid = !checkCollision(oldX, newY, width, height);
        
        if (xValid && yValid) {
            return new Point(newX, oldY);
        } else if (xValid) {
            return new Point(newX, oldY);
        } else if (yValid) {
            return new Point(oldX, newY);
        }
        
        return new Point(oldX, oldY);
    }

    public InteractableRock getRockAt(int x, int y) {
        String key = getGridKey(x, y);
        List<InteractableRock> nearbyRocks = rockGrid.get(key);
        
        if (nearbyRocks != null) {
            Rectangle point = new Rectangle(x, y, 1, 1);
            for (InteractableRock rock : nearbyRocks) {
                if (rock.bounds.intersects(point)) return rock;
            }
        }
        
        return null;
    }

    public InteractableRock getNearestRock(int playerX, int playerY, int range) {
        InteractableRock nearest = null;
        double minDistance = Double.MAX_VALUE;
        
        List<String> nearbyKeys = getNearbyGridKeys(
            playerX - range, playerY - range, 
            range * 2, range * 2
        );
        
        for (String key : nearbyKeys) {
            List<InteractableRock> nearbyRocks = rockGrid.get(key);
            if (nearbyRocks != null) {
                for (InteractableRock rock : nearbyRocks) {
                    double dist = getDistance(playerX, playerY, 
                        rock.bounds.x + T/2, rock.bounds.y + T/2);
                    
                    if (dist < range && dist < minDistance) {
                        minDistance = dist;
                        nearest = rock;
                    }
                }
            }
        }
        
        return nearest;
    }

    private double getDistance(int x1, int y1, int x2, int y2) {
        int dx = x2 - x1;
        int dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public boolean isOnGround(int x, int y, int width, int height) {
        return checkCollision(x, y + 1, width, height);
    }

    public boolean damageRock(InteractableRock rock, int damage) {
        if (rock == null) return false;
        
        rock.health -= damage;
        
        if (rock.health <= 0) {
            removeRock(rock);
            return true;
        }
        
        return false;
    }

    public void removeRock(InteractableRock rock) {
        rock1List.remove(rock);
        rock2List.remove(rock);
        
        String key = getGridKey(rock.bounds.x, rock.bounds.y);
        List<InteractableRock> rocksInCell = rockGrid.get(key);
        if (rocksInCell != null) {
            rocksInCell.remove(rock);
        }
    }

    public List<InteractableRock> getAllRocks() {
        List<InteractableRock> allRocks = new ArrayList<>();
        allRocks.addAll(rock1List);
        allRocks.addAll(rock2List);
        return allRocks;
    }

    public Rectangle getCollisionBounds(int x, int y, int width, int height) {
        return getPlayerHitbox(x, y, width, height);
    }

    public void drawPlayerHitbox(Graphics g, int x, int y, int width, int height) {
        Rectangle hitbox = getPlayerHitbox(x, y, width, height);
        g.setColor(new Color(0, 255, 0, 120));
        g.fillRect(hitbox.x, hitbox.y, hitbox.width, hitbox.height);
        
        // Draw outline
        g.setColor(Color.GREEN);
        g.drawRect(hitbox.x, hitbox.y, hitbox.width, hitbox.height);
    }

    public void drawWalls(Graphics g) {
        // Draw regular walls (red)
        g.setColor(new Color(255, 0, 0, 100));
        for (Rectangle wall : walls) {
            g.fillRect(wall.x, wall.y, wall.width, wall.height);
        }
        
        // Draw rock1 borders (yellow - weaker rocks)
        g.setColor(new Color(255, 255, 0, 150));
        for (InteractableRock rock : rock1List) {
            g.drawRect(rock.bounds.x, rock.bounds.y, rock.bounds.width, rock.bounds.height);
            g.drawRect(rock.bounds.x + 1, rock.bounds.y + 1, rock.bounds.width - 2, rock.bounds.height - 2);
        }
        
        // Draw rock2 borders (cyan - stronger rocks)
        g.setColor(new Color(0, 255, 255, 150));
        for (InteractableRock rock : rock2List) {
            g.drawRect(rock.bounds.x, rock.bounds.y, rock.bounds.width, rock.bounds.height);
            g.drawRect(rock.bounds.x + 1, rock.bounds.y + 1, rock.bounds.width - 2, rock.bounds.height - 2);
        }
    }

    public void drawRockHealth(Graphics g) {
        g.setFont(new Font("Arial", Font.BOLD, 14));
        
        // Draw rock1 health (yellow text)
        for (InteractableRock rock : rock1List) {
            g.setColor(Color.YELLOW);
            String health = "❤" + rock.health;
            g.drawString(health, rock.bounds.x + 6, rock.bounds.y + 20);
        }
        
        // Draw rock2 health (cyan text)
        for (InteractableRock rock : rock2List) {
            g.setColor(Color.CYAN);
            String health = "❤" + rock.health;
            g.drawString(health, rock.bounds.x + 6, rock.bounds.y + 20);
        }
    }

    public void drawSpatialGrid(Graphics g) {
        g.setColor(new Color(0, 255, 0, 30));
        for (int x = 0; x < 1024; x += GRID_SIZE) {
            for (int y = 0; y < 544; y += GRID_SIZE) {
                g.drawRect(x, y, GRID_SIZE, GRID_SIZE);
            }
        }
    }
}