import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Map2 {
    private final int TILE_SIZE = 32;
    private final int ROWS = 19;
    private final int COLS = 38;
    private final int WIDTH = 1024;
    private final int HEIGHT = 544;

    private BufferedImage cave0, cave1, cave2, cave4, cavefloor1, caverock1, caverock2, ladder;

    public Map2() {
        loadStaticSprites();
        loadTileImages();
    }

    private void loadTileImages() {
        try {
            cavefloor1 = ImageIO.read(new File("src/sprite/cave_floor1.png"));
            if (cavefloor1 != null) {
                cavefloor1 = scaleImage(cavefloor1, TILE_SIZE, TILE_SIZE);
            }
            System.out.println("Loaded cave_floor1: " + (cavefloor1 != null));
        } catch (IOException e) {
            e.printStackTrace();
            cavefloor1 = null;
        }
    }

    private BufferedImage scaleImage(BufferedImage original, int width, int height) {
        BufferedImage scaled = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = scaled.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(original, 0, 0, width, height, null);
        g2d.dispose();
        return scaled;
    }

    public int getMapWidth() { return WIDTH; }
    public int getMapHeight() { return HEIGHT; }

    private void loadStaticSprites() {
        try {
            cave0 = ImageIO.read(new File("src/sprite/CAVE_0.png"));
            cave1 = ImageIO.read(new File("src/sprite/CAVE_1.png"));
            cave2 = ImageIO.read(new File("src/sprite/CAVE_2.png"));
            cave4 = ImageIO.read(new File("src/sprite/CAVE_4.png"));
            caverock1 = ImageIO.read(new File("src/sprite/cave_ROCK1.png"));
            caverock2 = ImageIO.read(new File("src/sprite/cave_ROCK2.png"));
            ladder = ImageIO.read(new File("src/sprite/LADDER.png"));

            System.out.println("✅ Map2 images loaded successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("⚠️ Failed to load one or more cave images");
        }
    }

    public void drawBaseLayer(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

     if (cavefloor1 != null) {
    for (int y = 0; y < ROWS; y++) {
        for (int x = 0; x < COLS; x++) {
            g.drawImage(cavefloor1, x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);
        }
    }
}

    

        // --- LEVEL 2 cave layout ---
        if (cave0 != null && cave1 != null && cave2 != null && cave4 != null && 
             caverock1 != null && caverock2 != null && ladder != null){
            g.drawImage(cave0, 0, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 32, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 64, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 128, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 192, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 256, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 288, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 320, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 448, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 544, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 640, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 672, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 704, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 768, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(ladder, 864, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 0, TILE_SIZE, TILE_SIZE, null);
            

            g.drawImage(cave0, 928, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928,  32, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 768,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 768, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 768, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 736, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 288, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 672,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 640,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  128, TILE_SIZE, TILE_SIZE, null);
            
            g.drawImage(cave0, 576,  160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 608,  160, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 672,  128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672,  160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672,  192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 640,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  224, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 576,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 640,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608,  352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 640, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 704, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 768, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 832, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576,  384, TILE_SIZE, TILE_SIZE, null);
          
            g.drawImage(cave0, 576,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 640,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 704,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800,  480, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 32, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512,  64, TILE_SIZE, TILE_SIZE, null);
          
            g.drawImage(cave0, 512,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 512, 320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 384, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 448, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 960, 0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 0, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 0, 32, TILE_SIZE, TILE_SIZE, null);
          
            g.drawImage(cave2, 0, 64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 0, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 0, 320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 0, 384, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 0, 480, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave1, 0, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0,  32, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(ladder,  64, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0,  96, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 128, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 192, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 256, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 288, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 320, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 448, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 512, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 544, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 576, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 608, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 640, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 672, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 704, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 736, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 768, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 800, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 832, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 864, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 896, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 928, 512, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 960, 512, TILE_SIZE, TILE_SIZE, null);

            g.drawImage(cave0, 992,   0, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992,  32, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 992, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 384, TILE_SIZE, TILE_SIZE, null);
            
            g.drawImage(cave0, 992, 416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 480, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 992, 512, TILE_SIZE, TILE_SIZE, null);

            //level2cave
            g.drawImage(cave4, 480, 32, TILE_SIZE, TILE_SIZE, null); 
            g.drawImage(cave0, 480,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 480, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 480, 384, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 480, 448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 32, TILE_SIZE, TILE_SIZE, null); 
            g.drawImage(cave0, 416, 64, TILE_SIZE, TILE_SIZE, null); 
            
            g.drawImage(cave0, 384,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 352,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 320,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 288,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 256,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 256, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 288, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 320, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 320, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 288, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 288, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave1, 256, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 256, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 224, 288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 128,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  64, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  96, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96,  160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  128, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  160, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  192, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 128,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96,  224, TILE_SIZE, TILE_SIZE, null);
            
            g.drawImage(cave0, 64,  224, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 128,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 160,  288, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  320, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  352, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  384, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 64,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 96,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 128,  416, TILE_SIZE, TILE_SIZE, null);
            
            g.drawImage(cave0, 160,  416, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 192,  416, TILE_SIZE, TILE_SIZE, null);
           
            g.drawImage(cave0, 288,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave2, 320,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 352,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 384,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave0, 416,  448, TILE_SIZE, TILE_SIZE, null);
            g.drawImage(cave4, 288,  480, TILE_SIZE, TILE_SIZE, null);
            
        }    
}
}