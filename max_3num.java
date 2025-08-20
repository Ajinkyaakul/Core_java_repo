import java.util.Scanner;

public class max_3num {
    public static void main(String[] args) {
        System.out.println("Enter 1st number");
        Scanner Sc = new Scanner(System.in);
        int a = Sc.nextInt();
        System.out.println("Enter 2nd number");
        int b = Sc.nextInt();
        System.out.println("Enter 3rd number");
        int c = Sc.nextInt();

        if(a>b){
            if(a>c){
                System.out.println("a is greatest");
            }
            else {
                System.out.println("c is greatest");
            }

        }
        else{
            if(b>c){
                System.out.println("b is greatest");

            }
            else{
                System.out.println("c is greatest");
            }
        }
    }
}

