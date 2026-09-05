package helpers;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class canvas extends JFrame implements KeyListener {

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
    final int hight = 300;

    private List<Point> arrPoints;

    private int step = 0;
    private boolean animation = false;

    public canvas() {
        super("canvas");

        c = new Canvas() {
            @Override
            public void paint(Graphics g) {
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


    public void drawPoints(Graphics g) {

        // draw control points
        g.setColor(Color.red);

        for (Point p : arrPoints) {
            g.fillOval(p.x - 3, p.y - 3, 6, 6);
        }

        // 1 point
        if (arrPoints.size() == 1) {
            return;
        }

        // 2 points => straight line
        if (arrPoints.size() == 2) {

            Point p1 = arrPoints.get(0);
            Point p2 = arrPoints.get(1);

            g.setColor(Color.white);

            g.drawLine(
                p1.x,
                p1.y,
                p2.x,
                p2.y
            );

            return;
        }

        // copy original points
        List<Point> current = new ArrayList<>(arrPoints);

        // apply Chaikin according to current step
        for (int i = 0; i < step; i++) {
            current = chakinAlgorithm(current);
        }

        // draw curve
        g.setColor(Color.white);

        for (int i = 0; i < current.size() - 1; i++) {

            Point p1 = current.get(i);
            Point p2 = current.get(i + 1);

            g.drawLine(
                p1.x,
                p1.y,
                p2.x,
                p2.y
            );
        }
    }


    public List<Point> chakinAlgorithm(List<Point> points) {

        List<Point> result = new ArrayList<>();

        for (int i = 0; i < points.size() - 1; i++) {

            Point p = points.get(i);
            Point q = points.get(i + 1);

            // Q = 75% P + 25% Q
            Point r = new Point(
                (int)(0.75 * p.x + 0.25 * q.x),
                (int)(0.75 * p.y + 0.25 * q.y)
            );

            // R = 25% P + 75% Q
            Point s = new Point(
                (int)(0.25 * p.x + 0.75 * q.x),
                (int)(0.25 * p.y + 0.75 * q.y)
            );

            result.add(r);
            result.add(s);
        }

        return result;
    }
}