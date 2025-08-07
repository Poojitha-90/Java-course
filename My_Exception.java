public class My_Exception{
public static void mai(String args[]){
try{
int x=10;
if(x<20||x>100)throw new NumberRangeException();
}
catch(NumberRangeException e){
System.out.println(e);
}
}
}