package software.ulpgc.katas.architecture.useCases;

import software.ulpgc.katas.architecture.domain.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculateFibonacciSeriesUseCase implements UseCase{
    private final SeriesSerializer serializer;

    public CalculateFibonacciSeriesUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output execute(Input input){
        Series series = calculate(input.get("n").asInteger());
        return () -> serializer.serialize(series);
    }

    private static Series calculate(int n) {
        Series series = new Series(new int[0]);
        int x = 0;
        int y = 1;
        for (int i = 0; i < n; i++){
            series = series.put(x);
            int z = x + y;
            x = y;
            y = z;
        }
        return series;
    }
}
