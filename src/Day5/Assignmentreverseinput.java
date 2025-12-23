package Day5;

import java.util.Scanner;

public class Assignmentreverseinput {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	int num = sc.nextInt();
	/* 1 st approach
	int rev=0;
	while(num>0) {
		rev=rev*10+num%10; //0*10+8=8 //8*10+7=87//87*10+6=876//876*10+5=8765 //8675*10+4=87654
		num=num/10; //4567 //456 //45 //4 //0
	}
	System.out.println(rev);
	*/
	/*2nd approach
	StringBuilder rev = new StringBuilder(String.valueOf(num));
	System.out.println(rev.reverse());
	*/
	//3rd approach
	StringBuffer sb = new StringBuffer();
	sb.append(num);
	System.out.println(sb.reverse());
	
}
}
