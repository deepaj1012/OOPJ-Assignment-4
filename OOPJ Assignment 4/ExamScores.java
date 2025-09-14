class ExamScores{
public static void main(String args[]){
int marks[] = {78,90,83,67,89};

try{
System.out.println(marks[5]);   //exception throws
//throw new ArrayIndexOutOfBoundsException();
}
catch(ArrayIndexOutOfBoundsException e){
	System.out.println("Invalid index accessed");
	//e.printStackTrace();
}
}
}