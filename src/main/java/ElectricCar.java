public class ElectricCar extends Car{
    private int battery;  // バッテリー残量（追加のフィールド）
    // コンストラクタ
    ElectricCar(String c, int s, int b) {
        super(c, s);  // 親クラス（Car）のコンストラクタを呼ぶ
        battery = b;
    }

    // 追加のメソッド
    void charge() {
        battery = 100;
        System.out.println("充電完了！バッテリー: " + battery + "%");
    }

    void showBattery() {
        System.out.println("バッテリー残量: " + battery + "%");
    }
}
