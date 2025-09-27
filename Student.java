import java.util.ArrayList;
import java.util.List;
public class Student extends Person {
    private List<String> courses;
    private List<Double> grades; // aligned with courses
    private double average;
    private String ciclo;
    public Student(String name, String email, int age, String ciclo) {
        super(name, email, age);
        this.courses = new ArrayList<>();
        this.grades = new ArrayList<>();
        this.average = 0.0;
        this.ciclo = ciclo;
    }
    public void addCourse(String course, double grade) {
        courses.add(course);
        grades.add(grade);
        recalculateAverage();
    }
    public void removeCourseByName(String courseName) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).equalsIgnoreCase(courseName)) {
                courses.remove(i);
                grades.remove(i);
                recalculateAverage();
                return;
            }
        }
    }
    public void setCourseAt(int index, String course) {
        if (index >= 0 && index < courses.size()) {
            courses.set(index, course);
        }
    }
    public void setGradeAt(int index, double grade) {
        if (index >= 0 && index < grades.size()) {
            grades.set(index, grade);
            recalculateAverage();
        }
    }
    public List<String> getCourses() { return courses; }
    public List<Double> getGrades() { return grades; }
    public double getAverage() { return average; }
    public String getCiclo() { return ciclo; }
    public void setCiclo(String ciclo) { this.ciclo = ciclo; }
    private void recalculateAverage() {
        if (grades.isEmpty()) {
            average = 0.0;
            return;
        }
        double sum = 0.0;
        for (Double g : grades) sum += g;
        average = sum / grades.size();
    }
    @Override
    public String toString() {
        return super.toString() + String.format(" | Ciclo: %s | Promedio: %.2f | Cursos: %s", ciclo, average, courses);
    }
}

