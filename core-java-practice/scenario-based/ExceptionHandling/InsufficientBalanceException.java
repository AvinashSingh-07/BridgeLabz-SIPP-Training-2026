package ExceptionSolutions;
    public class InsufficientBalanceException extends Exception{
        double Balance;
        double WithdrawAmount;


        public InsufficientBalanceException(double balance,double withdrawAmount){
            this.Balance=balance;
            this.WithdrawAmount=withdrawAmount;
        }
        public String getMessage(){
            return "Insufficient  Balance!\nBalance Amount:-"+Balance+"\nWithdraw Amount";
        }



}
