package access_modifiers_school;

public class Teacher {

    public static void main(String[] args) {

        Student s = new Student();

        s.name = "Ravi";       
        s.rollNumber = 101;    
        s.setMarks(85);       
        System.out.println("Grade: " + s.getGrade());
    }
}

