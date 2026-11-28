package com.google.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements HUwff {
    public final Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MCUSO.AAnYcst.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[MCUSO.AAnYcst.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.FIXED32.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.INT32.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SFIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SINT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.UINT32.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.FIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.INT64.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SFIXED64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.SINT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.UINT64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                eszJ2B0a[MCUSO.AAnYcst.STRING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public Bv3FS(Lx1jI lx1jI) {
        Lx1jI lx1jI2 = (Lx1jI) RkdvoZ.aXYSYCVY(lx1jI, "output");
        this.eszJ2B0a = lx1jI2;
        lx1jI2.eszJ2B0a = this;
    }

    public static Bv3FS fIz14cTt(Lx1jI lx1jI) {
        Bv3FS bv3FS = lx1jI.eszJ2B0a;
        return bv3FS != null ? bv3FS : new Bv3FS(lx1jI);
    }

    @Override // com.google.protobuf.HUwff
    public void aNB31q(int i10, Object obj, KpPYc30 kpPYc30) {
        this.eszJ2B0a.sgCXktTD(i10, (BgOcqi) obj, kpPYc30);
    }

    @Override // com.google.protobuf.HUwff
    public final void aXYSYCVY(int i10, Object obj) {
        if (obj instanceof GU39Hcg) {
            this.eszJ2B0a.rE2D9ww(i10, (GU39Hcg) obj);
        } else {
            this.eszJ2B0a.nZaGFW(i10, (BgOcqi) obj);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void bsO5Vo(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof Qq2TyU2J)) {
            while (i11 < list.size()) {
                this.eszJ2B0a.oZuW0(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            Qq2TyU2J qq2TyU2J = (Qq2TyU2J) list;
            while (i11 < list.size()) {
                gOqrBax(i10, qq2TyU2J.jAM6dcNA(i11));
                i11++;
            }
        }
    }

    @Override // com.google.protobuf.HUwff
    public void c1pvtY(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.cSo0B(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iSgXstV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iSgXstV += Lx1jI.sgXstV(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.xAepMXB(iSgXstV);
        while (i11 < list.size()) {
            this.eszJ2B0a.bJd1xA(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void ceTXybVl(int i10, int i11) {
        this.eszJ2B0a.pfHToxF(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void d3penA(int i10, GU39Hcg gU39Hcg) {
        this.eszJ2B0a.zlPyDfl(i10, gU39Hcg);
    }

    @Override // com.google.protobuf.HUwff
    public void dUI84(int i10, int i11) {
        this.eszJ2B0a.pIeOLUO0(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void eImdmIyv(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.cn2fu(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iUTIfLNK0 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iUTIfLNK0 += Lx1jI.uTIfLNK0(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iUTIfLNK0);
        while (i11 < list.size()) {
            this.eszJ2B0a.qCP0O(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void eLbhX59K(int i10, int i11) {
        this.eszJ2B0a.e13FQ6(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void eTQUrp(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.jwHWK(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iCeTXybVl = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iCeTXybVl += Lx1jI.ceTXybVl(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.xAepMXB(iCeTXybVl);
        while (i11 < list.size()) {
            this.eszJ2B0a.r5PETn(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void egsKh(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.u4hrVG5i(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iMK94T = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iMK94T += Lx1jI.mK94T(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.xAepMXB(iMK94T);
        while (i11 < list.size()) {
            this.eszJ2B0a.aB0u11(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void eszJ2B0a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.rCZ0V(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iRtsRj = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iRtsRj += Lx1jI.rtsRj(((Float) list.get(i12)).floatValue());
        }
        this.eszJ2B0a.xAepMXB(iRtsRj);
        while (i11 < list.size()) {
            this.eszJ2B0a.pGHyP(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void f4bPf(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        if (this.eszJ2B0a.jNLC3lHE()) {
            hOK23P5(i10, mY3jR, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.eszJ2B0a.pwNLHN6(i10, 2);
            this.eszJ2B0a.xAepMXB(UjGBKKw.aXYSYCVY(mY3jR, entry.getKey(), entry.getValue()));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.protobuf.HUwff
    public void fk0tr(int i10, float f10) {
        this.eszJ2B0a.rCZ0V(i10, f10);
    }

    @Override // com.google.protobuf.HUwff
    public void gA0EO(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.htsFy(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iOsx7Pl0E = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iOsx7Pl0E += Lx1jI.osx7Pl0E(((Boolean) list.get(i12)).booleanValue());
        }
        this.eszJ2B0a.xAepMXB(iOsx7Pl0E);
        while (i11 < list.size()) {
            this.eszJ2B0a.dhljW(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    public final void gOqrBax(int i10, Object obj) {
        if (obj instanceof String) {
            this.eszJ2B0a.oZuW0(i10, (String) obj);
        } else {
            this.eszJ2B0a.zlPyDfl(i10, (GU39Hcg) obj);
        }
    }

    public final void hOK23P5(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        switch (MY3jR.eszJ2B0a[mY3jR.eszJ2B0a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    sVizei(i10, false, obj, mY3jR);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    sVizei(i10, true, obj2, mY3jR);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                m7KrVcu(i10, mY3jR, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                rrOpSI(i10, mY3jR, map);
                return;
            case 12:
                yiLiUsMh(i10, mY3jR, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + mY3jR.eszJ2B0a);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void ivfTYNl(int i10, long j10) {
        this.eszJ2B0a.tV9jQB5(i10, j10);
    }

    @Override // com.google.protobuf.HUwff
    public void jAM6dcNA(int i10) {
        this.eszJ2B0a.pwNLHN6(i10, 4);
    }

    @Override // com.google.protobuf.HUwff
    public void jdF33N(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.oG3PNj(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iZ3luKc = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZ3luKc += Lx1jI.z3luKc(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iZ3luKc);
        while (i11 < list.size()) {
            this.eszJ2B0a.gGesuy64(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void m7KrVcu(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            iArr[i11] = ((Integer) it2.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.eszJ2B0a.pwNLHN6(i10, 2);
            this.eszJ2B0a.xAepMXB(UjGBKKw.aXYSYCVY(mY3jR, Integer.valueOf(i13), obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Integer.valueOf(i13), obj);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void mK94T(int i10, double d10) {
        this.eszJ2B0a.gbFHS2(i10, d10);
    }

    @Override // com.google.protobuf.HUwff
    public void mTWLV(int i10) {
        this.eszJ2B0a.pwNLHN6(i10, 3);
    }

    @Override // com.google.protobuf.HUwff
    public void myMyVU(int i10, List list, KpPYc30 kpPYc30) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            aNB31q(i10, list.get(i11), kpPYc30);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void n84TFkA9(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.eszJ2B0a.zlPyDfl(i10, (GU39Hcg) list.get(i11));
        }
    }

    @Override // com.google.protobuf.HUwff
    public HUwff.MY3jR nyeBEo() {
        return HUwff.MY3jR.ASCENDING;
    }

    @Override // com.google.protobuf.HUwff
    public void oZ7qYn(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.e13FQ6(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iYxejkub = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iYxejkub += Lx1jI.yxejkub(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iYxejkub);
        while (i11 < list.size()) {
            this.eszJ2B0a.ajI4U(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void osx7Pl0E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.pIeOLUO0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iC1pvtY = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iC1pvtY += Lx1jI.c1pvtY(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iC1pvtY);
        while (i11 < list.size()) {
            this.eszJ2B0a.cNOKsX(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void oyaOvpOs(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.gbFHS2(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iQLLw0g = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQLLw0g += Lx1jI.qLLw0g(((Double) list.get(i12)).doubleValue());
        }
        this.eszJ2B0a.xAepMXB(iQLLw0g);
        while (i11 < list.size()) {
            this.eszJ2B0a.supclA(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void q1ORKN(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.tV9jQB5(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iHOK23P5 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iHOK23P5 += Lx1jI.hOK23P5(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.xAepMXB(iHOK23P5);
        while (i11 < list.size()) {
            this.eszJ2B0a.sxIF4R1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void qLLw0g(int i10, int i11) {
        this.eszJ2B0a.h50zL1N(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void rJCQt16(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.yRhi0ouT(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iRJCQt16 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iRJCQt16 += Lx1jI.rJCQt16(((Long) list.get(i12)).longValue());
        }
        this.eszJ2B0a.xAepMXB(iRJCQt16);
        while (i11 < list.size()) {
            this.eszJ2B0a.iQPti(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void rjljd6i(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.h50zL1N(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iM7KrVcu = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM7KrVcu += Lx1jI.m7KrVcu(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iM7KrVcu);
        while (i11 < list.size()) {
            this.eszJ2B0a.xAepMXB(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public final void rrOpSI(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            jArr[i11] = ((Long) it2.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.eszJ2B0a.pwNLHN6(i10, 2);
            this.eszJ2B0a.xAepMXB(UjGBKKw.aXYSYCVY(mY3jR, Long.valueOf(j10), obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Long.valueOf(j10), obj);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void rtsRj(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.pfHToxF(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.pwNLHN6(i10, 2);
        int iF4bPf = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iF4bPf += Lx1jI.f4bPf(((Integer) list.get(i12)).intValue());
        }
        this.eszJ2B0a.xAepMXB(iF4bPf);
        while (i11 < list.size()) {
            this.eszJ2B0a.o2Yc6s8(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // com.google.protobuf.HUwff
    public void sMxPLer(int i10, long j10) {
        this.eszJ2B0a.jwHWK(i10, j10);
    }

    public final void sVizei(int i10, boolean z10, Object obj, UjGBKKw.MY3jR mY3jR) {
        this.eszJ2B0a.pwNLHN6(i10, 2);
        this.eszJ2B0a.xAepMXB(UjGBKKw.aXYSYCVY(mY3jR, Boolean.valueOf(z10), obj));
        UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, Boolean.valueOf(z10), obj);
    }

    @Override // com.google.protobuf.HUwff
    public void sgXstV(int i10, Object obj, KpPYc30 kpPYc30) {
        this.eszJ2B0a.ax4dV(i10, (BgOcqi) obj, kpPYc30);
    }

    @Override // com.google.protobuf.HUwff
    public void uTIfLNK0(int i10, long j10) {
        this.eszJ2B0a.yRhi0ouT(i10, j10);
    }

    @Override // com.google.protobuf.HUwff
    public void uYRSwDm(int i10, boolean z10) {
        this.eszJ2B0a.htsFy(i10, z10);
    }

    @Override // com.google.protobuf.HUwff
    public void wtGiK9b(int i10, long j10) {
        this.eszJ2B0a.u4hrVG5i(i10, j10);
    }

    @Override // com.google.protobuf.HUwff
    public void ydGaB1bU(int i10, List list, KpPYc30 kpPYc30) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            sgXstV(i10, list.get(i11), kpPYc30);
        }
    }

    public final void yiLiUsMh(int i10, UjGBKKw.MY3jR mY3jR, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it2 = map.keySet().iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            strArr[i11] = (String) it2.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.eszJ2B0a.pwNLHN6(i10, 2);
            this.eszJ2B0a.xAepMXB(UjGBKKw.aXYSYCVY(mY3jR, str, obj));
            UjGBKKw.ivfTYNl(this.eszJ2B0a, mY3jR, str, obj);
        }
    }

    @Override // com.google.protobuf.HUwff
    public void yxejkub(int i10, int i11) {
        this.eszJ2B0a.oG3PNj(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void z3luKc(int i10, int i11) {
        this.eszJ2B0a.cn2fu(i10, i11);
    }

    @Override // com.google.protobuf.HUwff
    public void zDWsfFRp(int i10, String str) {
        this.eszJ2B0a.oZuW0(i10, str);
    }

    @Override // com.google.protobuf.HUwff
    public void zPJpxWz(int i10, long j10) {
        this.eszJ2B0a.cSo0B(i10, j10);
    }
}
