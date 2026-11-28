package p729y1;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public static final int[][] eLbhX59K = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};
    public final byte aXYSYCVY;
    public final XbU7b eszJ2B0a;

    public W7Cnq5(int i10) {
        this.eszJ2B0a = XbU7b.forBits((i10 >> 3) & 3);
        this.aXYSYCVY = (byte) (i10 & 7);
    }

    public static W7Cnq5 aXYSYCVY(int i10, int i11) {
        int iIvfTYNl;
        int[][] iArr = eLbhX59K;
        int i12 = IntCompanionObject.MAX_VALUE;
        int i13 = 0;
        for (int[] iArr2 : iArr) {
            int i14 = iArr2[0];
            if (i14 == i10 || i14 == i11) {
                return new W7Cnq5(iArr2[1]);
            }
            int iIvfTYNl2 = ivfTYNl(i10, i14);
            if (iIvfTYNl2 < i12) {
                i13 = iArr2[1];
                i12 = iIvfTYNl2;
            }
            if (i10 != i11 && (iIvfTYNl = ivfTYNl(i11, i14)) < i12) {
                i13 = iArr2[1];
                i12 = iIvfTYNl;
            }
        }
        if (i12 <= 3) {
            return new W7Cnq5(i13);
        }
        return null;
    }

    public static W7Cnq5 eszJ2B0a(int i10, int i11) {
        W7Cnq5 w7Cnq5AXYSYCVY = aXYSYCVY(i10, i11);
        return w7Cnq5AXYSYCVY != null ? w7Cnq5AXYSYCVY : aXYSYCVY(i10 ^ 21522, i11 ^ 21522);
    }

    public static int ivfTYNl(int i10, int i11) {
        return Integer.bitCount(i10 ^ i11);
    }

    public byte eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.ordinal() << 3) | this.aXYSYCVY;
    }

    public XbU7b zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
