package classobjects;

/**
 * Student
 */
public class Student { // creating a class

    int age=18; // attributes or feilds
    final int marks=45; //cant overide

    public static void main(String[] args) {
        Student stu1 = new Student();    // creating an object

        Student stu2 = new Student();
        stu2.age=25; //can modify or overide values
        System.out.println(stu1.age);
        System.out.println(stu2.age);
        System.out.println(stu1.marks);
    }
}