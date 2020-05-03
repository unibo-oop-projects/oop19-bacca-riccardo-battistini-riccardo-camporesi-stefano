package model.rules;

import model.rules.utils.RulesDatabase;

public interface DriverBehaviour {

    void roadSight(RulesDatabase database);

    void trafficLightSight();
}
