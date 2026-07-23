package DSA_practice.Lab3;

public class MyStack<T> {
    
    private int size;
    private int capacity;
    private Object[] data;
    private int top;

    public MyStack(){
        size = 0;
        capacity = 10;
        data = new Object[capacity];
        top = -1;
    }

    public void push (T element){
        if(size==capacity){
            capacity *=2;

            Object[] data1 = new Object[capacity];

            for(int i =0; i<size; i++){
                data1[i] = data[i];
            }

            data = data1;

        }

        data[size] = element;
        top = size;
        size++;
    }

    @SuppressWarnings("unchecked")

    public T pop(){
        T value = (T) data[size-1];
        data[size-1] = null;

        size--;
        top--;

        return value;  

    }

    @SuppressWarnings("unchecked")
    public T peek(){
        return (T) data[size-1];
    }


    public boolean isEmpty(){
        return top == -1;
    }

    public int size(){
        return size;
    }


    





}


