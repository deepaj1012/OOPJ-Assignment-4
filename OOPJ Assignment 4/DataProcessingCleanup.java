class  DataProcessingCleanup {
public static void main(String args[]){
try{
throw new Exception("Invalid Input");
}
catch(Exception e){
System.out.println("Exception occured : " +e.getMessage());
}
finally{
System.out.println("Data processing completed");
}
}
}