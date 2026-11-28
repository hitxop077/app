package wt;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: wt.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C2324MY3jR implements Iterator {
        public final Object[] njNibPNp;
        public int vo5p9AUA = 0;

        public C2324MY3jR(Object[] objArr) {
            this.njNibPNp = objArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.vo5p9AUA < this.njNibPNp.length;
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.vo5p9AUA;
            Object[] objArr = this.njNibPNp;
            if (i10 != objArr.length) {
                this.vo5p9AUA = i10 + 1;
                return objArr[i10];
            }
            throw new NoSuchElementException("Out of elements: " + this.vo5p9AUA);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Cannot remove element from an Array.");
        }
    }

    public static byte[] aNB31q(byte[] bArr, byte b10) {
        if (bArr == null) {
            return new byte[]{b10};
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length + 1];
        System.arraycopy(bArr, 0, bArr2, 1, length);
        bArr2[0] = b10;
        return bArr2;
    }

    public static boolean aXYSYCVY(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, int i13) {
        int i14 = i11 - i10;
        if (i14 != i13 - i12) {
            return false;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if (bArr[i10 + i15] != bArr2[i12 + i15]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] bsO5Vo(byte[] bArr, int i10) {
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
        return bArr2;
    }

    public static byte[] c1pvtY(byte[] bArr, int i10, int i11) {
        int iFk0tr = fk0tr(i10, i11);
        byte[] bArr2 = new byte[iFk0tr];
        System.arraycopy(bArr, i10, bArr2, 0, Math.min(bArr.length - i10, iFk0tr));
        return bArr2;
    }

    public static int ceTXybVl(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ cArr[length];
        }
    }

    public static int d3penA(int[] iArr) {
        if (iArr == null) {
            return 0;
        }
        int length = iArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ iArr[length];
        }
    }

    public static void dUI84(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static int[] eImdmIyv(int[] iArr, int i10, int i11) {
        int iFk0tr = fk0tr(i10, i11);
        int[] iArr2 = new int[iFk0tr];
        System.arraycopy(iArr, i10, iArr2, 0, Math.min(iArr.length - i10, iFk0tr));
        return iArr2;
    }

    public static boolean eLbhX59K(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static void eTQUrp(byte[] bArr, int i10, int i11, byte b10) {
        Arrays.fill(bArr, i10, i11, b10);
    }

    public static int egsKh(byte[] bArr, int i10, int i11) {
        if (bArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            i12 = (i12 * 257) ^ bArr[i10 + i11];
        }
    }

    public static boolean eszJ2B0a(byte[] bArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            i12 |= bArr[i10 + i13];
        }
        return i12 == 0;
    }

    public static int f4bPf(int[] iArr, int i10, int i11) {
        if (iArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            i12 = (i12 * 257) ^ iArr[i10 + i11];
        }
    }

    public static void fIz14cTt(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - 1;
        for (int i10 = 0; i10 <= length; i10++) {
            bArr2[i10] = bArr[length - i10];
        }
    }

    public static int fk0tr(int i10, int i11) {
        int i12 = i11 - i10;
        if (i12 >= 0) {
            return i12;
        }
        throw new IllegalArgumentException(i10 + " > " + i11);
    }

    public static void gA0EO(short[] sArr, short s10) {
        Arrays.fill(sArr, s10);
    }

    public static int[] hOK23P5(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int length = iArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[length];
            iArr[length] = i11;
            length--;
        }
        return iArr;
    }

    public static boolean ivfTYNl(int[] iArr, int[] iArr2) {
        return Arrays.equals(iArr, iArr2);
    }

    public static byte[] jAM6dcNA(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        if (bArr == null) {
            return rJCQt16(bArr2, bArr3, bArr4);
        }
        if (bArr2 == null) {
            return rJCQt16(bArr, bArr3, bArr4);
        }
        if (bArr3 == null) {
            return rJCQt16(bArr, bArr2, bArr4);
        }
        if (bArr4 == null) {
            return rJCQt16(bArr, bArr2, bArr3);
        }
        byte[] bArr5 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length];
        System.arraycopy(bArr, 0, bArr5, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr5, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr5, length2, bArr3.length);
        System.arraycopy(bArr4, 0, bArr5, length2 + bArr3.length, bArr4.length);
        return bArr5;
    }

    public static void jdF33N(long[] jArr, long j10) {
        Arrays.fill(jArr, j10);
    }

    public static void m7KrVcu(byte[] bArr, int i10, int i11) {
        int i12 = (i11 + i10) - 1;
        while (i10 < i12) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[i12];
            bArr[i12] = b10;
            i12--;
            i10++;
        }
    }

    public static void mK94T(byte[] bArr, byte b10) {
        Arrays.fill(bArr, b10);
    }

    public static byte[] mTWLV(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return oZ7qYn(bArr2);
        }
        if (bArr2 == null) {
            return oZ7qYn(bArr);
        }
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static int myMyVU(long[] jArr, int i10, int i11) {
        if (jArr == null) {
            return 0;
        }
        int i12 = i11 + 1;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            long j10 = jArr[i10 + i11];
            i12 = (((i12 * 257) ^ ((int) j10)) * 257) ^ ((int) (j10 >>> 32));
        }
    }

    public static boolean n84TFkA9(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null) {
            if (bArr == bArr2) {
                return true;
            }
            int length = bArr.length < bArr2.length ? bArr.length : bArr2.length;
            int length2 = bArr.length ^ bArr2.length;
            for (int i10 = 0; i10 != length; i10++) {
                length2 |= bArr[i10] ^ bArr2[i10];
            }
            while (length < bArr2.length) {
                byte b10 = bArr2[length];
                length2 |= b10 ^ (~b10);
                length++;
            }
            if (length2 == 0) {
                return true;
            }
        }
        return false;
    }

    public static void nyeBEo(char[] cArr, char c10) {
        Arrays.fill(cArr, c10);
    }

    public static byte[] oZ7qYn(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return (byte[]) bArr.clone();
    }

    public static boolean osx7Pl0E(short[] sArr, short[] sArr2) {
        return Arrays.equals(sArr, sArr2);
    }

    public static boolean oyaOvpOs(int i10, byte[] bArr, int i11, byte[] bArr2, int i12) {
        if (bArr == null) {
            throw new NullPointerException("'a' cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("'b' cannot be null");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("'len' cannot be negative");
        }
        if (i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException("'aOff' value invalid for specified length");
        }
        if (i12 > bArr2.length - i10) {
            throw new IndexOutOfBoundsException("'bOff' value invalid for specified length");
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            i13 |= bArr[i11 + i14] ^ bArr2[i12 + i14];
        }
        return i13 == 0;
    }

    public static long[] q1ORKN(long[] jArr) {
        if (jArr == null) {
            return null;
        }
        return (long[]) jArr.clone();
    }

    public static int[] qLLw0g(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        return (int[]) iArr.clone();
    }

    public static byte[] rJCQt16(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return mTWLV(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return mTWLV(bArr, bArr3);
        }
        if (bArr3 == null) {
            return mTWLV(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }

    public static byte[] rjljd6i(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return null;
        }
        if (bArr2 == null || bArr2.length != bArr.length) {
            return oZ7qYn(bArr);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        return bArr2;
    }

    public static byte[] rrOpSI(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length - 1;
        for (int i10 = 0; i10 < length; i10++) {
            byte b10 = bArr[i10];
            bArr[i10] = bArr[length];
            bArr[length] = b10;
            length--;
        }
        return bArr;
    }

    public static byte[] rtsRj(byte[][] bArr) {
        int length = 0;
        for (int i10 = 0; i10 != bArr.length; i10++) {
            length += bArr[i10].length;
        }
        byte[] bArr2 = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 != bArr.length; i11++) {
            byte[] bArr3 = bArr[i11];
            System.arraycopy(bArr3, 0, bArr2, length2, bArr3.length);
            length2 += bArr[i11].length;
        }
        return bArr2;
    }

    public static int[] sMxPLer(int[] iArr, int i10) {
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, Math.min(iArr.length, i10));
        return iArr2;
    }

    public static byte[] sVizei(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        int i10 = 0;
        while (true) {
            length--;
            if (length < 0) {
                return bArr2;
            }
            bArr2[length] = bArr[i10];
            i10++;
        }
    }

    public static int sgXstV(short[] sArr) {
        if (sArr == null) {
            return 0;
        }
        int length = sArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ (sArr[length] & 255);
        }
    }

    public static long[] uTIfLNK0(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            return null;
        }
        if (jArr2 == null || jArr2.length != jArr.length) {
            return q1ORKN(jArr);
        }
        System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
        return jArr2;
    }

    public static short[] uYRSwDm(short[] sArr) {
        if (sArr == null) {
            return null;
        }
        return (short[]) sArr.clone();
    }

    public static void wtGiK9b(int[] iArr, int i10) {
        Arrays.fill(iArr, i10);
    }

    public static boolean ydGaB1bU(Object[] objArr) {
        if (objArr == null) {
            return true;
        }
        for (Object obj : objArr) {
            if (obj == null) {
                return true;
            }
        }
        return false;
    }

    public static boolean[] yxejkub(boolean[] zArr) {
        if (zArr == null) {
            return null;
        }
        return (boolean[]) zArr.clone();
    }

    public static int z3luKc(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int length = bArr.length;
        int i10 = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return i10;
            }
            i10 = (i10 * 257) ^ bArr[length];
        }
    }

    public static boolean zDWsfFRp(char[] cArr, char[] cArr2) {
        return Arrays.equals(cArr, cArr2);
    }

    public static char[] zPJpxWz(char[] cArr) {
        if (cArr == null) {
            return null;
        }
        return (char[]) cArr.clone();
    }
}
