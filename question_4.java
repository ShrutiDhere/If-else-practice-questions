//4) Accept a character and check if it is uppercase,lowercase,digit,
//or special character

package practice_questions;

public class question_4 {
  public static void main(String[] args) {
	char X = 8;
	if(X>='A' && X<='Z') {
		System.out.println("It is Uppercase Character = " + X );
	}else if(X>='a' && X<='z') {
		System.out.println("It is Lowercase character = " + X );
	}else if(X>=0 && X<= 9) {
		System.out.println("It is Digit Number = " + X );
	}else if(X=='@'|| X=='#'||X=='$'||X=='&'||X=='%') {
		System.out.println("It is Special Character ");
	}
	else {
		System.out.println("Default Input");
	}
	
}
}
