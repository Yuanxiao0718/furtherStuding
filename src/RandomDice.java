public class RandomDice {
    public static void main(String[] args) {
        int i = (int) (Math.random() * 6) + 1;
        int j = (int) (Math.random() * 6) + 1;
        int k = (int) (Math.random() * 6) + 1;
        int count = i + j + k;
        if (count > 15) {
            System.out.println("手气不错，再来一把");
        }
        if (count >= 10 && count < 15) {
            System.out.println("不怎么样");
        }
        if (count < 10) {
            System.out.println("手气不行");
        }
        System.out.println("今天得分" + count);
    }
}
