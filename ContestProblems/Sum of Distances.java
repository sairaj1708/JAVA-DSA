import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		if (sc.hasNextInt()) {
			int t = sc.nextInt();
			while (t-- > 0) {
				long a = sc.nextLong();
				long b = sc.nextLong();
				long d = sc.nextLong();
				
				long dist = Math.abs(a - b);
				
				if (d < dist) {
					System.out.println(0);
				} else if (d == dist) {
					System.out.println(dist + 1);
				} else {
					if ((d - dist) % 2 == 0) {
						System.out.println(2);
					} else {
						System.out.println(0);
					}
				}
			}
		}
		sc.close();
	}
}
