package rygu31;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static AAnYcst.MY3jR eszJ2B0a = new AAnYcst.MY3jR();
    public static int aXYSYCVY = 0;
    public static int eLbhX59K = 0;

    public static void aXYSYCVY(int i10, nxhfvpq.N1vNRFSd n1vNRFSd, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, boolean z10) {
        nxhfvpq.LNd998w lNd998w;
        nxhfvpq.LNd998w lNd998w2;
        nxhfvpq.LNd998w lNd998w3;
        nxhfvpq.LNd998w lNd998w4;
        if (n1vNRFSd.cn2fu()) {
            return;
        }
        boolean z11 = true;
        aXYSYCVY++;
        if (!(n1vNRFSd instanceof nxhfvpq.XbU7b) && n1vNRFSd.rCZ0V()) {
            int i11 = i10 + 1;
            if (eszJ2B0a(i11, n1vNRFSd)) {
                nxhfvpq.XbU7b.lLajV96G(i11, n1vNRFSd, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt16 = n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.LEFT);
        nxhfvpq.LNd998w lNd998wRJCQt17 = n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.RIGHT);
        int iIvfTYNl = lNd998wRJCQt16.ivfTYNl();
        int iIvfTYNl2 = lNd998wRJCQt17.ivfTYNl();
        if (lNd998wRJCQt16.zDWsfFRp() != null && lNd998wRJCQt16.uYRSwDm()) {
            for (nxhfvpq.LNd998w lNd998w5 : lNd998wRJCQt16.zDWsfFRp()) {
                nxhfvpq.N1vNRFSd n1vNRFSd2 = lNd998w5.zDWsfFRp;
                int i12 = i10 + 1;
                boolean zEszJ2B0a = eszJ2B0a(i12, n1vNRFSd2);
                if (n1vNRFSd2.rCZ0V() && zEszJ2B0a) {
                    nxhfvpq.XbU7b.lLajV96G(i12, n1vNRFSd2, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
                }
                boolean z12 = ((lNd998w5 == n1vNRFSd2.sVizei && (lNd998w4 = n1vNRFSd2.rrOpSI.osx7Pl0E) != null && lNd998w4.uYRSwDm()) || (lNd998w5 == n1vNRFSd2.rrOpSI && (lNd998w3 = n1vNRFSd2.sVizei.osx7Pl0E) != null && lNd998w3.uYRSwDm())) ? z11 : false;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = n1vNRFSd2.wtGiK9b();
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstWtGiK9b != aAnYcst || zEszJ2B0a) {
                    if (!n1vNRFSd2.rCZ0V()) {
                        nxhfvpq.LNd998w lNd998w6 = n1vNRFSd2.sVizei;
                        if (lNd998w5 == lNd998w6 && n1vNRFSd2.rrOpSI.osx7Pl0E == null) {
                            int iOsx7Pl0E = lNd998w6.osx7Pl0E() + iIvfTYNl;
                            n1vNRFSd2.bJd1xA(iOsx7Pl0E, n1vNRFSd2.akPTh9t() + iOsx7Pl0E);
                            aXYSYCVY(i12, n1vNRFSd2, interfaceC2225AAnYcst, z10);
                        } else {
                            nxhfvpq.LNd998w lNd998w7 = n1vNRFSd2.rrOpSI;
                            if (lNd998w5 == lNd998w7 && lNd998w6.osx7Pl0E == null) {
                                int iOsx7Pl0E2 = iIvfTYNl - lNd998w7.osx7Pl0E();
                                n1vNRFSd2.bJd1xA(iOsx7Pl0E2 - n1vNRFSd2.akPTh9t(), iOsx7Pl0E2);
                                aXYSYCVY(i12, n1vNRFSd2, interfaceC2225AAnYcst, z10);
                            } else if (z12 && !n1vNRFSd2.e13FQ6()) {
                                zDWsfFRp(i12, interfaceC2225AAnYcst, n1vNRFSd2, z10);
                            }
                        }
                    }
                } else if (n1vNRFSd2.wtGiK9b() == aAnYcst && n1vNRFSd2.eTQUrp >= 0 && n1vNRFSd2.mK94T >= 0 && ((n1vNRFSd2.wZvYQ() == 8 || (n1vNRFSd2.sMxPLer == 0 && n1vNRFSd2.c1pvtY() == 0.0f)) && !n1vNRFSd2.e13FQ6() && !n1vNRFSd2.iQPti() && z12 && !n1vNRFSd2.e13FQ6())) {
                    ivfTYNl(i12, n1vNRFSd, interfaceC2225AAnYcst, n1vNRFSd2, z10);
                }
                z11 = z11;
            }
        }
        boolean z13 = z11;
        if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
            return;
        }
        if (lNd998wRJCQt17.zDWsfFRp() != null && lNd998wRJCQt17.uYRSwDm()) {
            for (nxhfvpq.LNd998w lNd998w8 : lNd998wRJCQt17.zDWsfFRp()) {
                nxhfvpq.N1vNRFSd n1vNRFSd3 = lNd998w8.zDWsfFRp;
                int i13 = i10 + 1;
                boolean zEszJ2B0a2 = eszJ2B0a(i13, n1vNRFSd3);
                if (n1vNRFSd3.rCZ0V() && zEszJ2B0a2) {
                    nxhfvpq.XbU7b.lLajV96G(i13, n1vNRFSd3, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
                }
                boolean z14 = ((lNd998w8 == n1vNRFSd3.sVizei && (lNd998w2 = n1vNRFSd3.rrOpSI.osx7Pl0E) != null && lNd998w2.uYRSwDm()) || (lNd998w8 == n1vNRFSd3.rrOpSI && (lNd998w = n1vNRFSd3.sVizei.osx7Pl0E) != null && lNd998w.uYRSwDm())) ? z13 : false;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b2 = n1vNRFSd3.wtGiK9b();
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstWtGiK9b2 != aAnYcst2 || zEszJ2B0a2) {
                    if (!n1vNRFSd3.rCZ0V()) {
                        nxhfvpq.LNd998w lNd998w9 = n1vNRFSd3.sVizei;
                        if (lNd998w8 == lNd998w9 && n1vNRFSd3.rrOpSI.osx7Pl0E == null) {
                            int iOsx7Pl0E3 = lNd998w9.osx7Pl0E() + iIvfTYNl2;
                            n1vNRFSd3.bJd1xA(iOsx7Pl0E3, n1vNRFSd3.akPTh9t() + iOsx7Pl0E3);
                            aXYSYCVY(i13, n1vNRFSd3, interfaceC2225AAnYcst, z10);
                        } else {
                            nxhfvpq.LNd998w lNd998w10 = n1vNRFSd3.rrOpSI;
                            if (lNd998w8 == lNd998w10 && lNd998w9.osx7Pl0E == null) {
                                int iOsx7Pl0E4 = iIvfTYNl2 - lNd998w10.osx7Pl0E();
                                n1vNRFSd3.bJd1xA(iOsx7Pl0E4 - n1vNRFSd3.akPTh9t(), iOsx7Pl0E4);
                                aXYSYCVY(i13, n1vNRFSd3, interfaceC2225AAnYcst, z10);
                            } else if (z14 && !n1vNRFSd3.e13FQ6()) {
                                zDWsfFRp(i13, interfaceC2225AAnYcst, n1vNRFSd3, z10);
                            }
                        }
                    }
                } else if (n1vNRFSd3.wtGiK9b() == aAnYcst2 && n1vNRFSd3.eTQUrp >= 0 && n1vNRFSd3.mK94T >= 0 && (n1vNRFSd3.wZvYQ() == 8 || (n1vNRFSd3.sMxPLer == 0 && n1vNRFSd3.c1pvtY() == 0.0f))) {
                    if (!n1vNRFSd3.e13FQ6() && !n1vNRFSd3.iQPti() && z14 && !n1vNRFSd3.e13FQ6()) {
                        ivfTYNl(i13, n1vNRFSd, interfaceC2225AAnYcst, n1vNRFSd3, z10);
                    }
                }
            }
        }
        n1vNRFSd.asrpyB();
    }

    public static void dUI84(int i10, nxhfvpq.N1vNRFSd n1vNRFSd, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, nxhfvpq.N1vNRFSd n1vNRFSd2) {
        float fGOqrBax = n1vNRFSd2.gOqrBax();
        int iIvfTYNl = n1vNRFSd2.m7KrVcu.osx7Pl0E.ivfTYNl() + n1vNRFSd2.m7KrVcu.osx7Pl0E();
        int iIvfTYNl2 = n1vNRFSd2.hOK23P5.osx7Pl0E.ivfTYNl() - n1vNRFSd2.hOK23P5.osx7Pl0E();
        if (iIvfTYNl2 >= iIvfTYNl) {
            int iMK94T = n1vNRFSd2.mK94T();
            if (n1vNRFSd2.wZvYQ() != 8) {
                int i11 = n1vNRFSd2.c1pvtY;
                if (i11 == 2) {
                    iMK94T = (int) (fGOqrBax * 0.5f * (n1vNRFSd instanceof nxhfvpq.XbU7b ? n1vNRFSd.mK94T() : n1vNRFSd.ydGaB1bU().mK94T()));
                } else if (i11 == 0) {
                    iMK94T = iIvfTYNl2 - iIvfTYNl;
                }
                iMK94T = Math.max(n1vNRFSd2.wtGiK9b, iMK94T);
                int i12 = n1vNRFSd2.jdF33N;
                if (i12 > 0) {
                    iMK94T = Math.min(i12, iMK94T);
                }
            }
            int i13 = iIvfTYNl + ((int) ((fGOqrBax * ((iIvfTYNl2 - iIvfTYNl) - iMK94T)) + 0.5f));
            n1vNRFSd2.pwNLHN6(i13, iMK94T + i13);
            rjljd6i(i10 + 1, n1vNRFSd2, interfaceC2225AAnYcst);
        }
    }

    public static void eLbhX59K(int i10, nxhfvpq.MY3jR mY3jR, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, int i11, boolean z10) {
        if (mY3jR.iH2Sq1o7()) {
            if (i11 == 0) {
                aXYSYCVY(i10 + 1, mY3jR, interfaceC2225AAnYcst, z10);
            } else {
                rjljd6i(i10 + 1, mY3jR, interfaceC2225AAnYcst);
            }
        }
    }

    public static boolean eszJ2B0a(int i10, nxhfvpq.N1vNRFSd n1vNRFSd) {
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = n1vNRFSd.wtGiK9b();
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstJNLC3lHE = n1vNRFSd.jNLC3lHE();
        nxhfvpq.XbU7b xbU7b = n1vNRFSd.ydGaB1bU() != null ? (nxhfvpq.XbU7b) n1vNRFSd.ydGaB1bU() : null;
        if (xbU7b != null) {
            xbU7b.wtGiK9b();
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        }
        if (xbU7b != null) {
            xbU7b.jNLC3lHE();
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        }
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst5 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        boolean z10 = aAnYcstWtGiK9b == aAnYcst5 || n1vNRFSd.pGHyP() || aAnYcstWtGiK9b == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT || (aAnYcstWtGiK9b == (aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) && n1vNRFSd.sMxPLer == 0 && n1vNRFSd.baBvqf == 0.0f && n1vNRFSd.pXVfQS(0)) || (aAnYcstWtGiK9b == aAnYcst2 && n1vNRFSd.sMxPLer == 1 && n1vNRFSd.oFBLnx7(0, n1vNRFSd.akPTh9t()));
        boolean z11 = aAnYcstJNLC3lHE == aAnYcst5 || n1vNRFSd.zgyCN88q() || aAnYcstJNLC3lHE == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT || (aAnYcstJNLC3lHE == (aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) && n1vNRFSd.c1pvtY == 0 && n1vNRFSd.baBvqf == 0.0f && n1vNRFSd.pXVfQS(1)) || (aAnYcstJNLC3lHE == aAnYcst && n1vNRFSd.c1pvtY == 1 && n1vNRFSd.oFBLnx7(1, n1vNRFSd.mK94T()));
        if (n1vNRFSd.baBvqf <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    public static void ivfTYNl(int i10, nxhfvpq.N1vNRFSd n1vNRFSd, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, nxhfvpq.N1vNRFSd n1vNRFSd2, boolean z10) {
        float fETQUrp = n1vNRFSd2.eTQUrp();
        int iIvfTYNl = n1vNRFSd2.sVizei.osx7Pl0E.ivfTYNl() + n1vNRFSd2.sVizei.osx7Pl0E();
        int iIvfTYNl2 = n1vNRFSd2.rrOpSI.osx7Pl0E.ivfTYNl() - n1vNRFSd2.rrOpSI.osx7Pl0E();
        if (iIvfTYNl2 >= iIvfTYNl) {
            int iAkPTh9t = n1vNRFSd2.akPTh9t();
            if (n1vNRFSd2.wZvYQ() != 8) {
                int i11 = n1vNRFSd2.sMxPLer;
                if (i11 == 2) {
                    iAkPTh9t = (int) (n1vNRFSd2.eTQUrp() * 0.5f * (n1vNRFSd instanceof nxhfvpq.XbU7b ? n1vNRFSd.akPTh9t() : n1vNRFSd.ydGaB1bU().akPTh9t()));
                } else if (i11 == 0) {
                    iAkPTh9t = iIvfTYNl2 - iIvfTYNl;
                }
                iAkPTh9t = Math.max(n1vNRFSd2.mK94T, iAkPTh9t);
                int i12 = n1vNRFSd2.eTQUrp;
                if (i12 > 0) {
                    iAkPTh9t = Math.min(i12, iAkPTh9t);
                }
            }
            int i13 = iIvfTYNl + ((int) ((fETQUrp * ((iIvfTYNl2 - iIvfTYNl) - iAkPTh9t)) + 0.5f));
            n1vNRFSd2.bJd1xA(i13, iAkPTh9t + i13);
            aXYSYCVY(i10 + 1, n1vNRFSd2, interfaceC2225AAnYcst, z10);
        }
    }

    public static void oZ7qYn(nxhfvpq.XbU7b xbU7b, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst) {
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = xbU7b.wtGiK9b();
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstJNLC3lHE = xbU7b.jNLC3lHE();
        aXYSYCVY = 0;
        eLbhX59K = 0;
        xbU7b.sgCXktTD();
        ArrayList arrayListOwktvLvb = xbU7b.owktvLvb();
        int size = arrayListOwktvLvb.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i10)).sgCXktTD();
        }
        boolean zFxjjp3L = xbU7b.fxjjp3L();
        if (aAnYcstWtGiK9b == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
            xbU7b.bJd1xA(0, xbU7b.akPTh9t());
        } else {
            xbU7b.oZuW0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i11);
            if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
                nxhfvpq.GU39Hcg gU39Hcg = (nxhfvpq.GU39Hcg) n1vNRFSd;
                if (gU39Hcg.jAMNa31d() == 1) {
                    if (gU39Hcg.iH2Sq1o7() != -1) {
                        gU39Hcg.vBYu1(gU39Hcg.iH2Sq1o7());
                    } else if (gU39Hcg.hykDcAq() != -1 && xbU7b.pGHyP()) {
                        gU39Hcg.vBYu1(xbU7b.akPTh9t() - gU39Hcg.hykDcAq());
                    } else if (xbU7b.pGHyP()) {
                        gU39Hcg.vBYu1((int) ((gU39Hcg.ksKCnVS() * xbU7b.akPTh9t()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((n1vNRFSd instanceof nxhfvpq.MY3jR) && ((nxhfvpq.MY3jR) n1vNRFSd).hdY4U1I() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                nxhfvpq.N1vNRFSd n1vNRFSd2 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i12);
                if (n1vNRFSd2 instanceof nxhfvpq.GU39Hcg) {
                    nxhfvpq.GU39Hcg gU39Hcg2 = (nxhfvpq.GU39Hcg) n1vNRFSd2;
                    if (gU39Hcg2.jAMNa31d() == 1) {
                        aXYSYCVY(0, gU39Hcg2, interfaceC2225AAnYcst, zFxjjp3L);
                    }
                }
            }
        }
        aXYSYCVY(0, xbU7b, interfaceC2225AAnYcst, zFxjjp3L);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                nxhfvpq.N1vNRFSd n1vNRFSd3 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i13);
                if (n1vNRFSd3 instanceof nxhfvpq.MY3jR) {
                    nxhfvpq.MY3jR mY3jR = (nxhfvpq.MY3jR) n1vNRFSd3;
                    if (mY3jR.hdY4U1I() == 0) {
                        eLbhX59K(0, mY3jR, interfaceC2225AAnYcst, 0, zFxjjp3L);
                    }
                }
            }
        }
        if (aAnYcstJNLC3lHE == nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
            xbU7b.pwNLHN6(0, xbU7b.mK94T());
        } else {
            xbU7b.rD35B(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            nxhfvpq.N1vNRFSd n1vNRFSd4 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i14);
            if (n1vNRFSd4 instanceof nxhfvpq.GU39Hcg) {
                nxhfvpq.GU39Hcg gU39Hcg3 = (nxhfvpq.GU39Hcg) n1vNRFSd4;
                if (gU39Hcg3.jAMNa31d() == 0) {
                    if (gU39Hcg3.iH2Sq1o7() != -1) {
                        gU39Hcg3.vBYu1(gU39Hcg3.iH2Sq1o7());
                    } else if (gU39Hcg3.hykDcAq() != -1 && xbU7b.zgyCN88q()) {
                        gU39Hcg3.vBYu1(xbU7b.mK94T() - gU39Hcg3.hykDcAq());
                    } else if (xbU7b.zgyCN88q()) {
                        gU39Hcg3.vBYu1((int) ((gU39Hcg3.ksKCnVS() * xbU7b.mK94T()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((n1vNRFSd4 instanceof nxhfvpq.MY3jR) && ((nxhfvpq.MY3jR) n1vNRFSd4).hdY4U1I() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                nxhfvpq.N1vNRFSd n1vNRFSd5 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i15);
                if (n1vNRFSd5 instanceof nxhfvpq.GU39Hcg) {
                    nxhfvpq.GU39Hcg gU39Hcg4 = (nxhfvpq.GU39Hcg) n1vNRFSd5;
                    if (gU39Hcg4.jAMNa31d() == 0) {
                        rjljd6i(1, gU39Hcg4, interfaceC2225AAnYcst);
                    }
                }
            }
        }
        rjljd6i(0, xbU7b, interfaceC2225AAnYcst);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                nxhfvpq.N1vNRFSd n1vNRFSd6 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i16);
                if (n1vNRFSd6 instanceof nxhfvpq.MY3jR) {
                    nxhfvpq.MY3jR mY3jR2 = (nxhfvpq.MY3jR) n1vNRFSd6;
                    if (mY3jR2.hdY4U1I() == 1) {
                        eLbhX59K(0, mY3jR2, interfaceC2225AAnYcst, 1, zFxjjp3L);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            nxhfvpq.N1vNRFSd n1vNRFSd7 = (nxhfvpq.N1vNRFSd) arrayListOwktvLvb.get(i17);
            if (n1vNRFSd7.rCZ0V() && eszJ2B0a(0, n1vNRFSd7)) {
                nxhfvpq.XbU7b.lLajV96G(0, n1vNRFSd7, interfaceC2225AAnYcst, eszJ2B0a, AAnYcst.MY3jR.qLLw0g);
                if (!(n1vNRFSd7 instanceof nxhfvpq.GU39Hcg)) {
                    aXYSYCVY(0, n1vNRFSd7, interfaceC2225AAnYcst, zFxjjp3L);
                    rjljd6i(0, n1vNRFSd7, interfaceC2225AAnYcst);
                } else if (((nxhfvpq.GU39Hcg) n1vNRFSd7).jAMNa31d() == 0) {
                    rjljd6i(0, n1vNRFSd7, interfaceC2225AAnYcst);
                } else {
                    aXYSYCVY(0, n1vNRFSd7, interfaceC2225AAnYcst, zFxjjp3L);
                }
            }
        }
    }

    public static void osx7Pl0E(int i10, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, nxhfvpq.N1vNRFSd n1vNRFSd) {
        float fGOqrBax = n1vNRFSd.gOqrBax();
        int iIvfTYNl = n1vNRFSd.m7KrVcu.osx7Pl0E.ivfTYNl();
        int iIvfTYNl2 = n1vNRFSd.hOK23P5.osx7Pl0E.ivfTYNl();
        int iOsx7Pl0E = n1vNRFSd.m7KrVcu.osx7Pl0E() + iIvfTYNl;
        int iOsx7Pl0E2 = iIvfTYNl2 - n1vNRFSd.hOK23P5.osx7Pl0E();
        if (iIvfTYNl == iIvfTYNl2) {
            fGOqrBax = 0.5f;
        } else {
            iIvfTYNl = iOsx7Pl0E;
            iIvfTYNl2 = iOsx7Pl0E2;
        }
        int iMK94T = n1vNRFSd.mK94T();
        int i11 = (iIvfTYNl2 - iIvfTYNl) - iMK94T;
        if (iIvfTYNl > iIvfTYNl2) {
            i11 = (iIvfTYNl - iIvfTYNl2) - iMK94T;
        }
        int i12 = (int) (i11 > 0 ? (fGOqrBax * i11) + 0.5f : fGOqrBax * i11);
        int i13 = iIvfTYNl + i12;
        int i14 = i13 + iMK94T;
        if (iIvfTYNl > iIvfTYNl2) {
            i13 = iIvfTYNl - i12;
            i14 = i13 - iMK94T;
        }
        n1vNRFSd.pwNLHN6(i13, i14);
        rjljd6i(i10 + 1, n1vNRFSd, interfaceC2225AAnYcst);
    }

    public static void rjljd6i(int i10, nxhfvpq.N1vNRFSd n1vNRFSd, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst) {
        nxhfvpq.LNd998w lNd998w;
        nxhfvpq.LNd998w lNd998w2;
        nxhfvpq.LNd998w lNd998w3;
        nxhfvpq.LNd998w lNd998w4;
        if (n1vNRFSd.ax4dV()) {
            return;
        }
        boolean z10 = true;
        eLbhX59K++;
        if (!(n1vNRFSd instanceof nxhfvpq.XbU7b) && n1vNRFSd.rCZ0V()) {
            int i11 = i10 + 1;
            if (eszJ2B0a(i11, n1vNRFSd)) {
                nxhfvpq.XbU7b.lLajV96G(i11, n1vNRFSd, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt16 = n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.TOP);
        nxhfvpq.LNd998w lNd998wRJCQt17 = n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM);
        int iIvfTYNl = lNd998wRJCQt16.ivfTYNl();
        int iIvfTYNl2 = lNd998wRJCQt17.ivfTYNl();
        if (lNd998wRJCQt16.zDWsfFRp() != null && lNd998wRJCQt16.uYRSwDm()) {
            for (nxhfvpq.LNd998w lNd998w5 : lNd998wRJCQt16.zDWsfFRp()) {
                nxhfvpq.N1vNRFSd n1vNRFSd2 = lNd998w5.zDWsfFRp;
                int i12 = i10 + 1;
                boolean zEszJ2B0a = eszJ2B0a(i12, n1vNRFSd2);
                if (n1vNRFSd2.rCZ0V() && zEszJ2B0a) {
                    nxhfvpq.XbU7b.lLajV96G(i12, n1vNRFSd2, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
                }
                boolean z11 = ((lNd998w5 == n1vNRFSd2.m7KrVcu && (lNd998w4 = n1vNRFSd2.hOK23P5.osx7Pl0E) != null && lNd998w4.uYRSwDm()) || (lNd998w5 == n1vNRFSd2.hOK23P5 && (lNd998w3 = n1vNRFSd2.m7KrVcu.osx7Pl0E) != null && lNd998w3.uYRSwDm())) ? z10 : false;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstJNLC3lHE = n1vNRFSd2.jNLC3lHE();
                boolean z12 = z10;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstJNLC3lHE != aAnYcst || zEszJ2B0a) {
                    if (!n1vNRFSd2.rCZ0V()) {
                        nxhfvpq.LNd998w lNd998w6 = n1vNRFSd2.m7KrVcu;
                        if (lNd998w5 == lNd998w6 && n1vNRFSd2.hOK23P5.osx7Pl0E == null) {
                            int iOsx7Pl0E = lNd998w6.osx7Pl0E() + iIvfTYNl;
                            n1vNRFSd2.pwNLHN6(iOsx7Pl0E, n1vNRFSd2.mK94T() + iOsx7Pl0E);
                            rjljd6i(i12, n1vNRFSd2, interfaceC2225AAnYcst);
                        } else {
                            nxhfvpq.LNd998w lNd998w7 = n1vNRFSd2.hOK23P5;
                            if (lNd998w5 == lNd998w7 && lNd998w6.osx7Pl0E == null) {
                                int iOsx7Pl0E2 = iIvfTYNl - lNd998w7.osx7Pl0E();
                                n1vNRFSd2.pwNLHN6(iOsx7Pl0E2 - n1vNRFSd2.mK94T(), iOsx7Pl0E2);
                                rjljd6i(i12, n1vNRFSd2, interfaceC2225AAnYcst);
                            } else if (z11 && !n1vNRFSd2.yRhi0ouT()) {
                                osx7Pl0E(i12, interfaceC2225AAnYcst, n1vNRFSd2);
                            }
                        }
                    }
                } else if (n1vNRFSd2.jNLC3lHE() == aAnYcst && n1vNRFSd2.jdF33N >= 0 && n1vNRFSd2.wtGiK9b >= 0 && ((n1vNRFSd2.wZvYQ() == 8 || (n1vNRFSd2.c1pvtY == 0 && n1vNRFSd2.c1pvtY() == 0.0f)) && !n1vNRFSd2.yRhi0ouT() && !n1vNRFSd2.iQPti() && z11 && !n1vNRFSd2.yRhi0ouT())) {
                    dUI84(i12, n1vNRFSd, interfaceC2225AAnYcst, n1vNRFSd2);
                }
                z10 = z12;
            }
        }
        boolean z13 = z10;
        if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
            return;
        }
        if (lNd998wRJCQt17.zDWsfFRp() != null && lNd998wRJCQt17.uYRSwDm()) {
            for (nxhfvpq.LNd998w lNd998w8 : lNd998wRJCQt17.zDWsfFRp()) {
                nxhfvpq.N1vNRFSd n1vNRFSd3 = lNd998w8.zDWsfFRp;
                int i13 = i10 + 1;
                boolean zEszJ2B0a2 = eszJ2B0a(i13, n1vNRFSd3);
                if (n1vNRFSd3.rCZ0V() && zEszJ2B0a2) {
                    nxhfvpq.XbU7b.lLajV96G(i13, n1vNRFSd3, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
                }
                boolean z14 = ((lNd998w8 == n1vNRFSd3.m7KrVcu && (lNd998w2 = n1vNRFSd3.hOK23P5.osx7Pl0E) != null && lNd998w2.uYRSwDm()) || (lNd998w8 == n1vNRFSd3.hOK23P5 && (lNd998w = n1vNRFSd3.m7KrVcu.osx7Pl0E) != null && lNd998w.uYRSwDm())) ? z13 : false;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstJNLC3lHE2 = n1vNRFSd3.jNLC3lHE();
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcstJNLC3lHE2 != aAnYcst2 || zEszJ2B0a2) {
                    if (!n1vNRFSd3.rCZ0V()) {
                        nxhfvpq.LNd998w lNd998w9 = n1vNRFSd3.m7KrVcu;
                        if (lNd998w8 == lNd998w9 && n1vNRFSd3.hOK23P5.osx7Pl0E == null) {
                            int iOsx7Pl0E3 = lNd998w9.osx7Pl0E() + iIvfTYNl2;
                            n1vNRFSd3.pwNLHN6(iOsx7Pl0E3, n1vNRFSd3.mK94T() + iOsx7Pl0E3);
                            rjljd6i(i13, n1vNRFSd3, interfaceC2225AAnYcst);
                        } else {
                            nxhfvpq.LNd998w lNd998w10 = n1vNRFSd3.hOK23P5;
                            if (lNd998w8 == lNd998w10 && lNd998w9.osx7Pl0E == null) {
                                int iOsx7Pl0E4 = iIvfTYNl2 - lNd998w10.osx7Pl0E();
                                n1vNRFSd3.pwNLHN6(iOsx7Pl0E4 - n1vNRFSd3.mK94T(), iOsx7Pl0E4);
                                rjljd6i(i13, n1vNRFSd3, interfaceC2225AAnYcst);
                            } else if (z14 && !n1vNRFSd3.yRhi0ouT()) {
                                osx7Pl0E(i13, interfaceC2225AAnYcst, n1vNRFSd3);
                            }
                        }
                    }
                } else if (n1vNRFSd3.jNLC3lHE() == aAnYcst2 && n1vNRFSd3.jdF33N >= 0 && n1vNRFSd3.wtGiK9b >= 0 && (n1vNRFSd3.wZvYQ() == 8 || (n1vNRFSd3.c1pvtY == 0 && n1vNRFSd3.c1pvtY() == 0.0f))) {
                    if (!n1vNRFSd3.yRhi0ouT() && !n1vNRFSd3.iQPti() && z14 && !n1vNRFSd3.yRhi0ouT()) {
                        dUI84(i13, n1vNRFSd, interfaceC2225AAnYcst, n1vNRFSd3);
                    }
                }
            }
        }
        nxhfvpq.LNd998w lNd998wRJCQt18 = n1vNRFSd.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BASELINE);
        if (lNd998wRJCQt18.zDWsfFRp() != null && lNd998wRJCQt18.uYRSwDm()) {
            int iIvfTYNl3 = lNd998wRJCQt18.ivfTYNl();
            for (nxhfvpq.LNd998w lNd998w11 : lNd998wRJCQt18.zDWsfFRp()) {
                nxhfvpq.N1vNRFSd n1vNRFSd4 = lNd998w11.zDWsfFRp;
                int i14 = i10 + 1;
                boolean zEszJ2B0a3 = eszJ2B0a(i14, n1vNRFSd4);
                if (n1vNRFSd4.rCZ0V() && zEszJ2B0a3) {
                    nxhfvpq.XbU7b.lLajV96G(i14, n1vNRFSd4, interfaceC2225AAnYcst, new AAnYcst.MY3jR(), AAnYcst.MY3jR.qLLw0g);
                }
                if (n1vNRFSd4.jNLC3lHE() != nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT || zEszJ2B0a3) {
                    if (!n1vNRFSd4.rCZ0V() && lNd998w11 == n1vNRFSd4.yiLiUsMh) {
                        n1vNRFSd4.cSo0B(lNd998w11.osx7Pl0E() + iIvfTYNl3);
                        rjljd6i(i14, n1vNRFSd4, interfaceC2225AAnYcst);
                    }
                }
            }
        }
        n1vNRFSd.k1RnCK1W();
    }

    public static void zDWsfFRp(int i10, AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst, nxhfvpq.N1vNRFSd n1vNRFSd, boolean z10) {
        float fETQUrp = n1vNRFSd.eTQUrp();
        int iIvfTYNl = n1vNRFSd.sVizei.osx7Pl0E.ivfTYNl();
        int iIvfTYNl2 = n1vNRFSd.rrOpSI.osx7Pl0E.ivfTYNl();
        int iOsx7Pl0E = n1vNRFSd.sVizei.osx7Pl0E() + iIvfTYNl;
        int iOsx7Pl0E2 = iIvfTYNl2 - n1vNRFSd.rrOpSI.osx7Pl0E();
        if (iIvfTYNl == iIvfTYNl2) {
            fETQUrp = 0.5f;
        } else {
            iIvfTYNl = iOsx7Pl0E;
            iIvfTYNl2 = iOsx7Pl0E2;
        }
        int iAkPTh9t = n1vNRFSd.akPTh9t();
        int i11 = (iIvfTYNl2 - iIvfTYNl) - iAkPTh9t;
        if (iIvfTYNl > iIvfTYNl2) {
            i11 = (iIvfTYNl - iIvfTYNl2) - iAkPTh9t;
        }
        int i12 = ((int) (i11 > 0 ? (fETQUrp * i11) + 0.5f : fETQUrp * i11)) + iIvfTYNl;
        int i13 = i12 + iAkPTh9t;
        if (iIvfTYNl > iIvfTYNl2) {
            i13 = i12 - iAkPTh9t;
        }
        n1vNRFSd.bJd1xA(i12, i13);
        aXYSYCVY(i10 + 1, n1vNRFSd, interfaceC2225AAnYcst, z10);
    }
}
