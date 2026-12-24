class Solution {
    public int[] twoSum(int[] numbers, int target) {
       // Arrays.sort(numbers);
        int low=0;
        int high=numbers.length-1;
        int[] res=new int[2];
        while(low<high){
            int sum=numbers[low]+numbers[high];
            if(sum==target){
                res[0]=low+1;
                res[1]=high+1;
                low++;
                high--;
                while(low<high && numbers[low]==numbers[low-1]) low++;
                while(low<high && numbers[high]==numbers[high+1]) high--;
            }else if(sum<target){
                low++;
            }else{
                high--;
            }
        }
        return res;
    }
}
