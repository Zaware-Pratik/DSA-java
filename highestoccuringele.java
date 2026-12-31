import java.util.Scanner;

public class highestoccuringele {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of an array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter Array Elements:");

        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        int maxCount = 0;
        int highestElement = arr[0];

        for (int i = 0; i < n; i++) {

            int count = 0;

            for (int j = 0; j < n; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount){
                maxCount = count;
                highestElement = arr[i];
            }
        }

        System.out.println("Highest Occurring Element: " + highestElement);
        System.out.println("Frequency: " + maxCount);

        sc.close();
    }
}
