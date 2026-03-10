//随机抢红包
import java.util.Random;
import java.util.Scanner;

public class ZredPacket {
    public static void main(String[] args) {
        Random r=new Random();
        Scanner sc=new Scanner(System.in);
        int money = sc.nextInt();
        int n = 5;//红包的个数
        if(money<n){
            System.out.println("红包个数不能大于红包金额");
            return;
        }else {
            for (int i = 1; i <= n; i++) {
//            给最后一个人至少1分
//            +1：目前保证自己最少一 分
                int myMoney = r.nextInt(money - (n - i)) + 1;
                money = money - myMoney;
                System.out.println("第" + i + "个人抢到红包" + myMoney + "分");
            }

        }


    }
}
