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
        // input validity checks:
        if ((length < 0) // length is positive
                || (srcStart < 0) // srcStart is valid input
                || (dstStart < 0) // dstStart is valid input
                || ((srcStart+length) > src.length) // won't go outside bounds of src
                || ((dstStart+length) > dst.length)) { //won't go outside bounds of dst
            return false;
        }
        // At the x = k step, dst[dstStart, dstStart + k] holds values from
        // src[srcStart, srcStart + k]
        for (int x=0; x<length; x++) {
             dst[dstStart+x] = src[srcStart+x];
        }
        return true;
    }

    /** Attempts to copy a rectangular region with given 'height' (number of outer array indices
     * copied) and given 'width' (number of inner array indices copied) from 2D array 'src' to 2D
     * array 'dst'. The region copied from src starts at row index 'srcI' and column index 'srcJ'.
     * Similarly, the region copied to dst starts at row index 'dstI' and column index 'dstJ'. Edits
     * given array and returns 'true' if the copy is possible, returns 'false' if any inputs are invalid
     * (ie negative height or width, or out of bounds errors)
     */
    static boolean copy2DRange(int[][] src, int srcI, int srcJ, int[][] dst, int dstI, int dstJ,
            int height, int width) {

        // Input checks:
        if ((height < 0) || (width < 0) // check height and width are greater than or equal to 0
            || (srcI < 0) // check starting row index of src is greater than or equal to 0
            || ((srcI + height) > src.length) //
            || (dstI < 0) || ((dstI + height) > dst.length)
            || (srcJ < 0) || (dstJ <0)) {
            return false;
        }

        // At the x = k step, the width of the rectangular region we are trying to copy
        // is within the bounds of the rows in src, src[srcI, srcI = k].
        for (int x=0; x<height; x++) {
            if ((srcJ+width)>src[srcI + x].length){ // LIV - I changed the index from [x] to [srcI + x]
                // here & on lines 65, 72. So should write tests for 2darray to make sure this works
                return false;
            }
            if ((dstJ+width)>dst[dstI + x].length){
                return false;
            }
        }
        // At the i = k step, dst[dstI, dstI + k] holds values from src[srcI, srcI + k] according to
        // dstI, dstJ, and length.
        for (int i=0; i<height; i++) {
            copyRange(src[srcI + i], srcJ, dst[srcI + i], dstJ, width);
            }
        return true;
    }
}
