class Solution {
    public int maxArea(int[] arr) {
        int n = arr.length;
        int i=0,j=n-1;
        int maxArea = Integer.MIN_VALUE;
        while(i<j){
            int area = Math.min(arr[i],arr[j]);
            area*=(j-i);
            maxArea = Math.max(maxArea,area);
            if(arr[i]<arr[j]) i++;
            else j--;
        }
        return maxArea;
    }
}