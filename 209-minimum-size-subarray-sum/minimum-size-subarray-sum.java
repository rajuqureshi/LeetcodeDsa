class Solution {
    public int minSubArrayLen(int k, int[] arr) {
        long sum = 0; // Use long to prevent integer overflow
        int minLen = Integer.MAX_VALUE;

        int i = 0;
        int j=0;
        while(j<arr.length){
            sum += arr[j];
            while(sum>=k){
                int len = j-i+1;
                minLen = Math.min(minLen,len);
                sum-=arr[i];
                i++;
            }
            j++;
        }
        if(minLen==Integer.MAX_VALUE) return 0;
        return minLen;
    }
}