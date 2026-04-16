import javax.swing.*;

public class BMI {

    private JTextField PoleWagi;
    private JTextField PoleWzrost;
    private JButton actionButton;
    private JLabel wynikLabel;
    private JPanel mainPanel;

    public BMI() {

        actionButton.addActionListener(e -> obliczBMI());
    }

    private void obliczBMI() {
        try {
            double weight = Double.parseDouble(PoleWagi.getText());
            double heightCm = Double.parseDouble(PoleWzrost.getText());

            double heightM = heightCm / 100.0;

            if (weight <= 0 || heightM <= 0) {
                wynikLabel.setText("Podaj poprawne wartości.");
                return;
            }

            double bmi = weight / (heightM * heightM);

            wynikLabel.setText(String.format("BMI: %.2f", bmi));

        } catch (NumberFormatException ex) {
            wynikLabel.setText("Błąd, wpisz liczby");
        }
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}