package Aa;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class H8UuVVi implements LksRT6 {
    public static final Iterator i2VlO = Collections.EMPTY_LIST.iterator();
    public H8UuVVi dNE3s;
    public XR9Xco fdmP9GD;
    public final int gmzPK;
    public final Jg4Z0Io9 njNibPNp;
    public final int pz7TsV;
    public final H8UuVVi vo5p9AUA;
    public final int vskcqLTQ;
    public final int xINpNt2d;
    public final int zYD7SXW6;

    public H8UuVVi(Jg4Z0Io9 jg4Z0Io9, H8UuVVi h8UuVVi, int i10, int i11, int i12) {
        this.njNibPNp = jg4Z0Io9;
        this.vo5p9AUA = h8UuVVi;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = ivfTYNl(i10, i12);
        this.vskcqLTQ = i11 == 100 ? 0 : (int) ((((double) i12) * ((100.0d - ((double) i11)) + 0.99999999d)) / 100.0d);
        this.pz7TsV = i10 != 100 ? (int) ((((double) i12) * ((100.0d - ((double) i10)) + 0.99999999d)) / 100.0d) : 0;
    }

    public static int ivfTYNl(int i10, int i11) {
        int iQ1ORKN = q1ORKN(i10);
        if (iQ1ORKN == 100) {
            return 0;
        }
        return (int) ((((long) i11) * (100 - ((long) iQ1ORKN))) / 100);
    }

    public static int q1ORKN(int i10) {
        return Math.max(1, i10);
    }

    public void aXYSYCVY(XR9Xco xR9Xco) {
        if (xR9Xco.yxejkub <= this.vskcqLTQ) {
            this.vo5p9AUA.aXYSYCVY(xR9Xco);
        } else {
            eLbhX59K(xR9Xco);
        }
    }

    public final void c1pvtY(XR9Xco xR9Xco) {
        if (xR9Xco == this.fdmP9GD) {
            XR9Xco xR9Xco2 = xR9Xco.jAM6dcNA;
            this.fdmP9GD = xR9Xco2;
            if (xR9Xco2 != null) {
                xR9Xco2.rJCQt16 = null;
                return;
            }
            return;
        }
        XR9Xco xR9Xco3 = xR9Xco.jAM6dcNA;
        XR9Xco xR9Xco4 = xR9Xco.rJCQt16;
        xR9Xco4.jAM6dcNA = xR9Xco3;
        if (xR9Xco3 != null) {
            xR9Xco3.rJCQt16 = xR9Xco4;
        }
    }

    public void dUI84(Jg4Z0Io9 jg4Z0Io9) {
        for (XR9Xco xR9Xco = this.fdmP9GD; xR9Xco != null; xR9Xco = xR9Xco.jAM6dcNA) {
            jg4Z0Io9.dUI84(xR9Xco);
        }
        this.fdmP9GD = null;
    }

    public void eLbhX59K(XR9Xco xR9Xco) {
        xR9Xco.mTWLV = this;
        XR9Xco xR9Xco2 = this.fdmP9GD;
        if (xR9Xco2 == null) {
            this.fdmP9GD = xR9Xco;
            xR9Xco.rJCQt16 = null;
            xR9Xco.jAM6dcNA = null;
        } else {
            xR9Xco.rJCQt16 = null;
            xR9Xco.jAM6dcNA = xR9Xco2;
            xR9Xco2.rJCQt16 = xR9Xco;
            this.fdmP9GD = xR9Xco;
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Iterator it2;
        this.njNibPNp.uYRSwDm();
        try {
            if (this.fdmP9GD == null) {
                it2 = i2VlO;
            } else {
                ArrayList arrayList = new ArrayList();
                XR9Xco xR9Xco = this.fdmP9GD;
                do {
                    arrayList.add(xR9Xco);
                    xR9Xco = xR9Xco.jAM6dcNA;
                } while (xR9Xco != null);
                it2 = arrayList.iterator();
            }
            return it2;
        } finally {
            this.njNibPNp.mK94T();
        }
    }

    public final boolean mTWLV(XR9Xco xR9Xco) {
        H8UuVVi h8UuVVi = this.dNE3s;
        if (h8UuVVi == null) {
            return false;
        }
        return h8UuVVi.yxejkub(xR9Xco);
    }

    public boolean qLLw0g(XR9Xco xR9Xco, long j10, int i10, ByteBuffer byteBuffer) {
        xR9Xco.q1ORKN(j10, i10, byteBuffer);
        if (xR9Xco.yxejkub <= this.pz7TsV) {
            return true;
        }
        c1pvtY(xR9Xco);
        return mTWLV(xR9Xco);
    }

    public void sMxPLer(H8UuVVi h8UuVVi) {
        this.dNE3s = h8UuVVi;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        this.njNibPNp.uYRSwDm();
        try {
            XR9Xco xR9Xco = this.fdmP9GD;
            if (xR9Xco == null) {
                this.njNibPNp.mK94T();
                return "none";
            }
            while (true) {
                sb2.append(xR9Xco);
                xR9Xco = xR9Xco.jAM6dcNA;
                if (xR9Xco == null) {
                    this.njNibPNp.mK94T();
                    return sb2.toString();
                }
                sb2.append(p269io.netty.util.internal.H8UuVVi.eszJ2B0a);
            }
        } catch (Throwable th2) {
            this.njNibPNp.mK94T();
            throw th2;
        }
    }

    public final boolean yxejkub(XR9Xco xR9Xco) {
        if (xR9Xco.yxejkub > this.pz7TsV) {
            return mTWLV(xR9Xco);
        }
        eLbhX59K(xR9Xco);
        return true;
    }

    public boolean zDWsfFRp(AliKj1I aliKj1I, int i10, int i11, PGzD6265 pGzD6265) {
        if (this.njNibPNp.rtsRj.uTIfLNK0(i11) > this.xINpNt2d) {
            return false;
        }
        for (XR9Xco xR9Xco = this.fdmP9GD; xR9Xco != null; xR9Xco = xR9Xco.jAM6dcNA) {
            if (xR9Xco.aXYSYCVY(aliKj1I, i10, i11, pGzD6265)) {
                if (xR9Xco.yxejkub > this.vskcqLTQ) {
                    return true;
                }
                c1pvtY(xR9Xco);
                this.vo5p9AUA.aXYSYCVY(xR9Xco);
                return true;
            }
        }
        return false;
    }
}
