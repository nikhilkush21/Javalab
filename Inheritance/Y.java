//WAP to create a class X and class X will contain one method display without parameter and without written value but
//this method will display a message class X . Create another class Y and class Y and class Y inherit the property of class X .
//Class Y is also contain one method show without parameter and without return values but this method  will print a message
//class Y . Create another class Z and this class will inherit the property of class Y and class Z will contain one
//        method print but print method will not return any value and will not pass any method .Print method of class
//Z will print the message class Z .Class Z also contain main method and in this main method call all the methods of class Z
class X {
    void display() {
        System.out.println("This is class X");
    }
}
class Y extends X {
    void show() {
        System.out.println("This is class Y");
    }
}   
class Z extends Y {
    void print() {
        System.out.println("This is class Z");
    }

    public static void main(String[] args) {
        Z obj = new Z();
        obj.display();
        obj.show();
        obj.print();
    }
}
