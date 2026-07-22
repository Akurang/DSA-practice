class MyArrayList<T>{

    //attributes or variables

    private int size;
    private int capacity;
    private Object[] data;

    //constructor

    MyArrayList(){
        capacity = 10;
        size = 0;
        data = new Object[capacity];
    }

    // Methods
    
    public void add(T element){
        if(size>=capacity){
            
            capacity *= 2;
            Object[] data1 = new Object[capacity];

            for(int i = 0; i<size;i++){
                data1[i]=data[i];
            }

            data = data1;
            
        }
            
        data[size]=element;
        size++;
    }

    //get method

    public T get(int index){

        if (index >=0 && index<size ){
            return (T) data[index];
        }
        return null;
    }


    //remove method


    public T remove(int index){
        if (index >=0 && index<size ){
            T removed = (T) data[index];

            for(int i = index; i<size-1;i++){
                data[i] = data[i+1];
            }
            data[size-1] = null;
            size--;

            return removed;
        }

        return null;
    }

    
    //size method

    public int size(){
        return size;
    }

    
    //empty method


    public boolean isEmpty(){
        return size==0;
    }

    //display method

    public void display(){
        for (int i = 0; i< size; i++){
            System.out.print(get(i));
        }
    }

    //setters

    public void set(int index, T element){

        if (index >=0 && index<size ){
            data[index] = element;
        }
        
    }


}



