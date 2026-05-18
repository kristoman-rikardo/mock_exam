package com.marscolony.part1;

import no.ntnu.tdt4100.ValidationUtils;

public class Task6 {

    /** 
     * {@link ValidationUtils} is a utility class that provides static methods for validating method parameters.
     * 
     * Which of these statements about ValidationUtils are true?
     * 
     * <p>Only uncomment the statement(s) below that are true.
     * You are free to add code in the actual methods to verify the statements, but this is not required to answer the question.
     * </p>
     */
    public void validation_utils_true_false() {
        // TODO Uncomment the line(s) that are true

        ValidationUtils_notBlank_rejects_strings_that_are_only_whitespace();
        ValidationUtils_notNegative_allows_zero_values();
        // ValidationUtils_inRange_uses_exclusive_bounds_for_min_and_max();
        ValidationUtils_inRange_requires_the_value_and_bounds_to_be_comparable_with_each_other();
        // ValidationUtils_notNull_throws_NullPointerException_when_value_is_null();
        ValidationUtils_builds_error_messages_that_include_caller_info_and_parameter_name();
    }

    // The code below is just method stubs for the functions in statements above.
    // You can add code to these methods to verify the statements, but this is not required to answer the question.

    void ValidationUtils_notBlank_rejects_strings_that_are_only_whitespace() {

    }

    void ValidationUtils_notNegative_allows_zero_values() {
    
    }

    void ValidationUtils_inRange_uses_exclusive_bounds_for_min_and_max() {
    
    }

    void ValidationUtils_inRange_requires_the_value_and_bounds_to_be_comparable_with_each_other() {
    
    }

    void ValidationUtils_notNull_throws_NullPointerException_when_value_is_null() {
     
    }

    void ValidationUtils_builds_error_messages_that_include_caller_info_and_parameter_name() {
     
    }

    public static void main(String[] args) {
        Task6 task = new Task6();
        task.validation_utils_true_false();
    }
}
