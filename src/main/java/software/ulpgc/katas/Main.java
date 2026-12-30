package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;


public class Main {
    static void main() {
        Javalin.create(Main::init).start(8080);
    }

    private static void init(JavalinConfig javalinConfig) {
        javalinConfig.routes.get("/fibonacci", context -> fibonacci(context));
    }

    private static void fibonacci(Context context) {
        int n = Integer.parseInt(context.queryParam("n"));
        context.result(new Gson().toJson(fibonacci((n))));
    }

    private static int[] fibonacci(int n) {
        int[] values = new int[n];
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i++){
            values[i] = a;
            int c = a + b;
            a = b;
            b = c;
        }
        return values;
    }
}
