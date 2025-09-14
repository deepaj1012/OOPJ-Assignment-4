class NotificationUpdate {
public static void main(String args[]){
StringBuilder sb= new StringBuilder("Exam postponed");
int start=sb.indexOf("postponed"); //staring index of string
int end= start+"postponed".length(); //return lengthof string
sb.replace(start,end,"rescheduled"); //start index end index n new string
System.out.println(sb);
//System.out.println(start);
//System.out.println(end);

}
}