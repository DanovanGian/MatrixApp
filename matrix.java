import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah = 0;
        int[][] matrixA = new int[jumlah][jumlah];
        int[][] matrixB = new int[jumlah][jumlah];
        int[][] hasilTambah; 
        int[][] hasilKali;
        int[][] hasilBagi;

        //MEMBUAT DAN MENAMPILKAN MATRIKS A
        System.out.println("Masukkan nilai untuk Matriks A");
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA.length; j++) {
                matrixA[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA.length; j++) {
                System.out.print(matrixA[i][j] + " ");

            }
            System.out.println(" ");
        }

        //MEMBUAT DAN MANAMPILAKN MATRIKS B
        System.out.println("Masukkan nilai untuk Matriks B");
        for (int i = 0; i < matrixB.length; i++) {
            for (int j = 0; j < matrixB.length; j++) {
                matrixB[i][j] = input.nextInt();
            }
        }
        for (int i = 0; i < matrixB.length; i++) {
            for (int j = 0; j < matrixB.length; j++) {
                System.out.print(matrixB[i][j] + " ");

            }
            System.out.println(" ");
        }

        //PERKALIAN MATRIKS
        for ( int i = 1; i <= matrixA.length; i++ ){
            for ( int j = 1; j <= matrixB.length; j++ ){
                hasilTambah[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }

        

    }

}