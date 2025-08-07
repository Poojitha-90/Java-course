import java.util.Scanner;
class Defanging{
public static void main(String [] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter the IP Address:");
String address=sc.nextLine();
String defanged=defangIPaddr(address);
System.out.print(defanged);
}
public static String defangIPaddr(String address){
return address.replace(".","[.]");
}
}
