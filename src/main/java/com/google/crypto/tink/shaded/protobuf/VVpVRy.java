package com.google.crypto.tink.shaded.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements FjjWA4N {
    public final Bv3FS eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ZIAa4n.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[ZIAa4n.AAnYcst.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[ZIAa4n.AAnYcst.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public VVpVRy(Bv3FS bv3FS) {
        Bv3FS bv3FS2 = (Bv3FS) IMpOqqn.aXYSYCVY(bv3FS, "output");
        this.eszJ2B0a = bv3FS2;
        bv3FS2.eszJ2B0a = this;
    }

    public static VVpVRy fIz14cTt(Bv3FS bv3FS) {
        VVpVRy vVpVRy = bv3FS.eszJ2B0a;
        return vVpVRy != null ? vVpVRy : new VVpVRy(bv3FS);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void aNB31q(int i10, HicDZW hicDZW) {
        this.eszJ2B0a.oqgjooY(i10, hicDZW);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public final void aXYSYCVY(int i10, Object obj) {
        if (obj instanceof HicDZW) {
            this.eszJ2B0a.asrpyB(i10, (HicDZW) obj);
        } else {
            this.eszJ2B0a.ax4dV(i10, (QLaNltKD) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void bsO5Vo(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof GMtmhHQ)) {
            while (i11 < list.size()) {
                this.eszJ2B0a.rE2D9ww(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            GMtmhHQ gMtmhHQ = (GMtmhHQ) list;
            while (i11 < list.size()) {
                m7KrVcu(i10, gMtmhHQ.jAM6dcNA(i11));
                i11++;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void c1pvtY(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.pv6OM(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iD3penA = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD3penA += Bv3FS.d3penA(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.jwHWK(iD3penA);
        while (i11 < list.size()) {
            this.eszJ2B0a.nZaGFW(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void ceTXybVl(int i10, int i11) {
        this.eszJ2B0a.aB0u11(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void d3penA(int i10, AfGFIA.MY3jR mY3jR, Map map) {
        if (this.eszJ2B0a.yiLiUsMh()) {
            sVizei(i10, mY3jR, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.eszJ2B0a.oG3PNj(i10, 2);
            this.eszJ2B0a.jwHWK(AfGFIA.eszJ2B0a(mY3jR, entry.getKey(), entry.getValue()));
            AfGFIA.aXYSYCVY(this.eszJ2B0a, mY3jR, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void dUI84(int i10, int i11) {
        this.eszJ2B0a.yRhi0ouT(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void eImdmIyv(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.pXVfQS(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iQ1ORKN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ1ORKN += Bv3FS.q1ORKN(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iQ1ORKN);
        while (i11 < list.size()) {
            this.eszJ2B0a.baBvqf(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void eLbhX59K(int i10, int i11) {
        this.eszJ2B0a.zlPyDfl(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void eTQUrp(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.cNOKsX(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iFk0tr = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iFk0tr += Bv3FS.fk0tr(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.jwHWK(iFk0tr);
        while (i11 < list.size()) {
            this.eszJ2B0a.u4hrVG5i(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void egsKh(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.rCZ0V(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iC1pvtY = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iC1pvtY += Bv3FS.c1pvtY(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.jwHWK(iC1pvtY);
        while (i11 < list.size()) {
            this.eszJ2B0a.pGHyP(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void eszJ2B0a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.cn2fu(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iJAM6dcNA = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJAM6dcNA += Bv3FS.jAM6dcNA(((Float) list.get(i12)).floatValue());
        }
        this.eszJ2B0a.jwHWK(iJAM6dcNA);
        while (i11 < list.size()) {
            this.eszJ2B0a.qCP0O(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void f4bPf(int i10, Object obj, CuakH3s9 cuakH3s9) {
        this.eszJ2B0a.e13FQ6(i10, (QLaNltKD) obj, cuakH3s9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void fk0tr(int i10, float f10) {
        this.eszJ2B0a.cn2fu(i10, f10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void gA0EO(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.wZvYQ(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iOsx7Pl0E = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iOsx7Pl0E += Bv3FS.osx7Pl0E(((Boolean) list.get(i12)).booleanValue());
        }
        this.eszJ2B0a.jwHWK(iOsx7Pl0E);
        while (i11 < list.size()) {
            this.eszJ2B0a.akPTh9t(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void ivfTYNl(int i10, long j10) {
        this.eszJ2B0a.r5PETn(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void jAM6dcNA(int i10) {
        this.eszJ2B0a.oG3PNj(i10, 4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void jdF33N(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.k1RnCK1W(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iJdF33N = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJdF33N += Bv3FS.jdF33N(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iJdF33N);
        while (i11 < list.size()) {
            this.eszJ2B0a.pIeOLUO0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void m7KrVcu(int i10, Object obj) {
        if (obj instanceof String) {
            this.eszJ2B0a.rE2D9ww(i10, (String) obj);
        } else {
            this.eszJ2B0a.oqgjooY(i10, (HicDZW) obj);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void mK94T(int i10, double d10) {
        this.eszJ2B0a.htsFy(i10, d10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void mTWLV(int i10) {
        this.eszJ2B0a.oG3PNj(i10, 3);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void myMyVU(int i10, List list, CuakH3s9 cuakH3s9) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            sgXstV(i10, list.get(i11), cuakH3s9);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void n84TFkA9(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.eszJ2B0a.oqgjooY(i10, (HicDZW) list.get(i11));
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public FjjWA4N.MY3jR nyeBEo() {
        return FjjWA4N.MY3jR.ASCENDING;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void oZ7qYn(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.zlPyDfl(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iUYRSwDm = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iUYRSwDm += Bv3FS.uYRSwDm(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iUYRSwDm);
        while (i11 < list.size()) {
            this.eszJ2B0a.oFBLnx7(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void osx7Pl0E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.yRhi0ouT(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iBsO5Vo = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iBsO5Vo += Bv3FS.bsO5Vo(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iBsO5Vo);
        while (i11 < list.size()) {
            this.eszJ2B0a.iQPti(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void oyaOvpOs(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.htsFy(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iZPJpxWz = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZPJpxWz += Bv3FS.zPJpxWz(((Double) list.get(i12)).doubleValue());
        }
        this.eszJ2B0a.jwHWK(iZPJpxWz);
        while (i11 < list.size()) {
            this.eszJ2B0a.dhljW(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void q1ORKN(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.r5PETn(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iSVizei = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iSVizei += Bv3FS.sVizei(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.jwHWK(iSVizei);
        while (i11 < list.size()) {
            this.eszJ2B0a.pfHToxF(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void qLLw0g(int i10, int i11) {
        this.eszJ2B0a.gGesuy64(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void rJCQt16(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.gbFHS2(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iMTWLV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iMTWLV += Bv3FS.mTWLV(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.jwHWK(iMTWLV);
        while (i11 < list.size()) {
            this.eszJ2B0a.supclA(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void rjljd6i(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.gGesuy64(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iANB31q = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iANB31q += Bv3FS.aNB31q(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iANB31q);
        while (i11 < list.size()) {
            this.eszJ2B0a.jwHWK(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void rtsRj(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.aB0u11(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.oG3PNj(i10, 2);
        int iEgsKh = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iEgsKh += Bv3FS.egsKh(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.jwHWK(iEgsKh);
        while (i11 < list.size()) {
            this.eszJ2B0a.sgCXktTD(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void sMxPLer(int i10, long j10) {
        this.eszJ2B0a.cNOKsX(i10, j10);
    }

    public final void sVizei(int i10, AfGFIA.MY3jR mY3jR, Map map) {
        int[] iArr = MY3jR.eszJ2B0a;
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void sgXstV(int i10, Object obj, CuakH3s9 cuakH3s9) {
        this.eszJ2B0a.zgyCN88q(i10, (QLaNltKD) obj, cuakH3s9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void uTIfLNK0(int i10, long j10) {
        this.eszJ2B0a.gbFHS2(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void uYRSwDm(int i10, boolean z10) {
        this.eszJ2B0a.wZvYQ(i10, z10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void wtGiK9b(int i10, long j10) {
        this.eszJ2B0a.rCZ0V(i10, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void ydGaB1bU(int i10, List list, CuakH3s9 cuakH3s9) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            f4bPf(i10, list.get(i11), cuakH3s9);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void yxejkub(int i10, int i11) {
        this.eszJ2B0a.k1RnCK1W(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void z3luKc(int i10, int i11) {
        this.eszJ2B0a.pXVfQS(i10, i11);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void zDWsfFRp(int i10, String str) {
        this.eszJ2B0a.rE2D9ww(i10, str);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.FjjWA4N
    public void zPJpxWz(int i10, long j10) {
        this.eszJ2B0a.pv6OM(i10, j10);
    }
}
