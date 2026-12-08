import java.util.*;

class CheckDistinctValue {
    public static boolean checkdistinctvalue(int nums[]){
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
    public static void main(String[] args) {
        int nums[]={7,5,1,6,4};
        boolean result = checkdistinctvalue(nums);
        System.out.println(result);
    }
}
