package no.ntnu.tdt4100.marscolony.base;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Timeout;
import org.mockito.Mockito;

import java.util.concurrent.TimeUnit;

import static org.mockito.Mockito.*;

/**
 * Base class for isolated method tests.
 * Provides common utilities for spy-based testing.
 *
 * <p>This class provides helper methods to create isolated tests where:
 * <ul>
 *   <li>One method is tested using the student's implementation</li>
 *   <li>All dependencies are stubbed using Mockito spies</li>
 *   <li>Each test verifies one specific aspect of behavior</li>
 * </ul>
 *
 * <p>Tests using this base class are tagged with "grader" to separate them
 * from student-facing tests.</p>
 */
@Tag("grader")
@Timeout(value = 4, unit = TimeUnit.SECONDS)
public abstract class IsolatedTest {

    /**
     * Creates a spy of the given instance.
     * The spy allows method-specific stubbing while keeping
     * other methods as real implementations.
     *
     * @param instance the instance to spy on
     * @param <T> the type of the instance
     * @return a spy of the instance
     */
    protected <T> T spy(T instance) {
        return Mockito.spy(instance);
    }

    /**
     * Convenience helper with better type inference for constructor calls.
     *
     * @param type the class to instantiate
     * @param args constructor arguments
     * @param <T> the type of the instance
     * @return a spy of a newly created instance
     */
    protected <T> T createSpy(Class<T> type, Object... args) {
        return spy(createInstance(type, args));
    }

    /**
     * Helper to create instances via reflection.
     */
    @SuppressWarnings("unchecked")
    private <T> T createInstance(Class<T> type, Object[] args) {
        try {
            Class<?>[] paramTypes = new Class[args.length];
            for (int i = 0; i < args.length; i++) {
                paramTypes[i] = args[i] != null ? args[i].getClass() : Object.class;
            }

            return type.getConstructor(paramTypes).newInstance(args);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create instance of " + type.getName() +
                " with args: " + java.util.Arrays.toString(args), e);
        }
    }

    /**
     * Verify that a method was called exactly once.
     */
    protected <T> void verifyCalledOnce(T spy) {
        verify(spy, times(1));
    }

    /**
     * Verify that a method was never called.
     */
    protected <T> void verifyNeverCalled(T spy) {
        verify(spy, never());
    }

    /**
     * Verify that a method was called at least once.
     */
    protected <T> void verifyCalledAtLeastOnce(T spy) {
        verify(spy, atLeastOnce());
    }

    /**
     * Verify that a method was called exactly the specified number of times.
     */
    protected <T> void verifyCalledTimes(T spy, int count) {
        verify(spy, times(count));
    }
}