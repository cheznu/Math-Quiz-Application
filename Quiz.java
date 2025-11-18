import java.util.Scanner;
import java.io.*;
public class Quiz{
    private Problem[] probs;
    private int count;
    
    Quiz(){
        this.probs = new Problem[10];
        this.count = 0;
    }
    Quiz(int size){
        this.probs = new Problem[size];
        this.count = 0;
    }
    
    public int getCount(){
        return count;
    }
    
    public void add(Problem prob){
        if(count == probs.length) throw new RuntimeException("Out of Memory");
        probs[count] = prob;
        count++;
    }
    
    public Problem get(int index){
        if(index >= count) throw new RuntimeException("Index out of Bound");
        return probs[index];
    }
    
    public static Problem createProblem(char op,int left,int right){
        Problem p = null;
        switch(op){
            case '+' :
                p = new Addition(left,right);
                break;
            case '-':
                p = new Subtraction(left,right);
                break;
            case '*':
                p = new Multiplication(left,right);
                break;
            case '/':
                p = new Division(left,right);
                break;
            default:
                throw new RuntimeException("Invalid Operator");
        }
        return p;
        
    }
    
    public static Quiz loadQuiz(String filename) throws IOException{
        
        Quiz quiz = null;
        
            File file = new File(filename);
            Scanner scan = new Scanner(file);
        
            int numOfProbs = Integer.parseInt(scan.nextLine().trim());
            
            quiz = new Quiz(numOfProbs);
            
            while(scan.hasNext()){
                char op = scan.next().charAt(0);
                int left = scan.nextInt();
                int right = scan.nextInt();
                quiz.add(quiz.createProblem(op,left,right));
            }
            
        return quiz;
        
    }
    

}