package gg.codie.spritecaster.gui;

import com.formdev.flatlaf.FlatIntelliJLaf;
import com.formdev.flatlaf.intellijthemes.FlatDarkPurpleIJTheme;
import gg.codie.spritecaster.gui.components.ResourcePackDropPane;

import javax.swing.*;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.InsetsUIResource;
import java.awt.*;
import java.awt.event.HierarchyEvent;
import java.io.File;
import java.io.IOException;
import java.util.Properties;

public class FrameManager {
    private static JFrame singleton;

    public static void init() {
        try {
            FlatIntelliJLaf.setup();
            FlatDarkPurpleIJTheme.setup();
            styleButtons();
            final Properties properties = new Properties();
            properties.load(ClassLoader.getSystemClassLoader().getResourceAsStream(".properties"));
            singleton = new JFrame("SpriteCaster " + properties.getProperty("version") + " (" + properties.getProperty("commit") + ")");
            singleton.setContentPane(new WelcomeScreen().contentPane);
            singleton.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            singleton.setSize(500, 600);
            singleton.setResizable(false);
            ImageIcon iconImage = new ImageIcon(WelcomeScreen.class.getResource("/icon.png"));
            singleton.setIconImage(iconImage.getImage());
            // A resource pack zip dropped on any screen is converted, unless one is converting already.
            ResourcePackDropPane dropPane = new ResourcePackDropPane(() -> !ConvertingScreen.isConverting(), FrameManager::convert);
            singleton.setGlassPane(dropPane);
            dropPane.setVisible(true);
            singleton.pack();
            singleton.setLocationRelativeTo(null);
            singleton.setVisible(true);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // Larger text, more padding and rounder corners than the theme's default buttons.
    private static void styleButtons() {
        Font font = UIManager.getFont("Button.font");
        UIManager.put("Button.font", new FontUIResource(font.deriveFont(14f)));
        UIManager.put("Button.margin", new InsetsUIResource(8, 18, 8, 18));
        UIManager.put("Button.arc", 12);

        // Primary buttons use the purple the resource pack list already uses for selection.
        UIManager.put("Button.default.background", new ColorUIResource(0x713A91));
        UIManager.put("Button.default.hoverBackground", new ColorUIResource(0x8245A6));
        UIManager.put("Button.default.pressedBackground", new ColorUIResource(0x5E2F79));
        UIManager.put("Button.default.foreground", new ColorUIResource(0xFFFFFF));
        UIManager.put("Button.default.borderColor", new ColorUIResource(0x713A91));
        UIManager.put("Button.default.focusedBorderColor", new ColorUIResource(0xB57EDC));
    }

    // Shows the screen's main action in the accent colour, by making it the frame's default button.
    // Screens are built before they are put in the frame, so wait until the button is on screen.
    // Cleared again when the screen goes, so Enter can't press a button that is no longer visible.
    public static void setPrimaryButton(JButton button) {
        final JRootPane[] shownIn = new JRootPane[1];
        button.addHierarchyListener(e -> {
            if ((e.getChangeFlags() & HierarchyEvent.SHOWING_CHANGED) == 0) return;
            if (button.isShowing()) {
                shownIn[0] = SwingUtilities.getRootPane(button);
                if (shownIn[0] != null) shownIn[0].setDefaultButton(button);
            } else if (shownIn[0] != null && shownIn[0].getDefaultButton() == button) {
                shownIn[0].setDefaultButton(null);
            }
        });
    }

    public static void convert(File resourcePackFile) {
        singleton.setContentPane(new ConvertingScreen(resourcePackFile).contentPane);
        singleton.pack();
    }

    public static JFrame getInstance() {
        return singleton;
    }
}
