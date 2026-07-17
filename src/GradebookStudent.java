import java.util.ArrayList;

public class GradebookStudent {
    private int id;
    private String name;
    private ArrayList<GradeItem> grades = new ArrayList<>();

    public GradebookStudent(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public GradebookStudent(ArrayList<GradeItem> grades) {
        this.grades = grades;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<GradeItem> getGrades() {
        return grades;
    }

    
}