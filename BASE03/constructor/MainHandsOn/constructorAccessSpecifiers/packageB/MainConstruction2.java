package BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.packageB;

import BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.packageA.MainConstruction;

public class MainConstruction2 extends MainConstruction {
    public MainConstruction2(int a, int b) {
        super(a, b);
    }

    public static void main(String[] args)
    {
            // MainConstruction m1 = new MainConstruction(11,12);
            // Protected constructor can't be called with new from another package.
            // Outside the package it is reachable only through:
            // 1. super(...) in a subclass constructor (as done here)
            // 2. an anonymous subclass: new MainConstruction(11,12) { };

            MainConstruction2 m2 = new MainConstruction2(22,22);
            MainConstruction m3 = new MainConstruction(11,12) { };

            /***
             * Comment text - new MainConstruction(11,12) { }; is the second legal way to reach the protected constructor from packageB.
                What happens - the { } creates a nameless subclass of MainConstruction. The compiler generates it, and its constructor calls super(11,12).
                Why it's allowed - the super(...) call is made from inside a subclass, so protected access is legal.
                Without { } - new MainConstruction(11,12); fails. It's a plain parent new from another package.
                Only the braces differ - the single { } turns a blocked call into a legal one.
                Real line - MainConstruction m3 = new MainConstruction(11,12) { }; runs and prints This is a protected constructor.
             */


    }

}
