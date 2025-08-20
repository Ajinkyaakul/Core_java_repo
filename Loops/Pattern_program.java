package Loops;

import java.util.Scanner;

public class Pattern_program{
    public static void main(String[] args){
        System.out.println("Enter value of n");
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        for(int i =1; i<=n;i++){
            for(int j= 1; j<i+1;j++){
                System.out.print(j);

            }
            System.out.println();
        }


    }
}

