/**
 * 
 * write a java program to find the given number neon or not
 * 9*9=81
 * 8+1=9
 */
package NeonNumber;

public class NeonNumber {
	public void getNumber(int num) {
		int square=num*num;
		int sum=0;
		while(square>0) {
			int rem=square%10;
			sum=sum+rem;
			square /=10;
			
		}
		System.out.println(sum==num);
	}
	

	public static void main(String[] args) {
		NeonNumber obj=new NeonNumber();
		obj.getNumber(9);
		

	}

}
