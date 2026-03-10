//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
public class Heart{
    public static <string> void main(String[] args)throws Exception {
        int rts=0;
        float x,y;
        for (y=2.0f;y>-2.0f;y-=0.16f) {
            for (x=-2.3f;x<2.3f;x+=0.04f) {
                float tempt=(x*x+y*y-1);
                if((tempt*tempt*tempt-x*x*y*y*y)<=0.0f){
                    String str=  "I LOVE YOU";
                    int num=rts%str.length();
                    System.err.print(str.charAt(num));
                    rts++;
                }else {
                    System.err.print(" ");
                }
            }
            System.err.println();
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        System.err.println("                                                                                  To最好的任小姐");
    }
}