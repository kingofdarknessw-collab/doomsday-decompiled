import java.util.Random;

/*
 * Duplicate member names detected
 */
public final class ax {
    private CharSequence a;
    private fp a;
    public byte[] a;
    private static volatile /* synthetic */ int[] a;

    public ax(CharSequence charSequence, fp fp2) {
        this.a = charSequence;
        this.a = fp2;
        this.a = new byte[2];
        new Random().nextBytes(this.a);
    }

    public final byte[] a() {
        byte[] byArray;
        int n = 0;
        Object object = this.a;
        int n2 = 1;
        int n3 = 0;
        while (n3 < object.length()) {
            if (object.charAt(n3) == '.') {
                ++n2;
            }
            ++n3;
        }
        int[] nArray = new int[n2];
        int n4 = 0;
        n2 = 0;
        int n5 = 0;
        while (n5 < object.length()) {
            if (object.charAt(n5) == '.') {
                nArray[n2++] = n5 - n4;
                n4 = n5 + 1;
            }
            ++n5;
        }
        nArray[n2] = object.length() - n4;
        n4 = 0;
        while (n4 < nArray.length) {
            n += nArray[n4] + 1;
            ++n4;
        }
        n4 = 0;
        byte[] byArray2 = byArray = new byte[n + 12 + 5];
        object = this;
        byArray2[0] = ((ax)object).a[0];
        byArray2[1] = ((ax)object).a[1];
        byArray2[2] = 1;
        byArray2[3] = 0;
        byArray2[4] = 0;
        byArray2[5] = 1;
        byArray2[6] = 0;
        byArray2[7] = 0;
        byArray2[8] = 0;
        byArray2[9] = 0;
        byArray2[10] = 0;
        byArray2[11] = 0;
        n4 += 12;
        int n6 = 0;
        int n7 = 0;
        n5 = 0;
        while (n5 < this.a.length()) {
            if (this.a.charAt(n5) == '.') {
                byArray[n4++] = (byte)nArray[n7];
                int n8 = 0;
                while (n8 < nArray[n7]) {
                    byArray[n4++] = (byte)this.a.charAt(n6 + n8);
                    ++n8;
                }
                ++n7;
                n6 = n5 + 1;
            }
            ++n5;
        }
        byArray[n4++] = (byte)nArray[n7];
        n5 = 0;
        while (n5 < nArray[n7]) {
            byArray[n4++] = (byte)this.a.charAt(n6 + n5);
            ++n5;
        }
        byArray[n4++] = 0;
        byArray[n4++] = 0;
        switch (ax.a()[this.a.ordinal()]) {
            case 3: {
                byArray[n4++] = 1;
                break;
            }
            case 4: {
                byArray[n4++] = 28;
                break;
            }
            case 2: {
                byArray[n4++] = 2;
                break;
            }
            case 1: {
                byArray[n4++] = 15;
            }
        }
        byArray[n4++] = 0;
        byArray[n4] = 1;
        return byArray;
    }

    private static /* synthetic */ int[] a() {
        if (a != null) {
            return a;
        }
        int[] nArray = new int[fp.a().length];
        try {
            nArray[fp.c.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[fp.d.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[fp.e.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[fp.a.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            nArray[fp.b.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
        return nArray;
    }
}
