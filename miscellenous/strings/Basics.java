package miscellenous.strings;

public class Basics {
    public static void main(String[] args) {
        String str1  = "apple";  // will always allocates the space inside the string constant pool
        //   "The SCP(String constant pool) is a special region of the heap that holds one copy of each distinct string literal. Java can share these safely because strings are immutable."
    
        String str2 = new String("apple"); 
        // it is always allocate to the main heap memory the way normally object created

        // Therefore
        System.out.println(str1 == str2);  // false  -- as both has occupied different heap space
    
        // but if we use intern() it will, returns true ?
         /***
          * In Java, the String.intern() method returns a canonical reference to a string from the String Constant Pool (SCP).

                When you call str.intern(), the JVM checks the String Pool:

                If an identical string already exists in the pool, it returns the reference to that pooled string.

                If it does not exist in the pool, the JVM adds the string to the pool and returns the reference to it.

                How It Works in Memory
                String literals (like "Java") are automatically placed in the String Pool, whereas strings created with new String("Java") are allocated as new objects on the regular Heap. intern() lets you manually move or link a heap string to the pool.
                        */

        System.out.println(str1 == str2.intern());

        // but to compare the content inside the strings
        System.out.println(str1.equals(str2));


    }
    
}
