package ExceptionSolutions;
public class ATM {
    private  double Balance=10000;
    // private double amount;

    public void withdraw(double amount) throws Exception{
        if(amount>Balance)
            throw new InsufficientBalanceException(Balance,amount);
        Balance-=amount;
        System.out.println("withdrawl amount"+amount+"Balance amount"+Balance);
    }
    static void main(String[] args) {
        ATM m=new ATM();
        try{
            m.withdraw(9000);
        }
        catch (InsufficientBalanceException e)
        {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }

    }
}