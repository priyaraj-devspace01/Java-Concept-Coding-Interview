package base04.classesTypes.InnnerClasses.InnerClass;


class OuterClassOne 
{
    
    int age = 22;
    static String name = "raj";


    class InnerMemberClass {
        public void show()
        {
            // since it's a member class it's method can able to access both static and non-static member of parent
            System.out.println(age);
            System.out.println(name);

        }
    }
}
public class memberInnerClass {
    public static void main(String[] args) {
        // since it's a class member class to create the object we need the parent class object
          OuterClassOne outerOne = new OuterClassOne();
          OuterClassOne.InnerMemberClass inn = outerOne.new InnerMemberClass();
          inn.show();
    }
    
}
