import java.util.*;
class AgeInput{
public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the age");
	String age=sc.nextLine(); //take i/p as string

try{
	int age1=Integer.parseInt(age); //string covert to int
	 System.out.println("Age is: " + age1);
//int age=System.in.read();  //take i/p from user read only one char
//String s= (String)age;

}
catch(Exception e){
	System.out.println("Invalid number format");
	
}
}
}