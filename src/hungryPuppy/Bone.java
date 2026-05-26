package hungryPuppy;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Bone {

    public static final int WIDTH = 40;
    public static final int HEIGHT = 16;

    private int x, y;

    private boolean isPainted;

    public Bone(int x, int y) {

        this.x = x;
        this.y = y;

        isPainted = true;
    }

    public void draw(Graphics g) {

        g.setColor(Color.WHITE);

        int knob = HEIGHT / 2;
        int barHeight = HEIGHT / 2;
        int barY = y + HEIGHT / 4;

        g.fillRoundRect(x, barY, WIDTH, barHeight, barHeight, barHeight);

        g.fillOval(x - knob / 2, y, knob, knob);
        g.fillOval(x - knob / 2, y + HEIGHT - knob, knob, knob);

        g.fillOval(x + WIDTH - knob / 2, y, knob, knob);
        g.fillOval(x + WIDTH - knob / 2, y + HEIGHT - knob, knob, knob);

        g.setColor(Color.WHITE);

        g.drawRoundRect(x, barY, WIDTH, barHeight, barHeight, barHeight);

        g.drawOval(x - knob / 2, y, knob, knob);
        g.drawOval(x - knob / 2, y + HEIGHT - knob, knob, knob);

        g.drawOval(x + WIDTH - knob / 2, y, knob, knob);
        g.drawOval(x + WIDTH - knob / 2, y + HEIGHT - knob, knob, knob);
    }

    public void delete() {
        isPainted = false;
    }

    public boolean checkPainted() {
        return isPainted;
    }

    public boolean intersects(int x, int y,
                              int width, int height) {

        Rectangle thisRect =
                new Rectangle(this.x, this.y,
                        WIDTH, HEIGHT);

        Rectangle targetRect =
                new Rectangle(x, y,
                        width, height);

        return thisRect.intersects(targetRect);
    }
}