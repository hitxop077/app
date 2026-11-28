package fu36n3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final Lx1jI aXYSYCVY(HicDZW hicDZW, float f10, float f11) {
        return eszJ2B0a(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), f10, f11);
    }

    public static final boolean dUI84(Lx1jI lx1jI) {
        return MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.ivfTYNl(lx1jI.oZ7qYn()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.zDWsfFRp(lx1jI.rjljd6i()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.ivfTYNl(lx1jI.rjljd6i()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.zDWsfFRp(lx1jI.eLbhX59K()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.ivfTYNl(lx1jI.eLbhX59K()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.zDWsfFRp(lx1jI.aXYSYCVY()) && MY3jR.zDWsfFRp(lx1jI.oZ7qYn()) == MY3jR.ivfTYNl(lx1jI.aXYSYCVY());
    }

    public static final Lx1jI eLbhX59K(HicDZW hicDZW, long j10, long j11, long j12, long j13) {
        return new Lx1jI(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), j10, j11, j12, j13, null);
    }

    public static final Lx1jI eszJ2B0a(float f10, float f11, float f12, float f13, float f14, float f15) {
        long jEszJ2B0a = AAnYcst.eszJ2B0a(f14, f15);
        return new Lx1jI(f10, f11, f12, f13, jEszJ2B0a, jEszJ2B0a, jEszJ2B0a, jEszJ2B0a, null);
    }

    public static final Lx1jI ivfTYNl(HicDZW hicDZW, long j10) {
        return aXYSYCVY(hicDZW, MY3jR.zDWsfFRp(j10), MY3jR.ivfTYNl(j10));
    }

    public static final HicDZW osx7Pl0E(Lx1jI lx1jI) {
        return new HicDZW(lx1jI.ivfTYNl(), lx1jI.dUI84(), lx1jI.osx7Pl0E(), lx1jI.eszJ2B0a());
    }

    public static final Lx1jI zDWsfFRp(float f10, float f11, float f12, float f13, long j10) {
        return eszJ2B0a(f10, f11, f12, f13, MY3jR.zDWsfFRp(j10), MY3jR.ivfTYNl(j10));
    }
}
