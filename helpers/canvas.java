
package helpers;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class canvas extends JFrame implements MouseListener, KeyListener {
    private class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }

    }

    // create a canvas
    Canvas c;
    final int width = 1000;
    final int hight = 300;
    private Set<Point> arrPoints;

    // constructor
    public canvas() {
        super("canvas");

        // create a empty canvas
        c = new Canvas() {
            public void paint(Graphics g) {
            }
        };
        arrPoints = new HashSet<>();

        c.setBackground(Color.black);
        c.addMouseListener(this);
        c.addKeyListener(this);

        add(c);
        setSize(width, hight);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        Graphics g = c.getGraphics();

        g.setColor(Color.red);

        int x, y;
        x = e.getX();
        y = e.getY();
        arrPoints.add(new Point(x, y));

        g.fillOval(x, y, 5, 5);
    }

    public void mouseExited(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            System.out.println("Enter pressed!");
        }

        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            dispose();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public void drawPoints() {
    };

    public List<Point> chakinAlgorithm(List<Point> pts) {
        if (pts.size() <= 2)
            return pts;
        List<Point> newPts = new ArrayList<>();

        newPts.add(pts.get(0));

        for (int i = 0; i < pts.size() - 1; i++) {
            Point p1 = pts.get(i);
            Point p2 = pts.get(i + 1);

            int qx = (int) (0.75 * p1.x + 0.25 * p2.x);
            int qy = (int) (0.75 * p1.y + 0.25 * p2.y);
            int rx = (int) (0.25 * p1.x + 0.75 * p2.x);
            int ry = (int) (0.25 * p1.y + 0.75 * p2.y);

            newPts.add(new Point(qx, qy));
            newPts.add(new Point(rx, ry));
        }

        newPts.add(pts.get(pts.size() - 1));
        return newPts;
    }
}