package nr8mxeqi;

import com.google.android.exoplayer2.LzHtV;
import java.util.Arrays;
import java.util.Comparator;
import muq3905x.DrXCNOo9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 implements Gyx10a {
    public final int aXYSYCVY;
    public int dUI84;
    public final int[] eLbhX59K;
    public final DrXCNOo9 eszJ2B0a;
    public final LzHtV[] ivfTYNl;
    public final long[] osx7Pl0E;
    public final int zDWsfFRp;

    public RFQ3AA8(DrXCNOo9 drXCNOo9, int[] iArr, int i10) {
        int i11 = 0;
        t3jmd7k.MY3jR.osx7Pl0E(iArr.length > 0);
        this.zDWsfFRp = i10;
        this.eszJ2B0a = (DrXCNOo9) t3jmd7k.MY3jR.ivfTYNl(drXCNOo9);
        int length = iArr.length;
        this.aXYSYCVY = length;
        this.ivfTYNl = new LzHtV[length];
        for (int i12 = 0; i12 < iArr.length; i12++) {
            this.ivfTYNl[i12] = drXCNOo9.eLbhX59K(iArr[i12]);
        }
        Arrays.sort(this.ivfTYNl, new Comparator() { // from class: nr8mxeqi.AAnYcst
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return RFQ3AA8.uTIfLNK0((LzHtV) obj, (LzHtV) obj2);
            }
        });
        this.eLbhX59K = new int[this.aXYSYCVY];
        while (true) {
            int i13 = this.aXYSYCVY;
            if (i11 >= i13) {
                this.osx7Pl0E = new long[i13];
                return;
            } else {
                this.eLbhX59K[i11] = drXCNOo9.zDWsfFRp(this.ivfTYNl[i11]);
                i11++;
            }
        }
    }

    public static /* synthetic */ int uTIfLNK0(LzHtV lzHtV, LzHtV lzHtV2) {
        return lzHtV2.pz7TsV - lzHtV.pz7TsV;
    }

    @Override // nr8mxeqi.AXWzg4r
    public final int aXYSYCVY(int i10) {
        return this.eLbhX59K[i10];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (this.eszJ2B0a == rfq3aa8.eszJ2B0a && Arrays.equals(this.eLbhX59K, rfq3aa8.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.dUI84 == 0) {
            this.dUI84 = (System.identityHashCode(this.eszJ2B0a) * 31) + Arrays.hashCode(this.eLbhX59K);
        }
        return this.dUI84;
    }

    @Override // nr8mxeqi.AXWzg4r
    public final int ivfTYNl(int i10) {
        for (int i11 = 0; i11 < this.aXYSYCVY; i11++) {
            if (this.eLbhX59K[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // nr8mxeqi.AXWzg4r
    public final int length() {
        return this.eLbhX59K.length;
    }

    @Override // nr8mxeqi.Gyx10a
    public final LzHtV oZ7qYn() {
        return this.ivfTYNl[eszJ2B0a()];
    }

    @Override // nr8mxeqi.AXWzg4r
    public final DrXCNOo9 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    @Override // nr8mxeqi.AXWzg4r
    public final LzHtV zPJpxWz(int i10) {
        return this.ivfTYNl[i10];
    }

    @Override // nr8mxeqi.Gyx10a
    public void dUI84() {
    }

    @Override // nr8mxeqi.Gyx10a
    public void zDWsfFRp() {
    }

    @Override // nr8mxeqi.Gyx10a
    public void qLLw0g(float f10) {
    }
}
