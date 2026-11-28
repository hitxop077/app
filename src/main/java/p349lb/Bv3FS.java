package p349lb;

import p257ib.EY5bX;
import p257ib.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Bv3FS {
    public static final int eszJ2B0a = RNKsLmd.ivfTYNl("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
    public static final EY5bX aXYSYCVY = new EY5bX("PERMIT");
    public static final EY5bX eLbhX59K = new EY5bX("TAKEN");
    public static final EY5bX zDWsfFRp = new EY5bX("BROKEN");
    public static final EY5bX ivfTYNl = new EY5bX("CANCELLED");
    public static final int osx7Pl0E = RNKsLmd.ivfTYNl("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    public static /* synthetic */ GU39Hcg aXYSYCVY(int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return eszJ2B0a(i10, i11);
    }

    public static final GU39Hcg eszJ2B0a(int i10, int i11) {
        return new Lx1jI(i10, i11);
    }

    public static final VVpVRy zPJpxWz(long j10, VVpVRy vVpVRy) {
        return new VVpVRy(j10, vVpVRy, 0);
    }
}
