package Ks;

/* JADX INFO: loaded from: classes5.dex */
public final class HicDZW extends Lx1jI {
    @Override // Ks.Lx1jI
    public short aXYSYCVY(short s10, short s11) {
        int i10 = (s11 & 1) * s10;
        for (int i11 = 1; i11 < 12; i11++) {
            i10 ^= ((1 << i11) & s11) * s10;
        }
        return eLbhX59K(i10);
    }

    public short eLbhX59K(int i10) {
        return (short) ((i10 >>> 21) ^ ((((i10 & 4095) ^ (i10 >>> 12)) ^ ((2093056 & i10) >>> 9)) ^ ((14680064 & i10) >>> 18)));
    }

    @Override // Ks.Lx1jI
    public short eszJ2B0a(short s10) {
        short sAXYSYCVY = aXYSYCVY(zDWsfFRp(s10), s10);
        short sAXYSYCVY2 = aXYSYCVY(zDWsfFRp(zDWsfFRp(sAXYSYCVY)), sAXYSYCVY);
        return zDWsfFRp(aXYSYCVY(zDWsfFRp(aXYSYCVY(zDWsfFRp(zDWsfFRp(aXYSYCVY(zDWsfFRp(zDWsfFRp(zDWsfFRp(zDWsfFRp(sAXYSYCVY2)))), sAXYSYCVY2))), sAXYSYCVY)), s10));
    }

    public short zDWsfFRp(short s10) {
        return eLbhX59K(Cs.AAnYcst.eszJ2B0a(s10));
    }
}
