package ex1;
import java.util.Scanner;

public class Part1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chuoi: ");
        String str = sc.nextLine();
        if (str.isBlank()) {
            System.out.println("Loi khong nhap noi dung");
        } else {
            int sum = 0;
            String[] nums = str.replaceAll("[^0-9]", " ").trim().split("\s+");
            for (int i = 0; i < nums.length; i++) {
                sum += Integer.parseInt(nums[i]);
            }
            System.out.printf(" %d", sum);
        }
        sc.close();
    }
}