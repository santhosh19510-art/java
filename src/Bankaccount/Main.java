package Bankaccount;

class Parent {

    public static void show() {
        System.out.println("Parent show");
    }

}

class Child extends Parent {

    public static void show() {
        System.out.println("Child show");
    }

}

public class Main {

    public static void main(String[] args) {

        Parent parent = new Child();

        parent.show();

        Child child = new Child();

        child.show();

    }

}