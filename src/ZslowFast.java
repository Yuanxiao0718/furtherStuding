//快慢“指针”，相比于遍历数组，快慢指针的思路更加简单，且可以适用于链表。

public class ZslowFast {
    public static void main(String[] args) {
        int [] arr ={1,1,3,3,5,6,7,7,9,10};
//        去除相同元素
//        int slow = 0;//双变量遍历，快指针每次移动两步，慢指针每次移动一步，
//        int fast = 1;
//        while (fast<arr.length){
//            if(arr[slow]!=arr[fast]){//当快指针遇到和慢指针不相同的元素时，慢指针继续移动，
//                slow++;
//                arr[slow]=arr[fast];//然后慢指针的下一个元素会被替换成快指针的元素，直到快指针遍历完数组。
//            }
//            fast++;
//        }
//        for(int i=0;i<=slow;i++){
//            System.out.print(arr[i]+" ");
//        }
//        System.out.println();
        //同理，去除指定元素
        int var = 7;//定义变量要删除的元素

        int slow = 0;
        int fast = 0;
        while (fast<arr.length) {
            if (arr[fast] == var) {
                //当快指针遇到要删除的元素时，舍弃不要，快指针继续移动，
                fast++;
            } else {
                //不相同
                //当快指针遇到的不是要删除的元素时，快指针的元素储存到慢指针的位置
                //快慢指针同时移动
                arr[slow] = arr[fast];
                slow++;
                fast++;
            }
        }
        for(int i=0;i<slow;i++){
                System.out.print(arr[i]+" ");
        }
        System.out.println();

    }
}
