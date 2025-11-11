package Tugas5;

public class No7 {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("Simulasi i++ (post-increment):");
        while (i < 5) {
            System.out.println("i = " + i);
            i++; // nilai ditampilkan dulu, baru ditambah
        }

        i = 0;
        System.out.println("\nSimulasi ++i (pre-increment):");
        while (i < 5) {
            ++i; // nilai ditambah dulu, baru ditampilkan
            System.out.println("i = " + i);
        }
    }
}
