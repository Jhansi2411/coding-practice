//Find Second Largest Element
import java.util.Scanner;
class SecondLargest{
    public static int SecLargest(int arr[]){
        int max=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int x:arr){
            if(x>max){
                max2=max;
                max=x;
            }
            else if(x>max2 && x!=max){
                max2=x;
            }
        }
        return max2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size of Array: ");
        int n=sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Elements of Array: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        sc.close();
        int result=SecLargest(arr);
        if(result==Integer.MIN_VALUE){
            System.out.println("No Second Largest Element");
        }
        else{
            System.out.println("Second Largest Element is: "+result);
        }
    }
}