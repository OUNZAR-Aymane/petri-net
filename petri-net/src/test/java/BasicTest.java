package test.java;

import main.java.*;

class BasicTest {
    public static void main(String[] args){
        PetriNet net = new PetriNet();

        Place p1 = net.addPlace(1);
        Place p2 = net.addPlace(3);
        Place p3 = net.addPlace(0);
        Place p4 = net.addPlace(1);

        Transition t = net.addTransition();

        OutArc oa1 = net.addOutArc(p1, t);
        OutArc oa2 = net.addOutArc(p2, t, 2);

        InArc ia1 = net.addInArc(p3, t, 3);
        InArc ia2 = net.addInArc(p4, t);

        // Check initial state
        System.out.println("=== Initial State ===");
        System.out.println("p1 tokens: " + p1.getNumberOfTokens()); // Expected: 1
        System.out.println("p2 tokens: " + p2.getNumberOfTokens()); // Expected: 3
        System.out.println("p3 tokens: " + p3.getNumberOfTokens()); // Expected: 0
        System.out.println("p4 tokens: " + p4.getNumberOfTokens()); // Expected: 1

        boolean initialStateCorrect = p1.getNumberOfTokens() == 1
                && p2.getNumberOfTokens() == 3
                && p3.getNumberOfTokens() == 0
                && p4.getNumberOfTokens() == 1;
        System.out.println("Initial state correct: " + initialStateCorrect);

        // Check arc weights
        System.out.println("\n=== main.java.Arc Weights ===");
        System.out.println("oa1 weight: " + oa1.getWeight()); // Expected: 1 (default)
        System.out.println("oa2 weight: " + oa2.getWeight()); // Expected: 2
        System.out.println("ia1 weight: " + ia1.getWeight()); // Expected: 3
        System.out.println("ia2 weight: " + ia2.getWeight()); // Expected: 1 (default)

        boolean arcWeightsCorrect = oa1.getWeight() == 1
                && oa2.getWeight() == 2
                && ia1.getWeight() == 3
                && ia2.getWeight() == 1;
        System.out.println("main.java.Arc weights correct: " + arcWeightsCorrect);

        // Check if transition is enabled
        System.out.println("\n=== main.java.Transition State ===");
        System.out.println("main.java.Transition enabled: " + t.isEnabled()); // Expected: true

        boolean transitionEnabledCorrect = t.isEnabled() == true;
        System.out.println("main.java.Transition enabled check correct: " + transitionEnabledCorrect);

        // Fire the transition
        System.out.println("\n=== Firing main.java.Transition ===");
        t.fire();

        // Check final state
        System.out.println("\n=== Final State ===");
        System.out.println("p1 tokens: " + p1.getNumberOfTokens()); // Expected: 0 (1-1)
        System.out.println("p2 tokens: " + p2.getNumberOfTokens()); // Expected: 1 (3-2)
        System.out.println("p3 tokens: " + p3.getNumberOfTokens()); // Expected: 3 (0+3)
        System.out.println("p4 tokens: " + p4.getNumberOfTokens()); // Expected: 2 (1+1)

        boolean finalStateCorrect = p1.getNumberOfTokens() == 0
                && p2.getNumberOfTokens() == 1
                && p3.getNumberOfTokens() == 3
                && p4.getNumberOfTokens() == 2;
        System.out.println("Final state correct: " + finalStateCorrect);

        // Try firing again (should fail)
        System.out.println("\n=== Second Fire Attempt ===");
        System.out.println("main.java.Transition enabled: " + t.isEnabled()); // Expected: false

        boolean secondCheckCorrect = !t.isEnabled();
        System.out.println("Second enabled check correct: " + secondCheckCorrect);

        boolean exceptionThrown = false;
        try {
            t.fire();
            System.out.println("ERROR: Should have thrown exception!");
        } catch (IllegalStateException e) {
            System.out.println("Correctly prevented firing: " + e.getMessage());
            exceptionThrown = true;
        }
        System.out.println("Exception correctly thrown: " + exceptionThrown);

        // Overall test result
        System.out.println("\n=== OVERALL TEST RESULT ===");
        boolean allTestsPassed = initialStateCorrect
                && arcWeightsCorrect
                && transitionEnabledCorrect
                && finalStateCorrect
                && secondCheckCorrect
                && exceptionThrown;
        System.out.println("ALL TESTS PASSED: " + allTestsPassed);
    }
}