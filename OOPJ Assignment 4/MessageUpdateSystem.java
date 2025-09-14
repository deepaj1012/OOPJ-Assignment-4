class  MessageUpdateSystem{
public static void main(String args[]){
StringBuffer sb=new StringBuffer("Old Notice");
int start=sb.indexOf("Old");
int end=start+"Old".length();
StringBuffer sb1=sb.replace(start,end,"Updated");
System.out.println(sb1);
}
}