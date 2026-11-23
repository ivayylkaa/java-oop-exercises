import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Student student = new Student("Gabi", 18);
        Student student2 = new Student("Ivan", 10);
        Student student3 = new Student("Jivko", 22);
        Student student4 = new Student("Rosi", 15);
        students.add(student);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        int adultCount = 0;

        for (Student s : students) {
            if (s.isAdult()) {
                adultCount++;
            }
        }

        System.out.println("Adults: " + adultCount);
        System.out.println("Oldest student: "+findOldest(students));

    }

    public static Student findOldest(ArrayList<Student> students) {
        if (students.isEmpty()){
            return null;
        }
      
        Student oldest=students.get(0);

        for(Student s:students){
            if(s.getAge()>oldest.getAge()){
                oldest=s;
            }
        }

      return oldest;

    }
}
