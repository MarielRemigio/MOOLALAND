import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Collision {
    private final List<CollisionBox> collisionBoxes;
    private static final int PLAYER_COLLISION_INSET = 16;
    // Collision types for different behaviors
    public enum CollisionType {
        SOLID,        // Normal walls
        INTERACTABLE, // NPCs, shops
        WATER,        // Water tiles
        BOUNDARY      // Map edges
    }

    private static class CollisionBox {
        Rectangle bounds;
        CollisionType type;
        String id;

        CollisionBox(int x, int y, int w, int h, CollisionType type, String id) {
            this.bounds = new Rectangle(x, y, w, h);
            this.type = type;
            this.id = id;
        }
    }

    public Collision() {
        collisionBoxes = new ArrayList<>();
        initializeCollisions();
    }

    private void initializeCollisions() {
        // ===== BUILDINGS =====
        add(228, -10, 90, 100, CollisionType.SOLID, "farmhouse1");
        add(150, -50, 90, 130, CollisionType.SOLID, "farmhouse2");
        add(-20, 120, 120, 60, CollisionType.SOLID, "chickenhouse");
        add(830, 190, 130, 60, CollisionType.INTERACTABLE, "shop");
        add(685, 380, 70, 30, CollisionType.INTERACTABLE, "mushroomshop");

        // ===== TREES =====
        add(750, 220, 40, 30, CollisionType.SOLID, "tree1");
        add(20, 310, 40, 30, CollisionType.SOLID, "tree2");
        add(350, 100, 40, 30, CollisionType.SOLID, "tree3");
        add(1130, 260, 40, 30, CollisionType.SOLID, "tree4");

        // ===== NPCs =====
        add(660, 380, 30, 30, CollisionType.INTERACTABLE, "fairy");
        add(902, 260, 30, 30, CollisionType.INTERACTABLE, "blacksmith");

        // ===== STONES =====
        add(310, 145, 35, 35, CollisionType.SOLID, "stone1");
        add(185, 230, 30, 30, CollisionType.SOLID, "stone2");
    
        add(155, 130, 30, 30, CollisionType.SOLID, "stone4");

        // ===== WATER =====
        add(0, 410, 400, 110, CollisionType.WATER, "water1");
        add(370, 350,40, 170, CollisionType.WATER, "water2");

        // ===== BOUNDARIES =====
        add(-15, -10, 10, 700, CollisionType.BOUNDARY, "left");
        add(0, -20, 1300, 10, CollisionType.BOUNDARY, "top");
        add(1030, -10, 10, 700, CollisionType.BOUNDARY, "right");
        add(0, 500, 905, 100, CollisionType.BOUNDARY, "bottom_left");
        add(980, 500, 250, 100, CollisionType.BOUNDARY, "bottom_right");
    }

    private void add(int x, int y, int w, int h, CollisionType type, String id) {
        collisionBoxes.add(new CollisionBox(x, y, w, h, type, id));
    }

    // Basic collision check (backward compatible)
    public boolean checkCollision(int x, int y, int width, int height) {
        Rectangle player = getPlayerHitbox(x, y, width, height);
        for (CollisionBox box : collisionBoxes) {
            if (player.intersects(box.bounds)) return true;
        }
        return false;
    }

    // Fix getWalls() to return collision rectangles
    public List<Rectangle> getWalls() {
        List<Rectangle> walls = new ArrayList<>();
        for (CollisionBox box : collisionBoxes) {
            if (box.type == CollisionType.SOLID || box.type == CollisionType.BOUNDARY) {
                walls.add(box.bounds);
            }
        }
        return walls;
    }

    // Check if position is safe (no collision)
    public boolean isSafePosition(int x, int y, int width, int height) {
        return !checkCollision(x, y, width, height);
    }

    // Smooth movement with wall sliding
    public Point resolveMovement(int oldX, int oldY, int newX, int newY, int width, int height) {
        Rectangle newPos = getPlayerHitbox(newX, newY, width, height);

        if (!hasCollision(newPos)) return new Point(newX, newY);

        Rectangle horizontal = getPlayerHitbox(newX, oldY, width, height);
        if (!hasCollision(horizontal)) return new Point(newX, oldY);

        Rectangle vertical = getPlayerHitbox(oldX, newY, width, height);
        if (!hasCollision(vertical)) return new Point(oldX, newY);

        return new Point(oldX, oldY);
    }

    // Get collision info at position
    public CollisionInfo getCollisionAt(int x, int y, int width, int height) {
        Rectangle player = getPlayerHitbox(x, y, width, height);
        for (CollisionBox box : collisionBoxes) {
            if (player.intersects(box.bounds)) {
                return new CollisionInfo(true, box.type, box.id);
            }
        }
        return new CollisionInfo(false, null, null);
    }

    // Find nearby interactables
    public List<CollisionInfo> getNearbyInteractables(int x, int y, int width, int height, int radius) {
        List<CollisionInfo> nearby = new ArrayList<>();
        Rectangle searchArea = new Rectangle(
                x + width / 2 - radius,
                y + height / 2 - radius,
                radius * 2,
                radius * 2
        );
        for (CollisionBox box : collisionBoxes) {
            if (box.type == CollisionType.INTERACTABLE && searchArea.intersects(box.bounds)) {
                nearby.add(new CollisionInfo(true, box.type, box.id));
            }
        }
        return nearby;
    }

    // Check specific collision type
    public boolean isCollidingWith(int x, int y, int width, int height, CollisionType type) {
        Rectangle player = getPlayerHitbox(x, y, width, height);
        for (CollisionBox box : collisionBoxes) {
            if (box.type == type && player.intersects(box.bounds)) return true;
        }
        return false;
    }

    // Push player out of collision
    public Point pushOut(int x, int y, int width, int height) {
        Rectangle player = getPlayerHitbox(x, y, width, height);
        for (CollisionBox box : collisionBoxes) {
            if (player.intersects(box.bounds)) {
                Rectangle wall = box.bounds;
                int overlapLeft = (player.x + player.width) - wall.x;
                int overlapRight = (wall.x + wall.width) - player.x;
                int overlapTop = (player.y + player.height) - wall.y;
                int overlapBottom = (wall.y + wall.height) - player.y;

                int minOverlap = Math.min(Math.min(overlapLeft, overlapRight),
                        Math.min(overlapTop, overlapBottom));

                if (minOverlap == overlapLeft) return new Point(x - overlapLeft, y);
                if (minOverlap == overlapRight) return new Point(x + overlapRight, y);
                if (minOverlap == overlapTop) return new Point(x, y - overlapTop);
                if (minOverlap == overlapBottom) return new Point(x, y + overlapBottom);
            }
        }
        return new Point(x, y);
    }

    private boolean hasCollision(Rectangle player) {
        for (CollisionBox box : collisionBoxes) {
            if (player.intersects(box.bounds)) return true;
        }
        return false;
    }

    private Rectangle getPlayerHitbox(int x, int y, int width, int height) {
        return new Rectangle(
                x + PLAYER_COLLISION_INSET,
                y + PLAYER_COLLISION_INSET,
                width - (PLAYER_COLLISION_INSET * 2),
                height - (PLAYER_COLLISION_INSET * 2)
        );
    }

    // Draw walls (map-dependent, placeholder)
    public void drawWalls(Graphics g, int mapNumber) {
        // Can implement map-specific drawing
    }

    // Debug visualization of all collision boxes
    public void drawWalls(Graphics g) {
        for (CollisionBox box : collisionBoxes) {
            Color fillColor;
            switch (box.type) {
                case SOLID -> fillColor = new Color(255, 0, 0, 100);
                case INTERACTABLE -> fillColor = new Color(0, 255, 0, 100);
                case WATER -> fillColor = new Color(0, 100, 255, 100);
                case BOUNDARY -> fillColor = new Color(255, 255, 0, 100);
                default -> fillColor = new Color(255, 255, 255, 100);
            }
            g.setColor(fillColor);
            g.fillRect(box.bounds.x, box.bounds.y, box.bounds.width, box.bounds.height);

            g.setColor(Color.BLACK);
            g.drawRect(box.bounds.x, box.bounds.y, box.bounds.width, box.bounds.height);
        }
    }

    // Draw player hitbox for debugging
    public void drawPlayerHitbox(Graphics g, int x, int y, int width, int height) {
        Rectangle hitbox = getPlayerHitbox(x, y, width, height);
        g.setColor(Color.MAGENTA);
        g.drawRect(hitbox.x, hitbox.y, hitbox.width, hitbox.height);
    }

    // Collision info result
    public static class CollisionInfo {
        public final boolean hasCollision;
        public final CollisionType type;
        public final String id;

        CollisionInfo(boolean hasCollision, CollisionType type, String id) {
            this.hasCollision = hasCollision;
            this.type = type;
            this.id = id;
        }
    }
}
