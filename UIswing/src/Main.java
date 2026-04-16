import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("BMI Kalkulator");

        frame.setContentPane(new BMI().getMainPanel());

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 700);
        frame.setVisible(true);
    }
}