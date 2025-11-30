import java.util.Scanner;
class palind
{
    public static void main(String args[])
    {
        Scanner ip=new Scanner(System.in);
        int i,flag=0;
       // System.out.println("Enter the string");
        String s1=args[0];
        int n=s1.length();
        for(i=0;i<n/2;i++)
        {
            if(s1.charAt(i)!=s1.charAt(n-i-1))
            {
                flag=1;
                break;
            }
        }
        if(flag==1)
            System.out.println("The "+s1+" is not a palindrome");
        else
            System.out.println("The "+s1+" is a palindrome");
    }    
}