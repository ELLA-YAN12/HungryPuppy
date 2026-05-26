package hungryPuppy;

import java.awt.Color;
import java.awt.Graphics;

public class Dog {

    public static final int WIDTH = 40;
    public static final int HEIGHT = 34;

    private int x, y;
    private int vx = 2;
    private int vy = -2;

    public Dog() {
        x = (MainScreen.WIDTH - WIDTH) / 2;
        y = MainScreen.HEIGHT * 2 / 3;
    }

    public void draw(Graphics g) {

        g.setColor(new Color(210, 160, 110));
        g.fillOval(x + 10, y + 10, 26, 16);

        g.setColor(new Color(235, 210, 180));
        g.fillOval(x + 8, y + 14, 12, 10);

        g.setColor(new Color(210, 160, 110));
        g.fillOval(x, y + 2, 18, 18);

        g.setColor(new Color(145, 95, 55));
        g.fillOval(x - 3, y + 4, 7, 12);
        g.fillOval(x + 14, y + 4, 7, 12);

        g.setColor(new Color(235, 210, 180));
        g.fillOval(x + 9, y + 10, 8, 6);

        g.setColor(Color.BLACK);
        g.fillOval(x + 5, y + 8, 2, 2);
        g.fillOval(x + 11, y + 8, 2, 2);

        g.drawLine(x + 4, y + 6, x + 6, y + 5);
        g.drawLine(x + 11, y + 5, x + 13, y + 6);

        g.fillOval(x + 13, y + 11, 3, 2);

        g.drawArc(x + 10, y + 11, 5, 5, 200, 140);

        g.setColor(new Color(210, 160, 110));
        g.fillRect(x + 14, y + 22, 4, 10);
        g.fillRect(x + 22, y + 22, 4, 10);

        g.fillRect(x + 30, y + 20, 4, 12);
        g.fillRect(x + 34, y + 19, 4, 11);

        g.setColor(new Color(235, 210, 180));
        g.fillOval(x + 13, y + 30, 6, 4);
        g.fillOval(x + 21, y + 30, 6, 4);
        g.fillOval(x + 29, y + 30, 6, 4);
        g.fillOval(x + 33, y + 29, 6, 4);

        g.setColor(new Color(145, 95, 55));
        g.drawArc(x + 32, y + 2, 14, 18, 40, 180);
        g.drawArc(x + 33, y + 3, 12, 16, 40, 180);
    }

    public void move() {
        x += vx;
        y += vy;

        if (x <= 0 || x >= MainScreen.WIDTH - WIDTH) {
            bounceX();
        }

        if (y <= 0) {
            bounceY();
        }
    }

    public void bounceX() {
        vx = -vx;
    }

    public void bounceY() {
        vy = -vy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }
}