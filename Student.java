public class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

        if (age <= 0) {
           throw new IllegalArgumentException("Invalid age");
        } else {
            this.age = age;
        }

    }

    @Override
    public String toString() {
        return "Name is " + name + " age is " + age;
    }


    public boolean isAdult() {
        return age >= 18;
    }

    public void birthday() {
        age++;
    }
}
