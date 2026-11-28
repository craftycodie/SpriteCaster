package gg.codie.spritecaster;

import java.awt.*;
import java.awt.image.BufferedImage;

public class SpriteAtlas {
    /** A sprite and how many atlas cells it covers. */
    public static class Sprite {
        final BufferedImage image;
        final int colSpan;
        final int rowSpan;

        Sprite(BufferedImage image, int colSpan, int rowSpan) {
            this.image = image;
            this.colSpan = colSpan;
            this.rowSpan = rowSpan;
        }
    }

    private final Sprite[][] sprites;
    private final int rowCount;
    private final int colCount;
    private final int spriteSize;

    public SpriteAtlas(Sprite[][] sprites, int rowCount, int colCount, int spriteSize) {
        this.sprites = sprites;
        this.rowCount = rowCount;
        this.colCount = colCount;
        this.spriteSize = spriteSize;
    }

    public BufferedImage getImage() {
        BufferedImage atlas = new BufferedImage(spriteSize * colCount, spriteSize * rowCount, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics2D = atlas.createGraphics();

        for(int row = 0; row < rowCount; row++) {
            for(int col = 0; col < colCount; col++) {
                Sprite sprite = sprites[row][col];
                if (sprite != null) {
                    // Packs can mix resolutions, so scale every sprite to exactly the cells it covers.
                    BufferedImage image = resize(sprite.image, spriteSize * sprite.colSpan, spriteSize * sprite.rowSpan);
                    graphics2D.drawImage(image, col * spriteSize, row * spriteSize, null);
                }
            }
        }

        graphics2D.dispose();
        return atlas;
    }

    // Cells match the most detailed sprite, so sprites only ever scale up.
    // Nearest neighbour keeps pixel art sharp.
    private static BufferedImage resize(BufferedImage source, int width, int height) {
        if (source.getWidth() == width && source.getHeight() == height) return source;
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.drawImage(source, 0, 0, width, height, null);
        g.dispose();
        return result;
    }
}
