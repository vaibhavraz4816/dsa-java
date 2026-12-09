public class MoveZeroes {
    public static void main(String[] args) {
        int arr[] = {0,0,1,4,5,0,5,3,0,2,7,8,0,5};
        int n = arr.length;
//        Can use arraylist
//        int temp [] = new int[n];
//        int j = 0;
//        for(int i = 0;i<n;i++){
//           if(arr[i]!=0){
//               temp[j++] = arr[i];
//           }
//        }
//        int z = n-j;
//        for(int i = 0;i<z;i++){
//            temp[j++] = 0;
//        }
//        for(int num:temp){
//            System.out.println(num);
//        }
//        Without temp array
        int j = 0;
        for(int i = 0;i<n;i++){
            if(arr[i]!=0){
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }
            for(int num:arr){
                System.out.println(num);
        }
    }
}
