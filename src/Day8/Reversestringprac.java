package Day8;

public class Reversestringprac {

	public static void main(String[] args) {
		
		//1st way
		String n="Thirumala";
		String rev = "";
		
		for (int i = n.length()-1; i >=0; i--) {
			rev=rev+n.charAt(i);
			
		}
		
		System.out.println(rev);
		
		//2nd
		
		//2nd way by converting into char array
		
		char[] n1 = n.toCharArray();
		for (int i = n1.length-1; i >=0; i--) {
			System.out.print(n1[i]);
		}
		System.out.println();
		//3rd way using string builder
		StringBuilder n2 = new StringBuilder(n);
		System.out.println(n2.reverse());
		
		StringBuffer n3 = new StringBuffer(n);
		System.out.println(n3.reverse());
		
		
		
		
		
	}
	
	
	
}
