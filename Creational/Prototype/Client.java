package Creational.Prototype;

public class Client {
    public static void main(String[] args) {
        System.out.println("Prototype Design Pattern");
        
        Student s1 = new Student("Sravan", 22, "Aurora", "White");
        System.out.println(s1.getName());

        // clone the object from existing Student Object
        Student s2 = (Student) s1.cloneObj();
        System.out.println(s2);
        System.out.println(s1);

        //TODO: Optional we can also implement Registry for this 
    }
}
