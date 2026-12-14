class Solution {
    public void moveZeroes(int[] nums) {
        int high=nums.length-1;
        int i=0;
        for(int j=0;j<=high;j++){
            if(nums[j]!=0){
                nums[i]=nums[j];
                i++;
            }}
            
        while(i<=high){
            nums[i]=0;
            i++;}
        
        

        
    }
}