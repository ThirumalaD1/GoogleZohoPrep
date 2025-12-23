package DAY6part2;

public class Findnumberoftimessamenumpresentinarray {
	
	public static void main(String[] args) {
		int h[]= {1,2,3,4,5,4,7,4};
		int num=4;
		int reptcount=0;
		for (int i = 0; i <= h.length-1; i++) {
		
			if (num==h[i]) {
			reptcount++;	
			}
			
			
		}
		
		System.out.println(reptcount);
		
		
	}
	
	

}
