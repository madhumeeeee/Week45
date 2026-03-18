import java.util.Scanner;
public class vote {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the age of ten students :");
        int[] age = new int[10];
        for (int i=0;i<10;i++)

        {
            age[i] = scanner.nextInt();
        }
            

        for (int i =0;i<10;i++)
        {
            if(age[i]<0)
                System.out.println("Invalid age ");
             else if (age[i]<18)
                System.out.println("The student with the age  " + age[i]+ "cannot vote.");
            else
                System.out.println("The student with the age  "+ age[i]+ "can vote.");


        }
       
    }
}