public class Calculator {

    private static Expression ex;
    private static Frame frame;
    public static void main(String[] args) {
        frame = new Frame("Calculator");
        ex = new Expression("");
        frame.initial();
    }

    public static void calculate(String exp) {
        ex.setExp(exp);
        if(ex.checkBalanced()) {
            boolean b = ex.infix2postfix();
            int k = ex.evulatePostfix();
            if(k==1 && b) frame.tx.setText(ex.getResult().toPlainString());
            else {
                if(k==0 && !frame.tx.getText().equals("")) frame.label.setText("incorrect format!");
                else if(k==-1) frame.label.setText("Cannot divide by zero!");
                else if(!b) frame.label.setText("incorrect format!");
                frame.tx.setBorder(frame.cbRed);
            }
        } else {
            frame.label.setText("Brackets are not balanced");
            frame.tx.setBorder(frame.cbRed);
        }
        
    }

}