package ExceptionalIMPS.protectedForFieldAcessRestriction.B;

import ExceptionalIMPS.protectedForFieldAcessRestriction.A.Person;



class Demo extends Person 
{
    public void show(Person p1)
    {
        // System.out.println(p1.profession);  // COMPILE ERROR
        // 1. profession is protected in Person (package A); Demo is in package B.
        // 2. Demo may access it only through a Demo (or subclass) reference.
        // 3. p1 is a Person reference, so access is denied even though Demo extends Person.
    }

    public void showBySubClass(Demo p2)
    {
        System.out.println((p2.profession));
        // 1. p2 is a Demo reference (the subclass type), so access is allowed.
        // 2. Rule: protected members in another package are reachable only via
        //    the subclass's own type (or its subclasses), never via the parent type.
    }
}

public class Job extends Person {

    public static void main(String[] args) {
        Demo d1 = new Demo();
        d1.showBySubClass(d1);
    }
}