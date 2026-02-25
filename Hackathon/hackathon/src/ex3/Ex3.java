package ex3;

public class Ex3 {
    public static boolean existsInArray(int[] arr, int x) {
        for (int num : arr) {
            if (num == x) {
                return true;
            }
        }
        return false;
    }
    // Kiểm tra phần tử đã xuất hiện trước đó trong A chưa
    public static boolean appearedBefore(int[] A, int index) {
        for (int i = 0; i < index; i++) {
            if (A[i] == A[index]) {
                return true;
            }
        }
        return false;
    }
    // Tìm giao của 2 mảng
    public static void intersection(int[] A, int[] B) {
        System.out.print("Kết quả: ");
        for (int i = 0; i < A.length; i++) {
            if (!appearedBefore(A, i)) {
                if (existsInArray(B, A[i])) {
                    System.out.print(A[i] + " ");
                }
            }
        }
    }
    public static void main(String[] args) {
        int[] A = {3, 6, 10, 10, 10, 2, 8, 4, 2, 1, 9, 4, 2, 6, 3};
        int[] B = {2, 3};
        System.out.println("Mang B la mang con cua A");
    }
}
