public class Student { //class is a blueprint for creating objects
    private String name;
    private int age;
    private String major;

    public Student(String name, int age, String major) {//constructor is a special method that is used to create an object
        this.name = name;
        this.age = age;
        this.major = major;
    }

    @Override
    public String toString() { //toString is a method that is used to return a string representation of the object
        return "Name: " + name + ", Age: " + age + ", Major: " + major;
    }

    public static void main(String[] args) {
        Student student = new Student("John", 20, "Computer Science");
        System.out.println(student.toString());
    }
}
