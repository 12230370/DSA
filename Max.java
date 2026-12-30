public class Max {
    public static void Min(int arr[]){
        for (int i = 0; i <= arr.length; i++) {
            if (arr[0]<arr[i]) {
                return;
            }
            System.out.println("The Min Is:"+arr[0]);
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        Min(arr);
    }
}
