package com.google.android.exoplayer2;

import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class B7jyquGm {
    public final com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR dUI84;
    public final w071tq0.CPitRVD eszJ2B0a;
    public final LNd998w ivfTYNl;
    public final HashMap oZ7qYn;
    public final muq3905x.EY5bX.MY3jR osx7Pl0E;
    public ay2txtgj.I1KGSb0S q1ORKN;
    public boolean qLLw0g;
    public final Set rjljd6i;
    public muq3905x.ECK8f zPJpxWz = new muq3905x.ECK8f.MY3jR(0);
    public final IdentityHashMap eLbhX59K = new IdentityHashMap();
    public final Map zDWsfFRp = new HashMap();
    public final List aXYSYCVY = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final muq3905x.IMpOqqn.RFQ3AA8 aXYSYCVY;
        public final MY3jR eLbhX59K;
        public final muq3905x.IMpOqqn eszJ2B0a;

        public AAnYcst(muq3905x.IMpOqqn iMpOqqn, muq3905x.IMpOqqn.RFQ3AA8 rfq3aa8, MY3jR mY3jR) {
            this.eszJ2B0a = iMpOqqn;
            this.aXYSYCVY = rfq3aa8;
            this.eLbhX59K = mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aXYSYCVY();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements muq3905x.EY5bX, com.google.android.exoplayer2.drm.N1vNRFSd {
        public com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR gmzPK;
        public final RFQ3AA8 njNibPNp;
        public muq3905x.EY5bX.MY3jR vo5p9AUA;

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.vo5p9AUA = B7jyquGm.this.osx7Pl0E;
            this.gmzPK = B7jyquGm.this.dUI84;
            this.njNibPNp = rfq3aa8;
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void bsO5Vo(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, int i11) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.qLLw0g(i11);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void c1pvtY(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, Exception exc) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.q1ORKN(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void d3penA(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.rjljd6i();
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void eImdmIyv(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.zPJpxWz();
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void eTQUrp(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.oZ7qYn();
            }
        }

        @Override // muq3905x.EY5bX
        public void egsKh(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.rJCQt16(jmXmcSi, h8UuVVi);
            }
        }

        @Override // muq3905x.EY5bX
        public void fk0tr(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.qLLw0g(jmXmcSi, h8UuVVi);
            }
        }

        @Override // muq3905x.EY5bX
        public void mK94T(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi, IOException iOException, boolean z10) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.yxejkub(jmXmcSi, h8UuVVi, iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.drm.N1vNRFSd
        public void nyeBEo(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            if (yxejkub(i10, aAnYcst)) {
                this.gmzPK.uTIfLNK0();
            }
        }

        @Override // muq3905x.EY5bX
        public void oyaOvpOs(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, muq3905x.H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.rjljd6i(h8UuVVi);
            }
        }

        @Override // muq3905x.EY5bX
        public void sMxPLer(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst, muq3905x.JmXmcSi jmXmcSi, muq3905x.H8UuVVi h8UuVVi) {
            if (yxejkub(i10, aAnYcst)) {
                this.vo5p9AUA.uTIfLNK0(jmXmcSi, h8UuVVi);
            }
        }

        public final boolean yxejkub(int i10, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
            muq3905x.IMpOqqn.AAnYcst aAnYcstUYRSwDm;
            if (aAnYcst != null) {
                aAnYcstUYRSwDm = B7jyquGm.uYRSwDm(this.njNibPNp, aAnYcst);
                if (aAnYcstUYRSwDm == null) {
                    return false;
                }
            } else {
                aAnYcstUYRSwDm = null;
            }
            int iJAM6dcNA = B7jyquGm.jAM6dcNA(this.njNibPNp, i10);
            muq3905x.EY5bX.MY3jR mY3jR = this.vo5p9AUA;
            if (mY3jR.eszJ2B0a != iJAM6dcNA || !t3jmd7k.YcaGN.eLbhX59K(mY3jR.aXYSYCVY, aAnYcstUYRSwDm)) {
                this.vo5p9AUA = B7jyquGm.this.osx7Pl0E.rtsRj(iJAM6dcNA, aAnYcstUYRSwDm, 0L);
            }
            com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR2 = this.gmzPK;
            if (mY3jR2.eszJ2B0a == iJAM6dcNA && t3jmd7k.YcaGN.eLbhX59K(mY3jR2.aXYSYCVY, aAnYcstUYRSwDm)) {
                return true;
            }
            this.gmzPK = B7jyquGm.this.dUI84.yxejkub(iJAM6dcNA, aAnYcstUYRSwDm);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements CadWAic {
        public final muq3905x.XR9Xco eszJ2B0a;
        public boolean ivfTYNl;
        public int zDWsfFRp;
        public final List eLbhX59K = new ArrayList();
        public final Object aXYSYCVY = new Object();

        public RFQ3AA8(muq3905x.IMpOqqn iMpOqqn, boolean z10) {
            this.eszJ2B0a = new muq3905x.XR9Xco(iMpOqqn, z10);
        }

        @Override // com.google.android.exoplayer2.CadWAic
        public FgkUs1 aXYSYCVY() {
            return this.eszJ2B0a.f4bPf();
        }

        public void eLbhX59K(int i10) {
            this.zDWsfFRp = i10;
            this.ivfTYNl = false;
            this.eLbhX59K.clear();
        }

        @Override // com.google.android.exoplayer2.CadWAic
        public Object eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public B7jyquGm(LNd998w lNd998w, w071tq0.MY3jR mY3jR, Handler handler, w071tq0.CPitRVD cPitRVD) {
        this.eszJ2B0a = cPitRVD;
        this.ivfTYNl = lNd998w;
        muq3905x.EY5bX.MY3jR mY3jR2 = new muq3905x.EY5bX.MY3jR();
        this.osx7Pl0E = mY3jR2;
        com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR mY3jR3 = new com.google.android.exoplayer2.drm.N1vNRFSd.MY3jR();
        this.dUI84 = mY3jR3;
        this.oZ7qYn = new HashMap();
        this.rjljd6i = new HashSet();
        mY3jR2.osx7Pl0E(handler, mY3jR);
        mY3jR3.dUI84(handler, mY3jR);
    }

    public static int jAM6dcNA(RFQ3AA8 rfq3aa8, int i10) {
        return i10 + rfq3aa8.zDWsfFRp;
    }

    public static Object mTWLV(RFQ3AA8 rfq3aa8, Object obj) {
        return com.google.android.exoplayer2.MY3jR.gA0EO(rfq3aa8.aXYSYCVY, obj);
    }

    public static Object uTIfLNK0(Object obj) {
        return com.google.android.exoplayer2.MY3jR.nyeBEo(obj);
    }

    public static muq3905x.IMpOqqn.AAnYcst uYRSwDm(RFQ3AA8 rfq3aa8, muq3905x.IMpOqqn.AAnYcst aAnYcst) {
        for (int i10 = 0; i10 < rfq3aa8.eLbhX59K.size(); i10++) {
            if (((muq3905x.IMpOqqn.AAnYcst) rfq3aa8.eLbhX59K.get(i10)).zDWsfFRp == aAnYcst.zDWsfFRp) {
                return aAnYcst.eLbhX59K(mTWLV(rfq3aa8, aAnYcst.eszJ2B0a));
            }
        }
        return null;
    }

    public static Object yxejkub(Object obj) {
        return com.google.android.exoplayer2.MY3jR.wtGiK9b(obj);
    }

    public final void bsO5Vo(RFQ3AA8 rfq3aa8) {
        muq3905x.XR9Xco xR9Xco = rfq3aa8.eszJ2B0a;
        muq3905x.IMpOqqn.RFQ3AA8 rfq3aa9 = new muq3905x.IMpOqqn.RFQ3AA8() { // from class: com.google.android.exoplayer2.MkXy0K3
            @Override // muq3905x.IMpOqqn.RFQ3AA8
            public final void eszJ2B0a(muq3905x.IMpOqqn iMpOqqn, FgkUs1 fgkUs1) {
                this.eszJ2B0a.ivfTYNl.aXYSYCVY();
            }
        };
        MY3jR mY3jR = new MY3jR(rfq3aa8);
        this.oZ7qYn.put(rfq3aa8, new AAnYcst(xR9Xco, rfq3aa9, mY3jR));
        xR9Xco.zPJpxWz(t3jmd7k.YcaGN.sMxPLer(), mY3jR);
        xR9Xco.q1ORKN(t3jmd7k.YcaGN.sMxPLer(), mY3jR);
        xR9Xco.yxejkub(rfq3aa9, this.q1ORKN, this.eszJ2B0a);
    }

    public void c1pvtY(muq3905x.LksRT6 lksRT6) {
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl((RFQ3AA8) this.eLbhX59K.remove(lksRT6));
        rfq3aa8.eszJ2B0a.oZ7qYn(lksRT6);
        rfq3aa8.eLbhX59K.remove(((muq3905x.Jg4Z0Io9) lksRT6).njNibPNp);
        if (!this.eLbhX59K.isEmpty()) {
            qLLw0g();
        }
        oyaOvpOs(rfq3aa8);
    }

    public final void dUI84(int i10, int i11) {
        while (i10 < this.aXYSYCVY.size()) {
            ((RFQ3AA8) this.aXYSYCVY.get(i10)).zDWsfFRp += i11;
            i10++;
        }
    }

    public FgkUs1 eImdmIyv(int i10, int i11, muq3905x.ECK8f eCK8f) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 >= 0 && i10 <= i11 && i11 <= rJCQt16());
        this.zPJpxWz = eCK8f;
        mK94T(i10, i11);
        return rjljd6i();
    }

    public FgkUs1 eTQUrp(List list, muq3905x.ECK8f eCK8f) {
        mK94T(0, this.aXYSYCVY.size());
        return osx7Pl0E(this.aXYSYCVY.size(), list, eCK8f);
    }

    public final void mK94T(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.remove(i12);
            this.zDWsfFRp.remove(rfq3aa8.aXYSYCVY);
            dUI84(i12, -rfq3aa8.eszJ2B0a.f4bPf().oyaOvpOs());
            rfq3aa8.ivfTYNl = true;
            if (this.qLLw0g) {
                oyaOvpOs(rfq3aa8);
            }
        }
    }

    public void n84TFkA9(ay2txtgj.I1KGSb0S i1KGSb0S) {
        t3jmd7k.MY3jR.osx7Pl0E(!this.qLLw0g);
        this.q1ORKN = i1KGSb0S;
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(i10);
            bsO5Vo(rfq3aa8);
            this.rjljd6i.add(rfq3aa8);
        }
        this.qLLw0g = true;
    }

    public FgkUs1 nyeBEo(muq3905x.ECK8f eCK8f) {
        int iRJCQt16 = rJCQt16();
        if (eCK8f.getLength() != iRJCQt16) {
            eCK8f = eCK8f.zDWsfFRp().dUI84(0, iRJCQt16);
        }
        this.zPJpxWz = eCK8f;
        return rjljd6i();
    }

    public muq3905x.LksRT6 oZ7qYn(muq3905x.IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        Object objYxejkub = yxejkub(aAnYcst.eszJ2B0a);
        muq3905x.IMpOqqn.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K(uTIfLNK0(aAnYcst.eszJ2B0a));
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) t3jmd7k.MY3jR.ivfTYNl((RFQ3AA8) this.zDWsfFRp.get(objYxejkub));
        q1ORKN(rfq3aa8);
        rfq3aa8.eLbhX59K.add(aAnYcstELbhX59K);
        muq3905x.Jg4Z0Io9 jg4Z0Io9EszJ2B0a = rfq3aa8.eszJ2B0a.eszJ2B0a(aAnYcstELbhX59K, aAnYcst2, j10);
        this.eLbhX59K.put(jg4Z0Io9EszJ2B0a, rfq3aa8);
        qLLw0g();
        return jg4Z0Io9EszJ2B0a;
    }

    public FgkUs1 osx7Pl0E(int i10, List list, muq3905x.ECK8f eCK8f) {
        if (!list.isEmpty()) {
            this.zPJpxWz = eCK8f;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i11 - i10);
                if (i11 > 0) {
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) this.aXYSYCVY.get(i11 - 1);
                    rfq3aa8.eLbhX59K(rfq3aa9.zDWsfFRp + rfq3aa9.eszJ2B0a.f4bPf().oyaOvpOs());
                } else {
                    rfq3aa8.eLbhX59K(0);
                }
                dUI84(i11, rfq3aa8.eszJ2B0a.f4bPf().oyaOvpOs());
                this.aXYSYCVY.add(i11, rfq3aa8);
                this.zDWsfFRp.put(rfq3aa8.aXYSYCVY, rfq3aa8);
                if (this.qLLw0g) {
                    bsO5Vo(rfq3aa8);
                    if (this.eLbhX59K.isEmpty()) {
                        this.rjljd6i.add(rfq3aa8);
                    } else {
                        zPJpxWz(rfq3aa8);
                    }
                }
            }
        }
        return rjljd6i();
    }

    public final void oyaOvpOs(RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.ivfTYNl && rfq3aa8.eLbhX59K.isEmpty()) {
            AAnYcst aAnYcst = (AAnYcst) t3jmd7k.MY3jR.ivfTYNl((AAnYcst) this.oZ7qYn.remove(rfq3aa8));
            aAnYcst.eszJ2B0a.zDWsfFRp(aAnYcst.aXYSYCVY);
            aAnYcst.eszJ2B0a.ivfTYNl(aAnYcst.eLbhX59K);
            aAnYcst.eszJ2B0a.uTIfLNK0(aAnYcst.eLbhX59K);
            this.rjljd6i.remove(rfq3aa8);
        }
    }

    public final void q1ORKN(RFQ3AA8 rfq3aa8) {
        this.rjljd6i.add(rfq3aa8);
        AAnYcst aAnYcst = (AAnYcst) this.oZ7qYn.get(rfq3aa8);
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a.rjljd6i(aAnYcst.aXYSYCVY);
        }
    }

    public final void qLLw0g() {
        Iterator it2 = this.rjljd6i.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            if (rfq3aa8.eLbhX59K.isEmpty()) {
                zPJpxWz(rfq3aa8);
                it2.remove();
            }
        }
    }

    public int rJCQt16() {
        return this.aXYSYCVY.size();
    }

    public FgkUs1 rjljd6i() {
        if (this.aXYSYCVY.isEmpty()) {
            return FgkUs1.njNibPNp;
        }
        int iOyaOvpOs = 0;
        for (int i10 = 0; i10 < this.aXYSYCVY.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.aXYSYCVY.get(i10);
            rfq3aa8.zDWsfFRp = iOyaOvpOs;
            iOyaOvpOs += rfq3aa8.eszJ2B0a.f4bPf().oyaOvpOs();
        }
        return new EzDLb(this.aXYSYCVY, this.zPJpxWz);
    }

    public boolean rtsRj() {
        return this.qLLw0g;
    }

    public void sMxPLer() {
        for (AAnYcst aAnYcst : this.oZ7qYn.values()) {
            try {
                aAnYcst.eszJ2B0a.zDWsfFRp(aAnYcst.aXYSYCVY);
            } catch (RuntimeException e10) {
                t3jmd7k.O5Z56VT6.zDWsfFRp("MediaSourceList", "Failed to release child source.", e10);
            }
            aAnYcst.eszJ2B0a.ivfTYNl(aAnYcst.eLbhX59K);
            aAnYcst.eszJ2B0a.uTIfLNK0(aAnYcst.eLbhX59K);
        }
        this.oZ7qYn.clear();
        this.rjljd6i.clear();
        this.qLLw0g = false;
    }

    public final void zPJpxWz(RFQ3AA8 rfq3aa8) {
        AAnYcst aAnYcst = (AAnYcst) this.oZ7qYn.get(rfq3aa8);
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a.eLbhX59K(aAnYcst.aXYSYCVY);
        }
    }
}
