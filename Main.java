import java.io.*;
import java.util.*;
public class Main {
	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		Quiz quiz = null;

		while(quiz == null) {
			System.out.print("Enter quiz name : ");
			String inputFile = s.nextLine();
			try {
				quiz = Quiz.loadQuiz(inputFile);
			} catch(IOException e) {
				System.out.println(e);
			}
		}

		int correct = 0;
		for(int i = 0; i < quiz.getCount(); i++) {

			System.out.printf("Prob %d: %s \n",(i + 1),quiz.get(i));
			int userAnswer = s.nextInt();

			if(userAnswer == quiz.get(i).getSolution()) {
				System.out.println("Correct!");
				correct++;
			} else {
				System.out.println("Incorrect. The correct answer was " + quiz.get(i).getSolution());
			}
		}
		System.out.printf("You got %d/%d correct.\n",correct,quiz.getCount());

	}
}