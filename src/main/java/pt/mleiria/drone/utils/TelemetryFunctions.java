package pt.mleiria.drone.utils;

import java.util.function.Function;

public class TelemetryFunctions {

    public static Function<Integer, Double> normalizeCoords = x -> x / Math.pow(10, 7);

    public static  Function<Double, Double> normalizeAltitude = h -> h * 1000.0;

}
