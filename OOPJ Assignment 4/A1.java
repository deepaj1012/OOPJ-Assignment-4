class BankAccount{
final int accountId;
BankAccount(int id){
accountId=id;
}
void display(){
System.out.println("Account Id= " +accountId+ " (cannot be changed)");
}
}
class A1{
public static void main(String args[]){
BankAccount acc=new BankAccount(101);
acc.display();
}
}