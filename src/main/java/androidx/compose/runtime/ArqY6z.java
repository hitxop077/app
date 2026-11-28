package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ArqY6z {
    public static final MY3jR eImdmIyv = new MY3jR(null);
    public static final int mK94T = 8;
    public int[] aXYSYCVY;
    public PI2oT3rO c1pvtY;
    public int dUI84;
    public Object[] eLbhX59K;
    public final Xad7syi eszJ2B0a;
    public HashMap ivfTYNl;
    public int n84TFkA9;
    public int oZ7qYn;
    public androidx.collection.AliKj1I osx7Pl0E;
    public int oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public int rjljd6i;
    public androidx.collection.AliKj1I rtsRj;
    public boolean sMxPLer;
    public int uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public ArrayList zDWsfFRp;
    public int zPJpxWz;
    public final ZQB7k mTWLV = new ZQB7k();
    public final ZQB7k rJCQt16 = new ZQB7k();
    public final ZQB7k jAM6dcNA = new ZQB7k();
    public int bsO5Vo = -1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ List eLbhX59K(MY3jR mY3jR, ArqY6z arqY6z, int i10, ArqY6z arqY6z2, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
            if ((i11 & 32) != 0) {
                z12 = true;
            }
            return mY3jR.aXYSYCVY(arqY6z, i10, arqY6z2, z10, z11, z12);
        }

        public final List aXYSYCVY(ArqY6z arqY6z, int i10, ArqY6z arqY6z2, boolean z10, boolean z11, boolean z12) {
            boolean zOZuW0;
            List listEmptyList;
            int iCn2fu = arqY6z.cn2fu(i10);
            int i11 = i10 + iCn2fu;
            int iFIz14cTt = arqY6z.fIz14cTt(i10);
            int iFIz14cTt2 = arqY6z.fIz14cTt(i11);
            int i12 = iFIz14cTt2 - iFIz14cTt;
            boolean zSgXstV = arqY6z.sgXstV(i10);
            arqY6z2.yRhi0ouT(iCn2fu);
            arqY6z2.iQPti(i12, arqY6z2.akPTh9t());
            if (arqY6z.dUI84 < i11) {
                arqY6z.cNOKsX(i11);
            }
            if (arqY6z.qLLw0g < iFIz14cTt2) {
                arqY6z.aB0u11(iFIz14cTt2, i11);
            }
            int[] iArr = arqY6z2.aXYSYCVY;
            int iAkPTh9t = arqY6z2.akPTh9t();
            ArraysKt.copyInto(arqY6z.aXYSYCVY, iArr, iAkPTh9t * 5, i10 * 5, i11 * 5);
            Object[] objArr = arqY6z2.eLbhX59K;
            int i13 = arqY6z2.rjljd6i;
            ArraysKt.copyInto(arqY6z.eLbhX59K, objArr, i13, iFIz14cTt, iFIz14cTt2);
            int iHtsFy = arqY6z2.htsFy();
            DuA2vx.oqgjooY(iArr, iAkPTh9t, iHtsFy);
            int i14 = iAkPTh9t - i10;
            int i15 = iAkPTh9t + iCn2fu;
            int iSVizei = i13 - arqY6z2.sVizei(iArr, iAkPTh9t);
            int i16 = arqY6z2.uTIfLNK0;
            int i17 = arqY6z2.q1ORKN;
            int length = objArr.length;
            int i18 = i16;
            int i19 = iAkPTh9t;
            while (true) {
                zOZuW0 = false;
                if (i19 >= i15) {
                    break;
                }
                if (i19 != iAkPTh9t) {
                    DuA2vx.oqgjooY(iArr, i19, DuA2vx.hOK23P5(iArr, i19) + i14);
                }
                int i20 = i15;
                DuA2vx.jNLC3lHE(iArr, i19, arqY6z2.rrOpSI(arqY6z2.sVizei(iArr, i19) + iSVizei, i18 >= i19 ? arqY6z2.qLLw0g : 0, i17, length));
                if (i19 == i18) {
                    i18++;
                }
                i19++;
                i15 = i20;
                iSVizei = iSVizei;
            }
            int i21 = i15;
            arqY6z2.uTIfLNK0 = i18;
            int iFIz14cTt3 = DuA2vx.fIz14cTt(arqY6z.zDWsfFRp, i10, arqY6z.dhljW());
            int iFIz14cTt4 = DuA2vx.fIz14cTt(arqY6z.zDWsfFRp, i11, arqY6z.dhljW());
            if (iFIz14cTt3 < iFIz14cTt4) {
                ArrayList arrayList = arqY6z.zDWsfFRp;
                ArrayList arrayList2 = new ArrayList(iFIz14cTt4 - iFIz14cTt3);
                for (int i22 = iFIz14cTt3; i22 < iFIz14cTt4; i22++) {
                    LNd998w lNd998w = (LNd998w) arrayList.get(i22);
                    lNd998w.eLbhX59K(lNd998w.eszJ2B0a() + i14);
                    arrayList2.add(lNd998w);
                }
                arqY6z2.zDWsfFRp.addAll(DuA2vx.fIz14cTt(arqY6z2.zDWsfFRp, arqY6z2.akPTh9t(), arqY6z2.dhljW()), arrayList2);
                arrayList.subList(iFIz14cTt3, iFIz14cTt4).clear();
                listEmptyList = arrayList2;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                HashMap map = arqY6z.ivfTYNl;
                HashMap map2 = arqY6z2.ivfTYNl;
                if (map != null && map2 != null) {
                    int size = listEmptyList.size();
                    for (int i23 = 0; i23 < size; i23++) {
                    }
                }
            }
            arqY6z2.htsFy();
            arqY6z2.bYzRfh(iHtsFy);
            int iOG3PNj = arqY6z.oG3PNj(i10);
            if (z12) {
                if (z10) {
                    boolean z13 = iOG3PNj >= 0;
                    if (z13) {
                        arqY6z.e0iijGfH();
                        arqY6z.jdF33N(iOG3PNj - arqY6z.akPTh9t());
                        arqY6z.e0iijGfH();
                    }
                    arqY6z.jdF33N(i10 - arqY6z.akPTh9t());
                    boolean zBJd1xA = arqY6z.bJd1xA();
                    if (z13) {
                        arqY6z.jQ1un5PA();
                        arqY6z.hOK23P5();
                        arqY6z.jQ1un5PA();
                        arqY6z.hOK23P5();
                    }
                    zOZuW0 = zBJd1xA;
                } else {
                    zOZuW0 = arqY6z.oZuW0(i10, iCn2fu);
                    arqY6z.rD35B(iFIz14cTt, i12, i10 - 1);
                }
            }
            if (zOZuW0) {
                Gyx10a.rtsRj("Unexpectedly removed anchors");
            }
            arqY6z2.yxejkub += DuA2vx.ydGaB1bU(iArr, iAkPTh9t) ? 1 : DuA2vx.sVizei(iArr, iAkPTh9t);
            if (z11) {
                arqY6z2.oyaOvpOs = i21;
                arqY6z2.rjljd6i = i13 + i12;
            }
            if (zSgXstV) {
                arqY6z2.yRR2N(iHtsFy);
            }
            return listEmptyList;
        }

        public MY3jR() {
        }
    }

    public ArqY6z(Xad7syi xad7syi) {
        this.eszJ2B0a = xad7syi;
        this.aXYSYCVY = xad7syi.egsKh();
        this.eLbhX59K = xad7syi.d3penA();
        this.zDWsfFRp = xad7syi.nyeBEo();
        this.ivfTYNl = xad7syi.sgXstV();
        this.osx7Pl0E = xad7syi.fk0tr();
        this.dUI84 = xad7syi.ceTXybVl();
        this.oZ7qYn = (this.aXYSYCVY.length / 5) - xad7syi.ceTXybVl();
        this.qLLw0g = xad7syi.myMyVU();
        this.q1ORKN = this.eLbhX59K.length - xad7syi.myMyVU();
        this.uTIfLNK0 = xad7syi.ceTXybVl();
        this.n84TFkA9 = xad7syi.ceTXybVl();
    }

    public static /* synthetic */ void ax4dV(ArqY6z arqY6z, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = arqY6z.bsO5Vo;
        }
        arqY6z.zgyCN88q(i10);
    }

    public final void aB0u11(int i10, int i11) {
        int i12 = this.q1ORKN;
        int i13 = this.qLLw0g;
        int i14 = this.uTIfLNK0;
        if (i13 != i10) {
            Object[] objArr = this.eLbhX59K;
            if (i10 < i13) {
                ArraysKt.copyInto(objArr, objArr, i10 + i12, i10, i13);
            } else {
                ArraysKt.copyInto(objArr, objArr, i13, i13 + i12, i10 + i12);
            }
        }
        int iMin = Math.min(i11 + 1, dhljW());
        if (i14 != iMin) {
            int length = this.eLbhX59K.length - i12;
            if (iMin < i14) {
                int iOFBLnx7 = oFBLnx7(iMin);
                int iOFBLnx8 = oFBLnx7(i14);
                int i15 = this.dUI84;
                while (iOFBLnx7 < iOFBLnx8) {
                    int iFk0tr = DuA2vx.fk0tr(this.aXYSYCVY, iOFBLnx7);
                    if (!(iFk0tr >= 0)) {
                        Gyx10a.rtsRj("Unexpected anchor value, expected a positive anchor");
                    }
                    DuA2vx.jNLC3lHE(this.aXYSYCVY, iOFBLnx7, -((length - iFk0tr) + 1));
                    iOFBLnx7++;
                    if (iOFBLnx7 == i15) {
                        iOFBLnx7 += this.oZ7qYn;
                    }
                }
            } else {
                int iOFBLnx9 = oFBLnx7(i14);
                int iOFBLnx10 = oFBLnx7(iMin);
                while (iOFBLnx9 < iOFBLnx10) {
                    int iFk0tr2 = DuA2vx.fk0tr(this.aXYSYCVY, iOFBLnx9);
                    if (!(iFk0tr2 < 0)) {
                        Gyx10a.rtsRj("Unexpected anchor value, expected a negative anchor");
                    }
                    DuA2vx.jNLC3lHE(this.aXYSYCVY, iOFBLnx9, iFk0tr2 + length + 1);
                    iOFBLnx9++;
                    if (iOFBLnx9 == this.dUI84) {
                        iOFBLnx9 += this.oZ7qYn;
                    }
                }
            }
            this.uTIfLNK0 = iMin;
        }
        this.qLLw0g = i10;
    }

    public final int aNB31q(int i10, int i11, int i12) {
        return i10 < 0 ? (i12 - i11) + i10 + 1 : i10;
    }

    public final boolean ajI4U(int i10) {
        int i11 = this.bsO5Vo;
        if (i10 <= i11 || i10 >= this.n84TFkA9) {
            return i11 == 0 && i10 == 0;
        }
        return true;
    }

    public final int akPTh9t() {
        return this.oyaOvpOs;
    }

    public final void asrpyB(int i10, int i11, int i12) {
        LNd998w lNd998w;
        int iFk0tr;
        int i13 = i12 + i10;
        int iDhljW = dhljW();
        int iFIz14cTt = DuA2vx.fIz14cTt(this.zDWsfFRp, i10, iDhljW);
        ArrayList arrayList = new ArrayList();
        if (iFIz14cTt >= 0) {
            while (iFIz14cTt < this.zDWsfFRp.size() && (iFk0tr = fk0tr((lNd998w = (LNd998w) this.zDWsfFRp.get(iFIz14cTt)))) >= i10 && iFk0tr < i13) {
                arrayList.add(lNd998w);
                this.zDWsfFRp.remove(iFIz14cTt);
            }
        }
        int i14 = i11 - i10;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            LNd998w lNd998w2 = (LNd998w) arrayList.get(i15);
            int iFk0tr2 = fk0tr(lNd998w2) + i14;
            if (iFk0tr2 >= this.dUI84) {
                lNd998w2.eLbhX59K(-(iDhljW - iFk0tr2));
            } else {
                lNd998w2.eLbhX59K(iFk0tr2);
            }
            this.zDWsfFRp.add(DuA2vx.fIz14cTt(this.zDWsfFRp, iFk0tr2, iDhljW), lNd998w2);
        }
    }

    public final boolean bJd1xA() {
        if (!(this.uYRSwDm == 0)) {
            Gyx10a.rtsRj("Cannot remove group while inserting");
        }
        int i10 = this.oyaOvpOs;
        int i11 = this.rjljd6i;
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(i10));
        int iRxiMtKDl = rxiMtKDl();
        bYzRfh(this.bsO5Vo);
        PI2oT3rO pI2oT3rO = this.c1pvtY;
        if (pI2oT3rO != null) {
            while (pI2oT3rO.aXYSYCVY() && pI2oT3rO.eLbhX59K() >= i10) {
                pI2oT3rO.zDWsfFRp();
            }
        }
        boolean zOZuW0 = oZuW0(i10, this.oyaOvpOs - i10);
        rD35B(iSVizei, this.rjljd6i - iSVizei, i10 - 1);
        this.oyaOvpOs = i10;
        this.rjljd6i = i11;
        this.yxejkub -= iRxiMtKDl;
        return zOZuW0;
    }

    public final ZTkvew3 bYzRfh(int i10) {
        LNd998w lNd998wR1Qlf;
        HashMap map = this.ivfTYNl;
        if (map == null || (lNd998wR1Qlf = r1Qlf(i10)) == null) {
            return null;
        }
        return (ZTkvew3) map.get(lNd998wR1Qlf);
    }

    public final Xad7syi baBvqf() {
        return this.eszJ2B0a;
    }

    public final void bzHsCEa(LNd998w lNd998w) {
        gOqrBax(lNd998w.ivfTYNl(this));
    }

    public final void cNOKsX(int i10) {
        int i11 = this.oZ7qYn;
        int i12 = this.dUI84;
        if (i12 != i10) {
            if (!this.zDWsfFRp.isEmpty()) {
                pe41HzYS(i12, i10);
            }
            if (i11 > 0) {
                int[] iArr = this.aXYSYCVY;
                int i13 = i10 * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (i10 < i12) {
                    ArraysKt.copyInto(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    ArraysKt.copyInto(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (i10 < i12) {
                i12 = i10 + i11;
            }
            int iKOOHmYh = kOOHmYh();
            Gyx10a.sVizei(i12 < iKOOHmYh);
            while (i12 < iKOOHmYh) {
                int iHOK23P5 = DuA2vx.hOK23P5(this.aXYSYCVY, i12);
                int iR5PETn = r5PETn(jwHWK(iHOK23P5), i10);
                if (iR5PETn != iHOK23P5) {
                    DuA2vx.oqgjooY(this.aXYSYCVY, i12, iR5PETn);
                }
                i12++;
                if (i12 == i10) {
                    i12 += i11;
                }
            }
        }
        this.dUI84 = i10;
    }

    public final boolean cSo0B(int i10, int i11, HashMap map) {
        int i12 = i11 + i10;
        int iFIz14cTt = DuA2vx.fIz14cTt(this.zDWsfFRp, i12, kOOHmYh() - this.oZ7qYn);
        if (iFIz14cTt >= this.zDWsfFRp.size()) {
            iFIz14cTt--;
        }
        int i13 = iFIz14cTt + 1;
        int i14 = 0;
        while (iFIz14cTt >= 0) {
            LNd998w lNd998w = (LNd998w) this.zDWsfFRp.get(iFIz14cTt);
            int iFk0tr = fk0tr(lNd998w);
            if (iFk0tr < i10) {
                break;
            }
            if (iFk0tr < i12) {
                lNd998w.eLbhX59K(Integer.MIN_VALUE);
                if (map != null) {
                }
                if (i14 == 0) {
                    i14 = iFIz14cTt + 1;
                }
                i13 = iFIz14cTt;
            }
            iFIz14cTt--;
        }
        boolean z10 = i13 < i14;
        if (z10) {
            this.zDWsfFRp.subList(i13, i14).clear();
        }
        return z10;
    }

    public final void ceTXybVl() {
        int i10 = this.uYRSwDm;
        this.uYRSwDm = i10 + 1;
        if (i10 == 0) {
            xAepMXB();
        }
    }

    public final int cn2fu(int i10) {
        return DuA2vx.ceTXybVl(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final boolean d3penA(int i10) {
        int iCn2fu = i10 + 1;
        int iCn2fu2 = i10 + cn2fu(i10);
        while (iCn2fu < iCn2fu2) {
            if (DuA2vx.wtGiK9b(this.aXYSYCVY, oFBLnx7(iCn2fu))) {
                return true;
            }
            iCn2fu += cn2fu(iCn2fu);
        }
        return false;
    }

    public final int dhljW() {
        return kOOHmYh() - this.oZ7qYn;
    }

    public final void e0iijGfH() {
        if (!(this.uYRSwDm == 0)) {
            Gyx10a.rtsRj("Key must be supplied when inserting");
        }
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        xtDvlagA(0, mY3jR.eszJ2B0a(), false, mY3jR.eszJ2B0a());
    }

    public final boolean e13FQ6(int i10, int i11) {
        int iELbhX59K;
        int iKOOHmYh;
        if (i11 == this.bsO5Vo) {
            iKOOHmYh = this.n84TFkA9;
        } else if (i11 <= this.mTWLV.oZ7qYn(0) && (iELbhX59K = this.mTWLV.eLbhX59K(i11)) >= 0) {
            iKOOHmYh = (kOOHmYh() - this.oZ7qYn) - this.rJCQt16.osx7Pl0E(iELbhX59K);
        } else {
            int iCn2fu = cn2fu(i11);
            iKOOHmYh = iCn2fu + i11;
        }
        return i10 > i11 && i10 < iKOOHmYh;
    }

    public final void eS7gMnr(Object obj) {
        pCNha(this.oyaOvpOs, obj);
    }

    public final int egsKh(int[] iArr, int i10) {
        return sVizei(iArr, i10) + DuA2vx.gA0EO(DuA2vx.egsKh(iArr, i10) >> 29);
    }

    public final Object elpzZmY() {
        if (this.uYRSwDm > 0) {
            iQPti(1, this.bsO5Vo);
        }
        Object[] objArr = this.eLbhX59K;
        int i10 = this.rjljd6i;
        this.rjljd6i = i10 + 1;
        return objArr[m7KrVcu(i10)];
    }

    public final void f4bPf() {
        int i10 = this.qLLw0g;
        ArraysKt.fill(this.eLbhX59K, (Object) null, i10, this.q1ORKN + i10);
    }

    public final void fDw2PHn(int i10, Object obj, Object obj2) {
        xtDvlagA(i10, obj, false, obj2);
    }

    public final int fIz14cTt(int i10) {
        return sVizei(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final void fJF5ikJ(int i10, Object obj) {
        xtDvlagA(i10, obj, false, SFMiYa.eszJ2B0a.eszJ2B0a());
    }

    public final int fk0tr(LNd998w lNd998w) {
        int iEszJ2B0a = lNd998w.eszJ2B0a();
        return iEszJ2B0a < 0 ? dhljW() + iEszJ2B0a : iEszJ2B0a;
    }

    public final int g6RGH0(int i10) {
        return ixFdeR(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final LNd998w gA0EO(int i10) {
        ArrayList arrayList = this.zDWsfFRp;
        int iYiLiUsMh = DuA2vx.yiLiUsMh(arrayList, i10, dhljW());
        if (iYiLiUsMh >= 0) {
            return (LNd998w) arrayList.get(iYiLiUsMh);
        }
        if (i10 > this.dUI84) {
            i10 = -(dhljW() - i10);
        }
        LNd998w lNd998w = new LNd998w(i10);
        arrayList.add(-(iYiLiUsMh + 1), lNd998w);
        return lNd998w;
    }

    public final int gGesuy64(int[] iArr, int i10) {
        return jwHWK(DuA2vx.hOK23P5(iArr, oFBLnx7(i10)));
    }

    public final void gOqrBax(int i10) {
        boolean z10 = false;
        if (!(this.uYRSwDm <= 0)) {
            Gyx10a.rtsRj("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.bsO5Vo;
        if (i11 != i10) {
            if (i10 >= i11 && i10 < this.n84TFkA9) {
                z10 = true;
            }
            if (!z10) {
                Gyx10a.rtsRj("Started group at " + i10 + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.oyaOvpOs;
            int i13 = this.rjljd6i;
            int i14 = this.zPJpxWz;
            this.oyaOvpOs = i10;
            e0iijGfH();
            this.oyaOvpOs = i12;
            this.rjljd6i = i13;
            this.zPJpxWz = i14;
        }
    }

    public final int gbFHS2(int i10) {
        return DuA2vx.aNB31q(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final int h50zL1N() {
        int iKOOHmYh = (kOOHmYh() - this.oZ7qYn) - this.rJCQt16.rjljd6i();
        this.n84TFkA9 = iKOOHmYh;
        return iKOOHmYh;
    }

    public final void hFmLjv(Object obj) {
        if (!(this.rjljd6i <= this.zPJpxWz)) {
            Gyx10a.rtsRj("Writing to an invalid slot");
        }
        this.eLbhX59K[m7KrVcu(this.rjljd6i - 1)] = obj;
    }

    public final int hOK23P5() {
        androidx.collection.AfGFIA afGFIA;
        boolean z10 = this.uYRSwDm > 0;
        int i10 = this.oyaOvpOs;
        int i11 = this.n84TFkA9;
        int i12 = this.bsO5Vo;
        int iOFBLnx7 = oFBLnx7(i12);
        int i13 = this.yxejkub;
        int i14 = i10 - i12;
        boolean zYdGaB1bU = DuA2vx.ydGaB1bU(this.aXYSYCVY, iOFBLnx7);
        if (z10) {
            androidx.collection.AliKj1I aliKj1I = this.rtsRj;
            if (aliKj1I != null && (afGFIA = (androidx.collection.AfGFIA) aliKj1I.eLbhX59K(i12)) != null) {
                Object[] objArr = afGFIA.eszJ2B0a;
                int i15 = afGFIA.aXYSYCVY;
                for (int i16 = 0; i16 < i15; i16++) {
                    pfHToxF(objArr[i16]);
                }
            }
            DuA2vx.kOOHmYh(this.aXYSYCVY, iOFBLnx7, i14);
            DuA2vx.akPTh9t(this.aXYSYCVY, iOFBLnx7, i13);
            this.yxejkub = this.jAM6dcNA.rjljd6i() + (zYdGaB1bU ? 1 : i13);
            int iGGesuy64 = gGesuy64(this.aXYSYCVY, i12);
            this.bsO5Vo = iGGesuy64;
            int iDhljW = iGGesuy64 < 0 ? dhljW() : oFBLnx7(iGGesuy64 + 1);
            int iSVizei = iDhljW >= 0 ? sVizei(this.aXYSYCVY, iDhljW) : 0;
            this.rjljd6i = iSVizei;
            this.zPJpxWz = iSVizei;
            return i13;
        }
        if (!(i10 == i11)) {
            Gyx10a.rtsRj("Expected to be at the end of a group");
        }
        int iCeTXybVl = DuA2vx.ceTXybVl(this.aXYSYCVY, iOFBLnx7);
        int iSVizei2 = DuA2vx.sVizei(this.aXYSYCVY, iOFBLnx7);
        DuA2vx.kOOHmYh(this.aXYSYCVY, iOFBLnx7, i14);
        DuA2vx.akPTh9t(this.aXYSYCVY, iOFBLnx7, i13);
        int iRjljd6i = this.mTWLV.rjljd6i();
        h50zL1N();
        this.bsO5Vo = iRjljd6i;
        int iGGesuy65 = gGesuy64(this.aXYSYCVY, i12);
        int iRjljd6i2 = this.jAM6dcNA.rjljd6i();
        this.yxejkub = iRjljd6i2;
        if (iGGesuy65 == iRjljd6i) {
            this.yxejkub = iRjljd6i2 + (zYdGaB1bU ? 0 : i13 - iSVizei2);
            return i13;
        }
        int i17 = i14 - iCeTXybVl;
        int i18 = zYdGaB1bU ? 0 : i13 - iSVizei2;
        if (i17 != 0 || i18 != 0) {
            while (iGGesuy65 != 0 && iGGesuy65 != iRjljd6i && (i18 != 0 || i17 != 0)) {
                int iOFBLnx8 = oFBLnx7(iGGesuy65);
                if (i17 != 0) {
                    DuA2vx.kOOHmYh(this.aXYSYCVY, iOFBLnx8, DuA2vx.ceTXybVl(this.aXYSYCVY, iOFBLnx8) + i17);
                }
                if (i18 != 0) {
                    int[] iArr = this.aXYSYCVY;
                    DuA2vx.akPTh9t(iArr, iOFBLnx8, DuA2vx.sVizei(iArr, iOFBLnx8) + i18);
                }
                if (DuA2vx.ydGaB1bU(this.aXYSYCVY, iOFBLnx8)) {
                    i18 = 0;
                }
                iGGesuy65 = gGesuy64(this.aXYSYCVY, iGGesuy65);
            }
        }
        this.yxejkub += i18;
        return i13;
    }

    public final int htsFy() {
        return this.bsO5Vo;
    }

    public final Object iQJlO(Object obj) {
        if (this.uYRSwDm <= 0 || this.rjljd6i == this.qLLw0g) {
            return pfHToxF(obj);
        }
        androidx.collection.AliKj1I aliKj1I = this.rtsRj;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i10 = 1;
        int i11 = 0;
        if (aliKj1I == null) {
            aliKj1I = new androidx.collection.AliKj1I(i11, i10, defaultConstructorMarker);
        }
        this.rtsRj = aliKj1I;
        int i12 = this.bsO5Vo;
        Object objELbhX59K = aliKj1I.eLbhX59K(i12);
        if (objELbhX59K == null) {
            objELbhX59K = new androidx.collection.AfGFIA(i11, i10, defaultConstructorMarker);
            aliKj1I.oyaOvpOs(i12, objELbhX59K);
        }
        ((androidx.collection.AfGFIA) objELbhX59K).ivfTYNl(obj);
        return SFMiYa.eszJ2B0a.eszJ2B0a();
    }

    public final void iQPti(int i10, int i11) {
        if (i10 > 0) {
            aB0u11(this.rjljd6i, i11);
            int i12 = this.qLLw0g;
            int i13 = this.q1ORKN;
            if (i13 < i10) {
                Object[] objArr = this.eLbhX59K;
                int length = objArr.length;
                int i14 = length - i13;
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i15 = 0; i15 < iMax; i15++) {
                    objArr2[i15] = null;
                }
                int i16 = iMax - i14;
                ArraysKt.copyInto(objArr, objArr2, 0, 0, i12);
                ArraysKt.copyInto(objArr, objArr2, i12 + i16, i13 + i12, length);
                this.eLbhX59K = objArr2;
                i13 = i16;
            }
            int i17 = this.zPJpxWz;
            if (i17 >= i12) {
                this.zPJpxWz = i17 + i10;
            }
            this.qLLw0g = i12 + i10;
            this.q1ORKN = i13 - i10;
        }
    }

    public final void iqeJCB(Object obj) {
        int iOFBLnx7 = oFBLnx7(this.oyaOvpOs);
        if (!DuA2vx.d3penA(this.aXYSYCVY, iOFBLnx7)) {
            Gyx10a.rtsRj("Updating the data of a group that was not created with a data slot");
        }
        this.eLbhX59K[m7KrVcu(egsKh(this.aXYSYCVY, iOFBLnx7))] = obj;
    }

    public final int ixFdeR(int[] iArr, int i10) {
        return i10 >= kOOHmYh() ? this.eLbhX59K.length - this.q1ORKN : aNB31q(DuA2vx.gOqrBax(iArr, i10), this.q1ORKN, this.eLbhX59K.length);
    }

    public final void jNLC3lHE(int i10, int i11, int i12) {
        int iR5PETn = r5PETn(i10, this.dUI84);
        while (i12 < i11) {
            DuA2vx.oqgjooY(this.aXYSYCVY, oFBLnx7(i12), iR5PETn);
            int iCeTXybVl = DuA2vx.ceTXybVl(this.aXYSYCVY, oFBLnx7(i12)) + i12;
            jNLC3lHE(i12, iCeTXybVl, i12 + 1);
            i12 = iCeTXybVl;
        }
    }

    public final void jQ1un5PA() {
        int i10 = this.n84TFkA9;
        this.oyaOvpOs = i10;
        this.rjljd6i = sVizei(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final void jdF33N(int i10) {
        boolean z10 = false;
        if (!(i10 >= 0)) {
            Gyx10a.rtsRj("Cannot seek backwards");
        }
        if (!(this.uYRSwDm <= 0)) {
            CpUzy.aXYSYCVY("Cannot call seek() while inserting");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.oyaOvpOs + i10;
        if (i11 >= this.bsO5Vo && i11 <= this.n84TFkA9) {
            z10 = true;
        }
        if (!z10) {
            Gyx10a.rtsRj("Cannot seek outside the current group (" + this.bsO5Vo + '-' + this.n84TFkA9 + ')');
        }
        this.oyaOvpOs = i11;
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(i11));
        this.rjljd6i = iSVizei;
        this.zPJpxWz = iSVizei;
    }

    public final int jwHWK(int i10) {
        return i10 > -2 ? i10 : (dhljW() + i10) - (-2);
    }

    public final List k1RnCK1W(Xad7syi xad7syi, int i10, boolean z10) {
        boolean z11 = false;
        Gyx10a.sVizei(this.uYRSwDm > 0 ? true : z11);
        if (i10 != 0 || this.oyaOvpOs != 0 || this.eszJ2B0a.ceTXybVl() != 0 || DuA2vx.ceTXybVl(xad7syi.egsKh(), i10) != xad7syi.ceTXybVl()) {
            ArqY6z arqY6zHOK23P5 = xad7syi.hOK23P5();
            try {
                return eImdmIyv.aXYSYCVY(arqY6zHOK23P5, i10, this, true, true, z10);
            } finally {
                arqY6zHOK23P5.myMyVU(z11);
            }
        }
        int[] iArr = this.aXYSYCVY;
        Object[] objArr = this.eLbhX59K;
        ArrayList arrayList = this.zDWsfFRp;
        HashMap map = this.ivfTYNl;
        androidx.collection.AliKj1I aliKj1I = this.osx7Pl0E;
        int[] iArrEgsKh = xad7syi.egsKh();
        int iCeTXybVl = xad7syi.ceTXybVl();
        Object[] objArrD3penA = xad7syi.d3penA();
        int iMyMyVU = xad7syi.myMyVU();
        HashMap mapSgXstV = xad7syi.sgXstV();
        androidx.collection.AliKj1I aliKj1IFk0tr = xad7syi.fk0tr();
        this.aXYSYCVY = iArrEgsKh;
        this.eLbhX59K = objArrD3penA;
        this.zDWsfFRp = xad7syi.nyeBEo();
        this.dUI84 = iCeTXybVl;
        this.oZ7qYn = (iArrEgsKh.length / 5) - iCeTXybVl;
        this.qLLw0g = iMyMyVU;
        this.q1ORKN = objArrD3penA.length - iMyMyVU;
        this.uTIfLNK0 = iCeTXybVl;
        this.ivfTYNl = mapSgXstV;
        this.osx7Pl0E = aliKj1IFk0tr;
        xad7syi.bzHsCEa(iArr, 0, objArr, 0, arrayList, map, aliKj1I);
        return this.zDWsfFRp;
    }

    public final void k3b39g5(int i10) {
        Gyx10a.sVizei(i10 > 0);
        int i11 = this.bsO5Vo;
        int iIxFdeR = ixFdeR(this.aXYSYCVY, oFBLnx7(i11));
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(i11 + 1)) - i10;
        Gyx10a.sVizei(iSVizei >= iIxFdeR);
        rD35B(iSVizei, i10, i11);
        int i12 = this.rjljd6i;
        if (i12 >= iIxFdeR) {
            this.rjljd6i = i12 - i10;
        }
    }

    public final Object k85yoboL(int i10, int i11) {
        int iIxFdeR = ixFdeR(this.aXYSYCVY, oFBLnx7(i10));
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(i10 + 1));
        int i12 = i11 + iIxFdeR;
        if (iIxFdeR > i12 || i12 >= iSVizei) {
            return SFMiYa.eszJ2B0a.eszJ2B0a();
        }
        return this.eLbhX59K[m7KrVcu(i12)];
    }

    public final int kOOHmYh() {
        return this.aXYSYCVY.length / 5;
    }

    public final void kuaYnerb(int i10, Object obj) {
        xtDvlagA(i10, obj, true, SFMiYa.eszJ2B0a.eszJ2B0a());
    }

    public final void leZeY(int[] iArr, int i10, int i11) {
        DuA2vx.jNLC3lHE(iArr, i10, rrOpSI(i11, this.qLLw0g, this.q1ORKN, this.eLbhX59K.length));
    }

    public final int m7KrVcu(int i10) {
        return i10 < this.qLLw0g ? i10 : i10 + this.q1ORKN;
    }

    public final void myMyVU(boolean z10) {
        this.sMxPLer = true;
        if (z10 && this.mTWLV.zDWsfFRp()) {
            cNOKsX(dhljW());
            aB0u11(this.eLbhX59K.length - this.q1ORKN, this.dUI84);
            f4bPf();
            o2Yc6s8();
        }
        this.eszJ2B0a.mTWLV(this, this.aXYSYCVY, this.dUI84, this.eLbhX59K, this.qLLw0g, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E);
    }

    public final int nCkWf(int i10) {
        return sVizei(this.aXYSYCVY, oFBLnx7(i10 + cn2fu(i10)));
    }

    public final int nZaGFW(int i10) {
        return DuA2vx.sVizei(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final void o2Yc6s8() {
        PI2oT3rO pI2oT3rO = this.c1pvtY;
        if (pI2oT3rO != null) {
            while (pI2oT3rO.aXYSYCVY()) {
                tF6en9aP(pI2oT3rO.zDWsfFRp(), pI2oT3rO);
            }
        }
    }

    public final int oFBLnx7(int i10) {
        return i10 < this.dUI84 ? i10 : i10 + this.oZ7qYn;
    }

    public final int oG3PNj(int i10) {
        return gGesuy64(this.aXYSYCVY, i10);
    }

    public final boolean oZuW0(int i10, int i11) {
        boolean zCSo0B = false;
        if (i11 > 0) {
            ArrayList arrayList = this.zDWsfFRp;
            cNOKsX(i10);
            zCSo0B = arrayList.isEmpty() ? false : cSo0B(i10, i11, this.ivfTYNl);
            this.dUI84 = i10;
            this.oZ7qYn += i11;
            int i12 = this.uTIfLNK0;
            if (i12 > i10) {
                this.uTIfLNK0 = Math.max(i10, i12 - i11);
            }
            int i13 = this.n84TFkA9;
            if (i13 >= this.dUI84) {
                this.n84TFkA9 = i13 - i11;
            }
            int i14 = this.bsO5Vo;
            if (ydGaB1bU(i14)) {
                yRR2N(i14);
            }
        }
        return zCSo0B;
    }

    public final int oqgjooY() {
        return this.n84TFkA9;
    }

    public final void pCNha(int i10, Object obj) {
        int iOFBLnx7 = oFBLnx7(i10);
        int[] iArr = this.aXYSYCVY;
        if (!(iOFBLnx7 < iArr.length && DuA2vx.ydGaB1bU(iArr, iOFBLnx7))) {
            Gyx10a.rtsRj("Updating the node of a group at " + i10 + " that was not created with as a node group");
        }
        this.eLbhX59K[m7KrVcu(rE2D9ww(this.aXYSYCVY, iOFBLnx7))] = obj;
    }

    public final boolean pGHyP(int i10) {
        return DuA2vx.ydGaB1bU(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final void pIeOLUO0(int i10) {
        boolean z10 = true;
        if (!(this.uYRSwDm == 0)) {
            Gyx10a.rtsRj("Cannot move a group while inserting");
        }
        if (!(i10 >= 0)) {
            Gyx10a.rtsRj("Parameter offset is out of bounds");
        }
        if (i10 == 0) {
            return;
        }
        int i11 = this.oyaOvpOs;
        int i12 = this.bsO5Vo;
        int i13 = this.n84TFkA9;
        int iCeTXybVl = i11;
        for (int i14 = i10; i14 > 0; i14--) {
            iCeTXybVl += DuA2vx.ceTXybVl(this.aXYSYCVY, oFBLnx7(iCeTXybVl));
            if (!(iCeTXybVl <= i13)) {
                Gyx10a.rtsRj("Parameter offset is out of bounds");
            }
        }
        int iCeTXybVl2 = DuA2vx.ceTXybVl(this.aXYSYCVY, oFBLnx7(iCeTXybVl));
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(this.oyaOvpOs));
        int iSVizei2 = sVizei(this.aXYSYCVY, oFBLnx7(iCeTXybVl));
        int i15 = iCeTXybVl + iCeTXybVl2;
        int iSVizei3 = sVizei(this.aXYSYCVY, oFBLnx7(i15));
        int i16 = iSVizei3 - iSVizei2;
        iQPti(i16, Math.max(this.oyaOvpOs - 1, 0));
        yRhi0ouT(iCeTXybVl2);
        int[] iArr = this.aXYSYCVY;
        int iOFBLnx7 = oFBLnx7(i15) * 5;
        ArraysKt.copyInto(iArr, iArr, oFBLnx7(i11) * 5, iOFBLnx7, (iCeTXybVl2 * 5) + iOFBLnx7);
        if (i16 > 0) {
            Object[] objArr = this.eLbhX59K;
            ArraysKt.copyInto(objArr, objArr, iSVizei, m7KrVcu(iSVizei2 + i16), m7KrVcu(iSVizei3 + i16));
        }
        int i17 = iSVizei2 + i16;
        int i18 = i17 - iSVizei;
        int i19 = this.qLLw0g;
        int i20 = this.q1ORKN;
        int length = this.eLbhX59K.length;
        int i21 = this.uTIfLNK0;
        int i22 = i11 + iCeTXybVl2;
        int i23 = i11;
        while (i23 < i22) {
            boolean z11 = z10;
            int iOFBLnx8 = oFBLnx7(i23);
            int i24 = i23;
            int i25 = i18;
            leZeY(iArr, iOFBLnx8, rrOpSI(sVizei(iArr, iOFBLnx8) - i18, i21 < iOFBLnx8 ? 0 : i19, i20, length));
            i23 = i24 + 1;
            z10 = z11;
            i18 = i25;
        }
        asrpyB(i15, i11, iCeTXybVl2);
        if (oZuW0(i15, iCeTXybVl2)) {
            Gyx10a.rtsRj("Unexpectedly removed anchors");
        }
        jNLC3lHE(i12, this.n84TFkA9, i11);
        if (i16 > 0) {
            rD35B(i17, i16, i15 - 1);
        }
    }

    public final int pXVfQS() {
        return this.eLbhX59K.length - this.q1ORKN;
    }

    public final void pe41HzYS(int i10, int i11) {
        LNd998w lNd998w;
        int iEszJ2B0a;
        LNd998w lNd998w2;
        int iEszJ2B0a2;
        int i12;
        int iKOOHmYh = kOOHmYh() - this.oZ7qYn;
        if (i10 >= i11) {
            for (int iFIz14cTt = DuA2vx.fIz14cTt(this.zDWsfFRp, i11, iKOOHmYh); iFIz14cTt < this.zDWsfFRp.size() && (iEszJ2B0a = (lNd998w = (LNd998w) this.zDWsfFRp.get(iFIz14cTt)).eszJ2B0a()) >= 0; iFIz14cTt++) {
                lNd998w.eLbhX59K(-(iKOOHmYh - iEszJ2B0a));
            }
            return;
        }
        for (int iFIz14cTt2 = DuA2vx.fIz14cTt(this.zDWsfFRp, i10, iKOOHmYh); iFIz14cTt2 < this.zDWsfFRp.size() && (iEszJ2B0a2 = (lNd998w2 = (LNd998w) this.zDWsfFRp.get(iFIz14cTt2)).eszJ2B0a()) < 0 && (i12 = iEszJ2B0a2 + iKOOHmYh) < i11; iFIz14cTt2++) {
            lNd998w2.eLbhX59K(i12);
        }
    }

    public final Object pfHToxF(Object obj) {
        Object objElpzZmY = elpzZmY();
        hFmLjv(obj);
        return objElpzZmY;
    }

    public final Object pjLCAo(LNd998w lNd998w, int i10) {
        return k85yoboL(fk0tr(lNd998w), i10);
    }

    public final Object pv6OM(LNd998w lNd998w) {
        return sgCXktTD(lNd998w.ivfTYNl(this));
    }

    public final void pwNLHN6() {
        if (!(this.uYRSwDm == 0)) {
            Gyx10a.rtsRj("Cannot reset when inserting");
        }
        o2Yc6s8();
        this.oyaOvpOs = 0;
        this.n84TFkA9 = kOOHmYh() - this.oZ7qYn;
        this.rjljd6i = 0;
        this.zPJpxWz = 0;
        this.yxejkub = 0;
    }

    public final boolean qCP0O(int i10) {
        return e13FQ6(i10, this.oyaOvpOs);
    }

    public final void qTUhfZ(LNd998w lNd998w, Object obj) {
        pCNha(lNd998w.ivfTYNl(this), obj);
    }

    public final LNd998w r1Qlf(int i10) {
        if (i10 < 0 || i10 >= dhljW()) {
            return null;
        }
        return DuA2vx.z3luKc(this.zDWsfFRp, i10, dhljW());
    }

    public final int r5PETn(int i10, int i11) {
        return i10 < i11 ? i10 : -((dhljW() - i10) + 2);
    }

    public final boolean rCZ0V() {
        int i10 = this.oyaOvpOs;
        return i10 < this.n84TFkA9 && DuA2vx.ydGaB1bU(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final void rD35B(int i10, int i11, int i12) {
        if (i11 > 0) {
            int i13 = this.q1ORKN;
            int i14 = i10 + i11;
            aB0u11(i14, i12);
            this.qLLw0g = i10;
            this.q1ORKN = i13 + i11;
            ArraysKt.fill(this.eLbhX59K, (Object) null, i10, i14);
            int i15 = this.zPJpxWz;
            if (i15 >= i10) {
                this.zPJpxWz = i15 - i11;
            }
        }
    }

    public final int rE2D9ww(int[] iArr, int i10) {
        return sVizei(iArr, i10);
    }

    public final int rrOpSI(int i10, int i11, int i12, int i13) {
        return i10 > i11 ? -(((i13 - i12) - i10) + 1) : i10;
    }

    public final int rxiMtKDl() {
        int iOFBLnx7 = oFBLnx7(this.oyaOvpOs);
        int iCeTXybVl = this.oyaOvpOs + DuA2vx.ceTXybVl(this.aXYSYCVY, iOFBLnx7);
        this.oyaOvpOs = iCeTXybVl;
        this.rjljd6i = sVizei(this.aXYSYCVY, oFBLnx7(iCeTXybVl));
        if (DuA2vx.ydGaB1bU(this.aXYSYCVY, iOFBLnx7)) {
            return 1;
        }
        return DuA2vx.sVizei(this.aXYSYCVY, iOFBLnx7);
    }

    public final int sVizei(int[] iArr, int i10) {
        return i10 >= kOOHmYh() ? this.eLbhX59K.length - this.q1ORKN : aNB31q(DuA2vx.fk0tr(iArr, i10), this.q1ORKN, this.eLbhX59K.length);
    }

    public final Object sgCXktTD(int i10) {
        int iOFBLnx7 = oFBLnx7(i10);
        if (DuA2vx.ydGaB1bU(this.aXYSYCVY, iOFBLnx7)) {
            return this.eLbhX59K[m7KrVcu(rE2D9ww(this.aXYSYCVY, iOFBLnx7))];
        }
        return null;
    }

    public final boolean sgXstV(int i10) {
        return i10 >= 0 && DuA2vx.wtGiK9b(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final Object supclA(int i10) {
        int iOFBLnx7 = oFBLnx7(i10);
        if (DuA2vx.myMyVU(this.aXYSYCVY, iOFBLnx7)) {
            return this.eLbhX59K[DuA2vx.rrOpSI(this.aXYSYCVY, iOFBLnx7)];
        }
        return null;
    }

    public final Object sxIF4R1(int i10, Object obj) {
        return tV9jQB5(this.oyaOvpOs, i10, obj);
    }

    public final void tF6en9aP(int i10, PI2oT3rO pI2oT3rO) {
        int iOFBLnx7 = oFBLnx7(i10);
        boolean zD3penA = d3penA(i10);
        if (DuA2vx.jdF33N(this.aXYSYCVY, iOFBLnx7) != zD3penA) {
            DuA2vx.bzHsCEa(this.aXYSYCVY, iOFBLnx7, zD3penA);
            int iOG3PNj = oG3PNj(i10);
            if (iOG3PNj >= 0) {
                pI2oT3rO.eszJ2B0a(iOG3PNj);
            }
        }
    }

    public final void tLvuDX9() {
        this.ivfTYNl = this.eszJ2B0a.sgXstV();
        this.osx7Pl0E = this.eszJ2B0a.fk0tr();
    }

    public final Object tV9jQB5(int i10, int i11, Object obj) {
        int iM7KrVcu = m7KrVcu(yeAakhkZ(i10, i11));
        Object[] objArr = this.eLbhX59K;
        Object obj2 = objArr[iM7KrVcu];
        objArr[iM7KrVcu] = obj;
        return obj2;
    }

    public String toString() {
        return "SlotWriter(current = " + this.oyaOvpOs + " end=" + this.n84TFkA9 + " size = " + dhljW() + " gap=" + this.dUI84 + '-' + (this.dUI84 + this.oZ7qYn) + ')';
    }

    public final List u4hrVG5i(int i10, Xad7syi xad7syi, int i11) {
        Gyx10a.sVizei(this.uYRSwDm <= 0 && cn2fu(this.oyaOvpOs + i10) == 1);
        int i12 = this.oyaOvpOs;
        int i13 = this.rjljd6i;
        int i14 = this.zPJpxWz;
        jdF33N(i10);
        e0iijGfH();
        ceTXybVl();
        ArqY6z arqY6zHOK23P5 = xad7syi.hOK23P5();
        try {
            List listELbhX59K = MY3jR.eLbhX59K(eImdmIyv, arqY6zHOK23P5, i11, this, false, true, false, 32, null);
            arqY6zHOK23P5.myMyVU(true);
            yiLiUsMh();
            hOK23P5();
            this.oyaOvpOs = i12;
            this.rjljd6i = i13;
            this.zPJpxWz = i14;
            return listELbhX59K;
        } catch (Throwable th2) {
            arqY6zHOK23P5.myMyVU(false);
            throw th2;
        }
    }

    public final boolean wZvYQ() {
        return this.sMxPLer;
    }

    public final int wzitIAJ8(int i10) {
        return sVizei(this.aXYSYCVY, oFBLnx7(i10 + 1));
    }

    public final void xAepMXB() {
        this.rJCQt16.zPJpxWz((kOOHmYh() - this.oZ7qYn) - this.n84TFkA9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    public final void xtDvlagA(int i10, Object obj, boolean z10, Object obj2) {
        int iCeTXybVl;
        int i11 = this.bsO5Vo;
        byte b10 = this.uYRSwDm > 0;
        this.jAM6dcNA.zPJpxWz(this.yxejkub);
        if (b10 == true) {
            int i12 = this.oyaOvpOs;
            int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(i12));
            yRhi0ouT(1);
            this.rjljd6i = iSVizei;
            this.zPJpxWz = iSVizei;
            int iOFBLnx7 = oFBLnx7(i12);
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            ?? r12 = obj != mY3jR.eszJ2B0a() ? 1 : 0;
            ?? r13 = (z10 || obj2 == mY3jR.eszJ2B0a()) ? 0 : 1;
            int iRrOpSI = rrOpSI(iSVizei, this.qLLw0g, this.q1ORKN, this.eLbhX59K.length);
            if (iRrOpSI >= 0 && this.uTIfLNK0 < i12) {
                iRrOpSI = -(((this.eLbhX59K.length - this.q1ORKN) - iRrOpSI) + 1);
            }
            DuA2vx.sgXstV(this.aXYSYCVY, iOFBLnx7, i10, z10, r12, r13, this.bsO5Vo, iRrOpSI);
            int i13 = (z10 ? 1 : 0) + r12 + r13;
            if (i13 > 0) {
                iQPti(i13, i12);
                Object[] objArr = this.eLbhX59K;
                int i14 = this.rjljd6i;
                if (z10) {
                    objArr[i14] = obj2;
                    i14++;
                }
                if (r12 != 0) {
                    objArr[i14] = obj;
                    i14++;
                }
                if (r13 != 0) {
                    objArr[i14] = obj2;
                    i14++;
                }
                this.rjljd6i = i14;
            }
            this.yxejkub = 0;
            iCeTXybVl = i12 + 1;
            this.bsO5Vo = i12;
            this.oyaOvpOs = iCeTXybVl;
            if (i11 >= 0) {
                bYzRfh(i11);
            }
        } else {
            this.mTWLV.zPJpxWz(i11);
            xAepMXB();
            int i15 = this.oyaOvpOs;
            int iOFBLnx8 = oFBLnx7(i15);
            if (!Intrinsics.areEqual(obj2, SFMiYa.eszJ2B0a.eszJ2B0a())) {
                if (z10) {
                    eS7gMnr(obj2);
                } else {
                    iqeJCB(obj2);
                }
            }
            this.rjljd6i = ixFdeR(this.aXYSYCVY, iOFBLnx8);
            this.zPJpxWz = sVizei(this.aXYSYCVY, oFBLnx7(this.oyaOvpOs + 1));
            this.yxejkub = DuA2vx.sVizei(this.aXYSYCVY, iOFBLnx8);
            this.bsO5Vo = i15;
            this.oyaOvpOs = i15 + 1;
            iCeTXybVl = i15 + DuA2vx.ceTXybVl(this.aXYSYCVY, iOFBLnx8);
        }
        this.n84TFkA9 = iCeTXybVl;
    }

    public final void yRR2N(int i10) {
        if (i10 >= 0) {
            PI2oT3rO pI2oT3rO = this.c1pvtY;
            if (pI2oT3rO == null) {
                pI2oT3rO = new PI2oT3rO(null, 1, 0 == true ? 1 : 0);
                this.c1pvtY = pI2oT3rO;
            }
            pI2oT3rO.eszJ2B0a(i10);
        }
    }

    public final void yRhi0ouT(int i10) {
        if (i10 > 0) {
            int i11 = this.oyaOvpOs;
            cNOKsX(i11);
            int i12 = this.dUI84;
            int i13 = this.oZ7qYn;
            int[] iArr = this.aXYSYCVY;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < i10) {
                int iMax = Math.max(Math.max(length * 2, i14 + i10), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                ArraysKt.copyInto(iArr, iArr2, 0, 0, i12 * 5);
                ArraysKt.copyInto(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.aXYSYCVY = iArr2;
                i13 = i15;
            }
            int i16 = this.n84TFkA9;
            if (i16 >= i12) {
                this.n84TFkA9 = i16 + i10;
            }
            int i17 = i12 + i10;
            this.dUI84 = i17;
            this.oZ7qYn = i13 - i10;
            int iRrOpSI = rrOpSI(i14 > 0 ? fIz14cTt(i11 + i10) : 0, this.uTIfLNK0 >= i12 ? this.qLLw0g : 0, this.q1ORKN, this.eLbhX59K.length);
            for (int i18 = i12; i18 < i17; i18++) {
                DuA2vx.jNLC3lHE(this.aXYSYCVY, i18, iRrOpSI);
            }
            int i19 = this.uTIfLNK0;
            if (i19 >= i12) {
                this.uTIfLNK0 = i19 + i10;
            }
        }
    }

    public final boolean ydGaB1bU(int i10) {
        return i10 >= 0 && DuA2vx.jdF33N(this.aXYSYCVY, oFBLnx7(i10));
    }

    public final int yeAakhkZ(int i10, int i11) {
        int iIxFdeR = ixFdeR(this.aXYSYCVY, oFBLnx7(i10));
        int i12 = iIxFdeR + i11;
        if (!(i12 >= iIxFdeR && i12 < sVizei(this.aXYSYCVY, oFBLnx7(i10 + 1)))) {
            Gyx10a.rtsRj("Write to an invalid slot index " + i11 + " for group " + i10);
        }
        return i12;
    }

    public final void yiLiUsMh() {
        if (!(this.uYRSwDm > 0)) {
            CpUzy.aXYSYCVY("Unbalanced begin/end insert");
        }
        int i10 = this.uYRSwDm - 1;
        this.uYRSwDm = i10;
        if (i10 == 0) {
            if (!(this.jAM6dcNA.aXYSYCVY() == this.mTWLV.aXYSYCVY())) {
                Gyx10a.rtsRj("startGroup/endGroup mismatch while inserting");
            }
            h50zL1N();
        }
    }

    public final void z3luKc(LNd998w lNd998w, Object obj) {
        if (!(this.uYRSwDm == 0)) {
            Gyx10a.rtsRj("Can only append a slot if not current inserting");
        }
        int i10 = this.rjljd6i;
        int i11 = this.zPJpxWz;
        int iFk0tr = fk0tr(lNd998w);
        int iSVizei = sVizei(this.aXYSYCVY, oFBLnx7(iFk0tr + 1));
        this.rjljd6i = iSVizei;
        this.zPJpxWz = iSVizei;
        iQPti(1, iFk0tr);
        if (i10 >= iSVizei) {
            i10++;
            i11++;
        }
        this.eLbhX59K[iSVizei] = obj;
        this.rjljd6i = i10;
        this.zPJpxWz = i11;
    }

    public final void zgyCN88q(int i10) {
        int iOFBLnx7 = oFBLnx7(i10);
        if (DuA2vx.f4bPf(this.aXYSYCVY, iOFBLnx7)) {
            return;
        }
        DuA2vx.wZvYQ(this.aXYSYCVY, iOFBLnx7, true);
        if (DuA2vx.jdF33N(this.aXYSYCVY, iOFBLnx7)) {
            return;
        }
        yRR2N(oG3PNj(i10));
    }

    public final Object zlPyDfl(int i10) {
        int iOFBLnx7 = oFBLnx7(i10);
        return DuA2vx.d3penA(this.aXYSYCVY, iOFBLnx7) ? this.eLbhX59K[egsKh(this.aXYSYCVY, iOFBLnx7)] : SFMiYa.eszJ2B0a.eszJ2B0a();
    }
}
