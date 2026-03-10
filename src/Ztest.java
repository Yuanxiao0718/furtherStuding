import java.util.Random;
import java.util.Scanner;

public class Ztest {
    public static void main(String[] args) {
//生成中奖号码
        int[] arr=createNumber();
        int[] userInputarr=userInputNumber();

        int redCount=0;
        int blueCount=0;
        for(int i=0;i<arr.length-1;i++){
            int redNumber=userInputarr[i];
            for(int j=0;j<arr.length-1;j++){
                if(redNumber==arr[j]){
                    redCount++;
                    break;
                }
            }
        }
        //判断蓝球
        int blueNumber=userInputarr[userInputarr.length-1];
        if(blueNumber==arr[userInputarr.length-1]){
            blueCount++;
        }
        if(redCount==6&&blueCount==1){
            System.out.println("恭喜你，中一等奖了！");
        } else if (redCount==6&&blueCount==0) {
            System.out.println("恭喜你，中二等奖了！");
        } else if (redCount==5&&blueCount==1||redCount==4&&blueCount==1) {
            System.out.println("恭喜你，中三等奖了！");
        }else if (redCount==4&&blueCount==0||redCount==3&&blueCount==1) {
            System.out.println("恭喜你，中四等奖了！");
        }else if (redCount==2&&blueCount==1||redCount==1&&blueCount==1||redCount==0&&blueCount==1) {
            System.out.println("恭喜你，中五等奖了！");
        }else{
            System.out.println("恭喜你，未中奖！");
        }

    }
    public static int[] userInputNumber(){
        int arr[]=new int[7];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<6;){
            System.out.println("请输入第"+(i+1)+"个红球号码：");
            int redNumber=sc.nextInt();
            if(redNumber>=1&&redNumber<=33){
                boolean flag=checkNumber(arr,i, redNumber);
                if(!flag){
                    arr[i]=redNumber;
                    i++;
                }else {
                    System.out.println("输入的号码重复，请重新输入：");
                }
            }else{
                System.out.println("当前红球号码已存在，请重新输入：");
            }
        }
        System.out.println("请输入蓝球号码：");
        while (true) {
            int blueNumber=sc.nextInt();
            if(blueNumber>=1&&blueNumber<=16){
                arr[arr.length-1]=blueNumber;
                break;
            }else {
                System.out.println("输入的号码不合法，请重新输入：");
            }
        }
        return arr;
    }
    public static int[] createNumber(){
        int[] arr=new int[7];
        Random r=new Random();
        for(int i=0;i<6;){
            int redNumber=r.nextInt(33)+1;
            boolean b = checkNumber(arr,i, redNumber);
            if(!b){
                arr[i]=redNumber;
                i++;
            }
        }
        int blueNumber=r.nextInt(16)+1;
        arr[arr.length-1]=blueNumber;

//储存中奖号码
        return arr;
    }
    public static boolean checkNumber(int []arr ,int index, int number){
//判断中奖号码是否合法
        for(int i=0;i<index;i++){
            if( arr[i]==number){
                return true;
            }
        }
        return false;
    }
}
