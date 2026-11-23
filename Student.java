public class Student {
    String name;
    int age;


    // Защо не е static: static значи "принадлежи на класа, не на обект". 
    // name и age са различни за всеки студент. 
    // Статичният метод не знае за кой студент става дума, затова не може да ги прочете.

   String getInfo(){
        return "Name is "+name+" age is "+age;
    }

    boolean isAdult(){
     return age>=18;
    }

    void birthday(){
         age++;
    }
}
