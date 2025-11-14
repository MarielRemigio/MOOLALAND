import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class Items {
    private BufferedImage defaulthoe,commonhoe,uncommonhoe,rarehoe;
    private BufferedImage defaultshovel,commonshovel,uncommonshovel,rareshovel;
    private BufferedImage defaultpickaxe,commonpickaxe,uncommonpickaxe,rarepickaxe;
    private BufferedImage defaultsword,commonsword,uncommonsword,raresword;
    private BufferedImage tomatoseed,wheatseed,carrotseed;
    private BufferedImage hppotion,hungerpotion;
    

     public Items() {
        loadtools();
        loadSeeds();
        loadPotions();
    }


     private void loadtools() {
         try {
            defaulthoe = ImageIO.read(new File("src/sprite/defaultHOE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            commonhoe = ImageIO.read(new File("src/sprite/commonHOE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            uncommonhoe = ImageIO.read(new File("src/sprite/uncommonHOE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            rarehoe = ImageIO.read(new File("src/sprite/rareHOE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }


        try {
            defaultshovel = ImageIO.read(new File("src/sprite/defaultSHOVEL.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            commonshovel = ImageIO.read(new File("src/sprite/commonSHOVEL.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            uncommonshovel = ImageIO.read(new File("src/sprite/uncommonSHOVEL.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            rareshovel = ImageIO.read(new File("src/sprite/rareSHOVEL.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            defaultpickaxe = ImageIO.read(new File("src/sprite/defaultpickaxe.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            commonpickaxe = ImageIO.read(new File("src/sprite/commonPICKAXE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            uncommonpickaxe = ImageIO.read(new File("src/sprite/uncommonPICKAXE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            rarepickaxe = ImageIO.read(new File("src/sprite/rarePICKAXE.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        try {
            defaultsword = ImageIO.read(new File("src/sprite/defaultSWORD.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            commonsword = ImageIO.read(new File("src/sprite/commonSWORD.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            uncommonsword = ImageIO.read(new File("src/sprite/uncommonSWORD.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            raresword = ImageIO.read(new File("src/sprite/rareSWORD.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadSeeds() {
        try {
            tomatoseed = ImageIO.read(new File("src/sprite/SEED_TOMEYTO.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            wheatseed= ImageIO.read(new File("src/sprite/SEED_WETS.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            carrotseed = ImageIO.read(new File("src/sprite/SEED_KAROT.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadPotions() {
        try {
            hppotion = ImageIO.read(new File("src/sprite/GREEN_POTION.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            hungerpotion = ImageIO.read(new File("src/sprite/BROWN_POTION.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

  

    public BufferedImage getHpPotion() {
        return hppotion;
    }

    public BufferedImage getHungerPotion() {
        return hungerpotion;
    }
    
    public BufferedImage getTomatoSeed() {
        return tomatoseed;
    }
    
    public BufferedImage getWheatSeed() {
        return wheatseed;
    }
    
    public BufferedImage getCarrotSeed() {
        return carrotseed;
    }

    public BufferedImage getDefaultHoe() {
        return defaulthoe;
    }
    
    public BufferedImage getCommonHoe() {
        return commonhoe;
    }
    
    public BufferedImage getUncommonHoe() {
        return uncommonhoe;
    }
    
    public BufferedImage getRareHoe() {
        return rarehoe;
    }
    
    public BufferedImage getDefaultShovel() {
        return defaultshovel;
    }
    
    public BufferedImage getCommonShovel() {
        return commonshovel;
    }
    
    public BufferedImage getUncommonShovel() {
        return uncommonshovel;
    }
    
    public BufferedImage getRareShovel() {
        return rareshovel;
    }
    
    public BufferedImage getDefaultPickaxe() {
        return defaultpickaxe;
    }
    
    public BufferedImage getCommonPickaxe() {
        return commonpickaxe;
    }
    
    public BufferedImage getUncommonPickaxe() {
        return uncommonpickaxe;
    }
    
    public BufferedImage getRarePickaxe() {
        return rarepickaxe;
    }
    
    public BufferedImage getDefaultSword() {
        return defaultsword;
    }
    
    public BufferedImage getCommonSword() {
        return commonsword;
    }
    
    public BufferedImage getUncommonSword() {
        return uncommonsword;
    }
    
    public BufferedImage getRareSword() {
        return raresword;
    }
}
    

