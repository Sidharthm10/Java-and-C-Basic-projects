import java.io.*;
import java.util.Scanner;
class Except
{
	public static void main(String[] args)
	{
		try
		{
			Scanner ip=new Scanner(System.in);
			System.out.println("Enter the string");
			String s1=ip.nextLine();
			int x=Integer.parseInt(s1);
			int n=10/x;
			int arr[]={1,2,3,4};
			System.out.println("The corresponding element in the array is: "+arr[n]);
			String s=null;
			char m=s.charAt(n);
			System.out.println(m);
		}
		catch(ArithmeticException e)
		{
			System.out.println("arithmetic exception occured");
		}
		catch(ArrayIndexOutOfBoundsException p)
		{
			System.out.println("array exception occured");
		}
		catch(NumberFormatException i)
		{
			System.out.println("form number exception occured");
		}
		catch(NullPointerException k)
		{
			System.out.println("null pointer exception occured");
		}
		finally
		{
			System.out.println("This block will also execute");
		}
	}
}