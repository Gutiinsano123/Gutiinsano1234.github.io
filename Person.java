public class Person {
    protected String name;
    protected String email;
    protected int age;

    public Person(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setAge(int age) { this.age = age; }
    @Override
    public String toString() {
        return String.format("Nombre: %s | Email: %s | Edad: %d", name, email, age);
    }
}
