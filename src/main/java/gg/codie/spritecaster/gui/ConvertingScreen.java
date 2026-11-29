package gg.codie.spritecaster.gui;

import gg.codie.spritecaster.SpriteCasterFiles;
import gg.codie.spritecaster.gui.components.ResourcePackListItem;
import gg.codie.spritecaster.gui.components.ResourcePackListItemRenderer;
import gg.codie.spritecaster.resourcepacks.ResourcePack;
import gg.codie.spritecaster.resourcepacks.ResourcePackBuilder;
import gg.codie.spritecaster.resourcepacks.ResourcePackStack;
import gg.codie.spritecaster.texturepacks.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.plaf.FontUIResource;
import javax.swing.text.StyleContext;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipFile;

public class ConvertingScreen {
    public JPanel contentPane;
    private JPanel logoPanel;
    private JProgressBar progressBar1;
    private JLabel progressText;

    private static volatile boolean converting;

    public static boolean isConverting() {
        return converting;
    }

    public ConvertingScreen(File resourcePackFile) {
        JLabel logoLabel = new JLabel(new ImageIcon(getClass().getResource("/logo.png")));
        logoPanel.add(logoLabel);
        converting = true;
        new Thread(() -> {
            try {
                System.out.println("Selected " + resourcePackFile.getName());
                System.out.println("Converting resource pack...");
                progressText.setText("Loading " + resourcePackFile.getName());
                ZipFile resourcePackZip;
                try {
                    resourcePackZip = new ZipFile(resourcePackFile); //1
                } catch (IOException ex) {
                    ex.printStackTrace();
                    showScreen(new FailedScreen(resourcePackFile, "It couldn't be opened as a zip: " + reason(ex),
                            "Check that it's a resource pack zip and that it isn't damaged, then try again.").contentPane);
                    return;
                }

                ResourcePack resourcePack = new ResourcePackBuilder(resourcePackZip).build();
                ResourcePackStack resourcePackStack = new ResourcePackStack();
                resourcePackStack.add(resourcePack);
                progressBar1.setValue(33);
                progressText.setText("Building texture packs... " + resourcePackFile.getName());
                TexturePack b173TexturePack = new Beta173TexturePackBuilder(resourcePackStack).build(); //2
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack b166texturePack = new Beta166TexturePackBuilder(resourcePackStack).build(); //3
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack b1501TexturePack = new Beta1501TexturePackBuilder(resourcePackStack).build(); //4
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack a11201TexturePack = new Alpha11201TexturePackBuilder(resourcePackStack).build(); //5
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack a1010TexturePack = new Alpha1010TexturePackBuilder(resourcePackStack).build(); //6
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack infdev20100618TexturePack = new Infdev20100618TexturePackBuilder(resourcePackStack).build(); //7
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                TexturePack indev20100205TexturePack = new Indev20100205TexturePackBuilder(resourcePackStack).build(); //8
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));

                progressText.setText("Saving... " + resourcePackFile.getName());
                List<String> failures = new ArrayList<>();
                save(b166texturePack, failures); //9
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(b173TexturePack, failures); //10
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(b1501TexturePack, failures); //11
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(a11201TexturePack, failures); //12
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(a1010TexturePack, failures); //13
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(infdev20100618TexturePack, failures); //14;
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));
                save(indev20100205TexturePack, failures); //15
                progressBar1.setValue(progressBar1.getValue() + (33 / 7));

