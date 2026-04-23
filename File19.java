/*Write a JAVA program to list all the files in a directory including the files present in all its subdirectories*/
import java.io.*;
public class File19
{
	public static void main(String args[])
	{
		File directory = new File("C:\\Java\\");
		listFiles(directory);
	}
	public static void listFiles(File directory)
	{
		File[] files = directory.listFiles();
		for(File file:files)
		{
			if(file.isFile())
			{
				System.out.println(file.getAbsolutePath());
			}
			else if(file.isDirectory())
			{
				listFiles(file);
			}
		}
	}
}
