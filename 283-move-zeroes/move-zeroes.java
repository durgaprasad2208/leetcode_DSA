class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int k=0;
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]!=0){
                nums[k]=nums[i];
                k++;
            }else{
                count++;
            }
        }
        int r=0;
        while(count>0){
            nums[n-1-r]=0;
            count--;
            r++;
        }
    }
}