import java.util.Scanner;
public class Number{
public static void main(String[] args){
Scanner no = new Scanner(System.in);
System.out.println("Enter a number:");
int num=no.nextInt();
if(num>0){
System.out.println("the number is positive");
}
else if (num<0){
System.out.println("the number is negative");
}
else{
System.out.println("th enumber is zero");
}

}


}
