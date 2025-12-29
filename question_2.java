//2) Accept a person's salary and apply tax:
//Salary < 50,000 = No Tax
//50,000 to 1,00,000 = 10% Tax
//Above 1,00,000 = 20% Tax

package practice_questions;

public class question_2 {
  public static void main(String[] args) {
	int salary = 60000;
	if(salary<=50000) {
		System.out.println("Salary of Person = " + salary + " :- No Tax");
	}else if(salary>=50000 && salary<=100000 ) {
		System.out.println("Salary of Person = " + salary + " :- 10% Tax");
	}else if(salary>=100000) {
		System.out.println("Salary of Person = " + salary + " :- 20% Tax");
	}else {
		System.out.println("salary Not Matched");
	}	
}
}
