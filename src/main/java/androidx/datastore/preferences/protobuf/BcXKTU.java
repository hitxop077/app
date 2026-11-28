package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class BcXKTU {
    public static volatile int eszJ2B0a = 100;

    public abstract void aXYSYCVY(Object obj, int i10, long j10);

    public abstract Object dUI84(Object obj);

    public abstract void eLbhX59K(Object obj, int i10, Object obj2);

    public abstract void eszJ2B0a(Object obj, int i10, int i11);

    public abstract void ivfTYNl(Object obj, int i10, long j10);

    public abstract Object jAM6dcNA(Object obj);

    public abstract void mTWLV(Object obj, Object obj2);

    public abstract int oZ7qYn(Object obj);

    public abstract Object osx7Pl0E(Object obj);

    public abstract void oyaOvpOs(Object obj, OhhnIqrf ohhnIqrf);

    public final void q1ORKN(Object obj, CuakH3s9 cuakH3s9, int i10) {
        while (cuakH3s9.uYRSwDm() != Integer.MAX_VALUE && uTIfLNK0(obj, cuakH3s9, i10)) {
        }
    }

    public abstract Object qLLw0g(Object obj, Object obj2);

    public abstract boolean rJCQt16(CuakH3s9 cuakH3s9);

    public abstract int rjljd6i(Object obj);

    public abstract void rtsRj(Object obj, OhhnIqrf ohhnIqrf);

    public final boolean uTIfLNK0(Object obj, CuakH3s9 cuakH3s9, int i10) throws IMpOqqn {
        int iEszJ2B0a = cuakH3s9.eszJ2B0a();
        int iEszJ2B0a2 = Ctz0A.eszJ2B0a(iEszJ2B0a);
        int iAXYSYCVY = Ctz0A.aXYSYCVY(iEszJ2B0a);
        if (iAXYSYCVY == 0) {
            ivfTYNl(obj, iEszJ2B0a2, cuakH3s9.oyaOvpOs());
            return true;
        }
        if (iAXYSYCVY == 1) {
            aXYSYCVY(obj, iEszJ2B0a2, cuakH3s9.n84TFkA9());
            return true;
        }
        if (iAXYSYCVY == 2) {
            zDWsfFRp(obj, iEszJ2B0a2, cuakH3s9.oZ7qYn());
            return true;
        }
        if (iAXYSYCVY != 3) {
            if (iAXYSYCVY == 4) {
                return false;
            }
            if (iAXYSYCVY != 5) {
                throw IMpOqqn.invalidWireType();
            }
            eszJ2B0a(obj, iEszJ2B0a2, cuakH3s9.gA0EO());
            return true;
        }
        Object objUYRSwDm = uYRSwDm();
        int iELbhX59K = Ctz0A.eLbhX59K(iEszJ2B0a2, 4);
        int i11 = i10 + 1;
        if (i11 >= eszJ2B0a) {
            throw IMpOqqn.recursionLimitExceeded();
        }
        q1ORKN(objUYRSwDm, cuakH3s9, i11);
        if (iELbhX59K != cuakH3s9.eszJ2B0a()) {
            throw IMpOqqn.invalidEndTag();
        }
        eLbhX59K(obj, iEszJ2B0a2, jAM6dcNA(objUYRSwDm));
        return true;
    }

    public abstract Object uYRSwDm();

    public abstract void yxejkub(Object obj, Object obj2);

    public abstract void zDWsfFRp(Object obj, int i10, GU39Hcg gU39Hcg);

    public abstract void zPJpxWz(Object obj);
}
