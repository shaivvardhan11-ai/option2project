import java.util.ArrayList;
import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class GradebookManager {
    ArrayList<GradebookStudent> students = new ArrayList<>();

    public static void saveLog() {
        Scanner sc;

        GradebookStudent current = null;
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#"))
                continue;
            String[] parts = line.split(",");
            if (parts[0].equals("STUDENT")) {
                current = new GradebookStudent(Integer.parseInt(parts[1]), parts[2]);
                students.add(current);
            } else if (parts[0].equals("ITEM") && current != null) {
                current.addItem(new GradeItem(parts[2], Double.parseDouble(parts[3]),
                        Double.parseDouble(parts[4])));
            }
        }

    }
}
