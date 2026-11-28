package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VI3TfJlk {
    public static final boolean aXYSYCVY(IMpOqqn iMpOqqn) {
        return !iMpOqqn.q1ORKN() && iMpOqqn.rjljd6i();
    }

    public static final long dUI84(IMpOqqn iMpOqqn) {
        return rjljd6i(iMpOqqn, false);
    }

    public static final boolean eLbhX59K(IMpOqqn iMpOqqn) {
        return (iMpOqqn.mTWLV() || !iMpOqqn.q1ORKN() || iMpOqqn.rjljd6i()) ? false : true;
    }

    public static final boolean eszJ2B0a(IMpOqqn iMpOqqn) {
        return (iMpOqqn.mTWLV() || iMpOqqn.q1ORKN() || !iMpOqqn.rjljd6i()) ? false : true;
    }

    public static final boolean ivfTYNl(IMpOqqn iMpOqqn, long j10) {
        long jOZ7qYn = iMpOqqn.oZ7qYn();
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(jOZ7qYn);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(jOZ7qYn);
        return fUTIfLNK0 < 0.0f || fUTIfLNK0 > ((float) fxz8mb.NUIvmoc.dUI84(j10)) || fUYRSwDm < 0.0f || fUYRSwDm > ((float) fxz8mb.NUIvmoc.osx7Pl0E(j10));
    }

    public static final long oZ7qYn(IMpOqqn iMpOqqn) {
        return rjljd6i(iMpOqqn, true);
    }

    public static final boolean osx7Pl0E(IMpOqqn iMpOqqn, long j10, long j11) {
        if (!O0DWnU.dUI84(iMpOqqn.uYRSwDm(), O0DWnU.eszJ2B0a.zDWsfFRp())) {
            return ivfTYNl(iMpOqqn, j10);
        }
        long jOZ7qYn = iMpOqqn.oZ7qYn();
        float fUTIfLNK0 = fu36n3.W7Cnq5.uTIfLNK0(jOZ7qYn);
        float fUYRSwDm = fu36n3.W7Cnq5.uYRSwDm(jOZ7qYn);
        return fUTIfLNK0 < (-fu36n3.VVpVRy.rjljd6i(j11)) || fUTIfLNK0 > ((float) fxz8mb.NUIvmoc.dUI84(j10)) + fu36n3.VVpVRy.rjljd6i(j11) || fUYRSwDm < (-fu36n3.VVpVRy.dUI84(j11)) || fUYRSwDm > ((float) fxz8mb.NUIvmoc.osx7Pl0E(j10)) + fu36n3.VVpVRy.dUI84(j11);
    }

    public static final boolean qLLw0g(IMpOqqn iMpOqqn) {
        return !fu36n3.W7Cnq5.zPJpxWz(rjljd6i(iMpOqqn, true), fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }

    public static final long rjljd6i(IMpOqqn iMpOqqn, boolean z10) {
        return (z10 || !iMpOqqn.mTWLV()) ? fu36n3.W7Cnq5.rJCQt16(iMpOqqn.oZ7qYn(), iMpOqqn.qLLw0g()) : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
    }

    public static final boolean zDWsfFRp(IMpOqqn iMpOqqn) {
        return iMpOqqn.q1ORKN() && !iMpOqqn.rjljd6i();
    }

    public static final boolean zPJpxWz(IMpOqqn iMpOqqn) {
        return !fu36n3.W7Cnq5.zPJpxWz(rjljd6i(iMpOqqn, false), fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K());
    }
}
