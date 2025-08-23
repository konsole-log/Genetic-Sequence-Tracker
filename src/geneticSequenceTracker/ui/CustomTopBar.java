/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package geneticSequenceTracker.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.Rectangle;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author HP
 */
public class CustomTopBar {

    private static int mouseX, mouseY;
    private static final int RESIZE_MARGIN = 8;
    private static boolean resizing = false;
    private static int resizeDir = 0;

    private static final int NONE = 0;
    private static final int RESIZE_N = 1;
    private static final int RESIZE_S = 2;
    private static final int RESIZE_W = 4;
    private static final int RESIZE_E = 8;

    // Make draggable from a given panel
    public static void makePanelDraggable(JPanel panel, JFrame frame) {
        panel.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                mouseX = e.getX();
                mouseY = e.getY();
            }
        });

        panel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                int x = e.getXOnScreen();
                int y = e.getYOnScreen();
                frame.setLocation(x - mouseX, y - mouseY);
            }
        });
    }

    // Make resizable from all sides
    public static void makeResizable(JFrame frame) {
        frame.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                resizeDir = getResizeDirection(e, frame);
                mouseX = e.getXOnScreen();
                mouseY = e.getYOnScreen();
                resizing = resizeDir != NONE;
            }

            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                resizing = false;
                resizeDir = NONE;
            }
        });

        frame.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                int dir = getResizeDirection(e, frame);
                switch (dir) {
                    case RESIZE_N: frame.setCursor(Cursor.getPredefinedCursor(Cursor.N_RESIZE_CURSOR)); break;
                    case RESIZE_S: frame.setCursor(Cursor.getPredefinedCursor(Cursor.S_RESIZE_CURSOR)); break;
                    case RESIZE_W: frame.setCursor(Cursor.getPredefinedCursor(Cursor.W_RESIZE_CURSOR)); break;
                    case RESIZE_E: frame.setCursor(Cursor.getPredefinedCursor(Cursor.E_RESIZE_CURSOR)); break;
                    case RESIZE_N + RESIZE_W: frame.setCursor(Cursor.getPredefinedCursor(Cursor.NW_RESIZE_CURSOR)); break;
                    case RESIZE_N + RESIZE_E: frame.setCursor(Cursor.getPredefinedCursor(Cursor.NE_RESIZE_CURSOR)); break;
                    case RESIZE_S + RESIZE_W: frame.setCursor(Cursor.getPredefinedCursor(Cursor.SW_RESIZE_CURSOR)); break;
                    case RESIZE_S + RESIZE_E: frame.setCursor(Cursor.getPredefinedCursor(Cursor.SE_RESIZE_CURSOR)); break;
                    default: frame.setCursor(Cursor.getDefaultCursor()); break;
                }
            }

            @Override
            public void mouseDragged(java.awt.event.MouseEvent e) {
                if (!resizing) return;

                int dx = e.getXOnScreen() - mouseX;
                int dy = e.getYOnScreen() - mouseY;

                Rectangle bounds = frame.getBounds();

                if ((resizeDir & RESIZE_E) != 0) bounds.width += dx;
                if ((resizeDir & RESIZE_S) != 0) bounds.height += dy;
                if ((resizeDir & RESIZE_W) != 0) {
                    bounds.x += dx;
                    bounds.width -= dx;
                }
                if ((resizeDir & RESIZE_N) != 0) {
                    bounds.y += dy;
                    bounds.height -= dy;
                }

                frame.setBounds(bounds);

                mouseX = e.getXOnScreen();
                mouseY = e.getYOnScreen();
            }
        });
    }

    // Detect which edge/corner
    private static int getResizeDirection(java.awt.event.MouseEvent e, JFrame frame) {
        int x = e.getX();
        int y = e.getY();
        int width = frame.getWidth();
        int height = frame.getHeight();

        int dir = NONE;
        if (y < RESIZE_MARGIN) dir += RESIZE_N;
        if (y > height - RESIZE_MARGIN) dir += RESIZE_S;
        if (x < RESIZE_MARGIN) dir += RESIZE_W;
        if (x > width - RESIZE_MARGIN) dir += RESIZE_E;

        return dir;
    }
    public static void initTopBar(JButton closeBtn, JButton minBtn, JButton maxBtn, JPanel panel) {
        // Close button
        closeBtn.setBackground(new Color(255, 51, 51));
        //// Minimize button
        minBtn.setBackground(new Color(255, 204, 51));
        //// Maximize / Restore button
        maxBtn.setBackground(new Color(51, 204, 51));
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));

    }

    public static void initTopBar(JButton closeBtn, JButton minBtn, JPanel panel) {
        // Close button
        closeBtn.setBackground(new Color(255, 51, 51));
        //// Minimize button
        minBtn.setBackground(new Color(255, 204, 51));
        //// Maximize / Restore button
        panel.setOpaque(true); // transparent background
        panel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));

    }
}
