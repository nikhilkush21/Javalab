//W.A.P. to create a class A and this class will contain one method display without parameter and without
//return value but this method will display a message class A. Create another class B and class B inherit the
//        property in a class A. Class B also contain one method called show and this method will not pass any parameter
//and will not return any value but show method will display a message class B. Class B also contain main method and from
//main method call all the methods of class B.

class A {
    void display() {
        System.out.println("This is class A");
    }
}
class B extends A {
    void show() {
        System.out.println("This is class B");
    }

    public static void main(String[] args) {
        B obj = new B();
        obj.display();
        obj.show();
    }
}