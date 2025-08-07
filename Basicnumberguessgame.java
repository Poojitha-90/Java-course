import java.util.Scanner;
class Basicnumberguessgame{
public static void main(String args[]){
int mynumber=(int)(Math.random()*100);
Scanner sc=new Scanner(System.in);
int usernumber=0;
do{
usernumber=sc.nextInt();
if(usernumber==mynumber){
System.out.println("Wooohhhhh you got the number");
break;
}
else if(usernumber>mynumber){
System.out.println("your number is too large");
}
else {
System.out.println("your number is too small");
}
}
while(mynumber>=0);
System.out.print("My number was:");
System.out.println(mynumber);
}
}

