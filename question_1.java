//1)Accept a number and check whether it is multiple of 5 and 11 or not

package practice_questions;

public class question_1 {
    public static void main(String[] args) {
		int n=5;
		if(n%5==0 && n%11==0) {
			System.out.println(" The Number is Multiple of 5 and 11");
		}else {
			System.out.println("The Number is Not Multiple of 5 and 11 ");
		}
	}
}
