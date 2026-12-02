// BRUTE FORCE APPROACH

import java.util.*;
class Main {
    public static void main(String[] args){
        int[] arr = {0, 0, 0, 1, 3, -2};
        move(arr);
    }
    static int[] check(int[] nums){
        ArrayList<Integer> temp = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                temp.add(nums[i]);
            }
        }
        int nz = temp.size();
        for(int i=0;i<nz;i++){
            nums[i]=temp.get(i);
        }
        for(int i=nz;i<nums.length;i++){
            nums[i]=0;
        }
        return nums;

    }
}


// optimized approach


/*class Main {
    public static void main(String[] args) {
        int[] nums = {1,0,2,0,3,0,4,5,6,7};
        swap(nums);

    }
    static int[] check(int[] nums){
        int l=0;
        int r=0;
        while(r<nums.length){
            if(nums[r]!=0){
                int temp=nums[l];
                nums[l]=nums[r];
                nums[r]=temp;
                l++;
                r++;
            }
            else{
                r++;
            }
        }
        return nums;

    }
}
