class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        /*

        3 
        3


      
       
        0 - >10
        1->  5
        4 -> 3
        7 -> 3

        if
        */

        int n = position.length;

        double arr[][] = new double[n][2];

        for(int i = 0; i<n; i++) {
            double time = (target -  position[i]) *1.0 / speed[i] * 1.0;
            // System.out.println((int)Math.ceil(4/3.0));
            arr[i][0] = position[i];
            arr[i][1] = time;
        }

        Arrays.sort(arr, (a,b) -> Double.compare(a[0] , b[0])); // desc order of car
        int c = 1;

        // for(int i = 0; i< n; i++)
        //     System.out.println(arr[i][0] +" " + arr[i][1]);

        for(int i = n-2; i>=0; i--) {

            if(arr[i][1] > arr[i+1][1])
                c++;
            else
                arr[i][1] = arr[i+1][1];
            
        }
        return c;

    }
}
