public class store{
public static void main(String[] args){
int sum=0;
int r=0;
int num=237;
while (num>=10){
r=num%10;
num=num/10;
sum=r+sum;
}
sum=sum+num;
System.out.println(sum);
if (sum%2==0){
System.out.println("this number is a special number");
}
else{
System.out.println("this is not a special number");
}
}
}
