public class Main {
    public static void main(String[] args) {
        // 配列で複数のVehicleを管理
        Vehicle[] vehicles = new Vehicle[3];
        vehicles[0] = new Car("赤", 60);
        vehicles[1] = new ElectricCar("青", 80, 50);
        vehicles[2] = new Car("緑", 70);

        // すべてのVehicleを同じように扱える！
        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("--- Vehicle " + (i + 1) + " ---");
            vehicles[i].start();
            vehicles[i].showInfo();
            vehicles[i].stop();
        }
    }
}
