/**Do while,是先做再判断，无论判断是否正确，循环体都至少会执行一次
 * while是先检查条件再执行循环体*/
public class WhileOrDoWhile {
    public static void main(String[] args) {
        int count = 10;
        do {
            System.out.println(count);
            System.out.println("发射！");
            count = count - 1;
        } while (count > 0);

        int count2 = 10;
        while (count2 > 0) {
            System.out.println("发射！");
            count2 = count2 - 1;
        }
        System.out.println(count2);

    }

}