                progressBar1.setValue(100);
                if (failures.isEmpty()) {
                    System.out.println("Done!");
                    showScreen(new DoneScreen().contentPane);
                } else {
                    System.out.println("Failed to save " + failures.size() + " texture pack(s).");
                    showScreen(new FailedScreen(resourcePackFile, failures).contentPane);
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                showScreen(new FailedScreen(resourcePackFile, "SpriteCaster ran into an error: " + ex,
                        "This is a bug in SpriteCaster. Please report it at github.com/craftycodie/SpriteCaster/issues, "
                                + "with the name of the resource pack.").contentPane);
            } finally {
                converting = false;
            }
        }).start();
    }

    private static void showScreen(JPanel screen) {
        FrameManager.getInstance().setContentPane(screen);
        FrameManager.getInstance().pack();
    }

    private static String reason(IOException ex) {
        if (ex instanceof FileSystemException && ((FileSystemException) ex).getReason() != null) {
            return ((FileSystemException) ex).getReason();
        }
        return ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
    }

    private static void save(TexturePack texturePack, List<String> failures) {
        try {
            texturePack.save();
        } catch (IOException ex) {
            ex.printStackTrace();
            failures.add(texturePack.name + ".zip: " + reason(ex));
        }
    }

    {
// GUI initializer generated by IntelliJ IDEA GUI Designer
// >>> IMPORTANT!! <<<
// DO NOT EDIT OR ADD ANY CODE HERE!
        $$$setupUI$$$();
    }

    /**
     * Method generated by IntelliJ IDEA GUI Designer
     * >>> IMPORTANT!! <<<
     * DO NOT edit this method OR call it in your code!
     *
     * @noinspection ALL
     */
    private void $$$setupUI$$$() {
        final JPanel panel1 = new JPanel();
        panel1.setLayout(new BorderLayout(0, 0));
        panel1.setMaximumSize(new Dimension(500, 300));
        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout(0, 0));
        contentPane.setMaximumSize(new Dimension(500, 200));
        contentPane.setMinimumSize(new Dimension(500, 200));
        contentPane.setPreferredSize(new Dimension(500, 200));
        panel1.add(contentPane, BorderLayout.CENTER);
        contentPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25), null, TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, new Color(-4473925)));
        logoPanel = new JPanel();
        logoPanel.setLayout(new BorderLayout(0, 0));
        logoPanel.setAlignmentY(0.5f);
        logoPanel.setMaximumSize(new Dimension(450, 53));
        logoPanel.setMinimumSize(new Dimension(450, 53));
        logoPanel.setPreferredSize(new Dimension(450, 53));
        contentPane.add(logoPanel, BorderLayout.NORTH);
        logoPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0), null, TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION, null, new Color(-4473925)));
        progressText = new JLabel();
        progressText.setAutoscrolls(false);
        progressText.setDoubleBuffered(false);
        progressText.setFocusCycleRoot(false);
        Font progressTextFont = this.$$$getFont$$$(null, Font.ITALIC, 15, progressText.getFont());
        if (progressTextFont != null) progressText.setFont(progressTextFont);
        progressText.setHorizontalAlignment(0);
        progressText.setHorizontalTextPosition(0);
        progressText.setText("Converting...");
        progressText.setVerticalAlignment(0);
        progressText.setVerticalTextPosition(0);
        contentPane.add(progressText, BorderLayout.CENTER);
        progressBar1 = new JProgressBar();
        contentPane.add(progressBar1, BorderLayout.SOUTH);
    }

    /**
     * @noinspection ALL
     */
    private Font $$$getFont$$$(String fontName, int style, int size, Font currentFont) {
        if (currentFont == null) return null;
        String resultName;
        if (fontName == null) {
            resultName = currentFont.getName();
        } else {
            Font testFont = new Font(fontName, Font.PLAIN, 10);
            if (testFont.canDisplay('a') && testFont.canDisplay('1')) {
                resultName = fontName;
            } else {
                resultName = currentFont.getName();
            }
        }
        Font font = new Font(resultName, style >= 0 ? style : currentFont.getStyle(), size >= 0 ? size : currentFont.getSize());
        boolean isMac = System.getProperty("os.name", "").toLowerCase(Locale.ENGLISH).startsWith("mac");
        Font fontWithFallback = isMac ? new Font(font.getFamily(), font.getStyle(), font.getSize()) : new StyleContext().getFont(font.getFamily(), font.getStyle(), font.getSize());
        return fontWithFallback instanceof FontUIResource ? fontWithFallback : new FontUIResource(fontWithFallback);
    }

}
