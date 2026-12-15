public class AccessModifiers {
    public static void main(String[]  args){
        BankAccount acc1 = new BankAccount();
        acc1.username = "Rishabh";
        //Will show an Error cause pwd variable is private.
        /*acc1.pwd = "123456";

         System.out.println("Old Password: " + acc1.pwd); */

        acc1.changePwd("123456");

       // System.out.println("Old Password: " + acc1.pwd);            // This will also show an error.

        BankAccount acc2 =  new BankAccount();
        acc2.username = "Nikita";
    }
}

class BankAccount{
    String username;
    private String pwd;

    void changePwd(String newPwd){
        pwd = newPwd;
    }
}
