package p461p1;

import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final int[] aXYSYCVY;
    public final NUIvmoc[] eLbhX59K;
    public final int eszJ2B0a;

    public RFQ3AA8(int i10, int[] iArr, int i11, int i12, int i13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = iArr;
        float f10 = i11;
        float f11 = i13;
        this.eLbhX59K = new NUIvmoc[]{new NUIvmoc(f10, f11), new NUIvmoc(i12, f11)};
    }

    public int[] aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof RFQ3AA8) && this.eszJ2B0a == ((RFQ3AA8) obj).eszJ2B0a;
    }

    public NUIvmoc[] eszJ2B0a() {
        return this.eLbhX59K;
    }

    public int hashCode() {
        return this.eszJ2B0a;
    }
}
