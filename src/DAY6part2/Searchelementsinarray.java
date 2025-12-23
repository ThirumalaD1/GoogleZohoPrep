package DAY6part2;

public class Searchelementsinarray {
public static void main(String[] args) {
	int[]g= {1,2,3,4,5,6,7};
	int num=5;
	boolean found=false;
	for (int i = 0; i <= g.length-1; i++) {
		if (num==g[i]) {
			found=true;
			break;
		}
	}
	
	if (found==true) {
		System.out.println("Element found");
	}else {
		System.out.println("Element not found");
	}
	
}
}
