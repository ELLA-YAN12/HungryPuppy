package hungryPuppy;
import javax.swing.JFrame;
public class MainProgram extends JFrame {
	public MainProgram() {
		setTitle("Hungry Puppy");
		setSize(MainScreen.WIDTH, MainScreen.HEIGHT);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		add(new MainScreen());
		setVisible(true);
		}
	public static void main(String[] args) {
        new MainProgram();
    }
}