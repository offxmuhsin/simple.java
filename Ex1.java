import java.util.Scanner;
class Ex1
{
public static void main(String args[])
{
float cel,far;
Scanner S=new Scanner(System.in);
System.out.println("enter the temperature in celsius:");
cel=S.nextInt();
far=cel*9/5+32;
System.out.println("temp in farenheit:"+far);
}
}

