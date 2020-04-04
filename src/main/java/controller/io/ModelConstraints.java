package controller.io;

import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;

public final class ModelConstraints {

    private ModelConstraints() {
    }

    private static final int MINROADS = 1;
    private static final int MAXROADS = 4;
    private static final int MINTRAFFICLIGHTS = 1;
    private static final int MAXTRAFFICLIGHTS = 4;
    private static final int MINTOTALCARS = 4;
    private static final int MAXTOTALCARS = 60;
    private static final int MINLANESPERROAD = 1;
    private static final int MAXLANESPERROAD = 2;

    private static final RangeMap<Integer, String> LIMITS = new ImmutableRangeMap.Builder<Integer, String>()
            .put(Range.open(MINROADS, MAXROADS), "roads")
            .put(Range.open(MINROADS, MAXROADS), "roads")
            .put(Range.open(MINTRAFFICLIGHTS, MAXTRAFFICLIGHTS), "traffic_Lights")
            .put(Range.open(MINTOTALCARS, MAXTOTALCARS), "totalCars")
            .put(Range.open(MINLANESPERROAD, MAXLANESPERROAD), "roadLanes")
            .build();



    public static RangeMap<Integer, String> getLimits() {
        return LIMITS;
    }
}
