 class FreqStack {
     Map < Integer, Deque < Integer >> freqMap; // freq -> stack of elements                                                                                                                                           
     Map < Integer, Integer > eleFreqMap; // element -> current freq                                                                                                                                              
     int maxFreq;

     public FreqStack() {
         freqMap = new HashMap < > ();
         eleFreqMap = new HashMap < > ();
         maxFreq = 0;
     }

     public void push(int val) {
         int freq = eleFreqMap.getOrDefault(val, 0) + 1;
         eleFreqMap.put(val, freq);
         freqMap.computeIfAbsent(freq, k -> new ArrayDeque < > ()).push(val);
         maxFreq = Math.max(maxFreq, freq);
     }

     public int pop() {
         int val = freqMap.get(maxFreq).pop();
         eleFreqMap.put(val, maxFreq - 1);
         if (freqMap.get(maxFreq).isEmpty())
             maxFreq--;
         return val;
     }
 }

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */