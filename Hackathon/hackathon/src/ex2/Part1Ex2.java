package ex2;
import java.util.Scanner;

public class Part1Ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Nhap phan tu: ");
        n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Nhap phan tu thu %d: ", i + 1);
            arr[i] = Integer.parseInt(sc.nextLine());
        }
        int[] keys = new int[n];
        int[] values = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            boolean flag = false;
            for (int j = 0; j < index; j++) {
                if (arr[i] == keys[j]) {
                    flag = true;
                    values[j] = values[j] + 1;
                    break;
                }
            }
            if (!flag) {
                keys[index] = arr[i];
                values[index] = 1;
                index++;
            }
        }
        System.out.println();
        for (int i = 0; i < index; i++) {
            System.out.printf("So %d xuat hien: %d lan\n", keys[i], values[i]);
        }
        sc.close();
    }
}