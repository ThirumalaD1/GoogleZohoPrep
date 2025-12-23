package Day8;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MutablevsImmutable {

	public static void main(String[] args) {
		String m1[]= {"a","c","b"};
		String[] m2=m1;
	System.out.println(Arrays.toString(m1));
	Arrays.sort(m1);
		System.out.println(Arrays.toString(m1));
		System.out.println(Arrays.toString(m2));
	
		
		
	}
	
	
	
	
	
	
	
}
