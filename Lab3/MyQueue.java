package DSA_practice.Lab3;

public class MyQueue<T> {

    private MyStack<T> inStack;
    private MyStack<T> outStack;

    MyQueue() {
        inStack = new MyStack<>();
        outStack = new MyStack<>();

    }

    public void enqueue(T element) {
        inStack.push(element);

    }

    public T dequeue() {
        if(!isEmpty()){
            if (outStack.isEmpty()) {

                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());

                }
            }

            return outStack.pop();
        }

        throw new RuntimeException("Queue is empty");
    }

    public boolean isEmpty(){
        return outStack.isEmpty() && inStack.isEmpty();
    }

    public int size(){
        return inStack.size() + outStack.size();
    }

}