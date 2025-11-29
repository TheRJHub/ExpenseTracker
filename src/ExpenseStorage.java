import java.io.*;
import java.util.ArrayList;

public class ExpenseStorage {

    private static final String FILE_NAME = "expenses.txt";

    public static void save(ArrayList<Expense> expenses) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                bw.write(e.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Expense> load() {
        ArrayList<Expense> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(Expense.fromString(line));
            }
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }

        return list;
    }
}