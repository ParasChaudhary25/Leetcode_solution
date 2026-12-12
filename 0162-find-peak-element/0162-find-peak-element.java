class Solution {
    public int findPeakElement(int[] nums) {
     int n = nums.length;
     int i =1;
     int j = n-2;
     if(n<2) return 0;
     if(n==2){
        if(nums[1]>nums[0]) return 1;
        else return 0;
     }
     while(i<=j){
        int mid = i + (j-i)/2;
        if(nums[mid]>nums[mid+1] && nums[mid]>nums[mid-1]) return mid;
        else if(nums[mid+1]>=nums[mid-1]) i = mid+1;
        else j=mid-1;
     }
     if(nums[n-1]>nums[n-2]) return n-1;
     return 0;
    }
}