public class Multiplication extends Problem{
    Multiplication(int leftOperand,int rightOperand){
        super(leftOperand,rightOperand);
    }
    
    @Override
    public int getSolution(){
        return getLeftOperand() * getRightOperand();
    }
    
    @Override
    public String toString(){
        return getLeftOperand() + " * " + getRightOperand() + " = ";
    }
}