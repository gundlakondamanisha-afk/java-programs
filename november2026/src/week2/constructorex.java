package week2;

class bank{
    int amount;

    void deposit(int amount){
        this.amount=amount;
    }
    void checkBalance(){
        System.out.println(amount);
    }
}

public class constructorex {
    public static void main(String[] args) {

        bank obj=new bank();
        obj.deposit(1000);
        obj.checkBalance();

    }
}
