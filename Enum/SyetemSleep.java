package Enum;

public class SyetemSleep {
    public final static int SHORT_TIME = 1500;

    public static void shortSleep(){
        try {
            Thread.sleep(SyetemSleep.SHORT_TIME);
        } catch (Exception e) {
            System.out.println("정지 화면 유지 실패");
        }
    }
}
