import java.util.Random;

public class RandomDifferent  {
    public static void main(String[] args)throws Exception {
        int[]arr=new int[10];
        Random random=new Random();
        for(int i=0;i<arr.length;i++){
            int num=random.nextInt(100)+1;
            boolean flag=contains(num,arr);
            if(!flag){
                arr[i]=num;
                i++;
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+"");
        }
        System.out.println();

    }
    public static boolean contains(int num,int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==num){
                return true;
            }
        }
        return false;
    }
}