package androidx.collection;

import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 extends GU39Hcg {
    public int ivfTYNl;

    public LksRT6(int i10) {
        super(null);
        if (!(i10 >= 0)) {
            z4fg5.LNd998w.eszJ2B0a("Capacity must be a positive value.");
        }
        dUI84(Kuh1mAB7.dUI84(i10));
    }

    public final void dUI84(int i10) {
        int iMax = i10 > 0 ? Math.max(7, Kuh1mAB7.osx7Pl0E(i10)) : 0;
        this.eLbhX59K = iMax;
        osx7Pl0E(iMax);
        this.aXYSYCVY = new float[iMax];
    }

    public final void ivfTYNl() {
        this.ivfTYNl = Kuh1mAB7.eLbhX59K(aXYSYCVY()) - this.zDWsfFRp;
    }

    public final void osx7Pl0E(int i10) {
        long[] jArr;
        if (i10 == 0) {
            jArr = Kuh1mAB7.eszJ2B0a;
        } else {
            long[] jArr2 = new long[((i10 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.eszJ2B0a = jArr;
        int i11 = i10 >> 3;
        long j10 = 255 << ((i10 & 7) << 3);
        jArr[i11] = (jArr[i11] & (~j10)) | j10;
        ivfTYNl();
    }
}
