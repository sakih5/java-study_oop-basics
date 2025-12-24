public class Car implements Vehicle {
    private String color;
    private int speed;

    // コンストラクタ
    Car(String c, int s) {
        color = c;
        speed = s;
    }

    // getter - 値を取得
    String getColor() {
        return color;
    }

    int getSpeed() {
        return speed;
    }

    // setter - 値を設定
    void setSpeed(int s) {
        if (s >= 0) {  // 負の値をチェック
            speed = s;
        } else {
            System.out.println("速度は0以上にしてください");
        }
    }

    public void start() {
        System.out.println("エンジンをかけます");
    }
    void drive(){
        System.out.println("車が走ります");
    }
    public void stop(){
        System.out.println("車が止まります");
    }
    public void showInfo(){
        System.out.println("色: " + color);
        System.out.println("速度: " + speed);
    }
}
