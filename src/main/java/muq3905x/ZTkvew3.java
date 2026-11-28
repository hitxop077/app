package muq3905x;

import android.net.Uri;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZTkvew3 extends FgkUs1 {
    public static final Object sRtu3PUY = new Object();
    public static final HUx1xD ytgMq = new HUx1xD.RFQ3AA8().zDWsfFRp("SinglePeriodTimeline").dUI84(Uri.EMPTY).eszJ2B0a();
    public final Object bBHqyf;
    public final HUx1xD.W7Cnq5 cOkM2;
    public final boolean ca3iT;
    public final long dNE3s;
    public final long fdmP9GD;
    public final long gmzPK;
    public final boolean i2VlO;
    public final long pz7TsV;
    public final long vskcqLTQ;
    public final long xINpNt2d;
    public final HUx1xD xnFvJEz;
    public final long zYD7SXW6;
    public final boolean zigsCJW;

    public ZTkvew3(long j10, boolean z10, boolean z11, boolean z12, Object obj, HUx1xD hUx1xD) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, hUx1xD);
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int osx7Pl0E(Object obj) {
        return sRtu3PUY.equals(obj) ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int oyaOvpOs() {
        return 1;
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public FgkUs1.AAnYcst qLLw0g(int i10, FgkUs1.AAnYcst aAnYcst, boolean z10) {
        t3jmd7k.MY3jR.eLbhX59K(i10, 0, 1);
        return aAnYcst.bsO5Vo(null, z10 ? sRtu3PUY : null, 0, this.fdmP9GD, -this.pz7TsV);
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public Object rJCQt16(int i10) {
        t3jmd7k.MY3jR.eLbhX59K(i10, 0, 1);
        return sRtu3PUY;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v6 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.exoplayer2.FgkUs1
    public FgkUs1.LNd998w rtsRj(int i10, FgkUs1.LNd998w lNd998w, long j10) {
        long j11;
        t3jmd7k.MY3jR.eLbhX59K(i10, 0, 1);
        long j12 = this.dNE3s;
        boolean z10 = this.zigsCJW;
        if (!z10 || this.ca3iT || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.vskcqLTQ;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return lNd998w.qLLw0g(FgkUs1.LNd998w.lw3QOa, this.xnFvJEz, this.bBHqyf, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.i2VlO, z10, this.cOkM2, j11, this.vskcqLTQ, 0, 0, this.pz7TsV);
    }

    @Override // com.google.android.exoplayer2.FgkUs1
    public int uTIfLNK0() {
        return 1;
    }

    public ZTkvew3(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, HUx1xD hUx1xD) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, hUx1xD, z12 ? hUx1xD.zYD7SXW6 : null);
    }

    public ZTkvew3(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, HUx1xD hUx1xD, HUx1xD.W7Cnq5 w7Cnq5) {
        this.gmzPK = j10;
        this.zYD7SXW6 = j11;
        this.xINpNt2d = j12;
        this.fdmP9GD = j13;
        this.vskcqLTQ = j14;
        this.pz7TsV = j15;
        this.dNE3s = j16;
        this.i2VlO = z10;
        this.zigsCJW = z11;
        this.ca3iT = z12;
        this.bBHqyf = obj;
        this.xnFvJEz = (HUx1xD) t3jmd7k.MY3jR.ivfTYNl(hUx1xD);
        this.cOkM2 = w7Cnq5;
    }
}
