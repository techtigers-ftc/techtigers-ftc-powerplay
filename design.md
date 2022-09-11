
<h1> Tech Tigers Software Design </h1>

<h2> Architecture </h2>

**![](https://lh6.googleusercontent.com/DcgDu6EYNPShDynP4JvaHzvdfIKjD5LN-hXkI4mmRCz0BtQUGDy4Iv6p3HnNEDUJOH88hMJZh_qipI-UDgPOnEgTTX_9GkJJPlZNwvDemOby2vkkkeG_zI7KdOEVF9Sk6HcQAQCiY70PuAk5hs76a1Q)**
<h3> How it works </h3>

The **Input layer** takes inputs from the robot and the drivers, like driver inputs and sensor inputs. Then, they pass these values to the **State** object, which stores all of these input values. The **Maestro** takes these values from the State, and converts it into more clear instructions for the outputs to use. The **Output layer** uses these instructions to perform tasks on the robot, like driving or controlling manipulators. The outputs can also be inputs, in order to tell the other outputs where they are at each point in time. There is also a **Debug Server**, which takes values from the State and the Maestro. It then saves "Snapshots" of the robot at a given time, and passes it to the client through a **Web Socket**, so that users can see the most recent state of the robot remotely.

<h3> Advantages of this System </h3>

This system prioritizes that all outputs know what the other outputs are doing. We do that by consolidating all our inputs in one place, and then having a single set of instructions passed to the outputs. The *Maestro* is able to process the inputs from the *State* in one place, making it easier for outputs to know what other outputs are doing, because they can just read what the instructions are. This design is very simple to understand, from storing inputs in a State, to processing the state into instructions, and the outputs acting on the instructions. The *Debug Server* and *Web Socket* also helps with debugging code, as well as testing certain aspects of the code, because we can see what the state of the robot is while the robot is running. Finally, the fact that outputs can also input to the state helps in telling the system what each output is doing at a given time.

<h3> Other systems considered </h2>
 
- **No State**

A system we used last year was similar to this, but had no *State* object. Without this, we were taking gamepad and sensor inputs and passing it straight to the controller, or in this design, *Maestro*. The main problem with this design is that there is no way for outputs to tell what the other outputs are doing. This caused problems last year,   
and the new design allows us to make outputs also pass inputs to the *State* about what they are doing every loop.

- **No Maestro**

Another system we considered had no *Maestro*, and resulted in the *State* being passed directly to the outputs. This design would be simpler, as the *Maestro* requires a lot of logic code to be developed before it can work properly, so simply removing it would be easier. But, doing this means that the outputs would have to do this logic themselves, resulting in more complicated outputs. Also, for outputs to know what the tasks of other outputs are, they would have to recalculate the logic themselves, resulting in repeated calculations. Overall, it is better to use a *Maestro* to control the calculation of instructions for all the outputs.

<h2> Input Design </h2>

![Input System](inputSystem.jpg)

Our input system has all inputs implementing the IInput interface. These inputs will have an update function, which will allow each input to update its value to the State. In order to call all levels of the input, we implement multiple levels of inputs. We have a root input, which calls every other input. The level 1 inputs are called first, followed by level 2 and 3. The level 2 inputs use values from the level one inputs in order to calculate something. For example, We can calculate the robot's velocity by measuring the position over time. This allows us to put many different values in the state, which can be used later to create instructions.

<h2> Output Design </h2>

Last year, we faced an issue with the dropper basket not being synced with the intake basket. For example, the input basket would toss a piece of freight backward, but the dropper basket would not be there to catch it, and the freight would be lost. Implementing the Maestro would solve this problem, as detecting that the intake basket has been instructed to toss the freight backward, it would automatically lower the dropper arm.

  
![](https://lh5.googleusercontent.com/UfyU9N2KEWWt0Lr6mLCWcw7MXVJG8IHdqPJ32mYiuPrhpFPgSpkgg9vn1PMhkzcvgFXuA5MAxdUTigdGNkHGYtkITZyjjPaIG9CTlhXBud-zghHPA3y5J-_4H2dHCPpK3rUW8YDAUEZi2OUOLwlrnYfKkco-xt2ZHGY09i7s9X13bDcsOmUfmQ8QYA)

The current proposed system is an Observer Pattern, which consists of an “Observable” (or “Subject”) and several “Observers”. The Observable, which in this case is the Maestro, will send data in some form (in this case a set of instructions) to its Observers, which after receiving data will act on it, which in this case could be the drive system driving at a certain power and angle.

This system makes the output system much more streamlined, as there exists only one loop to make outputs, through the Maestro. This eliminates the risk of conflicting output requests, and simplifies the output pathway. To get input from the outputs, for example in a PID controller, each of the outputs can also implement an input, creating a symmetric circular input/output system.

  

A major issue with the Maestro as explained so far is that with so many cases similar to the one described above, the Maestro would be a very large class. To remedy this, implementing a set of Subprocess classes has been proposed. The Subprocesses will compute results to specific tasks, for example computing way points for a spline curve path.

<h2> Server Design </h2>

There are many parts of the Server Design:

1. **Logs**

Logs are an integral part of debugging, and the FTC-SDK that is provided does not allow us to have a stream of logs displayed on the control hub, so we had to find another way of displaying logs. For this, we will use the tinyLogger library to be able to write logs from any part of our system. Then we will use a custom writer that will push those logs to buffer. This buffer will hold the log entries until the server pushes them out to the user. Our debug server will read from this log buffer, and push new logs down to any open WebSocket connections. We will then display them in order of importance using Alpine JS. We are using WebSocket connections to be able to push data without the user requesting it, and so that the user can send data back up to the server. We decided to use Alpine JS because it is a lightweight framework that does not require a long time to learn, and so we could get it working quickly.

  

2. **Graphs**

We will again use tinyLogger to push down tagged logs. These tags will help us identify which logs contain graphing data, and which contain data meant for the user to read. We will then use React JS to parse that data and draw the graphs on the screen.

  

3. **Runtime Values**

On our web server, we will have input boxes that will allow us to be able to set runtime variables. These values will be read and sent to the debug server via a WebSocket connection. The debug server will then take these inputs and store them in state for the robot to read on startup. Examples of runtime values are PID constants, time intervals between movements, and motor speeds.

  
Here is what the webpage that gets pulled from the server should look like:

**![](debugServer.jpg)**
