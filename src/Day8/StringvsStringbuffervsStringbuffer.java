package Day8;

public class StringvsStringbuffervsStringbuffer {
	
	public static void main(String[] args) {
		
		String b1="Hello";
	System.out.println(b1.concat("JAVA"));
		
	System.out.println(b1); // concat will not impact the original value so the string is immutable
	
	
	StringBuffer b2=new StringBuffer("Hello");
	b2.append("ga"); // this will add the ga to the original value and update the original value
	System.out.println(b2); //Helloga
	
	StringBuilder b3=new StringBuilder("Mitta");
	b3.append("so"); //this will add the ga to the original value and update the original value
	System.out.println(b3); //Mittaso
	
	
	
	
		
		
	}
	
	
	

}
