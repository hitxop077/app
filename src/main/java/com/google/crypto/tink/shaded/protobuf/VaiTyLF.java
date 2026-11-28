package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VaiTyLF {
    public abstract void aXYSYCVY(Object obj, int i10, long j10);

    public abstract Object dUI84(Object obj);

    public abstract void eLbhX59K(Object obj, int i10, Object obj2);

    public abstract void eszJ2B0a(Object obj, int i10, int i11);

    public abstract void ivfTYNl(Object obj, int i10, long j10);

    public abstract Object jAM6dcNA(Object obj);

    public abstract void mTWLV(Object obj, Object obj2);

    public abstract int oZ7qYn(Object obj);

    public abstract Object osx7Pl0E(Object obj);

    public abstract void oyaOvpOs(Object obj, FjjWA4N fjjWA4N);

    public final void q1ORKN(Object obj, TPlO3 tPlO3) {
        while (tPlO3.uYRSwDm() != Integer.MAX_VALUE && uTIfLNK0(obj, tPlO3)) {
        }
    }

    public abstract Object qLLw0g(Object obj, Object obj2);

    public abstract boolean rJCQt16(TPlO3 tPlO3);

    public abstract int rjljd6i(Object obj);

    public abstract void rtsRj(Object obj, FjjWA4N fjjWA4N);

    public final boolean uTIfLNK0(Object obj, TPlO3 tPlO3) throws PGzD6265 {
        int iEszJ2B0a = tPlO3.eszJ2B0a();
        int iEszJ2B0a2 = ZIAa4n.eszJ2B0a(iEszJ2B0a);
        int iAXYSYCVY = ZIAa4n.aXYSYCVY(iEszJ2B0a);
        if (iAXYSYCVY == 0) {
            ivfTYNl(obj, iEszJ2B0a2, tPlO3.oyaOvpOs());
            return true;
        }
        if (iAXYSYCVY == 1) {
            aXYSYCVY(obj, iEszJ2B0a2, tPlO3.n84TFkA9());
            return true;
        }
        if (iAXYSYCVY == 2) {
            zDWsfFRp(obj, iEszJ2B0a2, tPlO3.oZ7qYn());
            return true;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw PGzD6265.invalidWireType();
            }
            eszJ2B0a(obj, iEszJ2B0a2, tPlO3.gA0EO());
            return true;
        }
        Object objUYRSwDm = uYRSwDm();
        int iELbhX59K = ZIAa4n.eLbhX59K(iEszJ2B0a2, 4);
        q1ORKN(objUYRSwDm, tPlO3);
        if (iELbhX59K != tPlO3.eszJ2B0a()) {
            throw PGzD6265.invalidEndTag();
        }
        eLbhX59K(obj, iEszJ2B0a2, jAM6dcNA(objUYRSwDm));
        return true;
    }

    public abstract Object uYRSwDm();

    public abstract void yxejkub(Object obj, Object obj2);

    public abstract void zDWsfFRp(Object obj, int i10, HicDZW hicDZW);

    public abstract void zPJpxWz(Object obj);
}
