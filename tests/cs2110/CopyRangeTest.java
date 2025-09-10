package cs2110;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CopyRangeTest {
    @DisplayName ("WHEN length = src.length = dst.length and srcStart = dstStart = 0, THEN Returns "
            + "'true' and Arrays.equals(src, dst)")
    @Test
    void testFullCopyRange() {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dst = new int[6];
        assertTrue(ArrayUtilities.copyRange(src, 0, dst, 0, 6));
        assertArrayEquals(src, dst);
    }

    @DisplayName ("WHEN srcStart = 0, and all inputs valid, THEN returns 'true'.")

    @Test
    void testBeginningCopyRange() {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dst = new int[6];
        int[] dstExpected = {0, 0, 1, 2, 3, 0};
        assertTrue(ArrayUtilities.copyRange(src, 0, dst, 2, 3));
        assertArrayEquals(dst, dstExpected);
    }


    @DisplayName ("WHEN srcStart + length is out of the bounds of src, THEN returns 'false' and "
            + "does not alter either array.")
    @Test
    void testSrcOutOfBounds() {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dst = new int[6];
        int[] srcInit = {1, 2, 3, 4, 5, 6};
        int[] dstInit = {0, 0, 0, 0, 0, 0};
        assertFalse(ArrayUtilities.copyRange(src, 2, dst, 2, 6));
        assertArrayEquals(src, srcInit);
        assertArrayEquals(dst, dstInit);
    }

    @DisplayName("WHEN the range attempts to go outside of the bounds of dst, THEN method returns 'false' "
            + "and does not alter either array")
    @Test
    void testDstOutOfBounds() {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dst = new int[6];
        int[] srcInit = {1, 2, 3, 4, 5, 6};
        int[] dstInit = {0, 0, 0, 0, 0, 0};
        assertFalse(ArrayUtilities.copyRange(src, 0, dst, 4, 3));
        assertArrayEquals(src, srcInit);
        assertArrayEquals(dst, dstInit);
    }

    @DisplayName("WHEN dstStart or srcStart are out of the bounds of their respective arrays, THEN "
            + "returns 'false' and does not alter either array.")
    @Test
    void testStartOfBounds() {
        int[] src = {1, 2, 3, 4, 5, 6};
        int[] dst = new int[6];
        int[] srcInit = {1, 2, 3, 4, 5, 6};
        int[] dstInit = new int[6];
        assertFalse(ArrayUtilities.copyRange(src, 8, dst, 2, 1));
        assertFalse(ArrayUtilities.copyRange(src, 2, dst, -2, 2));
        assertArrayEquals(src, srcInit);
        assertArrayEquals(dst, dstInit);
    }

    @DisplayName ("WHEN length <0, THEN returns 'false' does not alter either array.")
    @Test
    void testLengthNegative() {
        int[] src = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dst = {1, 3, 5, 2, 3};
        int[] srcInit = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dstInit = {1, 3, 5, 2, 3};
        assertFalse(ArrayUtilities.copyRange(src, 2, dst, 2, -1));
        assertArrayEquals(src, srcInit);
        assertArrayEquals(dst, dstInit);
    }

    @DisplayName ("WHEN length <0, THEN returns 'false' does not alter either array.")
    @Test
    void testLengthZero() {
        int[] src = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dst = {1, 3, 5, 2, 3};
        int[] srcInit = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dstInit = {1, 3, 5, 2, 3};
        assertTrue(ArrayUtilities.copyRange(src, 2, dst, 2, 0));
        assertArrayEquals(src, srcInit);
        assertArrayEquals(dst, dstInit);
    }

    @DisplayName ("WHEN the data range is copied from an array to itself (src = dst), THEN returns "
            + "'true' when valid inputs are used")
    @Test
    void testSameArray() {
        int[] src = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dst = src;
        int[] firstExpected = {8, 9, 8, 9, 3, 4, 3, 1, 6, 1, 3};
        assertTrue(ArrayUtilities.copyRange(src, 0, dst, 2, 4));
        assertArrayEquals(dst, firstExpected);

        assertTrue(ArrayUtilities.copyRange(src, 0, src, 2, 4));
        assertFalse(ArrayUtilities.copyRange(src, 0, src, 2, -4));
        assert(src == dst);

    }


    @DisplayName ("WHEN src integers are not manually initialized (automatically assigned to zero),"
            + " THEN copies those to dst and returns true")
    @Test
    void testNull() {
        int[] src = new int[9];
        int[] dst = {1, 2, 3, 4, 5, 6, 3, 4, 3, 92, 8};
        int[] dstExpected = {1, 2, 0, 0, 5, 6, 3, 4, 3, 92, 8};;

        assertTrue(ArrayUtilities.copyRange(src, 7, dst, 2, 2));
        assertArrayEquals(dst, dstExpected);
    }


    @DisplayName ("WHEN srcStart or dstStart are not 0, but all other inputs valid, THEN "
            + "still returns true and alter the arrays")
    @Test
    void testNotZeroIndex() {
        int[] src = {8, 9, 3, 4, 5, 2, 3, 1, 6, 1, 3};
        int[] dst = {1, 3, 5, 2, 3};
        int[] dstExpected = {5, 2, 3, 2, 3};
        int[] dstExpected2 = {5, 2, 8, 9, 3};
        assertTrue(ArrayUtilities.copyRange(src, 4, dst, 0, 3));
        assertArrayEquals(dst, dstExpected);

        assertTrue(ArrayUtilities.copyRange(src, 0, dst, 2, 3));
        assertArrayEquals(dst, dstExpected2);
    }






}