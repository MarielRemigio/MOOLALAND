import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Map1 {
    private static final int TILE_SIZE = 32;
    private final int WIDTH = 1224;
    private final int HEIGHT = 544;

    private BufferedImage Darktile, Pathtile, TANIMAN, grasswithdirt, cave0, cavefloor1;
    private BufferedImage FarmHouse, Shop, MushroomShop, chickenhouse;
    private BufferedImage tree, stone, grass;
    private BufferedImage Fairy, blacksmithseller, frog, pig, chicken;
    private BufferedImage Wtile, Wtiletop, Wtiletopright, Wtiletopleft, Wtileleft, Wtileright, Wtiledown, Wtiledownright, Wtiledownleft;
    private final int chickenX = 20,chickenY = 130;
    private final int pigX = 150, pigY = 10;
    private final int frogX1 = 180, frogY1 = 450;
    private final int frogX2 = 50, frogY2 = 450;
    private final int fairyX = 650, fairyY = 380;
    private BufferedImage grassTile;
    private BufferedImage GtileTop, GtileTopright, Gtileright, Gtiledownright, Gtiledown;

    public Map1() {
        loadTileImages();
        loadStaticSprites();
    }

    private void loadTileImages() {
        try {
            grassTile = ImageIO.read(new File("src/sprite/pure grass.png"));
            grassTile = scaleImage(grassTile, TILE_SIZE, TILE_SIZE);
        } catch (IOException e) {
           
            grassTile = null;
        }
    }

    private BufferedImage scaleImage(BufferedImage original, int width, int height) {
        if (original == null) return null;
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
        try { ImageIO.read(new File("src/sprite/CHAR_BOY.png")); } catch (IOException e) { }
        try { Fairy = ImageIO.read(new File("src/sprite/FairySeller.png")); } catch (IOException e) { }
        try { blacksmithseller = ImageIO.read(new File("src/sprite/blacksmithSeller.png")); } catch (IOException e) { }
        try {
            FarmHouse = ImageIO.read(new File("src/sprite/farmhouse.png"));
            Shop = ImageIO.read(new File("src/sprite/shop.png"));
            MushroomShop = ImageIO.read(new File("src/sprite/mushroomhouse1.png"));
        } catch (IOException e) { }
        try {
            frog = ImageIO.read(new File("src/sprite/animals_01.png"));
            pig = ImageIO.read(new File("src/sprite/pig.png"));
            chicken = ImageIO.read(new File("src/sprite/chicken.png"));
            chickenhouse = ImageIO.read(new File("src/sprite/chickenhouse.png"));
        } catch (IOException e) { }
        try {
            tree = ImageIO.read(new File("src/sprite/pine tree.png"));
            stone = ImageIO.read(new File("src/sprite/stone.png"));
            grass = ImageIO.read(new File("src/sprite/grass.png"));
        } catch (IOException e) { }
        try {
            Gtileright = ImageIO.read(new File("src/sprite/awrayt.png"));
            GtileTopright = ImageIO.read(new File("src/sprite/toprayt.png"));
            GtileTop = ImageIO.read(new File("src/sprite/GRASS_green.png"));
            Gtiledown = ImageIO.read(new File("src/sprite/dawn.png"));
            Gtiledownright = ImageIO.read(new File("src/sprite/dawnrayt.png"));
        } catch (IOException e) { }
        try { Darktile = ImageIO.read(new File("src/sprite/darker_grass.png")); } catch (IOException e) { }
        try { Pathtile = ImageIO.read(new File("src/sprite/whitepure.png")); } catch (IOException e) { }
        try {
            Wtile = ImageIO.read(new File("src/sprite/water pure.png"));
            Wtiletop = ImageIO.read(new File("src/sprite/WATER_ (2).png"));
            Wtiledown = ImageIO.read(new File("src/sprite/watadawn.png"));
            Wtiledownleft = ImageIO.read(new File("src/sprite/watadawnlip.png"));
            Wtiledownright = ImageIO.read(new File("src/sprite/watadawnrayt.png"));
            Wtiletopright = ImageIO.read(new File("src/sprite/watataprayt.png"));
            Wtiletopleft = ImageIO.read(new File("src/sprite/watataplip.png"));
            Wtileleft = ImageIO.read(new File("src/sprite/watalip.png"));
            Wtileright = ImageIO.read(new File("src/sprite/watarayt.png"));
        } catch (IOException e) { }
        try { TANIMAN = ImageIO.read(new File("src/sprite/TANIMAN.png")); } catch (IOException e) { }
        try { grasswithdirt = ImageIO.read(new File("src/sprite/grasswithdirt.png")); } catch (IOException e) { }
        try { cave0 = ImageIO.read(new File("src/sprite/CAVE_0.png")); } catch (IOException e) { }
        try { cavefloor1 = ImageIO.read(new File("src/sprite/cave_floor1.png")); } catch (IOException e) { }
    }

 public void drawBaseLayer(Graphics g) {
        for (int row = 0; row < 20; row++) {
            for (int col = 0; col < 40; col++) {
                if (grassTile != null) {
                    g.drawImage(grassTile, col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE, TILE_SIZE, null);


      
                } else {
                    g.setColor(Color.GREEN);
                    g.fillRect(col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE, TILE_SIZE);
                }
            }
        }

         if (Gtiledown != null) { 
    g.drawImage(Gtiledown, 128, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 160, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 192, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 224, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 256, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 288, 48, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 544, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 512, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 480, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 448, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledown, 416, 432, TILE_SIZE, TILE_SIZE, null);
}

if (Gtileright != null) {
    g.drawImage(Gtileright, 96, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 64, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 576, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 576, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtileright, 576, 400, TILE_SIZE, TILE_SIZE, null);
}

if (Gtiledownright != null) {
    g.drawImage(Gtiledownright, 96, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Gtiledownright, 576, 432, TILE_SIZE, TILE_SIZE, null);    
}

if (GtileTopright != null) {
    g.drawImage(GtileTopright, 96, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(GtileTopright, 576, 304, TILE_SIZE, TILE_SIZE, null);       
}

if (GtileTop != null) {
    g.drawImage(GtileTop, 512, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(GtileTop, 544, 304, TILE_SIZE, TILE_SIZE, null);  
}

if (Darktile != null) {
    g.drawImage(Darktile, 96, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 96, 368, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 128, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 128, 400, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 192, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 160, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 256, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 320, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 352, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 384, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 416, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 448, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 480, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 512, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 448, 336, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 160, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 256, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 320, 368, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 160, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 192, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 256, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 320, 400, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 224, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 224, 272, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 288, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 160, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 240, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Darktile, 256, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 288, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 320, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 352, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 384, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 416, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 448, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 480, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 512, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 544, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Darktile, 544, 336, TILE_SIZE, TILE_SIZE, null);
}

if (TANIMAN != null) {
    g.drawImage(TANIMAN, 448, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 448, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 448, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 448, 176, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(TANIMAN, 480, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 480, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 480, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 480, 176, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(TANIMAN, 544, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 544, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 544, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 544, 176, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(TANIMAN, 576, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 576, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 576, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 576, 176, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(TANIMAN, 640, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 640, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 640, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 640, 176, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(TANIMAN, 672, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 672, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 672, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(TANIMAN, 672, 176, TILE_SIZE, TILE_SIZE, null);
}


if (Pathtile != null) {
    g.drawImage(Pathtile, 256, 80, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 112, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 144, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 176, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 208, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 240, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 256, 272, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Pathtile, 288, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 320, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 352, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 384, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 416, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 448, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 480, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 512, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 544, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 576, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 640, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 672, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 704, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 736, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 768, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 800, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 832, 272, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 864, 272, TILE_SIZE, TILE_SIZE, null);
   

    g.drawImage(Pathtile, 864, 240, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Pathtile, 608, 304, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 336, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 368, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 608, 464, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Pathtile, 576, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 544, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 512, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 480, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 448, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 416, 464, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Pathtile, 640, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 672, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 704, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 736, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 768, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 800, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 832, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 864, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 896, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 928, 432, TILE_SIZE, TILE_SIZE, null);

    g.drawImage(Pathtile, 928, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 928, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Pathtile, 928, 528, TILE_SIZE, TILE_SIZE, null);




}

if (Wtile != null) {
    
    g.drawImage(Wtile, 352, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 352, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 320, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 288, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 256, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 224, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 192, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 160, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 128, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 96, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 64, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtile, 32, 464, TILE_SIZE, TILE_SIZE, null);
}

if (Wtileright != null) {
    g.drawImage(Wtileright, 384, 400, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtileright, 384, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtileright, 384, 464, TILE_SIZE, TILE_SIZE, null);
}

if (Wtileleft != null) {
    g.drawImage(Wtileleft, 1, 464, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtileleft, 352, 400, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiletop != null) {
    
    g.drawImage(Wtiletop, 288, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 256, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 224, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 192, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 160, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 128, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 96, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 64, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 32, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletop, 320, 432, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiletopright != null) {
    g.drawImage(Wtiletopright, 384, 368, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiletopleft != null) {
    g.drawImage(Wtiletopleft, 1, 432, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiletopleft, 352, 368, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiledownleft != null) {
    g.drawImage(Wtiledownleft, 1, 496, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiledown != null) {
    g.drawImage(Wtiledown, 352, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 320, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 288, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 256, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 224, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 192, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 160, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 128, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 96, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 64, 496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(Wtiledown, 32, 496, TILE_SIZE, TILE_SIZE, null);
}

if (Wtiledownright != null) {
    g.drawImage(Wtiledownright, 384, 496, TILE_SIZE, TILE_SIZE, null);
}
if (grasswithdirt != null) {
    g.drawImage(grasswithdirt, 0,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 32,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 64,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 96,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 128,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 160,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 192,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 224,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 256,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 288,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 320,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 352,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 384,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 416,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 448,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 480,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 512,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 544,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 576,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 608,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 640,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 672,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 704,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 736,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 768,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 800,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 832,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 864,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 896,496, TILE_SIZE, TILE_SIZE, null);
  
    g.drawImage(grasswithdirt, 960,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 992,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1024,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1056,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1088,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1120,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1152,496, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(grasswithdirt, 1184,496, TILE_SIZE, TILE_SIZE, null);
   
    
}
if (cave0 != null) {
    g.drawImage(cave0, 0,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 32,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 64,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 96,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 128,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 160,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 192,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 224,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 256,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 288,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 320,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 352,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 384,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 416,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 448,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 480,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 512,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 544,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 576,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 608,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 640,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 672,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 704,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 736,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 768,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 800,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 832,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 864,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 896,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 960,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 992,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1024,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1056,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1088,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1120,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1152,528, TILE_SIZE, TILE_SIZE, null);
    g.drawImage(cave0, 1184,528, TILE_SIZE, TILE_SIZE, null);
  
}
   if (cavefloor1 != null) {
        g.drawImage(cavefloor1, 928,496, TILE_SIZE, TILE_SIZE, null);
        g.drawImage(cavefloor1, 928,528, TILE_SIZE, TILE_SIZE, null);}
    
    if (chickenhouse != null) {
        g.drawImage(chickenhouse, -60, 70, 200, 200, null);}
    
    
     if (stone != null) {
        g.drawImage(stone, 300,130, 50, 50, null);
        g.drawImage(stone, 180,220, 40, 40, null);
        g.drawImage(stone, 150,120, 40, 40, null); }
     if (grass != null) {       
        g.drawImage(grass, 390,180, 40, 40, null);
        g.drawImage(grass, 150,140, 40, 40, null); }
   
        
        if (pig != null)
      { g.drawImage(pig, pigX, pigY, 60, 60, null);      }
      if (chicken != null)
      { g.drawImage(chicken, chickenX, chickenY, 30, 30, null);     }
     
      if (frog != null) 
      { g.drawImage(frog, frogX1, frogY1, 40, 40, null);
        g.drawImage(frog, frogX2, frogY2, 40, 40, null); }
      if (FarmHouse != null) 
      {g.drawImage(FarmHouse, 60, -150, 400, 400, null);}
      


        // Draw static objects
        if (FarmHouse != null) g.drawImage(FarmHouse, 60, -150, 400, 400, null);
        
        // OPTIONAL: draw red collision zones (for debugging)
       
    }
    

    // 🌳 Top Layer — Draw objects that should appear IN FRONT of player (like trees)
     public void drawTopLayer(Graphics g) {
        if (tree != null) {
        g.drawImage(tree, 700,114, 150, 150, null);
        g.drawImage(tree, -30,195, 150, 150, null);
        g.drawImage(tree, 300,-10, 150, 150, null);
         }
        if (Shop != null) {
        g.drawImage(Shop, 812,135, 170, 170, null); }
         if (blacksmithseller != null)
          {g.drawImage(blacksmithseller, 902,250, 40, 40, null); }
        if (MushroomShop != null) {
        g.drawImage(MushroomShop, 640,260, 190, 190, null);  } 
        if (Fairy != null)
      { g.drawImage(Fairy, fairyX, fairyY, 50, 50, null);  }
    }
    

  
}