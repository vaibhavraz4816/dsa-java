import java.util.*;
public class MajorityElement {
    public static void main(String[] args) {
        int arr[] = {2,2,3,3,1,2,2};
        int n = arr.length;
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<n;i++){
            int value = map.getOrDefault(arr[i],0)+1;
            map.put(arr[i],value);
            if(value>(n/2)){
                System.out.println("Majority Element : "+arr[i]);
                return;
                }

        }
        System.out.println("No Majority Element");

    }
}
