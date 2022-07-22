package org.firstinspires.ftc.teamcode;

import java.util.ArrayList;

import team.techtigers.ftc.core.Observer;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.Subject;

public class Commander extends Subject {
    public State state;

    public Commander(State state){
        super(state);
    }

    ArrayList<Observer> observers = new ArrayList<>();

}