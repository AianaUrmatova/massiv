package lab12.project;

public class Start {
    static void main() {
        BankAccount account = new BankAccount();
        account.login = "a";
        account.password = 23;
        Operations operations =new Operations();
        if (operations.login(account)){
            operations.menu(account);
        }
    }
}
