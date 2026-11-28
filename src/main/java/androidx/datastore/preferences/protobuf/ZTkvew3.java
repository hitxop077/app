package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZTkvew3 implements D4KLUvX {
    public final BcXKTU aXYSYCVY;
    public final boolean eLbhX59K;
    public final BgOcqi eszJ2B0a;
    public final Gyx10a zDWsfFRp;

    public ZTkvew3(BcXKTU bcXKTU, Gyx10a gyx10a, BgOcqi bgOcqi) {
        this.aXYSYCVY = bcXKTU;
        this.eLbhX59K = gyx10a.ivfTYNl(bgOcqi);
        this.zDWsfFRp = gyx10a;
        this.eszJ2B0a = bgOcqi;
    }

    public static ZTkvew3 q1ORKN(BcXKTU bcXKTU, Gyx10a gyx10a, BgOcqi bgOcqi) {
        return new ZTkvew3(bcXKTU, gyx10a, bgOcqi);
    }

    private void qLLw0g(BcXKTU bcXKTU, Gyx10a gyx10a, Object obj, CuakH3s9 cuakH3s9, VI3TfJlk vI3TfJlk) throws Throwable {
        BcXKTU bcXKTU2;
        Object objOsx7Pl0E = bcXKTU.osx7Pl0E(obj);
        AXWzg4r aXWzg4rZDWsfFRp = gyx10a.zDWsfFRp(obj);
        while (cuakH3s9.uYRSwDm() != Integer.MAX_VALUE) {
            try {
                bcXKTU2 = bcXKTU;
                Gyx10a gyx10a2 = gyx10a;
                CuakH3s9 cuakH3s10 = cuakH3s9;
                VI3TfJlk vI3TfJlk2 = vI3TfJlk;
                try {
                    if (!uTIfLNK0(cuakH3s10, vI3TfJlk2, gyx10a2, aXWzg4rZDWsfFRp, bcXKTU2, objOsx7Pl0E)) {
                        bcXKTU2.yxejkub(obj, objOsx7Pl0E);
                        return;
                    }
                    cuakH3s9 = cuakH3s10;
                    vI3TfJlk = vI3TfJlk2;
                    gyx10a = gyx10a2;
                    bcXKTU = bcXKTU2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    bcXKTU2.yxejkub(obj, objOsx7Pl0E);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                bcXKTU2 = bcXKTU;
            }
        }
        bcXKTU.yxejkub(obj, objOsx7Pl0E);
    }

    private int zPJpxWz(BcXKTU bcXKTU, Object obj) {
        return bcXKTU.rjljd6i(bcXKTU.dUI84(obj));
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public boolean aXYSYCVY(Object obj, Object obj2) {
        if (!this.aXYSYCVY.dUI84(obj).equals(this.aXYSYCVY.dUI84(obj2))) {
            return false;
        }
        if (this.eLbhX59K) {
            return this.zDWsfFRp.eLbhX59K(obj).equals(this.zDWsfFRp.eLbhX59K(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public Object dUI84() {
        BgOcqi bgOcqi = this.eszJ2B0a;
        return bgOcqi instanceof H8UuVVi ? ((H8UuVVi) bgOcqi).ceTXybVl() : bgOcqi.eLbhX59K().yxejkub();
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public int eLbhX59K(Object obj) {
        int iHashCode = this.aXYSYCVY.dUI84(obj).hashCode();
        return this.eLbhX59K ? (iHashCode * 53) + this.zDWsfFRp.eLbhX59K(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void eszJ2B0a(Object obj, Object obj2) {
        FtRxP0tp.fk0tr(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            FtRxP0tp.jdF33N(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void ivfTYNl(Object obj) {
        this.aXYSYCVY.zPJpxWz(obj);
        this.zDWsfFRp.osx7Pl0E(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void oZ7qYn(Object obj, OhhnIqrf ohhnIqrf) {
        Iterator itUYRSwDm = this.zDWsfFRp.eLbhX59K(obj).uYRSwDm();
        if (itUYRSwDm.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) itUYRSwDm.next()).getKey());
            throw null;
        }
        uYRSwDm(this.aXYSYCVY, obj, ohhnIqrf);
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public int osx7Pl0E(Object obj) {
        int iZPJpxWz = zPJpxWz(this.aXYSYCVY, obj);
        return this.eLbhX59K ? iZPJpxWz + this.zDWsfFRp.eLbhX59K(obj).osx7Pl0E() : iZPJpxWz;
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public void rjljd6i(Object obj, CuakH3s9 cuakH3s9, VI3TfJlk vI3TfJlk) throws Throwable {
        qLLw0g(this.aXYSYCVY, this.zDWsfFRp, obj, cuakH3s9, vI3TfJlk);
    }

    public final boolean uTIfLNK0(CuakH3s9 cuakH3s9, VI3TfJlk vI3TfJlk, Gyx10a gyx10a, AXWzg4r aXWzg4r, BcXKTU bcXKTU, Object obj) throws IMpOqqn {
        int iEszJ2B0a = cuakH3s9.eszJ2B0a();
        int iZDWsfFRp = 0;
        if (iEszJ2B0a != Ctz0A.eszJ2B0a) {
            if (Ctz0A.aXYSYCVY(iEszJ2B0a) != 2) {
                return cuakH3s9.rJCQt16();
            }
            Object objAXYSYCVY = gyx10a.aXYSYCVY(vI3TfJlk, this.eszJ2B0a, Ctz0A.eszJ2B0a(iEszJ2B0a));
            if (objAXYSYCVY == null) {
                return bcXKTU.uTIfLNK0(obj, cuakH3s9, 0);
            }
            gyx10a.oZ7qYn(cuakH3s9, objAXYSYCVY, vI3TfJlk, aXWzg4r);
            return true;
        }
        Object objAXYSYCVY2 = null;
        GU39Hcg gU39HcgOZ7qYn = null;
        while (cuakH3s9.uYRSwDm() != Integer.MAX_VALUE) {
            int iEszJ2B0a2 = cuakH3s9.eszJ2B0a();
            if (iEszJ2B0a2 == Ctz0A.eLbhX59K) {
                iZDWsfFRp = cuakH3s9.zDWsfFRp();
                objAXYSYCVY2 = gyx10a.aXYSYCVY(vI3TfJlk, this.eszJ2B0a, iZDWsfFRp);
            } else if (iEszJ2B0a2 == Ctz0A.zDWsfFRp) {
                if (objAXYSYCVY2 != null) {
                    gyx10a.oZ7qYn(cuakH3s9, objAXYSYCVY2, vI3TfJlk, aXWzg4r);
                } else {
                    gU39HcgOZ7qYn = cuakH3s9.oZ7qYn();
                }
            } else if (!cuakH3s9.rJCQt16()) {
                break;
            }
        }
        if (cuakH3s9.eszJ2B0a() != Ctz0A.aXYSYCVY) {
            throw IMpOqqn.invalidEndTag();
        }
        if (gU39HcgOZ7qYn != null) {
            if (objAXYSYCVY2 != null) {
                gyx10a.rjljd6i(gU39HcgOZ7qYn, objAXYSYCVY2, vI3TfJlk, aXWzg4r);
            } else {
                bcXKTU.zDWsfFRp(obj, iZDWsfFRp, gU39HcgOZ7qYn);
            }
        }
        return true;
    }

    public final void uYRSwDm(BcXKTU bcXKTU, Object obj, OhhnIqrf ohhnIqrf) {
        bcXKTU.rtsRj(bcXKTU.dUI84(obj), ohhnIqrf);
    }

    @Override // androidx.datastore.preferences.protobuf.D4KLUvX
    public final boolean zDWsfFRp(Object obj) {
        return this.zDWsfFRp.eLbhX59K(obj).qLLw0g();
    }
}
