// Multi Level Class
// Grandparent  ->  Parent  -> Children

package OOPS.Inheritances;

class College {
    String collegeName;
}

class Teacher extends College {
    String name;
}

class Student extends Teacher {
    String course;
}

public class MultiLevel {
    public static void main(String[] args) {
       Student s1 = new Student();
       
       s1.collegeName = "NKACSC";
       s1.name = "Sach";
       s1.course = "BCA";

       IO.print(s1.collegeName + "  " + s1.name + "  " + s1.course);
    }
}
