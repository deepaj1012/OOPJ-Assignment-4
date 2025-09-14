class  RemoveExtraText{
public static void main(String args[]){
StringBuilder sb=new StringBuilder("Please read-Do not disturb");
int start=sb.indexOf("-Do not disturb");
int end=start+ "-Do not disturb".length();
sb.delete(start,end);
System.out.println(sb);
}
}