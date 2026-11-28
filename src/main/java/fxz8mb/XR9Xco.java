package fxz8mb;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static final void aXYSYCVY(long j10) {
        if (zPJpxWz(j10)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    public static final long dUI84(double d10) {
        return q1ORKN(4294967296L, (float) d10);
    }

    public static final void eLbhX59K(long j10, long j11) {
        if (zPJpxWz(j10) || zPJpxWz(j11)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (H8UuVVi.dUI84(Jg4Z0Io9.dUI84(j10), Jg4Z0Io9.dUI84(j11))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) H8UuVVi.rjljd6i(Jg4Z0Io9.dUI84(j10))) + " and " + ((Object) H8UuVVi.rjljd6i(Jg4Z0Io9.dUI84(j11)))).toString());
    }

    public static final long eszJ2B0a(float f10, long j10) {
        return q1ORKN(j10, f10);
    }

    public static final long ivfTYNl(float f10) {
        return q1ORKN(8589934592L, f10);
    }

    public static final long oZ7qYn(float f10) {
        return q1ORKN(4294967296L, f10);
    }

    public static final long osx7Pl0E(int i10) {
        return q1ORKN(8589934592L, i10);
    }

    public static final long q1ORKN(long j10, float f10) {
        return Jg4Z0Io9.eLbhX59K(j10 | (((long) Float.floatToIntBits(f10)) & 4294967295L));
    }

    public static final long qLLw0g(long j10, long j11, float f10) {
        eLbhX59K(j10, j11);
        return q1ORKN(Jg4Z0Io9.osx7Pl0E(j10), bz1me5.AAnYcst.aXYSYCVY(Jg4Z0Io9.oZ7qYn(j10), Jg4Z0Io9.oZ7qYn(j11), f10));
    }

    public static final long rjljd6i(int i10) {
        return q1ORKN(4294967296L, i10);
    }

    public static final long zDWsfFRp(double d10) {
        return q1ORKN(8589934592L, (float) d10);
    }

    public static final boolean zPJpxWz(long j10) {
        return Jg4Z0Io9.osx7Pl0E(j10) == 0;
    }
}
