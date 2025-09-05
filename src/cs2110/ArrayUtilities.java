package cs2110;

/**
 * Contains utility methods for copying an array range to another array range (potentially within
 * the same array).
 */
public class ArrayUtilities {

    // TODO 1: Write JavaDoc specifications for this method based on the description of its behavior
    //  in the assignment handout. This documentation should include a list of all scenarios that
    //  will cause the method to return `false`.

    /** Attempts to copy the data in a range with given 'length' from given start index 'srcStart'
     * in int array 'src' to an int array 'dst' starting from index 'dstStart'. Returns 'True' if the
     * requested copy is completed correctly. Returns 'False' if the request goes outside the bounds
     * of either array, or if 'length' is not a positive int or 0. Requires that 'src!=null' and
     * 'dst!=null'.
     */
    static boolean copyRange(int[] src, int srcStart, int[] dst, int dstStart, int length) {
        // TODO 4: Complete the definition of this method. You may not call any methods outside of
        //  the `ArrayUtilities` class, and you must document the invariants of any loop(s) with a
        //  comment.
        throw new UnsupportedOperationException();
    }

    // TODO 6a: Write JavaDoc specifications for this method based on the description of its behavior
    //  in the assignment handout.
    static boolean copy2DRange(int[][] src, int srcI, int srcJ, int[][] dst, int dstI, int dstJ,
            int height, int width) {
        // TODO 6b: Complete the definition of this method. You may not call any methods outside of
        //  the `ArrayUtilities` class, and you must document the invariants of any loop(s) with a
        //  comment.
        throw new UnsupportedOperationException();
    }
}
