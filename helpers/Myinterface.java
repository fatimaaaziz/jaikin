package helpers;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class Myinterface extends JFrame implements MouseListener, KeyListener {

    private class Point {
        int x;
        int y;

        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    JPanel c;
    final int width = 1000;
    final int hight = 1000;

    private List<Point> arrPoints;
    private List<Point> currentPoints;

    private int step = 0;
    private volatile boolean animation = false;
    private boolean enterPressed = false;

    public Myinterface() {
        super("Chaikin's Algorithm");

        c = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawPoints(g);
            }
        };

        arrPoints = new ArrayList<>();
        currentPoints = new ArrayList<>();

        c.setBackground(Color.black);
        c.addMouseListener(this);
        c.addKeyListener(this);
        c.setFocusable(true);

        add(c);

        setSize(width, hight);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);

        c.requestFocusInWindow();
    }

    public void mouseClicked(MouseEvent e) {
    }

    public void mouseExited(MouseEvent e) {
    }

    public void mouseEntered(MouseEvent e) {
    }

    public void mouseReleased(MouseEvent e) {
    }

    public void mousePressed(MouseEvent e) {
        if (SwingUtilities.isLeftMouseButton(e)) {
            if (animation) {
                return;
            }

            arrPoints.add(new Point(e.getX(), e.getY()));
            enterPressed = false;
            c.repaint();
            c.requestFocusInWindow();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }

        if (e.getKeyCode() == KeyEvent.VK_C) {
            animation = false;
            arrPoints.clear();
            enterPressed = false;
            step = 0;
            c.repaint();
        }

        if (e.getKeyCode() == KeyEvent.VK_ENTER) {
            // Edge Case: ماكاين حتى نقطة
            if (arrPoints.isEmpty()) {
                System.out.println("Draw points first!");
                return;
            }

            enterPressed = true;

            if (arrPoints.size() < 2) {
                animation = false;
                c.repaint();
                return;
            }
            if (arrPoints.size() == 2) {
                animation = true;
                c.repaint();
                return;
            }

            if (animation) {
                return;
            }

            animation = true;
            step = 0;

            new Thread(() -> {
                while (animation) {
                    step++;
                    if (step > 7)
                        step = 0;

                    List<Point> tempPoints = new ArrayList<>(arrPoints);
                    for (int i = 0; i < step; i++) {
                        tempPoints = chakinAlgorithm(tempPoints);
                    }
                    currentPoints = tempPoints;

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
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.yellow);
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        if (animation) {
            g2d.drawString("Step: " + step, 20, 30);
        } else if (enterPressed && arrPoints.size() > 2) {
            g2d.drawString("Step: 0 (Original)", 20, 30);
        }

        g2d.setColor(Color.red);
        for (Point p : arrPoints) {
            g2d.fillOval(p.x - 3, p.y - 3, 6, 6);
        }

        if (!enterPressed || arrPoints.size() < 2)
            return;

        g2d.setColor(Color.white);

        if (arrPoints.size() == 2) {
            Point p1 = arrPoints.get(0);
            Point p2 = arrPoints.get(1);
            g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
            return;
        }

        List<Point> drawList = animation ? currentPoints : arrPoints;

        for (int i = 0; i < drawList.size() - 1; i++) {
            Point p1 = drawList.get(i);
            Point p2 = drawList.get(i + 1);
            g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
}