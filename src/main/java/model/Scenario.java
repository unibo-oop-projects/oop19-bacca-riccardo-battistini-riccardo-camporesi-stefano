package model;

import model.observer.Observer;
import model.rules.StandardDriverBehaviour;
import model.rules.utils.RulesDatabase;

public interface Scenario extends Observer {

    void createEntities();

    void createRulesDatabase();

    StandardDriverBehaviour getBehaviour();

    RulesDatabase getDatabase();

    void update(double deltaTime);
}
