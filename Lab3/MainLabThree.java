package DSA_practice.Lab3;

public class MainLabThree {

    // helper method
    static int precedence(String op) {
        switch (op) {
            case "+":
            case "-":
                return 1;
            case "*":
            case "/":
                return 2;
            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        String expression  = " ( A + B";
        String[] infix = expression.split(" ");
        // String[] operators = {"+","-","*","/"};

        MyQueue<String> input = new MyQueue<>();

        for(int i=0; i<infix.length; i++){
            input.enqueue(infix[i]);
        }
       
        MyStack<String> operator = new MyStack<>();
        MyQueue<String> output = new MyQueue<>();
        
        while(!input.isEmpty()){
            String current = input.dequeue();

            if(current.equals("+") || current.equals("*") || current.equals("-") ||current.equals("/")){
                while(!operator.isEmpty() && precedence(operator.peek())>=precedence(current)){
                    output.enqueue(operator.pop());
                    
                }
                operator.push(current);
                
                
            }else if(current.equals("(")){
                operator.push(current);
                
            }else if(current.equals(")")){
                String temp = operator.pop();
                while(!temp.equals("(")){
                    output.enqueue(temp);

                    temp = operator.pop();
                }
                
            }else{
                output.enqueue(current);
            }

        }

        while(!operator.isEmpty()){
            output.enqueue(operator.pop());
        }

        //dequeue

        System.out.println("Postfix format for the given expression " + expression);
        System.out.println();

        while(!output.isEmpty()){
            System.out.print(output.dequeue() + " ");
        }


        
    }
    
    

}
