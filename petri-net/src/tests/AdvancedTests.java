package tests;

import main.*;

class AdvancedTests {
    private static int testsPassed = 0;
    private static int testsFailed = 0;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   PETRI NET TEST SUITE");
        System.out.println("========================================\n");

        // Run all test groups
        testArcWeightsAndTokenFlow();
        testPlaceValidation();
        testArcValidation();
        testTransitionFiring();
        testRemoveMethods();
        testWeightValidation();

        // Print summary
        printTestSummary();
    }

    // Helper method to assert and track results
    private static void assertTrue(String testName, boolean condition) {
        if (condition) {
            System.out.println("✓ PASS: " + testName);
            testsPassed++;
        } else {
            System.out.println("✗ FAIL: " + testName);
            testsFailed++;
        }
    }

    private static void assertException(String testName, Runnable code, Class<? extends Exception> expectedException) {
        try {
            code.run();
            System.out.println("✗ FAIL: " + testName + " (no exception thrown)");
            testsFailed++;
        } catch (Exception e) {
            if (expectedException.isInstance(e)) {
                System.out.println("✓ PASS: " + testName);
                testsPassed++;
            } else {
                System.out.println("✗ FAIL: " + testName + " (wrong exception: " + e.getClass().getSimpleName() + ")");
                testsFailed++;
            }
        }
    }

    private static void testArcWeightsAndTokenFlow() {
        System.out.println("=== Test Group: Arc Weights and Token Flow ===");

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

        assertTrue("Default OutArc weight is 1", oa1.getWeight() == 1);
        assertTrue("Custom OutArc weight is 2", oa2.getWeight() == 2);
        assertTrue("Default InArc weight is 1", ia2.getWeight() == 1);
        assertTrue("Custom InArc weight is 3", ia1.getWeight() == 3);

        System.out.println();
    }

    private static void testPlaceValidation() {
        System.out.println("=== Test Group: Place Validation ===");

        PetriNet net = new PetriNet();

        // Test negative tokens on creation
        assertException(
                "Place creation rejects negative tokens",
                () -> net.addPlace(-1),
                IllegalArgumentException.class
        );

        // Test adding negative tokens
        Place p = net.addPlace(5);
        assertException(
                "addTokens rejects negative values",
                () -> p.addTokens(-1),
                IllegalArgumentException.class
        );

        // Test removing negative tokens
        assertException(
                "removeTokens rejects negative values",
                () -> p.removeTokens(-1),
                IllegalArgumentException.class
        );

        // Test removing more tokens than available
        assertException(
                "removeTokens rejects insufficient tokens",
                () -> p.removeTokens(10),
                IllegalArgumentException.class
        );

        // Test valid token operations
        p.addTokens(3);
        assertTrue("addTokens works correctly", p.getNumberOfTokens() == 8);

        p.removeTokens(5);
        assertTrue("removeTokens works correctly", p.getNumberOfTokens() == 3);

        System.out.println();
    }

    private static void testArcValidation() {
        System.out.println("=== Test Group: Arc Validation ===");

        PetriNet net = new PetriNet();
        Place p = net.addPlace(5);
        Transition t = net.addTransition();

        // Test duplicate InArc
        net.addInArc(p, t);
        assertException(
                "Duplicate InArc is rejected",
                () -> net.addInArc(p, t),
                IllegalArgumentException.class
        );

        // Test duplicate OutArc
        net.addOutArc(p, t);
        assertException(
                "Duplicate OutArc is rejected",
                () -> net.addOutArc(p, t),
                IllegalArgumentException.class
        );

        System.out.println();
    }

    private static void testTransitionFiring() {
        System.out.println("=== Test Group: Transition Firing ===");

        PetriNet net = new PetriNet();
        Place p1 = net.addPlace(3);
        Place p2 = net.addPlace(2);
        Place p3 = net.addPlace(0);
        Transition t = net.addTransition();

        net.addOutArc(p1, t, 2);
        net.addOutArc(p2, t, 1);
        net.addInArc(p3, t, 3);

        // Test enabled transition
        assertTrue("Transition is enabled with sufficient tokens", t.isEnabled());

        t.fire();
        assertTrue("p1 tokens after firing", p1.getNumberOfTokens() == 1);
        assertTrue("p2 tokens after firing", p2.getNumberOfTokens() == 1);
        assertTrue("p3 tokens after firing", p3.getNumberOfTokens() == 3);

        // Test disabled transition
        assertTrue("Transition is disabled after tokens consumed", !t.isEnabled());

        assertException(
                "Firing disabled transition throws exception",
                t::fire,
                IllegalStateException.class
        );

        System.out.println();
    }

    private static void testRemoveMethods() {
        System.out.println("=== Test Group: Remove Methods ===");

        PetriNet net = new PetriNet();
        Place p1 = net.addPlace(5);
        Place p2 = net.addPlace(3);
        Transition t1 = net.addTransition();
        Transition t2 = net.addTransition();

        InArc ia1 = net.addInArc(p1, t1);
        InArc ia2 = net.addInArc(p2, t1);
        OutArc oa1 = net.addOutArc(p1, t2);
        OutArc oa2 = net.addOutArc(p2, t2);

        // Test removeInArc
        int initialInArcCount = p1.getInArcs().size();
        net.removeInArc(ia1);
        assertTrue("InArc removed from place", p1.getInArcs().size() == initialInArcCount - 1);
        assertTrue("InArc removed from transition", !t1.getInArcs().contains(ia1));

        // Test removeOutArc
        int initialOutArcCount = p1.getOutArcs().size();
        net.removeOutArc(oa1);
        assertTrue("OutArc removed from place", p1.getOutArcs().size() == initialOutArcCount - 1);
        assertTrue("OutArc removed from transition", !t2.getOutArcs().contains(oa1));

        // Test removePlace (should remove associated arcs)
        int initialPlaceInArcs = p2.getInArcs().size();
        int initialPlaceOutArcs = p2.getOutArcs().size();
        net.removePlace(p2);
        assertTrue("Place's InArcs removed from transition", t1.getInArcs().size() == 0);
        assertTrue("Place's OutArcs removed from transition", t2.getOutArcs().size() == 0);

        // Test removeTransition (should remove associated arcs)
        Place p3 = net.addPlace(2);
        Transition t3 = net.addTransition();
        net.addInArc(p3, t3);
        net.addOutArc(p3, t3);

        net.removeTransition(t3);
        assertTrue("Transition's InArcs removed from place", p3.getInArcs().size() == 0);
        assertTrue("Transition's OutArcs removed from place", p3.getOutArcs().size() == 0);

        System.out.println();
    }

    private static void testWeightValidation() {
        System.out.println("=== Test Group: Weight Validation ===");

        PetriNet net = new PetriNet();
        Place p = net.addPlace(5);
        Transition t = net.addTransition();

        // Test weight < 1 on arc creation
        assertException(
                "InArc creation rejects weight < 1",
                () -> net.addInArc(p, t, 0),
                IllegalArgumentException.class
        );

        Place p2 = net.addPlace(5);
        Transition t2 = net.addTransition();
        assertException(
                "OutArc creation rejects weight < 1",
                () -> net.addOutArc(p2, t2, -1),
                IllegalArgumentException.class
        );

        // Test setWeight with invalid value
        Place p3 = net.addPlace(5);
        Transition t3 = net.addTransition();
        InArc ia = net.addInArc(p3, t3, 2);

        assertException(
                "setWeight rejects weight < 1",
                () -> ia.setWeight(0),
                IllegalArgumentException.class
        );

        // Test valid setWeight
        ia.setWeight(5);
        assertTrue("setWeight updates weight correctly", ia.getWeight() == 5);

        System.out.println();
    }

    private static void printTestSummary() {
        System.out.println("========================================");
        System.out.println("   TEST SUMMARY");
        System.out.println("========================================");
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);
        System.out.println("Total Tests:  " + (testsPassed + testsFailed));
        System.out.println("Success Rate: " +
                String.format("%.1f%%", (testsPassed * 100.0) / (testsPassed + testsFailed)));
        System.out.println("========================================");

        if (testsFailed == 0) {
            System.out.println("✓ ALL TESTS PASSED!");
        } else {
            System.out.println("✗ SOME TESTS FAILED");
        }
    }
}
