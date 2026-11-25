package BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.packageA;




public class MainConstruction {

    public MainConstruction() { // CAN BE ACCESS FROM ANYWHERE
        System.out.println("This is a public constructor");
    }

    MainConstruction(int a) { // CAN BE ACCESS FROM SAME PACKAGE
        System.out.println("This is a default constructor");
    }

    protected MainConstruction(int a, int b) { // CAN BE ACCESS FROM SAME PACKAGE AND SUBCLASSES FROM OUTSIDE PACKAGES
        System.out.println("This is a protected constructor");
    }

    private MainConstruction(int a, int b, int c) { // CAN BE ACCESS FROM SAME CLASS ONLY
        System.out.println("This is a private constructor");
    }   public static void main(String[] args)
   {
    
    MainConstruction t1 = new MainConstruction(); // public constructor can be accessed from anywhere
    MainConstruction t2 = new MainConstruction(10); // default constructor can be accessed from same package
    MainConstruction t3 = new MainConstruction(10,20); // protected constructor can be accessed from same package and subclasses from outside packages
    //ToTest t4 = new ToTest(10,20,30); // private constructor can be accessed from same class only
   }
    
}
