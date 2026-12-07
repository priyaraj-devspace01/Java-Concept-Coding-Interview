package base04.classesTypes.InnnerClasses;

class OuterClass {


    int a = 22;
    static int b = 32;

    static class InnerClass {
          public void print(OuterClass out )
          {
            System.out.println(b);
            // not able to access the member variable directly but via object reference it can
            System.out.println(out.a);
           
          }
    }

}
public class staticNestedClass {
    public static void main(String[] args) {
        // as the inner class is a static class where it acts as same as a static members of the class
        
            OuterClass.InnerClass inner = new OuterClass.InnerClass();
            // we can directly access via the className itself
            inner.print();
        
    }
    
}
