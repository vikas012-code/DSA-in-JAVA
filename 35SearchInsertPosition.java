class Solution {
  public int searchInsert(int[] nums, int target) {
      int notFound = -1;

      int last = nums.length-1;

      float len = nums.length;

      len = len/2;
      
      for(int i=0;i<len;i++){
          if((nums[i]>target ) && ( notFound == -1)){
              notFound=i;
          }

          if(nums[i]==target){
              return i;
          }

          if(nums.length > 1){
              if((nums[last]>target &&  nums[last-1]<target) && ( notFound == -1)) notFound=last;

              if(nums[last]==target){
                  return last;
              }
              last--;
          }
      }

      if(notFound==-1)  return nums.length;

      else return notFound;
  }
}
