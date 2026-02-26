package week06;
import java.util.Arrays;

class Person {
    String firstName;
    String lastName;
    String gender;

    public Person(String name, String surname, String gend) {
        firstName = name;
        lastName = surname;
        gender = gend;
    }

    // ----------------------------------
    // First Name getter/setter

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String name) {
        firstName = name;
    }

    // ----------------------------------
    // Last Name getter/setter

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String surname) {
        lastName = surname;
    }

    // ----------------------------------
    // Gender getter/setter

    public String getGender() {
        return gender;
    }

    public void setGender(String gend) {
        gender = gend;
    }

    // ----------------------------------
    // toString() method

    public String toString() {
        return "Name = " + firstName + "; Surname = " + lastName + "; Gender = " + gender + "!";
    }

    // ----------------------------------
    // equals(Person p) method

    public boolean equals(Person p) {
        return (firstName.equals(p.firstName) && lastName.equals(p.lastName) && gender.equals(p.gender));
    }
}

class Teacher extends Person {
    String department;
    String[] courses;

    public Teacher (String name, String surname, String gend, String dep, String[] lessons) {
        super(name, surname, gend);
        department = dep;
        courses = lessons;
    }

    // ----------------------------------
    // Department getter/setter

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String dep) {
        department = dep;
    }

    // ----------------------------------
    // Courses getter/setter

    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] lessons) {
        courses = lessons;
    }

    // ----------------------------------
    // toString method

    @Override
    public String toString() {
        return super.toString() + " Department: " + department + "; Courses (as an array): " + Arrays.toString(courses);
    }

    // ----------------------------------
    // equals() method

    public boolean equals(Teacher t) {
        return super.equals(t) && 
           department.equals(t.department) && 
           Arrays.equals(courses, t.courses);
    }

}

class Student extends Person {
    int studentid;

    public Student(String name, String surname, String gend, int id) {
        super(name, surname, gend);
        studentid = id;
    }

    // ----------------------------------
    // getter/setter

    public int getStudentId() {
        return studentid;
    }

    public void setStudentId(int id) {
        studentid = id;
    }

    // ----------------------------------
    // toString

    public String toString() {
        return super.toString() + " StudentID = " + studentid;
    }

    // -----------------------------------
    // equals

    public boolean equals(Student s) {
        return super.equals(s) && 
            studentid == s.studentid;
    }
}

class PhdStudent extends Student {
    String department;
    String[] courses;

    public PhdStudent(String name, String surname, String gend, int id, String dep, String[] lessons) {
        super(name, surname, gend, id);
        department = dep;
        courses = lessons;
    }

    // ----------------------------------
    // Department getter/setter

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String dep) {
        department = dep;
    }

    // ----------------------------------
    // Courses getter/setter

    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] lessons) {
        courses = lessons;
    }

     // ---------------------------------
     // toString

     public String toString() {
        return super.toString() + " Department: " + department + "; Courses (as an array): " + Arrays.toString(courses);
     }

     // ---------------------------------
     // equals

     public boolean equals(PhdStudent ps) {
        return super.equals(ps) &&
            department.equals(ps.department) &&
            courses.equals(ps.courses);
     }
}

public class ex8 {
    public static void main(String[] args) {

        // I was just testing, dont pay attention to this
        String[] classes = {"Howtokillbritish101", "HowtogetkilledbyAaronBurr202"};
        String[] classes2 = {"HowtokillAlexanderHamilton101", "HowtoWaitForIt202"};
        Teacher teacher = new Teacher("Alexander", "Hamilton", "Winner", "Treasury", classes);
        Teacher teacher2 = new Teacher("Aaron", "Burr", "Shooter", "Cours", classes2);
        System.out.println(teacher.toString());
        System.out.println(teacher.equals(teacher2));

        PhdStudent ph1 = new PhdStudent("hi", "hi" , "hi" , 0, "hi", classes2);
        PhdStudent ph2 = new PhdStudent("ho", "hi" , "hi" , 0, "hi", classes);
        PhdStudent ph3 = new PhdStudent("hi", "hi" , "hi" , 0, "hi", classes2);

        System.out.println(ph1.equals(ph2));
        System.out.println(ph1.equals(ph3));

    }
}
