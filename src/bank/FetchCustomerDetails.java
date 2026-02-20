package bank;
import java.io.*;
public class FetchCustomerDetails {

	public static void main(String[] args) throws IOException{
		FileInputStream fis=new FileInputStream("C:\\Users\\2481848\\eclipse-workspace\\guidewire\\bank\\src\\bank\\cust.properties");
		int ch;
		while((ch=fis.read())!=-1)
		{
		System.out.print((char)ch);
		}
		fis.close();
		}
}

