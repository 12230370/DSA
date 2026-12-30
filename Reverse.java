//WAP to reverse of an araay

public class Reverse {
    public static void Rev(int arr[]){
        int i=0,j=arr.length-1,temp;
        while (i<j) {
          temp=arr[i];
          arr[i]=arr[j];
          arr[j]=temp;
          i++;
          j--;
        }
        System.out.println("Array Is:");
        for (int k : arr) {
            System.out.println(k);
        }
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6};
        Rev(arr);
    }
}
