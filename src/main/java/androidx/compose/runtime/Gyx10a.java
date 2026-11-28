package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a {
    public static final Object eszJ2B0a = new MCUSO("provider");
    public static final Object aXYSYCVY = new MCUSO("provider");
    public static final Object eLbhX59K = new MCUSO("compositionLocalMap");
    public static final Object zDWsfFRp = new MCUSO("providerValues");
    public static final Object ivfTYNl = new MCUSO("providers");
    public static final Object osx7Pl0E = new MCUSO("reference");
    public static final Comparator dUI84 = new Comparator() { // from class: androidx.compose.runtime.VI3TfJlk
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Gyx10a.aXYSYCVY((VX4rr) obj, (VX4rr) obj2);
        }
    };

    public static final VX4rr aNB31q(List list, int i10) {
        int iC1pvtY = c1pvtY(list, i10);
        if (iC1pvtY >= 0) {
            return (VX4rr) list.remove(iC1pvtY);
        }
        return null;
    }

    public static final int aXYSYCVY(VX4rr vX4rr, VX4rr vX4rr2) {
        return Intrinsics.compare(vX4rr.aXYSYCVY(), vX4rr2.aXYSYCVY());
    }

    public static final int bsO5Vo(S104V s104v, int i10, int i11) {
        int i12 = 0;
        while (i10 > 0 && i10 != i11) {
            i10 = s104v.fIz14cTt(i10);
            i12++;
        }
        return i12;
    }

    public static final int c1pvtY(List list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iCompare = Intrinsics.compare(((VX4rr) list.get(i12)).aXYSYCVY(), i10);
            if (iCompare < 0) {
                i11 = i12 + 1;
            } else {
                if (iCompare <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final boolean ceTXybVl(ArqY6z arqY6z) {
        return arqY6z.akPTh9t() > arqY6z.htsFy() + 1;
    }

    public static final boolean d3penA() {
        return false;
    }

    public static final VX4rr eImdmIyv(List list, int i10, int i11) {
        int iSMxPLer = sMxPLer(list, i10);
        if (iSMxPLer >= list.size()) {
            return null;
        }
        VX4rr vX4rr = (VX4rr) list.get(iSMxPLer);
        if (vX4rr.aXYSYCVY() < i11) {
            return vX4rr;
        }
        return null;
    }

    public static final Object eTQUrp() {
        return eszJ2B0a;
    }

    public static final boolean egsKh(S104V s104v) {
        return s104v.qLLw0g() > s104v.n84TFkA9() + 1;
    }

    public static final androidx.collection.I1KGSb0S f4bPf(int i10) {
        return ZIAa4n.aXYSYCVY(new androidx.collection.I1KGSb0S(i10));
    }

    public static final void fIz14cTt(List list, int i10, int i11) {
        int iSMxPLer = sMxPLer(list, i10);
        while (iSMxPLer < list.size() && ((VX4rr) list.get(iSMxPLer)).aXYSYCVY() < i11) {
            list.remove(iSMxPLer);
        }
    }

    public static final Object fk0tr() {
        return osx7Pl0E;
    }

    public static final Object gA0EO() {
        return ivfTYNl;
    }

    public static final void jAM6dcNA(S104V s104v, List list, int i10) {
        if (s104v.d3penA(i10)) {
            list.add(s104v.myMyVU(i10));
            return;
        }
        int iGA0EO = i10 + 1;
        int iGA0EO2 = i10 + s104v.gA0EO(i10);
        while (iGA0EO < iGA0EO2) {
            jAM6dcNA(s104v, list, iGA0EO);
            iGA0EO += s104v.gA0EO(iGA0EO);
        }
    }

    public static final Object jdF33N() {
        return aXYSYCVY;
    }

    public static final Object mK94T() {
        return eLbhX59K;
    }

    public static final int myMyVU(S104V s104v, int i10, int i11, int i12) {
        if (i10 != i11) {
            if (i10 == i12 || i11 == i12) {
                return i12;
            }
            if (s104v.fIz14cTt(i10) == i11) {
                return i11;
            }
            if (s104v.fIz14cTt(i11) != i10) {
                if (s104v.fIz14cTt(i10) == s104v.fIz14cTt(i11)) {
                    return s104v.fIz14cTt(i10);
                }
                int iBsO5Vo = bsO5Vo(s104v, i10, i12);
                int iBsO5Vo2 = bsO5Vo(s104v, i11, i12);
                int i13 = iBsO5Vo - iBsO5Vo2;
                for (int i14 = 0; i14 < i13; i14++) {
                    i10 = s104v.fIz14cTt(i10);
                }
                int i15 = iBsO5Vo2 - iBsO5Vo;
                for (int i16 = 0; i16 < i15; i16++) {
                    i11 = s104v.fIz14cTt(i11);
                }
                while (i10 != i11) {
                    i10 = s104v.fIz14cTt(i10);
                    i11 = s104v.fIz14cTt(i11);
                }
                return i10;
            }
        }
        return i10;
    }

    public static final void n84TFkA9(ArqY6z arqY6z, MkXy0K3 mkXy0K3) {
        int iFk0tr;
        int iPXVfQS;
        int iAkPTh9t = arqY6z.akPTh9t();
        int iOqgjooY = arqY6z.oqgjooY();
        while (iAkPTh9t < iOqgjooY) {
            Object objSgCXktTD = arqY6z.sgCXktTD(iAkPTh9t);
            if (objSgCXktTD instanceof Bv3FS) {
                mkXy0K3.aXYSYCVY((Bv3FS) objSgCXktTD, arqY6z.pXVfQS() - arqY6z.g6RGH0(iAkPTh9t), -1, -1);
            }
            int iIxFdeR = arqY6z.ixFdeR(arqY6z.aXYSYCVY, arqY6z.oFBLnx7(iAkPTh9t));
            int i10 = iAkPTh9t + 1;
            int iSVizei = arqY6z.sVizei(arqY6z.aXYSYCVY, arqY6z.oFBLnx7(i10));
            for (int i11 = iIxFdeR; i11 < iSVizei; i11++) {
                int i12 = i11 - iIxFdeR;
                Object obj = arqY6z.eLbhX59K[arqY6z.m7KrVcu(i11)];
                if (obj instanceof IGWlX) {
                    IGWlX iGWlX = (IGWlX) obj;
                    B7jyquGm b7jyquGmAXYSYCVY = iGWlX.aXYSYCVY();
                    if (!(b7jyquGmAXYSYCVY instanceof Sk4GIh)) {
                        ydGaB1bU(arqY6z, iAkPTh9t, i12, obj);
                        int iPXVfQS2 = arqY6z.pXVfQS() - i12;
                        LNd998w lNd998wEszJ2B0a = iGWlX.eszJ2B0a();
                        if (lNd998wEszJ2B0a == null || !lNd998wEszJ2B0a.aXYSYCVY()) {
                            iFk0tr = -1;
                            iPXVfQS = -1;
                        } else {
                            iFk0tr = arqY6z.fk0tr(lNd998wEszJ2B0a);
                            iPXVfQS = arqY6z.pXVfQS() - arqY6z.nCkWf(iFk0tr);
                        }
                        mkXy0K3.eLbhX59K(b7jyquGmAXYSYCVY, iPXVfQS2, iFk0tr, iPXVfQS);
                    }
                } else if (obj instanceof EfnyevO) {
                    ydGaB1bU(arqY6z, iAkPTh9t, i12, obj);
                    ((EfnyevO) obj).c1pvtY();
                }
            }
            iAkPTh9t = i10;
        }
    }

    public static final Object nyeBEo(B7egvu b7egvu) {
        return b7egvu.zDWsfFRp() != null ? new DrXCNOo9(Integer.valueOf(b7egvu.eszJ2B0a()), b7egvu.zDWsfFRp()) : Integer.valueOf(b7egvu.eszJ2B0a());
    }

    public static final Void oyaOvpOs(String str) {
        throw new VVpVRy("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final List rJCQt16(Xad7syi xad7syi, LNd998w lNd998w) {
        ArrayList arrayList = new ArrayList();
        S104V s104vSVizei = xad7syi.sVizei();
        try {
            jAM6dcNA(s104vSVizei, arrayList, xad7syi.q1ORKN(lNd998w));
            Unit unit = Unit.INSTANCE;
            return arrayList;
        } finally {
            s104vSVizei.zDWsfFRp();
        }
    }

    public static final void rtsRj(String str) {
        throw new VVpVRy("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final int sMxPLer(List list, int i10) {
        int iC1pvtY = c1pvtY(list, i10);
        return iC1pvtY < 0 ? -(iC1pvtY + 1) : iC1pvtY;
    }

    public static final void sVizei(boolean z10) {
        if (z10) {
            return;
        }
        rtsRj("Check failed");
    }

    public static final void sgXstV(ArqY6z arqY6z, MkXy0K3 mkXy0K3) {
        int iPXVfQS;
        int iSVizei = arqY6z.sVizei(arqY6z.aXYSYCVY, arqY6z.oFBLnx7(arqY6z.akPTh9t() + arqY6z.cn2fu(arqY6z.akPTh9t())));
        for (int iSVizei2 = arqY6z.sVizei(arqY6z.aXYSYCVY, arqY6z.oFBLnx7(arqY6z.akPTh9t())); iSVizei2 < iSVizei; iSVizei2++) {
            Object obj = arqY6z.eLbhX59K[arqY6z.m7KrVcu(iSVizei2)];
            int iFk0tr = -1;
            if (obj instanceof Bv3FS) {
                mkXy0K3.zDWsfFRp((Bv3FS) obj, arqY6z.pXVfQS() - iSVizei2, -1, -1);
            }
            if (obj instanceof IGWlX) {
                int iPXVfQS2 = arqY6z.pXVfQS() - iSVizei2;
                IGWlX iGWlX = (IGWlX) obj;
                LNd998w lNd998wEszJ2B0a = iGWlX.eszJ2B0a();
                if (lNd998wEszJ2B0a == null || !lNd998wEszJ2B0a.aXYSYCVY()) {
                    iPXVfQS = -1;
                } else {
                    iFk0tr = arqY6z.fk0tr(lNd998wEszJ2B0a);
                    iPXVfQS = arqY6z.pXVfQS() - arqY6z.nCkWf(iFk0tr);
                }
                mkXy0K3.eLbhX59K(iGWlX.aXYSYCVY(), iPXVfQS2, iFk0tr, iPXVfQS);
            }
            if (obj instanceof EfnyevO) {
                ((EfnyevO) obj).c1pvtY();
            }
        }
        arqY6z.bJd1xA();
    }

    public static final Object wtGiK9b(Object obj, Object obj2, Object obj3) {
        DrXCNOo9 drXCNOo9 = obj instanceof DrXCNOo9 ? (DrXCNOo9) obj : null;
        if (drXCNOo9 == null) {
            return null;
        }
        if (Intrinsics.areEqual(drXCNOo9.eszJ2B0a(), obj2) && Intrinsics.areEqual(drXCNOo9.aXYSYCVY(), obj3)) {
            return obj;
        }
        Object objWtGiK9b = wtGiK9b(drXCNOo9.eszJ2B0a(), obj2, obj3);
        return objWtGiK9b == null ? wtGiK9b(drXCNOo9.aXYSYCVY(), obj2, obj3) : objWtGiK9b;
    }

    public static final void ydGaB1bU(ArqY6z arqY6z, int i10, int i11, Object obj) {
        if (obj == arqY6z.tV9jQB5(i10, i11, SFMiYa.eszJ2B0a.eszJ2B0a())) {
            return;
        }
        rtsRj("Slot table is out of sync");
    }

    public static final boolean yxejkub(int i10) {
        return i10 != 0;
    }

    public static final void z3luKc(List list, int i10, EfnyevO efnyevO, Object obj) {
        int iC1pvtY = c1pvtY(list, i10);
        if (iC1pvtY < 0) {
            int i11 = -(iC1pvtY + 1);
            if (!(obj instanceof I1KGSb0S)) {
                obj = null;
            }
            list.add(i11, new VX4rr(efnyevO, i10, obj));
            return;
        }
        VX4rr vX4rr = (VX4rr) list.get(iC1pvtY);
        if (!(obj instanceof I1KGSb0S)) {
            vX4rr.ivfTYNl(null);
            return;
        }
        Object objEszJ2B0a = vX4rr.eszJ2B0a();
        if (objEszJ2B0a == null) {
            vX4rr.ivfTYNl(obj);
        } else if (objEszJ2B0a instanceof androidx.collection.UjGBKKw) {
            ((androidx.collection.UjGBKKw) objEszJ2B0a).oZ7qYn(obj);
        } else {
            vX4rr.ivfTYNl(androidx.collection.ZTkvew3.aXYSYCVY(objEszJ2B0a, obj));
        }
    }

    public static final void m7KrVcu() {
    }

    public static final int mTWLV(boolean z10) {
        return z10 ? 1 : 0;
    }

    public static final void rrOpSI(int i10, int i11, int i12, String str) {
    }
}
