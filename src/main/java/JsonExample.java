import com.google.gson.Gson;

public class JsonExample {
    public static void main(String[] args) {
        // CarオブジェクトをJSONに変換
        Car car = new Car("赤", 60);

        Gson gson = new Gson();
        String json = gson.toJson(car);

        System.out.println("JSONに変換:");
        System.out.println(json);

        // JSONをCarオブジェクトに変換
        String jsonString = "{\"color\":\"青\",\"speed\":80}";
        Car car2 = gson.fromJson(jsonString, Car.class);

        System.out.println("\nJSONから変換:");
        car2.showInfo();
    }
}
