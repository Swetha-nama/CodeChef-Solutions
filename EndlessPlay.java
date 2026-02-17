import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		 Scanner sc = new Scanner(System.in);
        int X = sc.nextInt();
        int H = sc.nextInt();
        int totalHours = 24 * (X - 4) + H;
        System.out.println(totalHours);
        sc.close();

	}
}
