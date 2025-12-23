package DAY6part2;

public class NumberofEvenOddnumbers {
public static void main(String[] args) {
	
	int odd=0;
	int even=0;
	
	int[]f= {1,2,3,4,5,6,7,8,9};
	
	for (int i = 0; i <=f.length-1; i++) {
		
		if (f[i]%2==0) {
			even++;
		}else {
			odd++;
		}
		
	}
	
	System.out.println(odd);
	System.out.println(even);
}
}
