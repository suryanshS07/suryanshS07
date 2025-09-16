public class Duplicate { 
    public static void main(String[] args) {
       int[] nums = {1,3, 4,2,2};
       int result = ElementsDuplicate(nums);
       System.out.println(result);
        
    }
    public   static int  ElementsDuplicate(int[] nums){
        int slow =0;
        int fast =0;
        do{
            slow= nums[slow];
            fast = nums[nums[fast]];

        }while(slow!=fast);
        slow= 0;
        while(slow!=fast){
            slow= nums[slow];
            fast= nums[fast];
        }
        return slow;

    }

}
