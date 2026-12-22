
package myPackage;

public class Student {

    private int studentId;
    private String fullName;
    private String email;
    private int age;
    private String course;

    public Student(String fullName, String email, int age, String course) {
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }

 
    public Student(int studentId, String fullName, String email, int age, String course) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }
}
