package BASE05.genericsE2E;


// suppose we want a generic class which can accept any type and print it's value

// class Box 
// {
//    Integer value;

//    Box(Integer value)
//    {
//       this.value = value;
//    }

//    public void setValue(Integer value)
//    {
//       this.value = value;
//    }
//    public Integer getValue()
//    {
//       return value;
//    }
// }

// but for each type we can't declare as much Box class 
// solution -2 ) we can use Object type instead of each individual type but still we will get issue while reading the values, classCastException 
// example:
// class Box 
// {
//    Object value;

//    Box(Object value)
//    {
//       this.value = value;
//    }

//    public void setValue(Object value)
//    {
//       this.value = value;
//    }
//    public Object getValue()
//    {
//       return value;
//    }
// }

// now solution- final) 
// we need something way typed than Object but generic at the same type 
 // so by the help of generic we can also specify our own type parameter and accordingly the type will be decided at the run time based on the type arguement we passed 


 class Box<T> 
 {
   T value;
   Box(T value)
   {
      this.value = value;
   }
   public T getValue()
   {
      return value;
   }

   public void setValue(T value)
   {
      this.value = value;
   }
 }
public class WhyGenericCame {
     public static void main(String[] args) {

      // Box box1 = new Box(111);
      // Box box2 = new Box("apple");
      // Box box3 = new Box(true);

     // reading :  
     //  but still we need to downcast because compiler doesn't knoe box1,2,3 are of which type at run time we are assigning the value 
      // Integer i = (Integer) box1.getValue();
      // String s = (String) box2.getValue();
      // Boolean b = (Boolean) box3.getValue();


      // but the main issue is that here we only able to handle because the type is definite since we can see it
      // so based on that we are type casting to the respective types 
       // but what if when the type comes from user input, data base response on api calling

       // if for box1 someone sends (String ) and we are casting it to Integer it will gives us runtime error surely which might pushed to the production
       // box3 = new Box("orange");

       // while reading we are casting it to wrong type
       //Integer i2 = (Integer) box3.getValue();
       //System.out.println(i2); // at run time it will give classCastException


       // to solve these kind of issues "Generics" concept cames into the picture


       // issues while using Object as universal : 
        /*
        1) Type information lossed while downcasting
        2) Wrong object can be inserted
        3) Manaul casting necessary while reading
        4) most of the errors shifted to run time .  */


        //*
        // Generic now came to the picture : finally  */
      //   Box gbox = new Box(222);
        // if we didn't specifying the type during compilation 
        // we still have the same issue as java treating it as Object reference only
         // Integer ans = gbox.getValue();
         

         // so either down cast which also have the same issue 
      //   Integer ans = (Integer) gbox.getValue();

        // or use the generic type syntax :

      //   Box<Integer> gbox2 = new Box<Integer> (22); 
                                  // | here declaring Integer is unnecessary since it deciding the type from reference type
        Box<Integer> gbox2 = new Box<>(22);
        // and now we are ensuring during compilation gbox2 only can be of Integer type and we can't assign any other type to it
      //   Box<Integer> gbox3 = new Box<>("apple"); // can't infer types issue at compile time



      // and now it blocks the explicit casting for different types at compile time

      //   String str = (String) gbox2.getValue(); // since (Integer) and (String) are ancestos classes


      
         // no need to downcast during reading now- onwards
         System.out.println(gbox2.getValue());



        




         
     }

    
}
