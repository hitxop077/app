package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu {
    public static long eLbhX59K(long j10, ZTkvew3 zTkvew3) {
        ZTkvew3 zTkvew4 = ZTkvew3.Horizontal;
        return eszJ2B0a(zTkvew3 == zTkvew4 ? fxz8mb.AAnYcst.uYRSwDm(j10) : fxz8mb.AAnYcst.uTIfLNK0(j10), zTkvew3 == zTkvew4 ? fxz8mb.AAnYcst.q1ORKN(j10) : fxz8mb.AAnYcst.qLLw0g(j10), zTkvew3 == zTkvew4 ? fxz8mb.AAnYcst.uTIfLNK0(j10) : fxz8mb.AAnYcst.uYRSwDm(j10), zTkvew3 == zTkvew4 ? fxz8mb.AAnYcst.qLLw0g(j10) : fxz8mb.AAnYcst.q1ORKN(j10));
    }

    public static long eszJ2B0a(int i10, int i11, int i12, int i13) {
        return aXYSYCVY(fxz8mb.RFQ3AA8.eszJ2B0a(i10, i11, i12, i13));
    }

    public static /* synthetic */ long ivfTYNl(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = fxz8mb.AAnYcst.uYRSwDm(j10);
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            i11 = fxz8mb.AAnYcst.q1ORKN(j10);
        }
        int i16 = i11;
        if ((i14 & 4) != 0) {
            i12 = fxz8mb.AAnYcst.uTIfLNK0(j10);
        }
        int i17 = i12;
        if ((i14 & 8) != 0) {
            i13 = fxz8mb.AAnYcst.qLLw0g(j10);
        }
        return zDWsfFRp(j10, i15, i16, i17, i13);
    }

    public static final long osx7Pl0E(long j10, ZTkvew3 zTkvew3) {
        return zTkvew3 == ZTkvew3.Horizontal ? fxz8mb.RFQ3AA8.eszJ2B0a(fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10)) : fxz8mb.RFQ3AA8.eszJ2B0a(fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10), fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
    }

    public static final long zDWsfFRp(long j10, int i10, int i11, int i12, int i13) {
        return eszJ2B0a(i10, i11, i12, i13);
    }

    public static long aXYSYCVY(long j10) {
        return j10;
    }
}
