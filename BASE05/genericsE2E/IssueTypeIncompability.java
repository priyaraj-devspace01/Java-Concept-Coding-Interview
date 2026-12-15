package BASE05.genericsE2E;
class School
{
    public void show()
    {
        System.out.println("school class");
    }

   
}

class StateOne extends School 
{
    public void details()
    {
        System.out.println("vvm");
    }
}
public class IssueTypeIncompability {
    public static void main(String[] args) {
        // // upcasting 
        //  String s = "hello";
        //  Object obj = s;
        //  // since we are widening the smaller type to the bigger type no need for manual casting
        //  System.out.println(obj);



          School sch = new School();
          StateOne st = new StateOne();

          sch = st; 
        //   st = sch;
        //  //A compiler can't know at compile time which object sch holds at runtime. It could be a plain School or a StateOne. So it blocks every downcast without an explicit cast.

          st = (StateOne)sch;


        //   sch  = (StateOne)sch;   still we are assiging the converted object to the Parent reference where the details method is not there
      
          StateOne stt = (StateOne) sch;
          stt.details();
        



          // Similarly another example might be
          String s = "hello";
          Object oo = s;
          // upcasting - as assigning to the a larger size class object


        //   String c = oo;  
        // System.out.println(c); //error at compile time
          // downcasting because as compiler can't able to know what is the type of object of oo at run time might be , Integer, String or any other
          // so it blocks until the explicit cast hasn't made
          String c2 = (String)oo;
          System.out.println(c2);

          // but the issue is now is that
        //   even though we are typecasting for some incompatible types like Integer to string , can't be catched at the compile time but might cause issue at runtime
        /// example 
        Object o1 = 11;
        String s2 = (String) o1; // no compile time error 

        System.out.println(s2); // classCastException - can't cast to class java.lang.String (as Integer and String are incompatible )

        //* so to solve the issue of these kind of 
        // 1) manual casting 
        // 2) runtime error missing
        // 3) to mostly get the compile time checking 
        //  to save a lot of debugging which leads to less production bugs */



   /// we have generics came into picture : 
   /// 


         
    }
    
}
