package DAY6;

import java.util.Arrays;

public class Arrays1 {
/* 
 Declare an array
 Add values to the array
 find size of the array
 read single value from the array
 read multiple value from the array
 
 */
		
	public static void main(String[] args) {
	
		//1st approach to store the values to the array
		
		int[] a = new int[5]; //It is declaration //if u know the how many value u have to store and in future if u dont add extra value you can use this approach
		
		a[0]=10; //Assignment
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
			
		//System.out.println(a[4]); //read value from the array you have to give the index number
		
		//2nd approach to store the values to the array and you can use this approach if you are not sure about the number of value you can store in the array
		int b[]= {4,5,6,7,8};
		
		//find size of the array
		System.out.println(b.length); //it starts counting the length from 1 and not from 0
		
		//System.out.println(b[2]);
		
		//read multiple value from array using array to string
		
		System.out.println(Arrays.toString(a));
		
		//read multiple value from array using the for loop
		
		for (int i = 0; i <= b.length-1; i++) {
			System.out.println(b[i]);
		}
		
		
		//enhanced for loop, it is designed for the arrays and collection
	/*	for (int x : b) {
			System.out.println(x);
		} */
		
		
	}
	
	
}
