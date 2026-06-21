class moveZeroes {
  public void moveZeroes(int[] nums) {
      int len = nums.length;
      int[] arr = new int[len];

      int j = 0;
      int last = len-1;

      for(int i=0;i<len;i++){
          if(nums[i]!=0){
              arr[j]=nums[i];
              j++;
          }else{
              arr[last]=0;
              last--;
          }
      }

      for(int i=0;i<len;i++){
          nums[i]=arr[i];
      }

      nums=arr;
  }
}