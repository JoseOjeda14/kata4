package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.useCases.CalculateFibonacciSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.JsonSeriesSerializer;


public class Main {
    static void main() {
        Javalin.create(Main::init).start(8080);
    }

    private static void init(JavalinConfig javalinConfig) {
        javalinConfig.routes.get("/fibonacci", Main::fibonacci);
    }

    private static void fibonacci(Context context){
        Input input = new ContextInput(context);
        Output output = new CalculateFibonacciSeriesUseCase(new JsonSeriesSerializer()).execute(input);
        context.result(output.result());
    }

}
