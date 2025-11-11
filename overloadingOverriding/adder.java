// WAP to create a class adder and this class will contain two methods which name is add.
// The first add method will pass two parameter of int data type and will not return any data value
// but this method will print the addition of two numbers which are passes as a parameter.
// The second add method will pass three parameters of int datatype and will not return any value
// but this method will print the addition of three numbers which are passed as a parameter .
// Class adder also contain main method and from main method we will call all the methods of class adder.


package JAVALAB.overloadingOverriding;

public class adder {
    void add(int a, int b) {
        int sum = a + b;
        System.out.println("Addition of two numbers: " + sum);
    }
    void add(int a, int b, int c) {
        int sum = a + b + c;
        System.out.println("Addition of three numbers: " + sum);
    }
    public static void main(String[] args) {
        adder obj = new adder();
        obj.add(5, 10);
        obj.add(5, 10, 15);
    }
}

