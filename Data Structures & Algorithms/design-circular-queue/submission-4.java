class MyCircularQueue {

    LinkedList<Integer> list;
    int front;
    int rear;
    int capacity;

    public MyCircularQueue(int k) {
        this.capacity = k;
        front = 0;
        rear = 0;
        list = new LinkedList<>();
    }
    
    public boolean enQueue(int value) {
        if(list.size() == capacity)
        {
           return false;
        }
        list.add(value);
        return true;

        
    }
    
    public boolean deQueue() {
        if(list.size() == 0)
            return false;
        list.remove(0);
        return true;
    }
    
    public int Front() {
        if(isEmpty())
            return -1;
        return list.get(0);
    }
    
    public int Rear() {
        if(isEmpty())
            return -1;
        return list.get(list.size() - 1);
    }
    
    public boolean isEmpty() {
        return list.size() == 0 ? true: false;
    }
    
    public boolean isFull() {
        return list.size() == this.capacity? true: false;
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