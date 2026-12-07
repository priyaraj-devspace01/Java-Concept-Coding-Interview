package BASE03.constructor.MainHandsOn.constructorAccessSpecifiers.privateConstructorCheck.packageOne;

public class MainBank {
     private int mainBalance;
     private static MainBank instance = null;

     private MainBank(int mainBalance)
     {
        this.mainBalance = mainBalance;
        System.out.println("the main balance now initiated to " + mainBalance);
     }

     public static MainBank getInstance(int balance)
     {
           if (instance == null) {
                instance = new MainBank(balance);
           }
           return instance;
     }

     public int getMainBalance()
     {
           return mainBalance;
     }
     public void setMainBalance(int mainBalance)
     {
        this.mainBalance = mainBalance;
     }
    
}
