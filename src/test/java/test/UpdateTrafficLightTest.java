package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang3.tuple.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import constraints.DirOfMovement;
import model.entities.trafficlight.PhaseManager;
import model.entities.trafficlight.PhaseManagerImpl;
import model.entities.trafficlight.TrafficLight;
import model.entities.trafficlight.TrafficLight.Phase;
import model.entities.trafficlight.TrafficLightImpl;
import model.environment.Point;

public class UpdateTrafficLightTest {

    private LinkedList<Pair<Phase, Integer>> list;
    private PhaseManager<Phase> phMan;
    private List<TrafficLight> trafficLights;

    private final TrafficLight tr1 = TrafficLightImpl.createTrafficLight(Point.of(1, 2), DirOfMovement.EAST_WEST, Phase.GREEN);
    private final TrafficLight tr2 = TrafficLightImpl.createTrafficLight(Point.of(1, 2), DirOfMovement.EAST_WEST, Phase.RED);
    private final TrafficLight tr3 = TrafficLightImpl.createTrafficLight(Point.of(1, 2), DirOfMovement.EAST_WEST, Phase.GREEN);

    @BeforeEach
    public final void initialize() {

        list = new LinkedList<>();

        list.add(Pair.of(Phase.GREEN, 3));
        list.add(Pair.of(Phase.YELLOW, 1));
        list.add(Pair.of(Phase.RED, 2));
        list.add(Pair.of(Phase.YELLOW, 1));

        phMan = new PhaseManagerImpl<Phase>(list);

        trafficLights = new ArrayList<>();

        trafficLights.add(tr1);
        trafficLights.add(tr2);
        trafficLights.add(tr3);

        phMan.attach(tr1);
        phMan.attach(tr2);
        phMan.attach(tr3);
    }

    @Test
    public void testSinglePhaseChange() {
        /*System.out.println(phMan.getPhaseQueue());
        System.out.println(phMan.getCurrentPhase());
        System.out.println(tr1.getPhases());
        System.out.println(tr1.getCurrentPhase());*/

        for (int i = 0; i < 3; i++) {
            phMan.update();
        }
        assertEquals(Phase.YELLOW, tr1.getCurrentPhase());

        for (int i = 0; i < 1; i++) {
            phMan.update();
        }
        assertEquals(Phase.RED, tr1.getCurrentPhase());

        for (int i = 0; i < 10; i++) {
            phMan.update();
        }
        assertEquals(Phase.GREEN, tr1.getCurrentPhase());

        for (int i = 0; i < 4; i++) {
            phMan.update();
        }
        assertEquals(Phase.RED, tr1.getCurrentPhase());

    }

    @Test
    public void testSyncronizedPhaseChange() {
        for (int i = 0; i < 3; i++) {
            phMan.update();
        }
        assertEquals(Phase.YELLOW, tr1.getCurrentPhase());
        assertEquals(Phase.YELLOW, tr2.getCurrentPhase());

        for (int i = 0; i < 1; i++) {
            phMan.update();
        }
        assertEquals(Phase.RED, tr1.getCurrentPhase());
        assertEquals(Phase.GREEN, tr2.getCurrentPhase());

        for (int i = 0; i < 10; i++) {
            phMan.update();
        }
        assertEquals(Phase.GREEN, tr1.getCurrentPhase());
        assertEquals(Phase.RED, tr2.getCurrentPhase());

    }
}
