package levelOne;

import java.util.Scanner;

public class BasicOne {
    public static void printArray(int[] array){
        for(int i=0;i<array.length;i++){
            System.out.print(array[i]+" ");
        }
//        System.out.print(" ");
    }
    public static void fillArray(int[] array,Scanner scanner){


        System.out.println("Enter "+ array.length+" elements");
        for(int i=0;i<array.length;i++){
            array[i] = scanner.nextInt();
        }

    }
    public static void main(String[] args) {

        Scanner scanner =new Scanner(System.in);
        System.out.println("Enter size of array: ");
        int size = scanner.nextInt();
        int [] array =new int[size];

        fillArray(array,scanner);

        printArray(array);



    }
}
