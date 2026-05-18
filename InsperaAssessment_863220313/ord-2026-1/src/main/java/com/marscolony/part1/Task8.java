package com.marscolony.part1;

import no.ntnu.tdt4100.part1.AbstractTask8;

public class Task8 extends AbstractTask8 {

    /**
     * Consider the following code:
     *
     * <pre>{@code
     * IColonist colonist = new Colonist("C1", "Alice", Specialty.ENGINEER, 80);
     * colonist.reduceSanity(20);
     * Object obj = colonist;
     * }</pre>
     *
     * <p>{@code IColonist} is an interface that extends {@code Comparable<IColonist>}.
     * {@code Colonist} is a class that implements {@code IColonist}
     * and overrides {@code toString()}.</p>
     *
     * <p>Only uncomment the statement(s) below that are true.</p>
     */
    public void polymorphism_and_types() {
        // TODO Uncomment the line(s) that are true

        The_expression_obj_instanceof_Colonist_evaluates_to_true();
        The_line_Colonist_c_equals_colonist_compiles_without_a_cast();
        // Calling_obj_toString_causes_a_compilation_error();
        // The_expression_obj_instanceof_Comparable_evaluates_to_true();
        The_line_obj_reduceSanity_10_compiles_without_a_cast();
        After_reduceSanity_both_colonist_and_obj_reflect_the_same_sanity_level();
    }
}
