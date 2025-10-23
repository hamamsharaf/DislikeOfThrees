import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // قراءة عدد حالات الاختبار
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int k = scanner.nextInt();
            System.out.println(findKthElement(k));
        }

        scanner.close();
    }

    // دالة لإيجاد العنصر k في المتسلسلة
    public static int findKthElement(int k) {
        int count = 0;
        int num = 1;

        // نستمر حتى نصل إلى العنصر k
        while (count < k) {
            // نتحقق إذا كان الرقم مقبولاً
            if (isValid(num)) {
                count++;
            }
            num++;
        }

        // نرجع الرقم الذي جعل count = k
        return num - 1;
    }

    // دالة للتحقق إذا كان الرقم مقبولاً
    public static boolean isValid(int num) {
        // الرقم مقبول إذا:
        // 1- لا يقبل القسمة على 3
        // 2- آخره ليس 3
        return (num % 3 != 0) && (num % 10 != 3);
    }
}