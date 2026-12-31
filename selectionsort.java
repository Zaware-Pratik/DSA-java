import java.util.Scanner;
public class selectionsort {
    public static void main (String[]args){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter  size of an array:-");
         int n = sc.nextInt();
       

         int []arr = new int[n];

         System.out.println("Enter Array Elements:-");
         
         for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            
         }

         int highest = Integer.MIN_VALUE;
         int secondHighest = Integer.MIN_VALUE;


         for(int i=0;i<n;i++){
         if (arr [i]>highest){
            secondHighest=highest;
            highest=arr[i];
            
         }
        else if (arr[i]>secondHighest && arr[i]!=highest){
            secondHighest=arr[i];
        }
    }
if (secondHighest==Integer.MIN_VALUE){
    System.out.println("second highest element does not exist.");
}
else{
    System.out.println("second highest element:-"+secondHighest);
}
sc.close();




    }
}
