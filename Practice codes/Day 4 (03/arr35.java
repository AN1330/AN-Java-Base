import java.util.Scanner;

public class arr35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int min,i;
        System.out.println("Enter the elements of the array: ");
        for(i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }
        min = arr[0];
        for(i=1;i<n;i++)
        {
            if(arr[i]<min)
            {
                min = arr[i];
            }
        }
        System.out.println("The minimum element in the array is: " + min);
    }
}
