package BASE03.constructor.MainHandsOn;


class Car 
{
    String name = "unknown";
    static int noOfGears = 0;
   // Constructor is a special block inside a class, with same name as class name
      // no return type and main job is to give the initial state of the objects being created for this class belonging to the same by intialize at the time of object creation.

      // type-1) no-args constructor when explicitly added instead of default constructor
      // otherwise java always have a no-args default constructor for every class
    Car()
    {
           System.out.println("car is not intialized");
    }

    Car(int noOfGears, String name)
    {
        this.noOfGears = noOfGears;
        this.name = name;
    }

    // type-2) parameterized constructor:
    Car(String name)
    {
        this(noOfGears, name);
        // this() method used to call the current class another constructor with same definition of their arugment
        this.name = name;
       
        // here, this.name refers to the current object name value, name is the parameter argument value passed during object creation
        // as here the parameter name and the class instance variable are same

        
    }

}
public class Class01ConstructorHandsOn {
    public static void main(String[] args) {
        Car car1 = new Car(); // calls the no-args constructor defined by user here

        // new used to create a heap memory for the object
        // Car() - constructor used to initialize the objects 

         Car car2 = new Car(4, "volkswagen");
         System.out.println(car2.noOfGears + " : " + car2.name);
        
        
    }
    
}
