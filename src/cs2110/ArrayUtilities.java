package cs2110;

/**
 * Contains utility methods for copying an array range to another array range (potentially within
 * the same array).
 */
public class ArrayUtilities {

    /** Attempts to copy the data in a range with given 'length' from given start index 'srcStart'
     * in int array 'src' to an int array 'dst' starting from index 'dstStart'. Returns 'True' if the
     * requested copy is completed correctly. Returns 'False' if the request goes outside the bounds
     * of either array, or if 'length' is not a positive int or 0. Requires that 'src!=null' and
     * 'dst!=null'.
     */
    static boolean copyRange(int[] src, int srcStart, int[] dst, int dstStart, int length) {
        // input validity checks:
        if ((length < 0) // check that length is not negative
                || (srcStart < 0) // check that srcStart is not negative
                || (dstStart < 0) // check that dstStart is not negative
                || ((srcStart+length) > src.length) // check if range exceeds bounds of src
                || ((dstStart+length) > dst.length)) { // check if range exceeds bounds of dst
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
        if ((height < 0) || (width < 0) // check height and width are not negative
            || (srcI < 0) || (dstI < 0) // check starting row index of src is not negative
            || (srcJ < 0) || (dstJ <0) // check that the starting column indices are not negative
            || ((srcI + height) > src.length) // check that the range does not exceed the bounds of outer array of src
            || ((dstI + height) > dst.length)){// check that the range does not exceed the bounds of outer array of dst
            return false;
        }

        // At the x = k step, checking that the width of the rectangular region we are trying to copy
        // is within the bounds of the rows in src and dst.
        for (int x=0; x<height; x++) {
            if ((srcJ+width)>src[srcI + x].length){
                return false;
            }
            if ((dstJ+width)>dst[dstI + x].length){
                return false;
            }
        }
        // At the i = k step, dst[dstI, dstI + k] holds values from src[srcI, srcI + k] according to
        // dstI, dstJ, and length.
        for (int i=0; i<height; i++) {
            copyRange(src[srcI + i], srcJ, dst[dstI + i], dstJ, width);
            }
        return true;
    }
}
