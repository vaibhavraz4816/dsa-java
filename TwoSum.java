import java.util.*;
public class TwoSum {
    public static void main(String[] args) {
        int arr[] = {2,6,5,8,11};
        int target = 14;
        int n = arr.length;
//        int flag = 0;
//        for(int i = 0;i<n;i++){
//            for(int j = i+1;j<n;j++){
//                if(arr[i]+arr[j]==target){
//                    flag = 1;
//                    System.out.println(i);
//                    System.out.println(j);
//                    break;
//                }
//            }
//        }
//        if(flag==1){
//            System.out.println("Yes");
//        }
//        else{
//            System.out.println("No");
//        }
//
//    }

//        Optimal Approach

        Map<Integer,Integer> map = new HashMap<>();
        Arrays.sort(arr);
        int rem = 0;
        for(int i=0;i<n;i++){
            rem = target-arr[i];
            if(map.containsKey(rem)){
                System.out.println(map.get(rem));
                System.out.println(i);
            }
            else{
                map.put(arr[i],i);
            }
        }
    }
}
