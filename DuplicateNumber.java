import java.util.*;

public class DuplicateNumber {
    public static void main(String[] args) {
        int nums[] = {1,2,3,5,6,2,8};
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            if(set.contains(num)){
                System.out.println("True");
                return;
            }
            else{
                set.add(num);
            }
        }
        System.out.println("False");
        return;
    }
}
