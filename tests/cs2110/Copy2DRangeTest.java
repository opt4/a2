package cs2110;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class Copy2DRangeTest {

    @Test
    @DisplayName("WHEN copying full valid submatrix, THEN values are copied and returns true")
    void testNormalCopy() {
        int[][] src = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] dst = new int[3][3];
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, 3, 3));
        assertArrayEquals(src[0], dst[0]);
        assertArrayEquals(src[1], dst[1]);
        assertArrayEquals(src[2], dst[2]);
    }

    @Test
    @DisplayName("WHEN copying full valid submatrix to itself, THEN values are copied and returns true")
    void testFullSelfCopy() {
        int[][] src = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int[][] exp = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, src, 0, 0, 3, 3));
        assertArrayEquals(src[0], exp[0]);
        assertArrayEquals(src[1], exp[1]);
        assertArrayEquals(src[2], exp[2]);
    }

    @Test
    @DisplayName("WHEN copying zero height or width, THEN returns true and makes no changes")
    void testZeroHeightOrWidth() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = {{9,9}, {9,9}};
        int[][] dstInit = {{9,9}, {9,9}};
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, 0, 2));
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, 2, 0));
        assertArrayEquals(dstInit[0], dst[0]);
        assertArrayEquals(dstInit[1], dst[1]);
    }

    @Test
    @DisplayName("WHEN height or width is negative, THEN returns false")
    void testNegativeHeightWidth() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = new int[2][2];
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, -1, 2));
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, 2, -1));
    }

    @Test
    @DisplayName("WHEN srcI or dstI is negative, THEN returns false")
    void testNegativeRowIndex() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = new int[2][2];
        assertFalse(ArrayUtilities.copy2DRange(src, -1, 0, dst, 0, 0, 1, 1));
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, -1, 0, 1, 1));
    }

    @Test
    @DisplayName("WHEN srcJ or dstJ is negative, THEN returns false")
    void testNegativeColIndex() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = new int[2][2];
        assertFalse(ArrayUtilities.copy2DRange(src, 0, -1, dst, 0, 0, 1, 1));
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, -1, 1, 1));
    }

    @Test
    @DisplayName("WHEN height exceeds src or dst rows, THEN returns false")
    void testHeightExceeds() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = new int[2][2];
        assertFalse(ArrayUtilities.copy2DRange(src, 1, 0, dst, 0, 0, 5, 1));
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, 1, 0, 5, 1));
    }

    @Test
    @DisplayName("WHEN width exceeds src or dst row length, THEN returns false")
    void testWidthExceeds() {
        int[][] src = {{1,2}, {3,4}};
        int[][] dst = new int[2][2];
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 1, dst, 0, 0, 2, 5));
        assertFalse(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 1, 2, 5));
    }

    @Test
    @DisplayName("WHEN src == dst and valid inputs, THEN returns true and modifies array")
    void testSelfCopy() {
        int[][] src = {
                {1,2,3},
                {4,5,6}
        };
        int[][] exp = {{1,2,3},{1,2,3}};
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, src, 1, 0, 1, 3));
        assertArrayEquals(exp, src);
    }



    @Test
    @DisplayName("WHEN ragged arrays are used and widths are valid, THEN copy succeeds")
    void testRaggedArrays() {
        int[][] src = {
                {1,2},
                {1,2,3,4},
                {5,6}
        };
        int[][] dst = {
                {9,9,9,9},
                {9,9}
        };
        assertTrue(ArrayUtilities.copy2DRange(src, 0, 0, dst, 0, 0, 2, 2));
        assertArrayEquals(new int[]{1,2,9,9}, dst[0]);
        assertArrayEquals(new int[]{1,2}, dst[1]);
    }


    @DisplayName ("WHEN copying region doesn't start at 0,0, but is still valid, THEN still returns true")
    @Test
    void testNotZeroIndex() {
        int[][] src = {
                {1,2,3,4},
                {5,6}
        };
        int[][] dst = {
                {9,9,9,9},
                {9,9}
        };

        int[][] dstExpected = {{9, 9, 9, 9}, {9, 6}};
        assertTrue(ArrayUtilities.copy2DRange(src, 1, 1, dst, 1, 1, 1, 1));
        assertArrayEquals(dst, dstExpected);
    }

    @DisplayName("WHEN an array is copied to itself and the rectangular regions overlap, THEN returns "
            + "true and completes the copy as expected")
    @Test
    void testSelfOverlap() {
        int[][] src = {
                {1,2,3,4},
                {5,6,7},
                {8,9,10,11,12,13},
                {1,2,3,4,5}
        };
        int[][] exp = {
                {1,2,3,4},
                {5,6,7},
                {1,2,3,11,12,13},
                {5,6,7,4,5}
        };
        assertTrue(ArrayUtilities.copy2DRange(src,0,0, src, 2, 0, 2,3));
        assertArrayEquals(src, exp);
    }


}