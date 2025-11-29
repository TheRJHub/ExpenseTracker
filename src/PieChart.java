import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PieChart extends JFrame {

    public PieChart(ArrayList<Expense> expenses) {
        setTitle("Expense Pie Chart");
        setSize(400, 400);
        setLocationRelativeTo(null);

        add(new ChartPanel(expenses));

        setVisible(true);
    }

    class ChartPanel extends JPanel {

        ArrayList<Expense> expenses;

        ChartPanel(ArrayList<Expense> expenses) {
            this.expenses = expenses;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
            if (total == 0) return;

            int[] angles = new int[4];
            double[] sums = new double[4];

            for (Expense e : expenses) {
                switch (e.getCategory()) {
                    case "Food" -> sums[0] += e.getAmount();
                    case "Travel" -> sums[1] += e.getAmount();
                    case "Shopping" -> sums[2] += e.getAmount();
                    case "Others" -> sums[3] += e.getAmount();
                }
            }

            for (int i = 0; i < 4; i++)
                angles[i] = (int) Math.round((sums[i] / total) * 360);

            int start = 0;
            Color[] colors = {Color.RED, Color.BLUE, Color.GREEN, Color.ORANGE};

            for (int i = 0; i < 4; i++) {
                g.setColor(colors[i]);
                g.fillArc(50, 50, 250, 250, start, angles[i]);
                start += angles[i];
            }
        }
    }
}