package ex1;
import java.util.Scanner;

public class Part2 {
    public static void main(String[] args) {
        char[] keys = new char[50];
        int[] values = new int[50];
        int index = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String str = sc.nextLine();
        if (str.isEmpty()) {
            System.out.println("Loi khong nhap noi dung");
        } else {
            for (int i = 0; i < str.length(); i++) {
                boolean flag = false;
                for (int j = 0; j < index; j++) {
                    if (str.charAt(i) == keys[j]) {
                        flag = true;
                        values[j] = values[j] + 1;
                        break;
                    }
                }
                if (!flag) {
                    keys[index] = str.charAt(i);
                    values[index] = 1;
                    index++;
                }
            }
        }
        for (int i = 0; i < index; i++) {
            System.out.printf("%c: %d \n", keys[i], values[i]);
        }
        sc.close();
    }
}