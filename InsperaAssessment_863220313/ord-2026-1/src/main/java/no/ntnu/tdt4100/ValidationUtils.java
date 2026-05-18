package no.ntnu.tdt4100;

/**
 * Utility class for validating method parameters and arguments.
 * <p>
 * This class provides static validation methods that throw
 * {@link IllegalArgumentException} with
 * detailed error messages including caller information, parameter names, and
 * validation
 * requirements.
 * </p>
 * <p>
 * All validation methods return the validated value, allowing for fluent inline
 * validation:
 * 
 * <pre>
 * this.username = ValidationUtils.notBlank(username, "username");
 * this.age = ValidationUtils.notNegative(age, "age");
 * </pre>
 * </p>
 */
public class ValidationUtils {

    /**
     * Private constructor to prevent instantiation.
     */
    private ValidationUtils() {
    }

    /**
     * Retrieves information about the caller of the validation method.
     * <p>
     * This method examines the stack trace to determine which class, method, file,
     * and line number
     * called the validation method. This information is used to provide detailed
     * error messages.
     * </p>
     *
     * @return a formatted string containing caller class, method, file, and line
     *         number
     */
    private static String getCallerInfo() {
        StackTraceElement caller = Thread.currentThread().getStackTrace()[3];
        return String.format("%s.%s(%s:%d)", caller.getClassName(), caller.getMethodName(),
                caller.getFileName(), caller.getLineNumber());
    }

    /**
     * Builds a detailed error message including caller information, parameter name,
     * and validation
     * requirement.
     *
     * @param paramName   the name of the parameter being validated
     * @param requirement a description of the validation requirement that was
     *                    violated
     * @return a formatted error message string
     */
    private static String buildMessage(String paramName, String requirement) {
        return String.format("[%s] Parameter '%s' %s", getCallerInfo(), paramName, requirement);
    }

    /**
     * Validates that the given object is not null.
     *
     * @param <T>       the type of the object being validated
     * @param o         the object to validate
     * @param paramName the name of the parameter (used in error messages)
     * @return the validated object (same as input)
     * @throws IllegalArgumentException if the object is null
     */
    public static <T> T notNull(T o, String paramName) {
        if (o == null)
            throw new IllegalArgumentException(buildMessage(paramName, "cannot be null"));
        return o;
    }

    /**
     * Validates that the given string is not null and not blank (empty or
     * whitespace-only).
     * <p>
     * A string is considered blank if it is null, empty, or contains only
     * whitespace characters.
     * </p>
     *
     * @param s         the string to validate
     * @param paramName the name of the parameter (used in error messages)
     * @return the validated string (same as input)
     * @throws IllegalArgumentException if the string is null or blank
     */
    public static String notBlank(String s, String paramName) {
        notNull(s, paramName);
        if (s.trim().isEmpty())
            throw new IllegalArgumentException(buildMessage(paramName, "cannot be blank"));
        return s;
    }

    /**
     * Validates that the given number is not null and not negative.
     * <p>
     * A number is considered negative if its double value is less than 0.0. Zero
     * and positive
     * numbers are valid.
     * </p>
     *
     * @param <T>       the type of the number, must extend {@link Number}
     * @param n         the number to validate
     * @param paramName the name of the parameter (used in error messages)
     * @return the validated number (same as input)
     * @throws IllegalArgumentException if the number is null or negative
     */
    public static <T extends Number> T notNegative(T n, String paramName) {
        notNull(n, paramName);
        if (Double.compare(n.doubleValue(), 0.0) < 0)
            throw new IllegalArgumentException(buildMessage(paramName, "cannot be negative"));
        return n;
    }

    /**
     * Validates that the given number is not null and falls within the specified
     * range (inclusive).
     * <p>
     * The validation checks if the number is greater than or equal to {@code min}
     * and less than or
     * equal to {@code max}. All comparisons are performed using the double values
     * of the numbers.
     * </p>
     *
     * @param <T>       the type of the number being validated, must extend
     *                  {@link Number}
     * @param n         the number to validate
     * @param min       the minimum acceptable value (inclusive)
     * @param max       the maximum acceptable value (inclusive)
     * @param paramName the name of the parameter (used in error messages)
     * @return the validated number (same as input)
     * @throws IllegalArgumentException if the number is null or outside the
     *                                  specified range
     */
    public static <T extends Number> T inRange(T n, Number min, Number max, String paramName) {
        notNull(n, paramName);
        double val = n.doubleValue();
        if (val < min.doubleValue() || val > max.doubleValue())
            throw new IllegalArgumentException(buildMessage(paramName,
                    String.format("must be between %s and %s (was: %s)", min, max, n)));
        return n;
    }
}
