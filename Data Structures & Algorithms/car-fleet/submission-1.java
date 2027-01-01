class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] cars = new int[n][2];
        for(int i=0; i<n; i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars, (a, b) -> a[0] - b[0]);

        Stack<Double> st = new Stack<>();

        for(int i=0; i<n; i++){
            double time = (double) (target - cars[i][0]) / cars[i][1];

            st.push(time);
        }

        int ans = 0;

        while(!st.isEmpty()){
            double val = st.pop();
            while(!st.isEmpty() && val >= st.peek()){
                st.pop();
            }
            ans++;
        }

        return ans;
    }
}
