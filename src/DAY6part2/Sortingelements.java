package DAY6part2;

import java.util.Arrays;

public class Sortingelements {
public static void main(String[] args) {
	
	int a[]= {1,5,3,2,4,7};
	
	System.out.println("before sort"+Arrays.toString(a));
	Arrays.sort(a);
	System.out.println("After sort"+Arrays.toString(a));
	
	String b[]= {"D","B","C","A"};
	System.out.println("before sort"+Arrays.toString(b));
	Arrays.sort(b);
	System.out.println("After sort"+Arrays.toString(b));
}
}
