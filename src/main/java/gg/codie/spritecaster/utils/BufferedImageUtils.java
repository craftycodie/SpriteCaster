package gg.codie.spritecaster.utils;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.awt.image.Raster;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.function.UnaryOperator;

import javax.imageio.ImageIO;

import org.apache.commons.io.IOUtils;

public class BufferedImageUtils {
    private static final byte[] PNG_SIGNATURE = {(byte) 0x89, 'P', 'N', 'G', '\r', '\n', 0x1A, '\n'};

    // ImageIO.read, plus the transparent colour (tRNS) of greyscale and RGB PNGs. Java 8's PNG reader ignores it
    // (fixed in Java 11), so their transparent pixels would come out opaque, like a font with a black background.
    public static BufferedImage readImage(InputStream inputStream) throws IOException {
        byte[] bytes = IOUtils.toByteArray(inputStream);
        BufferedImage image = ImageIO.read(new ByteArrayInputStream(bytes));
        if (image == null || image.getColorModel().hasAlpha()) return image;
        int[] transparent = pngTransparentColour(bytes);
        Raster raster = image.getRaster();
        if (transparent == null || transparent.length != raster.getNumBands()) return image;

        BufferedImage result = new BufferedImage(image.getWidth(), image.getHeight(), BufferedImage.TYPE_INT_ARGB);
        int[] sample = new int[raster.getNumBands()];
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                // Compare the raw samples, as the PNG stores them, not the converted colour.
                raster.getPixel(x, y, sample);
                result.setRGB(x, y, Arrays.equals(sample, transparent) ? 0 : image.getRGB(x, y));
            }
        }
        return result;
    }

    // The transparent colour of a greyscale (one sample) or RGB (three samples) PNG, or null if it has none.
    private static int[] pngTransparentColour(byte[] png) {
        if (png.length < 8 || !Arrays.equals(Arrays.copyOf(png, 8), PNG_SIGNATURE)) return null;
        int colourType = -1;
        int offset = 8;
        while (offset + 8 <= png.length) {
            int length = ((png[offset] & 0xFF) << 24) | ((png[offset + 1] & 0xFF) << 16) | ((png[offset + 2] & 0xFF) << 8) | (png[offset + 3] & 0xFF);
            String type = new String(png, offset + 4, 4, java.nio.charset.StandardCharsets.US_ASCII);
            int data = offset + 8;
            if (length < 0 || data + length > png.length) return null;
            if (type.equals("IHDR") && length >= 10) {
                colourType = png[data + 9];
            } else if (type.equals("tRNS")) {
                int samples = colourType == 0 ? 1 : colourType == 2 ? 3 : 0;
                if (samples == 0 || length < samples * 2) return null;
                int[] colour = new int[samples];
                for (int i = 0; i < samples; i++) {
                    colour[i] = ((png[data + i * 2] & 0xFF) << 8) | (png[data + i * 2 + 1] & 0xFF);
                }
                return colour;
            } else if (type.equals("IDAT") || type.equals("IEND")) {
                return null; // tRNS always comes before the image data.
            }
            offset = data + length + 4; // skip the data and its CRC
        }
        return null;
    }

    public static BufferedImage tint(BufferedImage sourceImage, Color color) {
        return tint(sourceImage, color, false);
    }

    public static BufferedImage tint(BufferedImage sourceImage, Color color, boolean forceGreyscale) {
        return tint(sourceImage, color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f);
    }

    // Greyscales the image, then multiplies each channel by its factor.
    public static BufferedImage tint(BufferedImage sourceImage, float redFactor, float greenFactor, float blueFactor) {
        BufferedImage bufferedImage = greyscale(sourceImage);

        for(int x = 0; x < bufferedImage.getWidth(); x++){
            for(int y = 0; y < bufferedImage.getHeight(); y++){
                Color pixel = new Color(bufferedImage.getRGB(x, y), true);

                int red = Math.min((int)(pixel.getRed() * redFactor), 255);
                int green = Math.min((int)(pixel.getGreen() * greenFactor), 255);
                int blue = Math.min((int)(pixel.getBlue() * blueFactor), 255);

                bufferedImage.setRGB(x, y, new Color(red, green, blue, pixel.getAlpha()).getRGB());
            }
        }

        return bufferedImage;
    }

    public static BufferedImage greyscale(BufferedImage sourceImage)
    {
        BufferedImage img = new BufferedImage(sourceImage.getWidth(), sourceImage.getHeight(), BufferedImage.TYPE_INT_ARGB);
        img.createGraphics().drawImage(sourceImage, 0, 0, null);

        for (int x = 0; x < img.getWidth(); ++x)
            for (int y = 0; y < img.getHeight(); ++y)
            {
                Color pixel = new Color(img.getRGB(x, y), true);
                int red = pixel.getRed();
                int green = pixel.getGreen();
                int blue = pixel.getBlue();

                // Normalize and gamma correct:
                float rr = (float) Math.pow(red / 255.0, 2.2);
                float gg = (float) Math.pow(green / 255.0, 2.2);
                float bb = (float) Math.pow(blue / 255.0, 2.2);

                // Calculate luminance:
                float lum = (float) (0.2126 * rr + 0.7152 * gg + 0.0722 * bb);

                // Gamma compand and rescale to byte range:
                int grayLevel = (int) (255.0 * Math.pow(lum, 1.0 / 2.2));
                pixel = new Color(grayLevel, grayLevel, grayLevel, pixel.getAlpha());
                img.setRGB(x, y, pixel.getRGB());
            }

        return img;
    }

    // Smallest whole factor that brings width up to baseWidth, or 1 if it is already there.
    public static int upscaleFactor(int width, int baseWidth) {
        return width >= baseWidth ? 1 : (int) Math.ceil((double) baseWidth / width);
    }

    public static BufferedImage scale(BufferedImage source, int factor) {
        return resize(source, source.getWidth() * factor, source.getHeight() * factor);
    }

    // Nearest neighbour, so pixel art stays sharp.
    public static BufferedImage resize(BufferedImage source, int width, int height) {
        BufferedImage result = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
        g.drawImage(source, 0, 0, width, height, null);
        g.dispose();
        return result;
    }

    // Runs an edit written for textures of at least baseWidth pixels. Smaller textures are edited on a
    // temporarily upscaled copy and the result is brought back to the original resolution.
    public static BufferedImage atBaseResolution(BufferedImage source, int baseWidth, UnaryOperator<BufferedImage> edit) {
        int factor = upscaleFactor(source.getWidth(), baseWidth);
        if (factor == 1) return edit.apply(source);
        BufferedImage result = edit.apply(scale(source, factor));
        return resize(result, result.getWidth() / factor, result.getHeight() / factor);
    }

    public static BufferedImage flipHorizontal(BufferedImage in) {
        AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
        tx.translate(-in.getWidth(null), 0);
        AffineTransformOp op = new AffineTransformOp(tx,
                AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
        return op.filter(in, null);
    }

    public static BufferedImage flipVertical(BufferedImage in) {
        AffineTransform tx = AffineTransform.getScaleInstance(1, -1);
        tx.translate(0, -in.getHeight(null));
        AffineTransformOp op = new AffineTransformOp(tx,
                AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
        return op.filter(in, null);
    }
}