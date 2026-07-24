import java.util.Scanner;

public class matrix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jumlah = 0;
        int[][] matrixA = new int[2][2];
        int[][] matrixB = new int[2][2];
        int hasil = 0;

        //MEMBUAT DAN MENAMPILKAN MATRIKS A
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

    }

}