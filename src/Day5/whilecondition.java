package Day5;

public class whilecondition {

/*To perform the while condition we need three things, initialization, condition, incrementation
	To repeat the same statement we use the while loop statement also to reuse the code*/
	public static void main(String[] args) {
		int i=1; //initialization
		
		// Print 1 to 10
	
		while(i<=10) {
			System.out.println(i);
			i++;
		}
		  
		
		/* print the even num 
		int i=2;
		while(i<=10) {
			
				System.out.println(i);	
				i+=2;
			
		} */
		
		/* print the even num from 1 to 10
		int i=1;
		while (i<=10) {
			if (i%2==0) {
				System.out.println(i);
			}
			i++;
		}
		*/
		
		/*print 10 to 1
		
		int i =10;
		
		while (i>=1) {
			System.out.println(i);
			i--;
		}
		*/
		/* print 10 to 1  but this is not the ideal way because it also will not stop and print negative value
		int i=10;
		while (i<=10) {
			System.out.println(i);
			i--;
		} */
		
		
	}
	
	
	
	
	
	
}
