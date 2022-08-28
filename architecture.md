
<h1> Tech Tigers Software Architecture </h1>

**![](https://lh6.googleusercontent.com/DcgDu6EYNPShDynP4JvaHzvdfIKjD5LN-hXkI4mmRCz0BtQUGDy4Iv6p3HnNEDUJOH88hMJZh_qipI-UDgPOnEgTTX_9GkJJPlZNwvDemOby2vkkkeG_zI7KdOEVF9Sk6HcQAQCiY70PuAk5hs76a1Q)**
<h2> How it works </h2>

The **Input layer** takes inputs from the robot and the drivers, like driver inputs and sensor inputs. Then, they pass these values to the **State** object, which stores all of these input values. The **Maestro** takes these values from the State, and converts it into more clear instructions for the outputs to use. The **Output layer** uses these instructions to perform tasks on the robot, like driving or controlling manipulators. The outputs can also be inputs, in order to tell the other outputs where they are at each point in time. There is also a **Debug Server**, which takes values from the State and the Maestro. It then saves "Snapshots" of the robot at a given time, and passes it to the client through a **Web Socket**, so that users can see the most recent state of the robot remotely.

<h2> Advantages of this System </h2>

This system prioritizes that all outputs know what the other outputs are doing. We do that by consolidating all our inputs in one place, and then having a single set of instructions passed to the outputs. The *Maestro* is able to process the inputs from the *State* in one place, making it easier for outputs to know what other outputs are doing, because they can just read what the instructions are. This design is very simple to understand, from storing inputs in a State, to processing the state into instructions, and the outputs acting on the instructions. The *Debug Server* and *Web Socket* also helps with debugging code, as well as testing certain aspects of the code, because we can see what the state of the robot is while the robot is running. Finally, the fact that outputs can also input to the state helps in telling the system what each output is doing at a given time.

<h2> Other systems considered </h2>
 
 <h3> No State </h3>

A system we used last year was similar to this, but had no *State* object. Without this, we were taking gamepad and sensor inputs and passing it straight to the controller, or in this design, *Maestro*. The main problem with this design is that there is no way for outputs to tell what the other outputs are doing. This caused problems last year,   
and the new design allows us to make outputs also pass inputs to the *State* about what they are doing every loop.

<h3> No Maestro </h3>

Another system we considered had no *Maestro*, and resulted in the *State* being passed directly to the outputs. This design would be simpler, as the *Maestro* requires a lot of logic code to be developed before it can work properly, so simply removing it would be easier. But, doing this means that the outputs would have to do this logic themselves, resulting in more complicated outputs. Also, for outputs to know what the tasks of other outputs are, they would have to recalculate the logic themselves, resulting in repeated calculations. Overall, it is better to use a *Maestro* to control the calculation of instructions for all the outputs.
