package rygu31;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static U080F aXYSYCVY(ArrayList arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            U080F u080f = (U080F) arrayList.get(i11);
            if (i10 == u080f.aXYSYCVY) {
                return u080f;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0349  */
    public static boolean eLbhX59K(nxhfvpq.XbU7b xbU7b, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst) {
        U080F u080f;
        boolean z10;
        U080F u080f2;
        ArrayList arrayListOwktvLvb = xbU7b.owktvLvb();
        int size = arrayListOwktvLvb.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i11);
            if (!zDWsfFRp(xbU7b.wtGiK9b(), xbU7b.jNLC3lHE(), n1vNRFSd.wtGiK9b(), n1vNRFSd.jNLC3lHE()) || (n1vNRFSd instanceof nxhfvpq.W7Cnq5)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList<nxhfvpq.JQAVH> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<nxhfvpq.JQAVH> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            nxhfvpq.N1vNRFSd n1vNRFSd2 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i12);
            if (!zDWsfFRp(xbU7b.wtGiK9b(), xbU7b.jNLC3lHE(), n1vNRFSd2.wtGiK9b(), n1vNRFSd2.jNLC3lHE())) {
                nxhfvpq.XbU7b.lLajV96G(i10, n1vNRFSd2, interfaceC2225AAnYcst, xbU7b.iH2Sq1o7, AAnYcst.MY3jR.qLLw0g);
            }
            boolean z11 = n1vNRFSd2 instanceof nxhfvpq.GU39Hcg;
            if (z11) {
                nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) n1vNRFSd2;
                if (gU39Hcg.jAMNa31d() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(gU39Hcg);
                }
                if (gU39Hcg.jAMNa31d() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(gU39Hcg);
                }
            }
            if (n1vNRFSd2 instanceof nxhfvpq.JQAVH) {
                if (n1vNRFSd2 instanceof nxhfvpq.MY3jR) {
                    nxhfvpq.MY3jR mY3jR = (nxhfvpq.MY3jR) n1vNRFSd2;
                    if (mY3jR.hdY4U1I() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(mY3jR);
                    }
                    if (mY3jR.hdY4U1I() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(mY3jR);
                    }
                } else {
                    nxhfvpq.JQAVH jqavh = (nxhfvpq.JQAVH) n1vNRFSd2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(jqavh);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(jqavh);
                }
            }
            if (n1vNRFSd2.sVizei.osx7Pl0E == null && n1vNRFSd2.rrOpSI.osx7Pl0E == null && !z11 && !(n1vNRFSd2 instanceof nxhfvpq.MY3jR)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(n1vNRFSd2);
            }
            if (n1vNRFSd2.m7KrVcu.osx7Pl0E == null && n1vNRFSd2.hOK23P5.osx7Pl0E == null && n1vNRFSd2.yiLiUsMh.osx7Pl0E == null && !z11 && !(n1vNRFSd2 instanceof nxhfvpq.MY3jR)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(n1vNRFSd2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<U080F> arrayList7 = new ArrayList();
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                eszJ2B0a((nxhfvpq.GU39Hcg) it2.next(), 0, arrayList7, null);
            }
        }
        int i13 = 0;
        U080F u080f3 = null;
        if (arrayList2 != null) {
            for (nxhfvpq.JQAVH jqavh2 : arrayList2) {
                U080F u080fEszJ2B0a = eszJ2B0a(jqavh2, i13, arrayList7, u080f3);
                jqavh2.owktvLvb(arrayList7, i13, u080fEszJ2B0a);
                u080fEszJ2B0a.aXYSYCVY(arrayList7);
                i13 = 0;
                u080f3 = null;
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt16 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.LEFT);
        if (lNd998wRJCQt16.zDWsfFRp() != null) {
            Iterator it3 = lNd998wRJCQt16.zDWsfFRp().iterator();
            while (it3.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it3.next()).zDWsfFRp, 0, arrayList7, null);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt17 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.RIGHT);
        if (lNd998wRJCQt17.zDWsfFRp() != null) {
            Iterator it4 = lNd998wRJCQt17.zDWsfFRp().iterator();
            while (it4.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it4.next()).zDWsfFRp, 0, arrayList7, null);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt18 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.CENTER);
        if (lNd998wRJCQt18.zDWsfFRp() != null) {
            Iterator it5 = lNd998wRJCQt18.zDWsfFRp().iterator();
            while (it5.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it5.next()).zDWsfFRp, 0, arrayList7, null);
            }
        }
        U080F u080f4 = null;
        if (arrayList5 != null) {
            Iterator it6 = arrayList5.iterator();
            while (it6.hasNext()) {
                eszJ2B0a((nxhfvpq.N1vNRFSd) it6.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                eszJ2B0a((nxhfvpq.GU39Hcg) it7.next(), 1, arrayList7, null);
            }
        }
        int i14 = 1;
        if (arrayList4 != null) {
            for (nxhfvpq.JQAVH jqavh3 : arrayList4) {
                U080F u080fEszJ2B0a2 = eszJ2B0a(jqavh3, i14, arrayList7, u080f4);
                jqavh3.owktvLvb(arrayList7, i14, u080fEszJ2B0a2);
                u080fEszJ2B0a2.aXYSYCVY(arrayList7);
                u080f4 = null;
                i14 = 1;
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt19 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.TOP);
        if (lNd998wRJCQt19.zDWsfFRp() != null) {
            Iterator it8 = lNd998wRJCQt19.zDWsfFRp().iterator();
            while (it8.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it8.next()).zDWsfFRp, 1, arrayList7, null);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt110 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BASELINE);
        if (lNd998wRJCQt110.zDWsfFRp() != null) {
            Iterator it9 = lNd998wRJCQt110.zDWsfFRp().iterator();
            while (it9.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it9.next()).zDWsfFRp, 1, arrayList7, null);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt111 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM);
        if (lNd998wRJCQt111.zDWsfFRp() != null) {
            Iterator it10 = lNd998wRJCQt111.zDWsfFRp().iterator();
            while (it10.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it10.next()).zDWsfFRp, 1, arrayList7, null);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt112 = xbU7b.rJCQt16(nxhfvpq.LNd998w.AAnYcst.CENTER);
        if (lNd998wRJCQt112.zDWsfFRp() != null) {
            Iterator it11 = lNd998wRJCQt112.zDWsfFRp().iterator();
            while (it11.hasNext()) {
                eszJ2B0a(((nxhfvpq.LNd998w) it11.next()).zDWsfFRp, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it12 = arrayList6.iterator();
            while (it12.hasNext()) {
                eszJ2B0a((nxhfvpq.N1vNRFSd) it12.next(), 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            nxhfvpq.N1vNRFSd n1vNRFSd3 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i15);
            if (n1vNRFSd3.pIeOLUO0()) {
                U080F u080fAXYSYCVY = aXYSYCVY(arrayList7, n1vNRFSd3.sxIF4R1);
                U080F u080fAXYSYCVY2 = aXYSYCVY(arrayList7, n1vNRFSd3.hFmLjv);
                if (u080fAXYSYCVY != null && u080fAXYSYCVY2 != null) {
                    u080fAXYSYCVY.dUI84(0, u080fAXYSYCVY2);
                    u080fAXYSYCVY2.rjljd6i(2);
                    arrayList7.remove(u080fAXYSYCVY);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (xbU7b.wtGiK9b() == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
            u080f = null;
            int i16 = 0;
            for (U080F u080f5 : arrayList7) {
                if (u080f5.zDWsfFRp() != 1) {
                    u080f5.oZ7qYn(false);
                    int iOsx7Pl0E = u080f5.osx7Pl0E(xbU7b.bbHLTg0(), 0);
                    if (iOsx7Pl0E > i16) {
                        u080f = u080f5;
                        i16 = iOsx7Pl0E;
                    }
                }
            }
            if (u080f != null) {
                xbU7b.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                xbU7b.tF6en9aP(i16);
                u080f.oZ7qYn(true);
            } else {
                u080f = null;
            }
        } else {
            u080f = null;
        }
        if (xbU7b.jNLC3lHE() == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
            U080F u080f6 = null;
            int i17 = 0;
            for (U080F u080f7 : arrayList7) {
                if (u080f7.zDWsfFRp() != 0) {
                    u080f7.oZ7qYn(false);
                    int iOsx7Pl0E2 = u080f7.osx7Pl0E(xbU7b.bbHLTg0(), 1);
                    if (iOsx7Pl0E2 > i17) {
                        u080f6 = u080f7;
                        i17 = iOsx7Pl0E2;
                    }
                }
            }
            z10 = true;
            if (u080f6 != null) {
                xbU7b.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                xbU7b.tV9jQB5(i17);
                u080f6.oZ7qYn(true);
                u080f2 = u080f6;
            }
            if (u080f == null || u080f2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        u080f2 = null;
        if (u080f == null) {
        }
        return z10;
    }

    public static U080F eszJ2B0a(nxhfvpq.N1vNRFSd n1vNRFSd, int i10, ArrayList arrayList, U080F u080f) {
        int iJAMNa31d;
        int i11 = i10 == 0 ? n1vNRFSd.sxIF4R1 : n1vNRFSd.hFmLjv;
        if (i11 != -1 && (u080f == null || i11 != u080f.aXYSYCVY)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                U080F u080f2 = (U080F) arrayList.get(i12);
                if (u080f2.eLbhX59K() == i11) {
                    if (u080f != null) {
                        u080f.dUI84(i10, u080f2);
                        arrayList.remove(u080f);
                    }
                    u080f = u080f2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return u080f;
        }
        if (u080f == null) {
            if ((n1vNRFSd instanceof nxhfvpq.JQAVH) && (iJAMNa31d = ((nxhfvpq.JQAVH) n1vNRFSd).jAMNa31d(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    U080F u080f3 = (U080F) arrayList.get(i13);
                    if (u080f3.eLbhX59K() == iJAMNa31d) {
                        u080f = u080f3;
                        break;
                    }
                }
            }
            if (u080f == null) {
                u080f = new U080F(i10);
            }
            arrayList.add(u080f);
        }
        if (u080f.eszJ2B0a(n1vNRFSd)) {
            if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
                nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) n1vNRFSd;
                gU39Hcg.owktvLvb().eLbhX59K(gU39Hcg.jAMNa31d() == 0 ? 1 : 0, arrayList, u080f);
            }
            if (i10 == 0) {
                n1vNRFSd.sxIF4R1 = u080f.eLbhX59K();
                n1vNRFSd.sVizei.eLbhX59K(i10, arrayList, u080f);
                n1vNRFSd.rrOpSI.eLbhX59K(i10, arrayList, u080f);
            } else {
                n1vNRFSd.hFmLjv = u080f.eLbhX59K();
                n1vNRFSd.m7KrVcu.eLbhX59K(i10, arrayList, u080f);
                n1vNRFSd.yiLiUsMh.eLbhX59K(i10, arrayList, u080f);
                n1vNRFSd.hOK23P5.eLbhX59K(i10, arrayList, u080f);
            }
            n1vNRFSd.jNLC3lHE.eLbhX59K(i10, arrayList, u080f);
        }
        return u080f;
    }

    public static boolean zDWsfFRp(nxhfvpq.N1vNRFSd.AAnYcst aAnYcst, nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2, nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3, nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4) {
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst5;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst6;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst7 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        return (aAnYcst3 == aAnYcst7 || aAnYcst3 == (aAnYcst6 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) || (aAnYcst3 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT && aAnYcst != aAnYcst6)) || (aAnYcst4 == aAnYcst7 || aAnYcst4 == (aAnYcst5 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) || (aAnYcst4 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT && aAnYcst2 != aAnYcst5));
    }
}
