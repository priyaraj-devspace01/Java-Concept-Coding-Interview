package BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.privateConstructorCheck.packageTwo.branchBbsr;

import BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.privateConstructorCheck.packageOne.MainBank;

public class BranchManager  {
    public static void main(String[] args) {
        

        // MainBank m1 = new MainBank();
        // object creation can't be allowed here as there is only private constructor
      MainBank m1 = MainBank.getInstance(1000);
      MainBank m2 = MainBank.getInstance(5000);
      System.out.println("same object: " + (m1 == m2));
      System.out.println("balance: " + m1.getMainBalance());
       System.out.println("balance: " + m2.getMainBalance());
      m2.setMainBalance(5000);// just updatd the value of same object we have
      System.out.println("balance: " + m1.getMainBalance());

       
    }
    
}
