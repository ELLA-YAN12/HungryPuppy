package hungryPuppy;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainScreen extends JPanel
        implements Runnable, MouseMotionListener {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private Racket racket;
    private Dog dog;
    private Bone[] bones;

    private int remainingBones;

    private boolean isWin = false;

    public MainScreen() {

        racket = new Racket();
        dog = new Dog();

        bones = new Bone[40];

        List<Point> positions = new ArrayList<>();

        int startX = Bone.WIDTH;
        int startY = Bone.HEIGHT;

        int gap = 12;

        int cols = (WIDTH - startX * 2) / (Bone.WIDTH + gap);
        int rows = (HEIGHT / 2) / (Bone.HEIGHT + gap);

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < cols; col++) {

                int px = startX + col * (Bone.WIDTH + gap);
                int py = startY + row * (Bone.HEIGHT + gap);

                positions.add(new Point(px, py));
            }
        }

        Collections.shuffle(positions);

        for (int i = 0; i < bones.length; i++) {

            Point p = positions.get(i);

            bones[i] = new Bone(p.x, p.y);
        }

        remainingBones = bones.length;

        addMouseMotionListener(this);

        new Thread(this).start();
    }

    @Override
    public void run() {

        while (true) {

            dog.move();

            if (racket.intersects(
                    dog.getX(),
                    dog.getY(),
                    dog.getWidth(),
                    dog.getHeight())) {

                dog.bounceY();
            }

            boolean hit = false;

            for (int i = 0; i < bones.length; i++) {

                if (hit) {
                    break;
                }

                if (bones[i].checkPainted()) {

                    if (bones[i].intersects(
                            dog.getX(),
                            dog.getY(),
                            dog.getWidth(),
                            dog.getHeight())) {

                        bones[i].delete();

                        remainingBones--;

                        dog.bounceY();

                        hit = true;
                    }
                }
            }

            if (remainingBones <= 0) {
                isWin = true;
            }

            repaint();

            if (isWin) {
                break;
            }

            try {
                Thread.sleep(16);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        racket.draw(g);

        dog.draw(g);

        for (int i = 0; i < bones.length; i++) {

            if (bones[i].checkPainted()) {
                bones[i].draw(g);
            }
        }

        if (isWin) {

            g.setColor(Color.YELLOW);

            g.setFont(new Font("SansSerif",
                    Font.BOLD, 48));

            g.drawString("You win!",
                    WIDTH / 2 - 120,
                    HEIGHT / 2);
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        racket.move(e.getX());
    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }
}