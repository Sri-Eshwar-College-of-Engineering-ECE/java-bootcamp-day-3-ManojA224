public class Student {
    String name;
    int rollNo;

    public void display() {
        System.out.println("Name : " + name);
        System.out.println("Roll No : " + rollNo);
    }

    public static void main(String[] args) {

        Student student1 = new Student();
        student1.name = "Raj";
        student1.rollNo = 101;

        Student student2 = new Student();
        student2.name = "Kumar";
        student2.rollNo = 102;

        student1.display();
        student2.display();
    }
}