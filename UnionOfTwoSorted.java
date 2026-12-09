import java.util.*;
public class UnionOfTwoSorted {
    public static void main(String[] args) {
        int arr1[] = {1,1,2,3,4,4,5};
        int arr2[] = {2,3,3,4,5,6,6,7};
        int n1 = arr1.length;
        int n2 = arr2.length;
//        Set<Integer> set = new HashSet<>();
//
//        for(int i = 0;i<n1;i++){
//            set.add(arr1[i]);
//        }
//        for(int j = 0;j<n2;j++){
//            set.add(arr2[j]);
//        }
//        int arr[] = new int[set.size()];
//        int i = 0;
//        for(int num:set){
//            arr[i++] = num;
//        }
//        for(int num:arr){
//            System.out.println(num);
//        }
//

//        Two Pointer Approach
        int i = 0;
        int j = 0;
        ArrayList<Integer> list = new ArrayList<>();
        while(i<n1&&j<n2){
            if(arr1[i]<=arr2[j]){
                int m = list.size();
                if(list.size() == 0 || arr1[i]!=list.get(m-1)){
                    list.add(arr1[i]);
                }
                i++;

            }

            else{
                int m = list.size();
                if(list.size() == 0 || arr2[j]!=list.get(m-1)){
                    list.add(arr2[j]);
                }
                j++;
            }





        }
        while(i<n1){
            if(arr1[i]!=list.get(list.size()-1)){
                list.add(arr1[i]);
            }
            i++;
        }

        while(j<n2){
            if(arr2[j]!=list.get(list.size()-1)){
                list.add(arr2[j]);
            }
            j++;
        }
            for(int num:list){
            System.out.println(num);
        }
    }
}
