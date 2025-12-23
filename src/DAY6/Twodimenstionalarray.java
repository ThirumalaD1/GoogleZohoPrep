package DAY6;

import java.util.Iterator;

public class Twodimenstionalarray {

	/* 
	 Declare an two dimensional array
	 Add values to the array
	 find size of the array
	 read single value from the array
	 read multiple value from the array using for loop and enhanced for loop
	 
	 */
	public static void main(String[] args) {
		//1st approach declaration
		int[][] c = new int[3][3];
		
		c[0][0]=1;
		c[0][1]=2;
		c[0][2]=3;
		
		c[1][0]=4;
		c[1][1]=5;
		c[1][2]=6;
		
	//	System.out.println(c[0][2]);
		
		//2nd approach direct initialize without declaration
		int d[][]= {{1,2,3,4},{5,6,7},{8,9,10,11,12}};
		
	//	System.out.println(d[0][3]);
		
		//find size
	//	System.out.println(d[0].length); //4
		
		System.out.println(d.length);
		
		
		for (int i = 0; i <=d.length-1; i++) {
			for (int j = 0; j <= d[i].length-1; j++) {
				System.out.print(d[i][j]+" ");
			}
			System.out.println();
		}
		
		/*enhanced for loop
		for (int[] e : d) {
			for (int f : e) {
			System.out.println(f);
			}
		}*/
		
		
		
		
		
	}
	
}
