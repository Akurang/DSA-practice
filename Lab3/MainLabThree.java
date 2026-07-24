package DSA_practice.Lab3;
import java.util.Scanner;

public class MainLabThree {

    // helper method
    private static int precedence(String op) {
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

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter an infix expression: ");

        String expression  = scanner.nextLine();

        String[] key = expression.split(" ");
        // String[] operators = {"+","-","*","/"};

        MyQueue<String> input = new MyQueue<>();
        MyStack<String> operator = new MyStack<>();
        MyQueue<String> output = new MyQueue<>();

        for(String i: key){
            input.enqueue(i);
        }
       
        
        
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

        System.out.println();
        System.out.println("Postfix expression ");
        

        while(!output.isEmpty()){
            System.out.print(output.dequeue() + " ");
        }


        
    }
    
    

}
