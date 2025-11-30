import java.io.*;
class FcopyDemo
{
	public static void main(String[] args)
	{
		try
		{
			int vcount=0,ccount=0,lcount=1,x;
			String s=args[0];
			FileReader fin=new FileReader(s);
			FileWriter fout=new FileWriter("output.txt");
			while((x=fin.read())!=-1)
			{
				fout.write(x);
				ccount++;
				if(x=='A'||x=='E'||x=='I'||x=='O'||x=='U'||x=='a'||x=='e'||x=='i'||x=='o'||x=='u')
					vcount++;
				if(x=='\n')
					lcount++;
			}
			fin.close();
			fout.close();
			System.out.println("The total number of characters are: "+ccount);
			System.out.println("The total number of lines are: "+lcount);
			System.out.println("The total number of vowels are: "+vcount);	
		}
		catch(FileNotFoundException e)
		{
			System.out.println("file not exception occured");
		}
		catch(IOException a)
		{
			System.out.println("IO Exception occured");
		}
	
	}
}			
			
