import java.math.BigDecimal;
import java.util.*;
import java.math.BigDecimal;
import java.math.MathContext;

public class Expression {
    private String exp, postfix;
    private BigDecimal result;
    
    Expression(String exp) {
        this.exp = exp;
        postfix = "";
    }

    public void setExp(String exp) {
        this.exp = exp;
    }

    public boolean checkBalanced() {
        Stack<Character> s = new Stack<Character>();
        char ch;
        for(int i=0; i<exp.length(); i++) {
            ch = exp.charAt(i);
            if(ch == '(') {
                s.push(ch);
            } else if(ch == ')') {
                if(s.isEmpty()) return false;
                s.pop();
            }
        }
        return (s.isEmpty());
    }

    public boolean infix2postfix() {
        exp = exp.replaceAll("\\s", "");
        postfix = "";
        Stack<Character> stack  = new Stack<Character>();
        char ch;

        try {
            for(int i=0; i<exp.length(); i++) {
                ch = exp.charAt(i);
                if(Character.isDigit(ch) || ch=='.') {
                    postfix += ch;
                } else {
                    postfix = postfix + " ";
                    if(ch == '(') stack.push(ch);
                    else if(ch ==')') {
                        while(stack.peek() != '(') postfix += stack.pop() + " ";
                        stack.pop();
                    } else {
                        if(i != 0) {
                            if((ch=='-' || ch=='+') && exp.charAt(i-1) != ')' && Character.isDigit(exp.charAt(i+1)) && !Character.isDigit(exp.charAt(i-1))) {
                                postfix += ch;
                                continue;
                            }
                        } else if((ch=='-' || ch=='+') && Character.isDigit(exp.charAt(i+1))) {
                            postfix += ch;
                            continue;
                        }
                        while(!stack.isEmpty()) {
                            if(getPrecedence(ch) <= getPrecedence(stack.peek())) postfix += stack.pop() + " ";
                            else break;
                        }
                        if(i != exp.length()-1)stack.push(ch);
                        else return false;
                    }
                }
            }
        } catch(Exception e) {
            return false;
        }

        while(!stack.isEmpty()) postfix += " " + stack.pop() + " ";
        return true;
    }

    public int evulatePostfix() {
        Stack<BigDecimal> stack = new Stack<BigDecimal>();
        String[] strArr;
        String str;
        MathContext mc = new MathContext(21);
        BigDecimal val1, val2;
        strArr = postfix.trim().split("\\s+", 0);
        try {
            for(int i=0; i<strArr.length; i++) {
                str = strArr[i];
                if(isOpr(str.charAt(0))) {
                    if(str.length() > 1) {
                        stack.push(new BigDecimal(str, mc));
                    } else {
                        if(!stack.isEmpty()) val2 = stack.pop();
                        else return 0;
                        if(!stack.isEmpty()) val1 = stack.pop();
                        else {
                            if(str.charAt(0) == '-' || str.charAt(0) == '+') val1 = null;
                            else return 0;
                        }
                        switch(str.charAt(0)) {
                            case '+':
                                if(val1 != null) stack.push(val1.add(val2, mc));
                                else stack.push(val2);
                                break;
                            case '-':
                                if(val1 != null) stack.push(val1.subtract(val2, mc));
                                else stack.push(val2.negate(mc));
                                break;
                            case '*':
                                stack.push(val1.multiply(val2, mc));
                                break;
                            case '/':
                                try{
                                    stack.push(val1.divide(val2, mc));
                                } catch(ArithmeticException e) {
                                    return -1;
                                }
                                break;

                        }
                    }
                } else {
                    stack.push(new BigDecimal(str, mc));
                }
            }
        } catch(Exception e) {
            return 0;
        }
        result = stack.pop();
        result = result.round(mc).stripTrailingZeros();
        return 1;
    }

    public BigDecimal getResult() {
        return result;
    }

    private boolean isOpr(char c) {
        if(c=='-' || c=='+' || c=='*' || c=='/') return true;
        else return false;
    }

    public String getPostfix() {
        return postfix;
    }

    private int getPrecedence(char ch)
	{

		if (ch == '+' || ch == '-')
			return 1;
		else if (ch == '*' || ch == '/')
			return 2;
		else
			return -1;
	}

}