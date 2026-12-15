import java.util.*;


class Person{
    String name;
    void display(){
        System.out.println("Name: " + name);
    }
}

public class Student extends Person{
    public static void main(String[] args){
        Person p = new Person();
        //p.name = "Rathish";
        p.display();
        p.name = "Rathish";
        p.display();


    }

}