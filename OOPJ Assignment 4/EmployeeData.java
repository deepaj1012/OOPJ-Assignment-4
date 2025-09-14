import java.util.*;
class EmployeeData{
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
System.out.print("Enter no. of employee");
int employee=sc.nextInt();
int salary[]={20000,50000,60000,70000,30000};
//int workinghrs = System.in.read();
//int index=System.in.read();
try{
	//int index=System.in.read();
	//Scanner s=new Scanner(System.in);
	System.out.print("enter index");
	int index=sc.nextInt();
int salary1=salary[index];
System.out.println("salary " +salary[index]);
//int index=System.in.read();
try{
	//Scanner p=new Scanner(System.in);
	System.out.print("working hrs of employee");
	int workinghrs=sc.nextInt();
int wage=salary1/workinghrs;
System.out.println("wage is "+wage);
}catch(ArithmeticException e){
	System.out.println("Division by zero");
}
}catch(ArrayIndexOutOfBoundsException e){
System.out.println("Invalid index");
}
}
}

