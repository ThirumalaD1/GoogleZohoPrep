package Day5;

public class Countofoddeven {
public static void main(String[] args) {
	int num=123456789;
	int odd=0;
	int even=0;
	int c;
	while (num>0) {
	c=num%10;
		if (c%2==0) {
			even++;
		}else {
		odd++;	
		}
		num=num/10;
	}
	System.out.println("odd: "+odd);
	System.out.println("even: "+even);
	
}
}
