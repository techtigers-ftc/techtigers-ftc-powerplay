package org.firstinspires.ftc.teamcode.outputinstructions;

import team.techtigers.ftc.core.IInstructions;

/**
 * Contains the instructions for the slides
 */
public interface ISlidesInstructions extends IInstructions {
    /**
     * @return The power to be applied to the slide motors
     */
    double getSlidePower();

    /**
     * @return The targeted position of the vertical slides
     */
    double getSlidePosition();
}
