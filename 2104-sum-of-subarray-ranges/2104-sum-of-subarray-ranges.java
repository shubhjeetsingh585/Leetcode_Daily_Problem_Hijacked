class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long res=0;
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<=n;i++){
            while(!st.isEmpty() && (i==n || nums[st.peek()]<nums[i])){
                int idx=st.pop();
                int l=st.isEmpty() ? idx+1 : idx-st.peek();
                int r=i-idx;
                res+=(long) nums[idx]*l*r;
            }
            st.push(i);
        }
        st.clear();
        for(int i=0;i<=n;i++){
            while(!st.isEmpty() && (i==n || nums[st.peek()]>nums[i])){
                int idx=st.pop();
                int l=st.isEmpty() ? idx+1 : idx-st.peek();
                int r=i-idx;
                res-=(long) nums[idx]*l*r;
            }
            st.push(i);
        }
        return res;
    }
}