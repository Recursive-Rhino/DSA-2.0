package Hashing;

import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);

        int n=5;
        int[] arr=new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i]=input.nextInt();

        }
        int[] hash=new int[10];
        for (int i=0;i<arr.length;i++){
            hash[arr[i]]+=1;
        }
        int ask=3;


    }
}
