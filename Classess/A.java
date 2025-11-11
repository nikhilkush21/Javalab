/*
WAP to create a  class A .This class will contain one instance variable x with value 20.
This class also contain one static variable then after this class also contain main method and
main method contain one local variable z with value 68.97 . Print the variable x , y and z in main functions.
*/

package JAVALAB.Classess;

public class A{
    int x = 20;
    static int y ;

    public static void main(String[] args) {
        double z = 68.97;
        A obj = new A();
        System.out.println(obj.x);        
        System.out.println(y);
        System.out.println(z);
    }
}
/*
 what is instance variable
 An instance variable is a type of variable that is defined within a class but outside of any method,
 constructor, or block. Each instance of the class has its own copy of the instance variable,
 meaning that the value of the instance variable can differ between different instances (objects) of the class.
 Instance variables are used to store the state or attributes of an object.

 how to create object of class in java?
 To create an object of a class in Java, you use the "new" keyword followed by the class constructor
 syntax :  ClassName objectName(reference variable ) = new ClassName();
*/