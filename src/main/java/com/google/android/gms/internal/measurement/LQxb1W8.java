package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LQxb1W8 implements MGkQJbs {
    public final EknO3 eszJ2B0a;

    public LQxb1W8(EknO3 eknO3) {
        EknO3 eknO4 = (EknO3) X7A0Z9c.osx7Pl0E(eknO3, "output");
        this.eszJ2B0a = eknO4;
        eknO4.eszJ2B0a = this;
    }

    public static LQxb1W8 aNB31q(EknO3 eknO3) {
        LQxb1W8 lQxb1W8 = eknO3.eszJ2B0a;
        return lQxb1W8 != null ? lQxb1W8 : new LQxb1W8(eknO3);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void aXYSYCVY(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RnbdIhH)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.rCZ0V(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iSupclA = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iSupclA += EknO3.supclA(((Long) list.get(i12)).longValue());
            }
            this.eszJ2B0a.yiLiUsMh(iSupclA);
            while (i11 < list.size()) {
                this.eszJ2B0a.pGHyP(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        if (!z10) {
            while (i11 < rnbdIhH.size()) {
                this.eszJ2B0a.rCZ0V(i10, rnbdIhH.rjljd6i(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iSupclA2 = 0;
        for (int i13 = 0; i13 < rnbdIhH.size(); i13++) {
            iSupclA2 += EknO3.supclA(rnbdIhH.rjljd6i(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iSupclA2);
        while (i11 < rnbdIhH.size()) {
            this.eszJ2B0a.pGHyP(rnbdIhH.rjljd6i(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void bsO5Vo(int i10, long j10) {
        this.eszJ2B0a.rCZ0V(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void c1pvtY(int i10, long j10) {
        this.eszJ2B0a.myMyVU(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void ceTXybVl(int i10, List list, GJMKnq gJMKnq) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            egsKh(i10, list.get(i11), gJMKnq);
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void d3penA(int i10, QYn9P qYn9P) {
        this.eszJ2B0a.uYRSwDm(i10, qYn9P);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void dUI84(int i10, boolean z10) {
        this.eszJ2B0a.jAM6dcNA(i10, z10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void eImdmIyv(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.q1ORKN(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iCn2fu = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iCn2fu += EknO3.cn2fu(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iCn2fu);
            while (i11 < list.size()) {
                this.eszJ2B0a.qLLw0g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.q1ORKN(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iCn2fu2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iCn2fu2 += EknO3.cn2fu(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iCn2fu2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.qLLw0g(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void eLbhX59K(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RnbdIhH)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.uTIfLNK0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iBaBvqf = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iBaBvqf += EknO3.baBvqf(((Long) list.get(i12)).longValue());
            }
            this.eszJ2B0a.yiLiUsMh(iBaBvqf);
            while (i11 < list.size()) {
                this.eszJ2B0a.rtsRj(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        if (!z10) {
            while (i11 < rnbdIhH.size()) {
                this.eszJ2B0a.uTIfLNK0(i10, rnbdIhH.rjljd6i(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iBaBvqf2 = 0;
        for (int i13 = 0; i13 < rnbdIhH.size(); i13++) {
            iBaBvqf2 += EknO3.baBvqf(rnbdIhH.rjljd6i(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iBaBvqf2);
        while (i11 < rnbdIhH.size()) {
            this.eszJ2B0a.rtsRj(rnbdIhH.rjljd6i(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void eTQUrp(int i10, String str) {
        this.eszJ2B0a.rJCQt16(i10, str);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void egsKh(int i10, Object obj, GJMKnq gJMKnq) {
        EknO3 eknO3 = this.eszJ2B0a;
        eknO3.gOqrBax(i10, 3);
        gJMKnq.zDWsfFRp((Si68Zh) obj, eknO3.eszJ2B0a);
        eknO3.gOqrBax(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void eszJ2B0a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.f4bPf(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iJNLC3lHE = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iJNLC3lHE += EknO3.jNLC3lHE(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iJNLC3lHE);
            while (i11 < list.size()) {
                this.eszJ2B0a.egsKh(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.f4bPf(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iJNLC3lHE2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iJNLC3lHE2 += EknO3.jNLC3lHE(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iJNLC3lHE2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.egsKh(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void f4bPf(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.oqgjooY(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iK1RnCK1W = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iK1RnCK1W += EknO3.k1RnCK1W(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iK1RnCK1W);
            while (i11 < list.size()) {
                this.eszJ2B0a.yiLiUsMh(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.oqgjooY(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iK1RnCK1W2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iK1RnCK1W2 += EknO3.k1RnCK1W(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iK1RnCK1W2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.yiLiUsMh(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void fk0tr(int i10, Object obj, GJMKnq gJMKnq) {
        this.eszJ2B0a.mTWLV(i10, (Si68Zh) obj, gJMKnq);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void gA0EO(int i10, List list, boolean z10) {
        if (list instanceof WGMCB1) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.d3penA(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iZDWsfFRp = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZDWsfFRp += EknO3.zDWsfFRp(((Float) list.get(i12)).floatValue());
        }
        this.eszJ2B0a.yiLiUsMh(iZDWsfFRp);
        while (i11 < list.size()) {
            this.eszJ2B0a.z3luKc(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void ivfTYNl(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RnbdIhH)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.myMyVU(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iAjI4U = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iAjI4U += EknO3.ajI4U(((Long) list.get(i12)).longValue());
            }
            this.eszJ2B0a.yiLiUsMh(iAjI4U);
            while (i11 < list.size()) {
                this.eszJ2B0a.ydGaB1bU(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        if (!z10) {
            while (i11 < rnbdIhH.size()) {
                this.eszJ2B0a.myMyVU(i10, rnbdIhH.rjljd6i(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iAjI4U2 = 0;
        for (int i13 = 0; i13 < rnbdIhH.size(); i13++) {
            iAjI4U2 += EknO3.ajI4U(rnbdIhH.rjljd6i(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iAjI4U2);
        while (i11 < rnbdIhH.size()) {
            this.eszJ2B0a.ydGaB1bU(rnbdIhH.rjljd6i(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void jAM6dcNA(int i10, double d10) {
        this.eszJ2B0a.ceTXybVl(i10, d10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void jdF33N(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.q1ORKN(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iHtsFy = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iHtsFy += EknO3.htsFy(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iHtsFy);
            while (i11 < list.size()) {
                this.eszJ2B0a.qLLw0g(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.q1ORKN(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iHtsFy2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iHtsFy2 += EknO3.htsFy(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iHtsFy2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.qLLw0g(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void mK94T(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RnbdIhH)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.myMyVU(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iAkPTh9t = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iAkPTh9t += EknO3.akPTh9t(((Long) list.get(i12)).longValue());
            }
            this.eszJ2B0a.yiLiUsMh(iAkPTh9t);
            while (i11 < list.size()) {
                this.eszJ2B0a.ydGaB1bU(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        if (!z10) {
            while (i11 < rnbdIhH.size()) {
                this.eszJ2B0a.myMyVU(i10, rnbdIhH.rjljd6i(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iAkPTh9t2 = 0;
        for (int i13 = 0; i13 < rnbdIhH.size(); i13++) {
            iAkPTh9t2 += EknO3.akPTh9t(rnbdIhH.rjljd6i(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iAkPTh9t2);
        while (i11 < rnbdIhH.size()) {
            this.eszJ2B0a.ydGaB1bU(rnbdIhH.rjljd6i(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void mTWLV(int i10, int i11) {
        this.eszJ2B0a.f4bPf(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void myMyVU(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof UqxrpY)) {
            while (i11 < list.size()) {
                this.eszJ2B0a.rJCQt16(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        UqxrpY uqxrpY = (UqxrpY) list;
        while (i11 < list.size()) {
            Object objOsx7Pl0E = uqxrpY.osx7Pl0E(i11);
            if (objOsx7Pl0E instanceof String) {
                this.eszJ2B0a.rJCQt16(i10, (String) objOsx7Pl0E);
            } else {
                this.eszJ2B0a.uYRSwDm(i10, (QYn9P) objOsx7Pl0E);
            }
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void n84TFkA9(int i10, int i11) {
        this.eszJ2B0a.q1ORKN(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void nyeBEo(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.u4hrVG5i(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iYRhi0ouT = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iYRhi0ouT += EknO3.yRhi0ouT(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iYRhi0ouT);
            while (i11 < list.size()) {
                this.eszJ2B0a.cNOKsX(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.u4hrVG5i(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iYRhi0ouT2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iYRhi0ouT2 += EknO3.yRhi0ouT(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iYRhi0ouT2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.cNOKsX(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void oZ7qYn(int i10, long j10) {
        this.eszJ2B0a.myMyVU(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void osx7Pl0E(int i10) {
        this.eszJ2B0a.gOqrBax(i10, 4);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void oyaOvpOs(int i10, int i11) {
        this.eszJ2B0a.oqgjooY(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void q1ORKN(int i10, int i11) {
        this.eszJ2B0a.f4bPf(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void qLLw0g(int i10, List list, boolean z10) {
        if (list instanceof HQRREN) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.jAM6dcNA(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iOZ7qYn = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iOZ7qYn += EknO3.oZ7qYn(((Boolean) list.get(i12)).booleanValue());
        }
        this.eszJ2B0a.yiLiUsMh(iOZ7qYn);
        while (i11 < list.size()) {
            this.eszJ2B0a.aNB31q(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void rJCQt16(int i10, long j10) {
        this.eszJ2B0a.uTIfLNK0(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void rjljd6i(int i10) {
        this.eszJ2B0a.gOqrBax(i10, 3);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void rtsRj(int i10, float f10) {
        this.eszJ2B0a.d3penA(i10, f10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void sMxPLer(int i10, int i11) {
        this.eszJ2B0a.u4hrVG5i(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void sgXstV(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.eszJ2B0a.uYRSwDm(i10, (QYn9P) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void uTIfLNK0(int i10, long j10) {
        this.eszJ2B0a.uTIfLNK0(i10, j10);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void uYRSwDm(int i10, Object obj) {
        if (obj instanceof QYn9P) {
            this.eszJ2B0a.sgXstV(i10, (QYn9P) obj);
        } else {
            this.eszJ2B0a.yxejkub(i10, (Si68Zh) obj);
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void wtGiK9b(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RnbdIhH)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.uTIfLNK0(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iRrOpSI = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iRrOpSI += EknO3.rrOpSI(((Long) list.get(i12)).longValue());
            }
            this.eszJ2B0a.yiLiUsMh(iRrOpSI);
            while (i11 < list.size()) {
                this.eszJ2B0a.rtsRj(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        RnbdIhH rnbdIhH = (RnbdIhH) list;
        if (!z10) {
            while (i11 < rnbdIhH.size()) {
                this.eszJ2B0a.uTIfLNK0(i10, rnbdIhH.rjljd6i(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iRrOpSI2 = 0;
        for (int i13 = 0; i13 < rnbdIhH.size(); i13++) {
            iRrOpSI2 += EknO3.rrOpSI(rnbdIhH.rjljd6i(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iRrOpSI2);
        while (i11 < rnbdIhH.size()) {
            this.eszJ2B0a.rtsRj(rnbdIhH.rjljd6i(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void ydGaB1bU(int i10, BCEZ1ax bCEZ1ax, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.eszJ2B0a.gOqrBax(i10, 2);
            this.eszJ2B0a.yiLiUsMh(ZVXB15.eszJ2B0a(bCEZ1ax, entry.getKey(), entry.getValue()));
            ZVXB15.aXYSYCVY(this.eszJ2B0a, bCEZ1ax, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void yxejkub(int i10, List list, boolean z10) {
        if (list instanceof D49PXsbM) {
            android.support.v4.media.MY3jR.eszJ2B0a(list);
            if (!z10) {
                throw null;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            throw null;
        }
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.eszJ2B0a.ceTXybVl(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iELbhX59K = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iELbhX59K += EknO3.eLbhX59K(((Double) list.get(i12)).doubleValue());
        }
        this.eszJ2B0a.yiLiUsMh(iELbhX59K);
        while (i11 < list.size()) {
            this.eszJ2B0a.fk0tr(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void z3luKc(int i10, List list, GJMKnq gJMKnq) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            fk0tr(i10, list.get(i11), gJMKnq);
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void zDWsfFRp(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof RImouE)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.eszJ2B0a.f4bPf(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            this.eszJ2B0a.gOqrBax(i10, 2);
            int iZlPyDfl = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iZlPyDfl += EknO3.zlPyDfl(((Integer) list.get(i12)).intValue());
            }
            this.eszJ2B0a.yiLiUsMh(iZlPyDfl);
            while (i11 < list.size()) {
                this.eszJ2B0a.egsKh(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        RImouE rImouE = (RImouE) list;
        if (!z10) {
            while (i11 < rImouE.size()) {
                this.eszJ2B0a.f4bPf(i10, rImouE.eLbhX59K(i11));
                i11++;
            }
            return;
        }
        this.eszJ2B0a.gOqrBax(i10, 2);
        int iZlPyDfl2 = 0;
        for (int i13 = 0; i13 < rImouE.size(); i13++) {
            iZlPyDfl2 += EknO3.zlPyDfl(rImouE.eLbhX59K(i13));
        }
        this.eszJ2B0a.yiLiUsMh(iZlPyDfl2);
        while (i11 < rImouE.size()) {
            this.eszJ2B0a.egsKh(rImouE.eLbhX59K(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final void zPJpxWz(int i10, int i11) {
        this.eszJ2B0a.q1ORKN(i10, i11);
    }

    @Override // com.google.android.gms.internal.measurement.MGkQJbs
    public final int zza() {
        return 1;
    }
}
