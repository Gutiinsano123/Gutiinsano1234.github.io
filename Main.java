import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Student> students = new ArrayList<>();
    private static List<Professor> professors = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int opt = readInt("Elija una opción: ");
            switch (opt) {
                case 1: registerStudent(); break;
                case 2: registerProfessor(); break;
                case 3: modifyStudentCourses(); break;
                case 4: modifyProfessorCourses(); break;
                case 5: deleteStudent(); break;
                case 6: deleteProfessor(); break;
                case 7: sortStudentsByAge(); break;
                case 8: sortProfessorsByAge(); break;
                case 9: searchPerson(); break;
                case 10: checkStudentEnrollmentForProfessor(); break;
                case 11: listAll(); break;
                case 0:
                    System.out.println("Saliendo...");
                    running = false;
                    break;
                default: System.out.println("Opción inválida"); break;
            }
            System.out.println();
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("- Gestión Profesores y Estudiantes -");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Registrar profesor");
        System.out.println("3. Modificar cursos de un estudiante");
        System.out.println("4. Modificar cursos de un profesor");
        System.out.println("5. Eliminar estudiante");
        System.out.println("6. Eliminar profesor");
        System.out.println("7. Ordenar estudiantes por edad (ascendente)");
        System.out.println("8. Ordenar profesores por edad (ascendente)");
        System.out.println("9. Buscar por correo (estudiante o profesor)");
        System.out.println("10. Verificar si estudiante está en curso dictado por profesor");
        System.out.println("11. Listar todos");
        System.out.println("0. Salir");
    }

    private static void registerStudent() {
        System.out.println("--- Registrar Estudiante ---");
        String name = readLine("Nombre: ");
        String email = readLine("Correo: ");
        int age = readInt("Edad: ");
        String ciclo = readLine("Ciclo: ");
        Student s = new Student(name, email, age, ciclo);

        int n = readInt("Cantidad de cursos matriculados: ");
        for (int i = 0; i < n; i++) {
            String course = readLine("  Curso " + (i+1) + ": ");
            double grade = readDouble("  Nota del curso (0-100): ");
            s.addCourse(course, grade);
        }
        students.add(s);
        System.out.println("Estudiante registrado: " + s);
    }

    private static void registerProfessor() {
        System.out.println("--- Registrar Profesor ---");
        String name = readLine("Nombre: ");
        String email = readLine("Correo: ");
        int age = readInt("Edad: ");
        double salary = readDouble("Salario: ");
        Professor p = new Professor(name, email, age, salary);

        int n = readInt("Cantidad de cursos que dicta: ");
        for (int i = 0; i < n; i++) {
            String course = readLine("  Curso " + (i+1) + ": ");
            p.addCourse(course);
        }
        professors.add(p);
        System.out.println("Profesor registrado: " + p);
    }

    private static void modifyStudentCourses() {
        System.out.println("--- Modificar cursos de estudiante ---");
        String email = readLine("Ingrese correo del estudiante: ");
        Student s = findStudentByEmail(email);
        if (s == null) { System.out.println("Estudiante no encontrado."); return; }

        System.out.println("Estudiante: " + s);
        System.out.println("1. Agregar curso");
        System.out.println("2. Eliminar curso por nombre");
        System.out.println("3. Modificar nota de un curso");
        int opt = readInt("Opción: ");
        if (opt == 1) {
            String course = readLine("Nombre del curso a agregar: ");
            double grade = readDouble("Nota del curso (0-100): ");
            s.addCourse(course, grade);
            System.out.println("Curso agregado.");
        } else if (opt == 2) {
            String course = readLine("Nombre del curso a eliminar: ");
            s.removeCourseByName(course);
            System.out.println("Si existía, el curso fue eliminado.");
        } else if (opt == 3) {
            System.out.println("Cursos actuales: " + s.getCourses());
            int idx = readInt("Índice del curso a modificar (0-based): ");
            if (idx >= 0 && idx < s.getCourses().size()) {
                String newName = readLine("Nuevo nombre del curso: ");
                double newGrade = readDouble("Nueva nota: ");
                s.setCourseAt(idx, newName);
                s.setGradeAt(idx, newGrade);
                System.out.println("Curso/nota modificados.");
            } else System.out.println("Índice inválido.");
        } else {
            System.out.println("Opción inválida.");
        }
        System.out.println("Estado actual del estudiante: " + s);
    }

    private static void modifyProfessorCourses() {
        System.out.println("--- Modificar cursos de profesor ---");
        String email = readLine("Ingrese correo del profesor: ");
        Professor p = findProfessorByEmail(email);
        if (p == null) { System.out.println("Profesor no encontrado."); return; }

        System.out.println("Profesor: " + p);
        System.out.println("1. Agregar curso");
        System.out.println("2. Eliminar curso por nombre");
        int opt = readInt("Opción: ");
        if (opt == 1) {
            String course = readLine("Nombre del curso a agregar: ");
            p.addCourse(course);
            System.out.println("Curso agregado.");
        } else if (opt == 2) {
            String course = readLine("Nombre del curso a eliminar: ");
            p.removeCourseByName(course);
            System.out.println("Si existía, el curso fue eliminado.");
        } else {
            System.out.println("Opción inválida.");
        }
        System.out.println("Estado actual del profesor: " + p);
    }

    private static void deleteStudent() {
        String email = readLine("Ingrese correo del estudiante a eliminar: ");
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getEmail().equalsIgnoreCase(email)) {
                students.remove(i);
                System.out.println("Estudiante eliminado.");
                return;
            }
        }
        System.out.println("Estudiante no encontrado.");
    }

    private static void deleteProfessor() {
        String email = readLine("Ingrese correo del profesor a eliminar: ");
        for (int i = 0; i < professors.size(); i++) {
            if (professors.get(i).getEmail().equalsIgnoreCase(email)) {
                professors.remove(i);
                System.out.println("Profesor eliminado.");
                return;
            }
        }
        System.out.println("Profesor no encontrado.");
    }

    private static void sortStudentsByAge() {
        // Bubble sort ascending by age
        for (int i = 0; i < students.size() - 1; i++) {
            for (int j = 0; j < students.size() - 1 - i; j++) {
                if (students.get(j).getAge() > students.get(j+1).getAge()) {
                    Student tmp = students.get(j);
                    students.set(j, students.get(j+1));
                    students.set(j+1, tmp);
                }
            }
        }
        System.out.println("Estudiantes ordenados por edad (asc):");
        for (Student s : students) System.out.println(s);
    }

    private static void sortProfessorsByAge() {
        // Simple selection sort ascending
        for (int i = 0; i < professors.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < professors.size(); j++) {
                if (professors.get(j).getAge() < professors.get(minIdx).getAge()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Professor tmp = professors.get(i);
                professors.set(i, professors.get(minIdx));
                professors.set(minIdx, tmp);
            }
        }
        System.out.println("Profesores ordenados por edad (asc):");
        for (Professor p : professors) System.out.println(p);
    }

    private static void searchPerson() {
        String email = readLine("Ingrese correo a buscar: ");
        Student s = findStudentByEmail(email);
        if (s != null) {
            System.out.println("Encontrado estudiante: " + s);
            return;
        }
        Professor p = findProfessorByEmail(email);
        if (p != null) {
            System.out.println("Encontrado profesor: " + p);
            return;
        }
        System.out.println("No se encontró ninguna persona con ese correo.");
    }

    private static Student findStudentByEmail(String email) {
        for (Student s : students) if (s.getEmail().equalsIgnoreCase(email)) return s;
        return null;
    }

    private static Professor findProfessorByEmail(String email) {
        for (Professor p : professors) if (p.getEmail().equalsIgnoreCase(email)) return p;
        return null;
    }

    private static void checkStudentEnrollmentForProfessor() {
        System.out.println("--- Verificar matrícula del estudiante en curso del profesor ---");
        String studentEmail = readLine("Correo del estudiante: ");
        String professorEmail = readLine("Correo del profesor: ");
        Student s = findStudentByEmail(studentEmail);
        Professor p = findProfessorByEmail(professorEmail);
        if (s == null) { System.out.println("Estudiante no encontrado."); return; }
        if (p == null) { System.out.println("Profesor no encontrado."); return; }

        List<String> sc = s.getCourses();
        List<String> pc = p.getCourses();
        List<String> common = new ArrayList<>();
        for (String courseS : sc) {
            for (String courseP : pc) {
                if (courseS.equalsIgnoreCase(courseP)) common.add(courseS);
            }
        }
        if (common.isEmpty()) {
            System.out.println("No hay coincidencia: el estudiante no está en ningún curso dictado por ese profesor.");
        } else {
            System.out.println("Coincidencias encontradas. Cursos comunes: " + common);
        }
    }

    private static void listAll() {
        System.out.println("---- Estudiantes ----");
        for (Student s : students) System.out.println(s);
        System.out.println("---- Profesores ----");
        for (Professor p : professors) System.out.println(p);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        String line = sc.nextLine();
        while (line.trim().isEmpty()) {
            System.out.print(prompt);
            line = sc.nextLine();
        }
        return line.trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                String ln = readLine(prompt);
                return Integer.parseInt(ln);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                String ln = readLine(prompt);
                return Double.parseDouble(ln);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número decimal.");
            }
        }
    }
}
