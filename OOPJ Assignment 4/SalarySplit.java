//import java.util.*;
class SalarySplit{
static void divide(int bonus,int employees){
	try{
double dristribution=bonus/employees;
//or
//throw new ArithmeticException();
}
catch(ArithmeticException e){
	System.out.println("Error: Division by zero not allowed ");
	//System.out.println(e.getMessage());
	//e.printStackTrace();
}
}
public static void main(String args[]){
divide(10000,0);
}
}