class Student{
	String name;
Student(String name){
this.name=name;
}
@Override
protected void finalize(){
System.out.println("Student object for " +name+ " is being garbage collected");
} 
}
class StudentObjectCleanup{

public static void main(String args[]){
Student s=new Student("Amit");
s=null;
System.gc();
}
}
