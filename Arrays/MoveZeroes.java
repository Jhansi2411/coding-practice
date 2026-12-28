//Move All Zeroes to End
import java.util.Scanner;
public class MoveZeroes{
    public static int[] moveZ(int arr[]){
        int n=arr.length;
        int idx=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                arr[idx]=arr[i];
                idx++;
            }
        }
        while(idx<n){
            arr[idx]=0;
            idx++;
        }
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size of Array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int res[]=moveZ(arr);
        System.out.println("Array after moving zeroes to end: ");
        for(int x:res){
            System.out.print(x+" ");
        }
        System.out.println();
        sc.close();

    }
}
