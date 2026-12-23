import java.util.Scanner;
public class Year{
public static void main(String[] args){
Scanner obj= new Scanner(System.in);
System.out.println("Enter the year:");
int year=obj.nextInt();
if (year%400==0){
System.out.println("this is a leap year");
}
else if (year%4==0){
System.out.println("this year is a leap year");
}
else{
System.out.println("this is not a leap year");
} 
}
}
