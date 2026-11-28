package t3jmd7k;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r {
    public long[] aXYSYCVY;
    public int eszJ2B0a;

    public AXWzg4r() {
        this(32);
    }

    public long aXYSYCVY(int i10) {
        if (i10 >= 0 && i10 < this.eszJ2B0a) {
            return this.aXYSYCVY[i10];
        }
        int i11 = this.eszJ2B0a;
        StringBuilder sb2 = new StringBuilder(46);
        sb2.append("Invalid index ");
        sb2.append(i10);
        sb2.append(", size is ");
        sb2.append(i11);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public void eszJ2B0a(long j10) {
        int i10 = this.eszJ2B0a;
        long[] jArr = this.aXYSYCVY;
        if (i10 == jArr.length) {
            this.aXYSYCVY = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.aXYSYCVY;
        int i11 = this.eszJ2B0a;
        this.eszJ2B0a = i11 + 1;
        jArr2[i11] = j10;
    }

    public long[] zDWsfFRp() {
        return Arrays.copyOf(this.aXYSYCVY, this.eszJ2B0a);
    }

    public AXWzg4r(int i10) {
        this.aXYSYCVY = new long[i10];
    }
}
