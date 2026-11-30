package bank.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 - White-box tests for FeesCalculator.calculateTransferFee - non-student branch.
    - Technique used: basis path testing on the CFG of calculateTransferFee.
    - Cyclomatic complexity of the method:
        - 15 decision nodes (79; 80, 81, 82, 88, 95, 96, 102; 110, 111, 112, 118, 125, 126, 132)
        - V(G) = 15 + 1 = 16   (verify: E - N + 2 = 78 - 64 + 2 = 16)
        - 8 of the 16 basis paths pass through the non-student branch and are tested here.
    - Baseline p1 = normal non-student execution through the maximum number of
        - decisions (79, 110, 125, 132). Each other path flips one decision of an
        - existing path:
            - p1  Original (baseline)  77-79-109-110-124-125-131-132-134-135-136-137-138-139-142-144
            - p2  Flip p1 at 132       77-79-109-110-124-125-131-132-133-136-137-138-139-142-144
            - p3  Flip p1 at 125       77-79-109-110-124-125-126-128-129-130-137-138-139-142-144
            - p4  Flip p3 at 126       77-79-109-110-124-125-126-127-130-137-138-139-142-144
            - p5  Flip p1 at 110       77-79-109-110-111-117-118-120-121-122-123-138-139-142-144
            - p6  Flip p5 at 118       77-79-109-110-111-117-118-119-122-123-138-139-142-144
            - p7  Flip p5 at 111       77-79-109-110-111-112-114-115-116-123-138-139-142-144
            - p8  Flip p7 at 112       77-79-109-110-111-112-113-116-123-138-139-142-144
    - Oracle: every expected fee comes from the Assignment 2 transfer specification.
        - expected fee = amount x (spec percentage / 100)
    - All paths are feasible: each decision tests a different, independent
        - parameter, so we can reach every combination of outcomes through direct inputs.
 */
public class TransferFeesNonStudentTest {

    // Tolerance for floating-point fee comparisons.
    private static final double DELTA = 1e-6;

    private FeesCalculator calculator;

    @BeforeEach
    public void setUp() {
        calculator = new FeesCalculator();
    }

    @Test
    @DisplayName("TNS1 - p1 baseline: non-student, amount >= 100, from >= 1000, to >= 1000 -> 0.25%")
    public void testNonStudentTransferPath1() {
        // Basis path p1 (baseline):
        // 77-79-109-110-124-125-131-132-134-135-136-137-138-139-142-144
        // Spec: non-student, $100 or more, from $1,000 or more, otherwise -> 0.25%
        // Expected: 100.00 x 0.0025 = 0.25
        double fee = calculator.calculateTransferFee(100.00, 1000.00, 1000.00, false);
        assertEquals(0.25, fee, DELTA);
    }

    @Test
    @DisplayName("TNS2 - p2 (flip p1 at 132): non-student, amount >= 100, from >= 1000, to < 1000 -> 0.5%")
    public void testNonStudentTransferPath2() {
        // Basis path p2 = p1 with decision 132 flipped:
        // 77-79-109-110-124-125-131-132-133-136-137-138-139-142-144
        // Spec: non-student, $100 or more, from $1,000 or more, to less than $1,000 -> 0.5%
        // Expected: 100.00 x 0.005 = 0.50
        double fee = calculator.calculateTransferFee(100.00, 1000.00, 500.00, false);
        assertEquals(0.50, fee, DELTA);
    }

    @Test
    @DisplayName("TNS3 - p3 (flip p1 at 125): non-student, amount >= 100, from < 1000, to >= 1000 -> 0.05%")
    public void testNonStudentTransferPath3() {
        // Basis path p3 = p1 with decision 125 flipped:
        // 77-79-109-110-124-125-126-128-129-130-137-138-139-142-144
        // Spec: non-student, $100 or more, from less than $1,000, otherwise -> 0.05%
        // Expected: 100.00 x 0.0005 = 0.05
        double fee = calculator.calculateTransferFee(100.00, 500.00, 1000.00, false);
        assertEquals(0.05, fee, DELTA);
    }

    @Test
    @DisplayName("TNS4 - p4 (flip p3 at 126): non-student, amount >= 100, from < 1000, to < 1000 -> 0.1%")
    public void testNonStudentTransferPath4() {
        // Basis path p4 = p3 with decision 126 flipped:
        // 77-79-109-110-124-125-126-127-130-137-138-139-142-144
        // Spec: non-student, $100 or more, from less than $1,000, to less than $1,000 -> 0.1%
        // Expected: 100.00 x 0.001 = 0.10
        double fee = calculator.calculateTransferFee(100.00, 500.00, 500.00, false);
        assertEquals(0.10, fee, DELTA);
    }

    @Test
    @DisplayName("TNS5 - p5 (flip p1 at 110): non-student, amount < 100, from >= 1000, to >= 1000 -> 0.5%")
    public void testNonStudentTransferPath5() {
        // Basis path p5 = p1 with decision 110 flipped:
        // 77-79-109-110-111-117-118-120-121-122-123-138-139-142-144
        // Spec: non-student, less than $100, from $1,000 or more, otherwise -> 0.5%
        // Expected: 10.00 x 0.005 = 0.05
        double fee = calculator.calculateTransferFee(10.00, 1000.00, 1000.00, false);
        assertEquals(0.05, fee, DELTA);
    }

    @Test
    @DisplayName("TNS6 - p6 (flip p5 at 118): non-student, amount < 100, from >= 1000, to < 1000 -> 1%")
    public void testNonStudentTransferPath6() {
        // Basis path p6 = p5 with decision 118 flipped:
        // 77-79-109-110-111-117-118-119-122-123-138-139-142-144
        // Spec: non-student, less than $100, from $1,000 or more, to less than $1,000 -> 1%
        // Expected: 10.00 x 0.01 = 0.10
        double fee = calculator.calculateTransferFee(10.00, 1000.00, 500.00, false);
        assertEquals(0.10, fee, DELTA);
    }

    @Test
    @DisplayName("TNS7 - p7 (flip p5 at 111): non-student, amount < 100, from < 1000, to >= 1000 -> 0.1%")
    public void testNonStudentTransferPath7() {
        // Basis path p7 = p5 with decision 111 flipped:
        // 77-79-109-110-111-112-114-115-116-123-138-139-142-144
        // Spec: non-student, less than $100, from less than $1,000, otherwise -> 0.1%
        // Expected: 10.00 x 0.001 = 0.01
        double fee = calculator.calculateTransferFee(10.00, 500.00, 1000.00, false);
        assertEquals(0.01, fee, DELTA);
    }

    @Test
    @DisplayName("TNS8 - p8 (flip p7 at 112): non-student, amount < 100, from < 1000, to < 1000 -> 0.2%")
    public void testNonStudentTransferPath8() {
        // Basis path p8 = p7 with decision 112 flipped:
        // 77-79-109-110-111-112-113-116-123-138-139-142-144
        // Spec: non-student, less than $100, from less than $1,000, to less than $1,000 -> 0.2%
        // Expected: 10.00 x 0.002 = 0.02
        double fee = calculator.calculateTransferFee(10.00, 500.00, 500.00, false);
        assertEquals(0.02, fee, DELTA);
    }
}
