

import java.awt.*;
import javax.swing.*;
/*
SOUFI Oussama
CHOUGUI Kheir eddine
*/
public class CircularProgressTest {
    private JProgressBar progress;
    private Timer timer;
    private int statistic;
    private int tas;

    public CircularProgressTest(int statistic, int tas) {
        this.statistic = statistic;
        this.tas = tas;
    }

    public JComponent makeUI() {
        progress = new JProgressBar();
        progress.setUI(new ProgressCircleUI());
        progress.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        progress.setStringPainted(true);
        progress.setFont(progress.getFont().deriveFont(24f));
        progress.setForeground(Color.ORANGE);

        timer = new Timer(50, e -> {
            int iv = Math.min(100, progress.getValue() + 1);
            progress.setValue(iv);
        });

        JPanel p = new JPanel();
        p.add(progress);
        System.out.println(statistic);
        System.out.println(tas);

        // Calculate the percentage when makeUI() is called
        try {
            double inputValue = ((double)statistic/tas) * 100;
            System.out.println(inputValue);
            if (inputValue >= 0 && inputValue <= 100) {
                progress.setValue(0);
                progress.setMaximum(100);
                progress.setStringPainted(true);
                timer.stop(); // Stop the timer if it's running
                progress.setValue((int) inputValue);
                
            } else {
                JOptionPane.showMessageDialog(p, "Please enter a number between 0 and 100");
            }
        } catch (ArithmeticException ex) {
            JOptionPane.showMessageDialog(p, "Division by zero is not allowed.");
        }

        return p;
    }
}
