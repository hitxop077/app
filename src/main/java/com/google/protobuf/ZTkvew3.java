package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZTkvew3 implements KpPYc30 {
    public final AjKBk aXYSYCVY;
    public final boolean eLbhX59K;
    public final BgOcqi eszJ2B0a;
    public final Gyx10a zDWsfFRp;

    public ZTkvew3(AjKBk ajKBk, Gyx10a gyx10a, BgOcqi bgOcqi) {
        this.aXYSYCVY = ajKBk;
        this.eLbhX59K = gyx10a.ivfTYNl(bgOcqi);
        this.zDWsfFRp = gyx10a;
        this.eszJ2B0a = bgOcqi;
    }

    public static ZTkvew3 q1ORKN(AjKBk ajKBk, Gyx10a gyx10a, BgOcqi bgOcqi) {
        return new ZTkvew3(ajKBk, gyx10a, bgOcqi);
    }

    private void qLLw0g(AjKBk ajKBk, Gyx10a gyx10a, Object obj, IJQvNt iJQvNt, VI3TfJlk vI3TfJlk) throws Throwable {
        AjKBk ajKBk2;
        Object objOsx7Pl0E = ajKBk.osx7Pl0E(obj);
        AXWzg4r aXWzg4rZDWsfFRp = gyx10a.zDWsfFRp(obj);
        while (iJQvNt.uYRSwDm() != Integer.MAX_VALUE) {
            try {
                ajKBk2 = ajKBk;
                Gyx10a gyx10a2 = gyx10a;
                IJQvNt iJQvNt2 = iJQvNt;
                VI3TfJlk vI3TfJlk2 = vI3TfJlk;
                try {
                    if (!uTIfLNK0(iJQvNt2, vI3TfJlk2, gyx10a2, aXWzg4rZDWsfFRp, ajKBk2, objOsx7Pl0E)) {
                        ajKBk2.yxejkub(obj, objOsx7Pl0E);
                        return;
                    }
                    iJQvNt = iJQvNt2;
                    vI3TfJlk = vI3TfJlk2;
                    gyx10a = gyx10a2;
                    ajKBk = ajKBk2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    ajKBk2.yxejkub(obj, objOsx7Pl0E);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                ajKBk2 = ajKBk;
            }
        }
        ajKBk.yxejkub(obj, objOsx7Pl0E);
    }

    private int zPJpxWz(AjKBk ajKBk, Object obj) {
        return ajKBk.rjljd6i(ajKBk.dUI84(obj));
    }

    @Override // com.google.protobuf.KpPYc30
    public boolean aXYSYCVY(Object obj, Object obj2) {
        if (!this.aXYSYCVY.dUI84(obj).equals(this.aXYSYCVY.dUI84(obj2))) {
            return false;
        }
        if (this.eLbhX59K) {
            return this.zDWsfFRp.eLbhX59K(obj).equals(this.zDWsfFRp.eLbhX59K(obj2));
        }
        return true;
    }

    @Override // com.google.protobuf.KpPYc30
    public Object dUI84() {
        BgOcqi bgOcqi = this.eszJ2B0a;
        return bgOcqi instanceof H8UuVVi ? ((H8UuVVi) bgOcqi).m7KrVcu() : bgOcqi.eLbhX59K().yxejkub();
    }

    @Override // com.google.protobuf.KpPYc30
    public int eLbhX59K(Object obj) {
        int iHashCode = this.aXYSYCVY.dUI84(obj).hashCode();
        return this.eLbhX59K ? (iHashCode * 53) + this.zDWsfFRp.eLbhX59K(obj).hashCode() : iHashCode;
    }

    @Override // com.google.protobuf.KpPYc30
    public void eszJ2B0a(Object obj, Object obj2) {
        PNhZ1c.fk0tr(this.aXYSYCVY, obj, obj2);
        if (this.eLbhX59K) {
            PNhZ1c.jdF33N(this.zDWsfFRp, obj, obj2);
        }
    }

    @Override // com.google.protobuf.KpPYc30
    public void ivfTYNl(Object obj) {
        this.aXYSYCVY.zPJpxWz(obj);
        this.zDWsfFRp.osx7Pl0E(obj);
    }

    @Override // com.google.protobuf.KpPYc30
    public void oZ7qYn(Object obj, HUwff hUwff) {
        Iterator itUYRSwDm = this.zDWsfFRp.eLbhX59K(obj).uYRSwDm();
        if (itUYRSwDm.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(((Map.Entry) itUYRSwDm.next()).getKey());
            throw null;
        }
        uYRSwDm(this.aXYSYCVY, obj, hUwff);
    }

    @Override // com.google.protobuf.KpPYc30
    public int osx7Pl0E(Object obj) {
        int iZPJpxWz = zPJpxWz(this.aXYSYCVY, obj);
        return this.eLbhX59K ? iZPJpxWz + this.zDWsfFRp.eLbhX59K(obj).osx7Pl0E() : iZPJpxWz;
    }

    @Override // com.google.protobuf.KpPYc30
    public void rjljd6i(Object obj, IJQvNt iJQvNt, VI3TfJlk vI3TfJlk) throws Throwable {
        qLLw0g(this.aXYSYCVY, this.zDWsfFRp, obj, iJQvNt, vI3TfJlk);
    }

    public final boolean uTIfLNK0(IJQvNt iJQvNt, VI3TfJlk vI3TfJlk, Gyx10a gyx10a, AXWzg4r aXWzg4r, AjKBk ajKBk, Object obj) throws PGzD6265 {
        int iEszJ2B0a = iJQvNt.eszJ2B0a();
        if (iEszJ2B0a != MCUSO.eszJ2B0a) {
            if (MCUSO.aXYSYCVY(iEszJ2B0a) != 2) {
                return iJQvNt.rJCQt16();
            }
            Object objAXYSYCVY = gyx10a.aXYSYCVY(vI3TfJlk, this.eszJ2B0a, MCUSO.eszJ2B0a(iEszJ2B0a));
            if (objAXYSYCVY == null) {
                return ajKBk.uTIfLNK0(obj, iJQvNt);
            }
            gyx10a.oZ7qYn(iJQvNt, objAXYSYCVY, vI3TfJlk, aXWzg4r);
            return true;
        }
        Object objAXYSYCVY2 = null;
        int iZDWsfFRp = 0;
        GU39Hcg gU39HcgOZ7qYn = null;
        while (iJQvNt.uYRSwDm() != Integer.MAX_VALUE) {
            int iEszJ2B0a2 = iJQvNt.eszJ2B0a();
            if (iEszJ2B0a2 == MCUSO.eLbhX59K) {
                iZDWsfFRp = iJQvNt.zDWsfFRp();
                objAXYSYCVY2 = gyx10a.aXYSYCVY(vI3TfJlk, this.eszJ2B0a, iZDWsfFRp);
            } else if (iEszJ2B0a2 == MCUSO.zDWsfFRp) {
                if (objAXYSYCVY2 != null) {
                    gyx10a.oZ7qYn(iJQvNt, objAXYSYCVY2, vI3TfJlk, aXWzg4r);
                } else {
                    gU39HcgOZ7qYn = iJQvNt.oZ7qYn();
                }
            } else if (!iJQvNt.rJCQt16()) {
                break;
            }
        }
        if (iJQvNt.eszJ2B0a() != MCUSO.aXYSYCVY) {
            throw PGzD6265.invalidEndTag();
        }
        if (gU39HcgOZ7qYn != null) {
            if (objAXYSYCVY2 != null) {
                gyx10a.rjljd6i(gU39HcgOZ7qYn, objAXYSYCVY2, vI3TfJlk, aXWzg4r);
            } else {
                ajKBk.zDWsfFRp(obj, iZDWsfFRp, gU39HcgOZ7qYn);
            }
        }
        return true;
    }

    public final void uYRSwDm(AjKBk ajKBk, Object obj, HUwff hUwff) {
        ajKBk.rtsRj(ajKBk.dUI84(obj), hUwff);
    }

    @Override // com.google.protobuf.KpPYc30
    public final boolean zDWsfFRp(Object obj) {
        return this.zDWsfFRp.eLbhX59K(obj).qLLw0g();
    }
}
