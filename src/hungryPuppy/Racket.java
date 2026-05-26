package hungryPuppy;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Racket {

    private int x, y;

    private final int WIDTH = 80;
    private final int HEIGHT = 12;

    public Racket() {
        x = MainScreen.WIDTH / 2 - WIDTH / 2;
        y = MainScreen.HEIGHT - 50;
    }

    public void draw(Graphics g) {
        // main paddle
        g.setColor(Color.WHITE);
        g.fillRoundRect(x, y, WIDTH, HEIGHT, 10, 10);

        // small shadow/detail
        g.setColor(new Color(200, 200, 200));
        g.drawRoundRect(x, y, WIDTH, HEIGHT, 10, 10);

        // center line detail
        g.setColor(new Color(150, 150, 150));
        g.drawLine(x + WIDTH / 2, y + 2, x + WIDTH / 2, y + HEIGHT - 2);
    }

    // ラケット移動
    public void move(int mouseX) {

        x = mouseX - WIDTH / 2;

        if (x < 0) {
            x = 0;
        }

        if (x > MainScreen.WIDTH - WIDTH) {
            x = MainScreen.WIDTH - WIDTH;
        }
    }

    // 当たり判定
    public boolean intersects(int bx, int by,
                              int bwidth, int bheight) {
        // Use the exact ball bounds rather than assuming a square size.
        // This matches the updated Ball sprite dimensions and avoids
        // inaccurate paddle collisions after the ball size changed.
        Rectangle racketRect =
            new Rectangle(x, y, WIDTH, HEIGHT);

        Rectangle ballRect =
            new Rectangle(bx, by,
                bwidth, bheight);

        return racketRect.intersects(ballRect);
    }
}