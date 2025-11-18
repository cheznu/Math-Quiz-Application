public abstract class Problem{
    private int leftOperand;
    private int rightOperand;
    
    Problem(int leftOperand,int rightOperand){
        this.leftOperand = leftOperand;
        this.rightOperand = rightOperand;
    }
    
    public int getLeftOperand(){
        return leftOperand;
    }
    
    public int getRightOperand(){
        return rightOperand;
    }
    
    public void setLeftOperand(int operand){
        this.leftOperand = operand;
    }
    
    public void setRightOperand(int operand){
        this.rightOperand = operand;
    }
    
    public abstract int getSolution();

}