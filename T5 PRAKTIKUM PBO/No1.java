package Tugas5;

    import java.util.Scanner;

public class No1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] bilangan = new int[10];
        
        for (int i = 0; i< 10; i++){
            System.out.println("Masukkan bilangan ke-" + (i + 1) + ": ");
            bilangan[i] = input.nextInt();
    }
        int terbesar = bilangan[0];
        int terkecil = bilangan[0];
        
        for (int i = 1; i < 10; i++){
            if (bilangan[i] > terbesar) terbesar = bilangan[i];
            if (bilangan[i] > terkecil) terkecil = bilangan[i];
        }
        
        System.out.println("\nBilangan terbesar : " + terbesar);
        System.out.println("\nBilangan terkecil : " + terkecil);
    }
}
    
