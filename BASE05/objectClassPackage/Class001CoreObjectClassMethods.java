package BASE05.objectClassPackage;

import java.util.Objects;

class Student implements Cloneable {

    int age;
    int roll;
    String name;

    Student(int age, int roll, String name) {
        this.age = age;
        this.roll = roll;
        this.name = name;
    }

    // we can override the toString()
    @Override
    public String toString() {
        return "age: " + age + "\n" + "roll : " + roll + "\n" + "name: " + name + "\n";
    }

    // we can also override the equals() method of the object class
    @Override
    public boolean equals(Object obj) {

        // if both object reference are same
        if (obj == this) {
            return true; // no need to check further 
        }

        // null comparison handling
        if (obj == null) {
            return false;
        }

        // different class object passing issue causing classcastexception
        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Student s = (Student) obj;
        return (this.name.equals(s.name) && this.age == s.age && this.roll == s.roll);

    }
        // -------------------------------------
        // let's provide our own hashCode implementation as we overriden the equals methods
        /*
        where we need to ensure that if two object are equals their hashes must be equals  */
        @Override
        public int hashCode()
        {
            // we can use the prime numbers to make the number to unique to be matches 
        //   int result = 17;
        //   result*= 17+age;
        //   result*= 31 + roll;
        // //   result*= 33 + name.hashCode(); // since string also provides the implementation of hashCode\

        // // for null string value we can handle it
        // result*= 33 + ((name==null)? 0:name.hashCode());
        //   return result;

        /** 
         * instead of giving our own implementation java provides it's own implementation for hashCode() inside the Objects
         * 
         */

        return Objects.hash(name, age, roll);
        }



        ////   clone( ) method
        @Override
       protected Object clone() throws CloneNotSupportedException
       {
            return super.clone();
       }
    

}

public class Class001CoreObjectClassMethods {

    public static void main(String[] args) throws CloneNotSupportedException {

        // Object class is the parent class of any class in java inside the java.lang package so we need not to declare it
        /*
         Core methods :
         1) toString()- returns the string form of any object */
        Student strd1 = new Student(11, 01, "nihal");
        //  System.out.println(strd1.toString());
        System.out.println(strd1); // we dont even need to call the toString() explicitly.

        //2) equals() - compare two objects and returns true or false
        Student std2 = new Student(23, 2, "aman");
        Student std3 = new Student(23, 2, "aman");
        System.out.println(std2.equals(std3));
        // even though it will be resulting us to be true but since it's not string class equals() it's the Object class equals method
        //  which compares the references not the contents same like ==, therefore it will return us false

        // but if we want our custom implementation we can give our own implementation
        System.out.println("After equals override : ");

        System.out.println(std2.equals(std3));

        // exception cases need to handled : 
        // if user passes the null object for equals comparision
        Student s3 = null;
        System.out.println(std2.equals(s3)); //nullPointerException ---  if not handled

        Integer i = 11;
        System.out.println(std2.equals(i));  // it will give exception (classCastException) if not handled

        Student std4 = std2;
        System.out.println(std2.equals(std4));// if both are same 



        // --------------------------------------------------------------------------

        // 03) hashCode
        //   -- returns an integer of an object
         // -> hexadecimal format


        // System.out.println(std2.hashCode() == std3.hashCode()); // false as we didn't handled by overriding
        System.out.println(std2.hashCode() == std3.hashCode());


        // --------------------------------------------------------
        //04) getClass()- returns the runtime classname of the object
        System.out.println(std2.getClass().getName());

        // ---------------------------------------------------------
        // 05) instanceOf() -check whether running object is a instance of a class or not
        System.out.println(std2 instanceof Object);  // true
        System.out.println(std3 instanceof Student);  // false


        // 06) clone() - provides the shallow copy of the object
         // but make sure the class must be implementing the clonable interface 
          // since it will also throws the cloneNotSupportedException  
       
           Student std5  = (Student)std2.clone(); // gives us a shallow copy 
           System.out.println(std5);
        

    }

}
