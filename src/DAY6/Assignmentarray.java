package DAY6;

public class Assignmentarray {

	public static void main(String[] args) {
		int b[]= {4,5,6,7,8};
		
		int sum=0;
		
		for (int i = 0; i < b.length; i++) {
			sum=sum+b[i];
		}
		
		//System.out.println(sum);
		
		int f[]= {1,2,3,4,5,6,7,8,9,10};
		int even;
		int odd;  
		for (int i = 0; i <= f.length-1; i++) {
			if (f[i]%2!=0) {
				System.out.println("even:"+(even=f[i]));
			
			}
		}

		
		
	}
	
	
	
	
	
	
	
}
