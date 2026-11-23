public class Main {
    public static void main(String[] args) {
    Student student=new Student("Gabi",18);
    Student student2=new Student("Ivan", -5);

    //System.out.println(student.name); throws error because name is private

    System.out.println(student);
    System.out.println(student2);
    }
}
