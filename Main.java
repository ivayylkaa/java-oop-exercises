public class Main {
    public static void main(String[] args) {
    Student student=new Student();
    Student student2=new Student();
    Student student3=new Student();

    student3.name="Georgi";
    student3.age=15;
    student2.name="Ivana";
    student2.age=20;
    student.name="Gabi";
    student.age=18;
   
    student3.birthday();
    student3.birthday();
    student3.birthday();

    System.out.println(student3.getInfo());
    System.out.println(student3.isAdult());
    }
}
