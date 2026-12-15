package BASE05.genericsE2E;

class Animal {
    public void walk() {
        System.out.println("walking .. . ");
    }
}

class Dog extends Animal {
    public void eat() {
        System.out.println("i can eat ");
    }
}

public class ObjectCasting {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.walk();
        Dog d1 = new Dog();
        d1.walk();
        // upcasting - no need to cast since it used the reference type as Dog 
        // at compile time it is decided which object we are using 

        Dog d = (Dog) a;
        d.eat();
      // downcasting - because dont know which animal object we are needing at compile time
        ((Dog) a).eat();
    }
}
