import java.util.*;
class removedup{
    public static void main(String[] args) {
        int[] nums = {1,2,3,1};
        int i =0;
        for(int j=1;j<nums.length;j++){
            if(nums[i]!=nums[j]){
                nums[i+1] = nums[j];
                i++;
            }
        }
        int res = i+1;
        System.out.println(res);
       
    }

    static int check(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int k = set.size();
        int index=0;
        for(int it:set){
            nums[index]=it;
            index++;

        }
        return k;
    }


    
    
}