import java.util.Scanner;

public class rotatestring {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
       

        System.out.println("Enter a First String:-");
        String str =sc.nextLine();


        System.out.println("Enter number of rotations:-");
        int k= sc.nextInt();

        k=k%str.length();

       String rotated = str.substring(str.length() - k)
                        + str.substring(0, str.length() - k);


        System.out.println("Rotated String:"+ rotated);

        sc.close();



        
    }

    
}
