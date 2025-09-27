import java.util.ArrayList;
import java.util.List;
public class Professor extends Person {
    private List<String> courses;
    private double salary;
    public Professor(String name, String email, int age, double salary) {
        super(name, email, age);
        this.salary = salary;
        this.courses = new ArrayList<>();
    }
    public void addCourse(String course) { courses.add(course); }
    public void removeCourseByName(String courseName) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).equalsIgnoreCase(courseName)) {
                courses.remove(i);
                return;
            }
        }
    }
    public List<String> getCourses() { return courses; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    @Override
    public String toString() {
        return super.toString() + String.format(" | Salario: %.2f | Cursos: %s", salary, courses);
    }
}
