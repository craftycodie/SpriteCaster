package gg.codie.spritecaster.gui.components;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.*;
import java.io.File;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

// Lets a resource pack zip be dropped anywhere on the window. Used as the frame's glass pane, which covers every
// screen. It has no mouse listeners, so clicks still go through to the screen below it.
public class ResourcePackDropPane extends JComponent {
    private final BooleanSupplier canDrop;
    private boolean dragging;

    public ResourcePackDropPane(BooleanSupplier canDrop, Consumer<File> onDrop) {
        this.canDrop = canDrop;
        setOpaque(false);
        new DropTarget(this, DnDConstants.ACTION_COPY, new DropTargetAdapter() {
            @Override
            public void dragEnter(DropTargetDragEvent e) {
                dragOver(e);
            }

            @Override
            public void dragOver(DropTargetDragEvent e) {
                if (accepts(e.getTransferable())) {
                    e.acceptDrag(DnDConstants.ACTION_COPY);
                    setDragging(true);
                } else {
                    e.rejectDrag();
                    setDragging(false);
                }
            }

            @Override
            public void dragExit(DropTargetEvent e) {
                setDragging(false);
            }

            @Override
            public void drop(DropTargetDropEvent e) {
                setDragging(false);
                if (!accepts(e.getTransferable())) {
                    e.rejectDrop();
                    return;
                }
                e.acceptDrop(DnDConstants.ACTION_COPY);
                File file;
                try {
                    file = droppedZip(e.getTransferable());
                } catch (Exception ex) {
                    ex.printStackTrace();
                    file = null;
                }
                e.dropComplete(file != null);
                if (file != null) onDrop.accept(file);
            }
        });
    }

    private boolean accepts(Transferable transferable) {
        if (!canDrop.getAsBoolean() || !transferable.isDataFlavorSupported(DataFlavor.javaFileListFlavor)) return false;
        // Some systems only hand over the files on drop. Accept the drag then, and check the file when it lands.
        try {
            return droppedZip(transferable) != null;
        } catch (Exception e) {
            return true;
        }
    }

    // The dropped file, if it is a single zip.
    private static File droppedZip(Transferable transferable) throws Exception {
        List<?> files = (List<?>) transferable.getTransferData(DataFlavor.javaFileListFlavor);
        if (files.size() != 1) return null;
        File file = (File) files.get(0);
        return file.isFile() && file.getName().toLowerCase().endsWith(".zip") ? file : null;
    }

    private void setDragging(boolean dragging) {
        if (this.dragging == dragging) return;
        this.dragging = dragging;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        if (!dragging) return;
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g.setColor(new Color(0, 0, 0, 170));
        g.fillRect(0, 0, getWidth(), getHeight());

        int inset = 20;
        g.setColor(new Color(0xB57EDC));
        g.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1, new float[]{12, 8}, 0));
        g.drawRoundRect(inset, inset, getWidth() - inset * 2, getHeight() - inset * 2, 24, 24);

        String text = "Drop to convert";
        g.setFont(UIManager.getFont("Label.font").deriveFont(Font.BOLD, 24f));
        FontMetrics metrics = g.getFontMetrics();
        g.setColor(Color.WHITE);
        g.drawString(text, (getWidth() - metrics.stringWidth(text)) / 2,
                (getHeight() - metrics.getHeight()) / 2 + metrics.getAscent());
        g.dispose();
    }
}
