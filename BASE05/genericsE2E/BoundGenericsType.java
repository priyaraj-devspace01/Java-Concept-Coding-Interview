package BASE05.genericsE2E;


// suppose we want a generic class which can only be work with Numeric value
// because as of now eveyrthing is unbounder means it accepting anything

class CalculateNumeric 
{
    public <T extends Number> double getDoubleValue(T val)
    {
        return val.doubleValue();

        // each numeric object have this method
    } 
}

// -----------------------------------------------------

// we can also be bounded not only to classes but also with interfaces also 
class Animal 
{
    public void show()
    {
        System.out.println("showing animal ");
    } 
}

interface swimmable {
      void swim();
}

// but out of both only fish is a swimmable class 
class Dog extends Animal 
{

}
class Fish extends Animal implements swimmable
{
    @Override
    public void swim()
    {
        System.out.println("Fish it swimming... ");
        
    }

}
// so if we bound a class with animal only can be accepted which can Animal or sub-class of animal and only if swimmable .

class SwimmableAnimal<T extends Animal & swimmable>
{
      public void swimCurrently()
      {
        System.out.println("swimming started ");
      }
}

public class BoundGenericsType {
    public static void main(String[] args) {
        CalculateNumeric i = new CalculateNumeric();


        System.out.println(i.getDoubleValue(101));
        System.out.println(i.getDoubleValue(22.4f));
        // System.out.println(i.getDoubleValue("apple")); // not applicable for String 
        // and also it blocks the other incompatible type to be assigned

        SwimmableAnimal<Fish> animalSwim = new SwimmableAnimal<>();  // works
        // SwimmableAnimal<Animal> animalParent = new SwimmableAnimal<>(); // false
        // SwimmableAnimal<Dog> landAnimal  = new SwimmableAnimal<>(); // false
        animalSwim.swimCurrently();
        
        
    }
    
}
