package helpers;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class Myinterface extends JFrame implements MouseListener, KeyListener {

    private class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    Canvas c;
    final int width = 1000;
    final int hight = 1000;

    private List<Point> arrPoints;

    private int step = 0;
    private boolean animation = false;

    public Myinterface() {
        super("canvas");

        c = new Canvas() {
            @Override
            public void paint(Graphics g) {
                super.paint(g);
                drawPoints(g);
            }
        };

        arrPoints = new ArrayList<>();

        c.setBackground(Color.black);
        
        c.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (animation) {
                    return;
                }

                if (SwingUtilities.isLeftMouseButton(e)) {
                    int x = e.getX();
                    int y = e.getY();

                    arrPoints.add(new Point(x, y));
                    c.repaint();
                }
            }
        });

        c.addKeyListener(this);
        c.setFocusable(true);

        add(c);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(width, hight);
        setVisible(true);
        
        c.requestFocusInWindow();
    }

    public void mouseClicked(MouseEvent e) {
        if (animation) {
            return;
        }

        if (SwingUtilities.isLeftMouseButton(e)) {

            int x = e.getX();
            int y = e.getY();

            arrPoints.add(new Point(x, y));

            c.repaint();
            c.requestFocus();
        }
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

            if (arrPoints.size() == 0) {
                return;
            }

            if (arrPoints.size() == 1) {
                c.repaint();
                return;
            }

            if (animation) {
                return;
            }

            animation = true;

            new Thread(() -> {

                while (animation) {

                    step++;

                    if (step > 7) {
                        step = 0;
                    }

                    c.repaint();

                    try {
                        Thread.sleep(600);
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }

            }).start();
        }

        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            animation = false;
            dispose();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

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

    public void drawPoints(Graphics g) {

        g.setColor(Color.red);

        for (Point p : arrPoints) {
            g.fillOval(p.x - 3, p.y - 3, 6, 6);
        }

        if (arrPoints.size() == 1) {
            return;
        }

        if (arrPoints.size() == 2) {

            Point p1 = arrPoints.get(0);
            Point p2 = arrPoints.get(1);

            g.setColor(Color.white);

            g.drawLine(
                    p1.x,
                    p1.y,
                    p2.x,
                    p2.y);

            return;
        }

        List<Point> current = new ArrayList<>(arrPoints);

        for (int i = 0; i < step; i++) {
            current = chakinAlgorithm(current);
        }

        g.setColor(Color.white);

        for (int i = 0; i < current.size() - 1; i++) {

            Point p1 = current.get(i);
            Point p2 = current.get(i + 1);

            g.drawLine(
                    p1.x,
                    p1.y,
                    p2.x,
                    p2.y);
        }
    }

}