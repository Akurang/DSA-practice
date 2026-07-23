package DSA_practice.Lab3;

public class Main {
    public static void main(String[] args) {
        
        

        String expression  = "A + D * C";
        String[] infix = expression.split(" ");

        MyQueue<String> individual = new MyQueue<>();

        for(int i=0; i<infix.length; i++){
            individual.enqueue(infix[i]);
        }

       while(!individual.isEmpty()){
        System.out.println(individual.dequeue());
       }

        
    }

}
