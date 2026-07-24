package DSA_practice.Lab3;

public class MyStack<T> {
    

    private int capacity;
    private Object[] data;
    private int top;

    public MyStack(){
    
        capacity = 10;
        data = new Object[capacity];
        top = -1;
    }

    public void push (T element){
        if(top==data.length-1){
            capacity *=2;

            Object[] data1 = new Object[capacity];

            for(int i =0; i<= top; i++){
                data1[i] = data[i];
            }

            data = data1;

        }

        data[top+1] = element;
        top++;
    }

    @SuppressWarnings("unchecked")

    public T pop(){
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        T value = (T) data[top];
        data[top] = null;

        top--;

        return value;  

    }

    @SuppressWarnings("unchecked")
    public T peek(){
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }

        return (T) data[top];
    }


    public boolean isEmpty(){
        return top == -1;
    }

    public int size(){
        return top + 1;
    }


    





}


