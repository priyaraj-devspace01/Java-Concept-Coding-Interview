package BASE03.constructor.MainHandsOn;

/**
 * REMEMBER : 
 * Why does Java require super() to execute before the child constructor's remaining statements?

To initialize the parent part of the object before executing child initialization logic.

Because parent constructors are inherited by child classes.

Because Java does not allow multiple statements in constructors.

Check answerCorrect
The parent must be initialized before the child constructor continues.

Interview takeaway: this() and super() must be the first constructor statement because Java enforces constructor chaining before the remaining initialization statements.

Remember
Concept	Purpose
this()	Calls another constructor in the same class
super()	Calls the immediate parent constructor
Implicit super()	Calls the no-argument constructor of the immediate parent

Key point: Constructor chaining is not limited to abstract classes or your explicitly created parent-child classes. It exists throughout Java's class hierarchy.
 */

class Parent 
{
    int age;
    String name;

    

 
      Parent(int age)
      {
            this("Ajaya"); // calling the parameterized constructor of the same class with age and name parameters
            this.age = age;
            System.out.println("Parent age constructor called with age "+this.age+" years");
            
      }


      Parent(String name)
      {
            this.name = name;
            System.out.println("Parent name constructor constructor called");
            System.out.println("Parent name is "+this.name);
      }


}


class Child extends Parent
{
    int parentAge;
    String name;

    Child(int parentAge, String name)
    {
        this(parentAge); // calling the parameterized constructor of the same class with parentAge parameter
         // calling the parent constructor with parentAge parameter
        
        System.out.println("Child no-args constructor called for all finished");
    }



    Child(int age)
    {
        super(age); // calling the parent constructor with age parameter
        System.out.println("Child constructor called for age finshed ");
    }
}
public class ConstructorChaining {
    public static void main(String[] args) {
           new Child(10, "Ajaya");
        
    }
}