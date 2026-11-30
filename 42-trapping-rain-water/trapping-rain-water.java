class Solution {
    public int trap(int[] arr) {
        int n = arr.length;
        // int lMax=0,rMax = 0;
        // int i=0,j=n-1;
        int ans =0;
        int i=0,j=n-1;
        int lMax=0,rMax=0;
        while(i<j){
            lMax = Math.max(lMax,arr[i]);
            rMax = Math.max(rMax,arr[j]);
            if(lMax<rMax){
                ans+=lMax-arr[i];
                i++;
            }else{
                ans+=rMax-arr[j];
                j--;
            }
        }
        return ans;
    }
}