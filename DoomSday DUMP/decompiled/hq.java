/*
 * Duplicate member names detected
 */
interface hq {
    public static final int a = Math.min(65535, 65531);
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;
    public static final int[] d;
    public static final int[] e;

    static {
        int[] nArray = new int[10];
        nArray[1] = 4;
        nArray[2] = 4;
        nArray[3] = 4;
        nArray[4] = 4;
        nArray[5] = 8;
        nArray[6] = 8;
        nArray[7] = 8;
        nArray[8] = 32;
        nArray[9] = 32;
        a = nArray;
        int[] nArray2 = new int[10];
        nArray2[1] = 4;
        nArray2[2] = 5;
        nArray2[3] = 6;
        nArray2[4] = 4;
        nArray2[5] = 16;
        nArray2[6] = 16;
        nArray2[7] = 32;
        nArray2[8] = 128;
        nArray2[9] = 258;
        b = nArray2;
        int[] nArray3 = new int[10];
        nArray3[1] = 8;
        nArray3[2] = 16;
        nArray3[3] = 32;
        nArray3[4] = 16;
        nArray3[5] = 32;
        nArray3[6] = 128;
        nArray3[7] = 128;
        nArray3[8] = 258;
        nArray3[9] = 258;
        c = nArray3;
        int[] nArray4 = new int[10];
        nArray4[1] = 4;
        nArray4[2] = 8;
        nArray4[3] = 32;
        nArray4[4] = 16;
        nArray4[5] = 32;
        nArray4[6] = 128;
        nArray4[7] = 256;
        nArray4[8] = 1024;
        nArray4[9] = 4096;
        d = nArray4;
        int[] nArray5 = new int[10];
        nArray5[1] = 1;
        nArray5[2] = 1;
        nArray5[3] = 1;
        nArray5[4] = 1;
        nArray5[5] = 2;
        nArray5[6] = 2;
        nArray5[7] = 2;
        nArray5[8] = 2;
        nArray5[9] = 2;
        e = nArray5;
    }
}
