class MyCircularQueue {
    int arr[];
    int front;
    int rear;
    int k;
    int count;

    public MyCircularQueue(int k) {
        this.k = k;
        this.arr = new int[k];
        this.front = 0;
        this.rear = 0;
        this.count = 0;
    }
    
    public boolean enQueue(int value) {
        if(isFull())
            return false;

        arr[rear] = value;
        count++;
        rear++;
        rear = rear %k;
        return true;
        
            
    }
    
    public boolean deQueue() {
        if(isEmpty())
            return false;
        count--;
        front++;
        
        front = front % k;
        return true;
    }
    
    public int Front() {
        if(isEmpty())
            return -1;
        return arr[front];
        // front++; 
        // front = front % k;
    }
    
    public int Rear() {
        if(isEmpty())
            return -1;
        int pos = rear -1;
        if(pos < 0 )
            pos = k -1;
        return arr[pos];
        // rear++; 
        // rear = rear % k;
    }
    
    public boolean isEmpty() {

        if(count == 0)
            return true;
        return false;
        
    }
    
    public boolean isFull() {
        if(count == k)
            return true;
        return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */