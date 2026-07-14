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

    



}
