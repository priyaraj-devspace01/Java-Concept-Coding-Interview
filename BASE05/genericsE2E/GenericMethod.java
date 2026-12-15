package BASE05.genericsE2E;

public class GenericMethod {
    public static void main(String[] args) {
         Integer i = printValue(101);
         System.out.println(i);
         // but if we make any mistake at runtime it will restrict
         // like wrong data 
         // wrong type choosing

         //* WRONG CASES :  */
         //Integer i2 = printValue("apple"); // compile-time error
         // String str = printValue(222); // same error


         // Pair
         
        returnV("apple", 100);
        // type inference - infer type based on what we assigned

    }


    // it basically print the value which we passed 
    // but the issue is it only works for int, so even though if we make it object we still have the same issue as object class before 

    // =====================================
    // public static void printValue(int x)
    // {
    //     System.out.println(x);
    // }

    // ---------------------------------------
// Syntax : access_modifier , <Type> Type_placeHolder method name(Type a)
    public static <T> T printValue(T data)
    {
        return data;
    }

    // similarly if we want one method to accept two different types and print them both 
    public static <T, V> void returnV(T data1, V data2)
    {
        //  data1 +data2;// as T AND V are unbounded type compiler can't assume + work on them 
        // it can be handled by bound types

        System.out.println(data1 + " : "+ data2);
    }


    
}
