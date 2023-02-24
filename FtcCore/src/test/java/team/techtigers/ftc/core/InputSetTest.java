package team.techtigers.ftc.core;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;

import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;

public class InputSetTest {
    @Test
    @DisplayName("Null Inputs")
    public void testNullInputs() {
        assertThrows(IllegalArgumentException.class, () -> {
            InputSet inputSet = new InputSet(null);
        });
    }

    @Test
    @DisplayName("Null State in Init")
    public void testNullStateInInit() {
        InputSet inputSet = new InputSet(new IInput[]{});

        assertThrows(IllegalArgumentException.class, () -> inputSet.init(null));
    }

    @Test
    @DisplayName("Null State in Update")
    public void testNullStateInUpdate() {
        InputSet inputSet = new InputSet(new IInput[]{});

        assertThrows(IllegalArgumentException.class, () -> inputSet.update(null));
    }

    @Test
    @DisplayName("Init test")
    public void testInitTest() {
        State state = State.initialize();
//
//        IInput input1 = mock(IInput.class);
//        IInput input2 = mock(IInput.class);
//        IInput input3 = mock(IInput.class);
//
//        IInput[] inputs = new IInput[]{
//                input1,
//                input2,
//                input3
//        };
//        InputSet inputSet = new InputSet(inputs);
//
//        inputSet.init(state);
//
//        for (IInput input : inputs) {
//            verify(input).init(state);
//        }
    }

    @Test
    @DisplayName("Update test")
    public void testUpdateTest() throws StatePropertyNotFoundException {
        State state = State.initialize();

//        IInput input1 = mock(IInput.class);
//        IInput input2 = mock(IInput.class);
//        IInput input3 = mock(IInput.class);

//        IInput[] inputs = new IInput[]{
//                input1,
//                input2,
//                input3
//        };
//        InputSet inputSet = new InputSet(inputs);
//
//        inputSet.update(state);
//
//        for (IInput input : inputs) {
//            verify(input).update(state);
//        }
    }
}
