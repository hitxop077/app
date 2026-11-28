package rygu31;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public nxhfvpq.XbU7b eszJ2B0a;
    public nxhfvpq.XbU7b zDWsfFRp;
    public boolean aXYSYCVY = true;
    public boolean eLbhX59K = true;
    public ArrayList ivfTYNl = new ArrayList();
    public ArrayList osx7Pl0E = new ArrayList();
    public AAnYcst.InterfaceC2225AAnYcst dUI84 = null;
    public AAnYcst.MY3jR oZ7qYn = new AAnYcst.MY3jR();
    public ArrayList rjljd6i = new ArrayList();

    public N1vNRFSd(nxhfvpq.XbU7b xbU7b) {
        this.eszJ2B0a = xbU7b;
        this.zDWsfFRp = xbU7b;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final boolean aXYSYCVY(nxhfvpq.XbU7b xbU7b) {
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst;
        int i10;
        char c10;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst5;
        for (nxhfvpq.N1vNRFSd n1vNRFSd : xbU7b.rxiMtKDl) {
            nxhfvpq.N1vNRFSd.AAnYcst[] aAnYcstArr = n1vNRFSd.oqgjooY;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst6 = aAnYcstArr[0];
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst7 = aAnYcstArr[1];
            if (n1vNRFSd.wZvYQ() == 8) {
                n1vNRFSd.eszJ2B0a = true;
            } else {
                if (n1vNRFSd.nyeBEo < 1.0f && aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    n1vNRFSd.sMxPLer = 2;
                }
                if (n1vNRFSd.gA0EO < 1.0f && aAnYcst7 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                    n1vNRFSd.c1pvtY = 2;
                }
                if (n1vNRFSd.c1pvtY() > 0.0f) {
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst8 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                    if (aAnYcst6 == aAnYcst8 && (aAnYcst7 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT || aAnYcst7 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED)) {
                        n1vNRFSd.sMxPLer = 3;
                    } else if (aAnYcst7 == aAnYcst8 && (aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT || aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED)) {
                        n1vNRFSd.c1pvtY = 3;
                    } else if (aAnYcst6 == aAnYcst8 && aAnYcst7 == aAnYcst8) {
                        if (n1vNRFSd.sMxPLer == 0) {
                            n1vNRFSd.sMxPLer = 3;
                        }
                        if (n1vNRFSd.c1pvtY == 0) {
                            n1vNRFSd.c1pvtY = 3;
                        }
                    }
                }
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst9 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                if (aAnYcst6 == aAnYcst9 && n1vNRFSd.sMxPLer == 1 && (n1vNRFSd.sVizei.osx7Pl0E == null || n1vNRFSd.rrOpSI.osx7Pl0E == null)) {
                    aAnYcst6 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                }
                if (aAnYcst7 == aAnYcst9 && n1vNRFSd.c1pvtY == 1 && (n1vNRFSd.m7KrVcu.osx7Pl0E == null || n1vNRFSd.hOK23P5.osx7Pl0E == null)) {
                    aAnYcst7 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                }
                Bv3FS bv3FS = n1vNRFSd.ivfTYNl;
                bv3FS.zDWsfFRp = aAnYcst6;
                int i11 = n1vNRFSd.sMxPLer;
                bv3FS.eszJ2B0a = i11;
                SFMiYa sFMiYa = n1vNRFSd.osx7Pl0E;
                sFMiYa.zDWsfFRp = aAnYcst7;
                int i12 = n1vNRFSd.c1pvtY;
                sFMiYa.eszJ2B0a = i12;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst10 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT;
                if ((aAnYcst6 == aAnYcst10 || aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) && (aAnYcst7 == aAnYcst10 || aAnYcst7 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || aAnYcst7 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT)) {
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst11 = aAnYcst7;
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst12 = aAnYcst6;
                    int iAkPTh9t = n1vNRFSd.akPTh9t();
                    if (aAnYcst12 == aAnYcst10) {
                        iAkPTh9t = (xbU7b.akPTh9t() - n1vNRFSd.sVizei.dUI84) - n1vNRFSd.rrOpSI.dUI84;
                        aAnYcst12 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                    }
                    int i13 = iAkPTh9t;
                    int iMK94T = n1vNRFSd.mK94T();
                    if (aAnYcst11 == aAnYcst10) {
                        iMK94T = (xbU7b.mK94T() - n1vNRFSd.m7KrVcu.dUI84) - n1vNRFSd.hOK23P5.dUI84;
                        aAnYcst11 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                    }
                    q1ORKN(n1vNRFSd, aAnYcst12, i13, aAnYcst11, iMK94T);
                    n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                    n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                    n1vNRFSd.eszJ2B0a = true;
                } else {
                    if (aAnYcst6 == aAnYcst9) {
                        aAnYcst2 = aAnYcst9;
                        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst13 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                        c10 = 0;
                        if (aAnYcst7 != aAnYcst13 && aAnYcst7 != nxhfvpq.N1vNRFSd.AAnYcst.FIXED) {
                            aAnYcst = aAnYcst7;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (aAnYcst7 == aAnYcst13) {
                                q1ORKN(n1vNRFSd, aAnYcst13, 0, aAnYcst13, 0);
                            }
                            int iMK94T2 = n1vNRFSd.mK94T();
                            int i14 = (int) ((iMK94T2 * n1vNRFSd.baBvqf) + 0.5f);
                            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst14 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                            q1ORKN(n1vNRFSd, aAnYcst14, i14, aAnYcst14, iMK94T2);
                            n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                            n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                            n1vNRFSd.eszJ2B0a = true;
                        } else if (i11 == 1) {
                            q1ORKN(n1vNRFSd, aAnYcst13, 0, aAnYcst7, 0);
                            n1vNRFSd.ivfTYNl.ivfTYNl.uTIfLNK0 = n1vNRFSd.akPTh9t();
                        } else {
                            aAnYcst = aAnYcst7;
                            i10 = 3;
                            if (i11 == 2) {
                                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst15 = xbU7b.oqgjooY[0];
                                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst16 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                                if (aAnYcst15 == aAnYcst16 || aAnYcst15 == aAnYcst10) {
                                    q1ORKN(n1vNRFSd, aAnYcst16, (int) ((n1vNRFSd.nyeBEo * xbU7b.akPTh9t()) + 0.5f), aAnYcst, n1vNRFSd.mK94T());
                                    n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                    n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                    n1vNRFSd.eszJ2B0a = true;
                                }
                            } else {
                                nxhfvpq.LNd998w[] lNd998wArr = n1vNRFSd.kOOHmYh;
                                if (lNd998wArr[0].osx7Pl0E == null || lNd998wArr[1].osx7Pl0E == null) {
                                    q1ORKN(n1vNRFSd, aAnYcst13, 0, aAnYcst, 0);
                                    n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                    n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                    n1vNRFSd.eszJ2B0a = true;
                                } else if (aAnYcst == aAnYcst2 || !(aAnYcst6 == (aAnYcst4 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) || aAnYcst6 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED)) {
                                    aAnYcst3 = aAnYcst6;
                                    if (aAnYcst3 != aAnYcst2 && aAnYcst == aAnYcst2) {
                                        if (i11 == 1 || i12 == 1) {
                                            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst17 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                                            q1ORKN(n1vNRFSd, aAnYcst17, 0, aAnYcst17, 0);
                                            n1vNRFSd.ivfTYNl.ivfTYNl.uTIfLNK0 = n1vNRFSd.akPTh9t();
                                            n1vNRFSd.osx7Pl0E.ivfTYNl.uTIfLNK0 = n1vNRFSd.mK94T();
                                        } else if (i12 == 2 && i11 == 2) {
                                            nxhfvpq.N1vNRFSd.AAnYcst[] aAnYcstArr2 = xbU7b.oqgjooY;
                                            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst18 = aAnYcstArr2[c10];
                                            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst19 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                                            if (aAnYcst18 == aAnYcst19 && aAnYcstArr2[1] == aAnYcst19) {
                                                q1ORKN(n1vNRFSd, aAnYcst19, (int) ((n1vNRFSd.nyeBEo * xbU7b.akPTh9t()) + 0.5f), aAnYcst19, (int) ((n1vNRFSd.gA0EO * xbU7b.mK94T()) + 0.5f));
                                                n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                                n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                                n1vNRFSd.eszJ2B0a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (aAnYcst6 == aAnYcst4) {
                                        q1ORKN(n1vNRFSd, aAnYcst4, 0, aAnYcst4, 0);
                                    }
                                    int iAkPTh9t2 = n1vNRFSd.akPTh9t();
                                    float f10 = n1vNRFSd.baBvqf;
                                    if (n1vNRFSd.eImdmIyv() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst20 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                                    q1ORKN(n1vNRFSd, aAnYcst20, iAkPTh9t2, aAnYcst20, (int) ((iAkPTh9t2 * f10) + 0.5f));
                                    n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                    n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                    n1vNRFSd.eszJ2B0a = true;
                                } else if (i12 == 1) {
                                    q1ORKN(n1vNRFSd, aAnYcst6, 0, aAnYcst4, 0);
                                    n1vNRFSd.osx7Pl0E.ivfTYNl.uTIfLNK0 = n1vNRFSd.mK94T();
                                } else {
                                    aAnYcst3 = aAnYcst6;
                                    if (i12 == 2) {
                                        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst21 = xbU7b.oqgjooY[1];
                                        aAnYcst5 = aAnYcst;
                                        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst22 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                                        if (aAnYcst21 == aAnYcst22 || aAnYcst21 == aAnYcst10) {
                                            q1ORKN(n1vNRFSd, aAnYcst3, n1vNRFSd.akPTh9t(), aAnYcst22, (int) ((n1vNRFSd.gA0EO * xbU7b.mK94T()) + 0.5f));
                                            n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                            n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                            n1vNRFSd.eszJ2B0a = true;
                                        } else {
                                            aAnYcst = aAnYcst5;
                                            if (aAnYcst3 != aAnYcst2) {
                                            }
                                        }
                                    } else {
                                        aAnYcst5 = aAnYcst;
                                        nxhfvpq.LNd998w[] lNd998wArr2 = n1vNRFSd.kOOHmYh;
                                        if (lNd998wArr2[2].osx7Pl0E == null || lNd998wArr2[i10].osx7Pl0E == null) {
                                            q1ORKN(n1vNRFSd, aAnYcst4, 0, aAnYcst5, 0);
                                            n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                                            n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                                            n1vNRFSd.eszJ2B0a = true;
                                        } else {
                                            aAnYcst = aAnYcst5;
                                            if (aAnYcst3 != aAnYcst2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        aAnYcst = aAnYcst7;
                        i10 = 3;
                        c10 = 0;
                        aAnYcst2 = aAnYcst9;
                    }
                    if (aAnYcst == aAnYcst2) {
                    }
                    aAnYcst3 = aAnYcst6;
                    if (aAnYcst3 != aAnYcst2) {
                    }
                }
            }
        }
        return false;
    }

    public boolean dUI84(boolean z10) {
        if (this.aXYSYCVY) {
            for (nxhfvpq.N1vNRFSd n1vNRFSd : this.eszJ2B0a.rxiMtKDl) {
                n1vNRFSd.mTWLV();
                n1vNRFSd.eszJ2B0a = false;
                Bv3FS bv3FS = n1vNRFSd.ivfTYNl;
                bv3FS.ivfTYNl.zPJpxWz = false;
                bv3FS.dUI84 = false;
                bv3FS.jAM6dcNA();
                SFMiYa sFMiYa = n1vNRFSd.osx7Pl0E;
                sFMiYa.ivfTYNl.zPJpxWz = false;
                sFMiYa.dUI84 = false;
                sFMiYa.rJCQt16();
            }
            this.eszJ2B0a.mTWLV();
            nxhfvpq.XbU7b xbU7b = this.eszJ2B0a;
            xbU7b.eszJ2B0a = false;
            Bv3FS bv3FS2 = xbU7b.ivfTYNl;
            bv3FS2.ivfTYNl.zPJpxWz = false;
            bv3FS2.dUI84 = false;
            bv3FS2.jAM6dcNA();
            SFMiYa sFMiYa2 = this.eszJ2B0a.osx7Pl0E;
            sFMiYa2.ivfTYNl.zPJpxWz = false;
            sFMiYa2.dUI84 = false;
            sFMiYa2.rJCQt16();
            eLbhX59K();
        }
        if (aXYSYCVY(this.zDWsfFRp)) {
            return false;
        }
        this.eszJ2B0a.qTUhfZ(0);
        this.eszJ2B0a.eS7gMnr(0);
        this.eszJ2B0a.ivfTYNl.oZ7qYn.zDWsfFRp(0);
        this.eszJ2B0a.osx7Pl0E.oZ7qYn.zDWsfFRp(0);
        return true;
    }

    public void eLbhX59K() {
        zDWsfFRp(this.ivfTYNl);
        this.rjljd6i.clear();
        VVpVRy.oZ7qYn = 0;
        rjljd6i(this.eszJ2B0a.ivfTYNl, 0, this.rjljd6i);
        rjljd6i(this.eszJ2B0a.osx7Pl0E, 1, this.rjljd6i);
        this.aXYSYCVY = false;
    }

    public final void eszJ2B0a(XbU7b xbU7b, int i10, int i11, XbU7b xbU7b2, ArrayList arrayList, VVpVRy vVpVRy) {
        int i12;
        XbU7b xbU7b3;
        ArrayList arrayList2;
        VI3TfJlk vI3TfJlk = xbU7b.zDWsfFRp;
        if (vI3TfJlk.eLbhX59K == null) {
            nxhfvpq.XbU7b xbU7b4 = this.eszJ2B0a;
            if (vI3TfJlk == xbU7b4.ivfTYNl || vI3TfJlk == xbU7b4.osx7Pl0E) {
                return;
            }
            if (vVpVRy == null) {
                vVpVRy = new VVpVRy(vI3TfJlk, i11);
                arrayList.add(vVpVRy);
            }
            VVpVRy vVpVRy2 = vVpVRy;
            vI3TfJlk.eLbhX59K = vVpVRy2;
            vVpVRy2.eszJ2B0a(vI3TfJlk);
            for (LNd998w lNd998w : vI3TfJlk.oZ7qYn.qLLw0g) {
                if (lNd998w instanceof XbU7b) {
                    i12 = i10;
                    xbU7b3 = xbU7b2;
                    arrayList2 = arrayList;
                    eszJ2B0a((XbU7b) lNd998w, i12, 0, xbU7b3, arrayList2, vVpVRy2);
                } else {
                    i12 = i10;
                    xbU7b3 = xbU7b2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                xbU7b2 = xbU7b3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            XbU7b xbU7b5 = xbU7b2;
            ArrayList arrayList3 = arrayList;
            for (LNd998w lNd998w2 : vI3TfJlk.rjljd6i.qLLw0g) {
                if (lNd998w2 instanceof XbU7b) {
                    eszJ2B0a((XbU7b) lNd998w2, i13, 1, xbU7b5, arrayList3, vVpVRy2);
                }
            }
            if (i13 == 1 && (vI3TfJlk instanceof SFMiYa)) {
                for (LNd998w lNd998w3 : ((SFMiYa) vI3TfJlk).qLLw0g.qLLw0g) {
                    if (lNd998w3 instanceof XbU7b) {
                        eszJ2B0a((XbU7b) lNd998w3, i13, 2, xbU7b5, arrayList3, vVpVRy2);
                    }
                }
            }
            for (XbU7b xbU7b6 : vI3TfJlk.oZ7qYn.q1ORKN) {
                if (xbU7b6 == xbU7b5) {
                    vVpVRy2.aXYSYCVY = true;
                }
                eszJ2B0a(xbU7b6, i13, 0, xbU7b5, arrayList3, vVpVRy2);
            }
            for (XbU7b xbU7b7 : vI3TfJlk.rjljd6i.q1ORKN) {
                if (xbU7b7 == xbU7b5) {
                    vVpVRy2.aXYSYCVY = true;
                }
                eszJ2B0a(xbU7b7, i13, 1, xbU7b5, arrayList3, vVpVRy2);
            }
            if (i13 == 1 && (vI3TfJlk instanceof SFMiYa)) {
                Iterator it2 = ((SFMiYa) vI3TfJlk).qLLw0g.q1ORKN.iterator();
                while (it2.hasNext()) {
                    eszJ2B0a((XbU7b) it2.next(), i13, 2, xbU7b5, arrayList3, vVpVRy2);
                }
            }
        }
    }

    public final int ivfTYNl(nxhfvpq.XbU7b xbU7b, int i10) {
        int size = this.rjljd6i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((VVpVRy) this.rjljd6i.get(i11)).aXYSYCVY(xbU7b, i10));
        }
        return (int) jMax;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean oZ7qYn(boolean z10, int i10) {
        boolean z11;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst;
        boolean z12 = false;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer = this.eszJ2B0a.sMxPLer(0);
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer2 = this.eszJ2B0a.sMxPLer(1);
        int iOqgjooY = this.eszJ2B0a.oqgjooY();
        int iHtsFy = this.eszJ2B0a.htsFy();
        if (z10 && (aAnYcstSMxPLer == (aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) || aAnYcstSMxPLer2 == aAnYcst)) {
            for (VI3TfJlk vI3TfJlk : this.ivfTYNl) {
                if (vI3TfJlk.osx7Pl0E == i10 && !vI3TfJlk.uTIfLNK0()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && aAnYcstSMxPLer == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
                    this.eszJ2B0a.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                    nxhfvpq.XbU7b xbU7b = this.eszJ2B0a;
                    xbU7b.tF6en9aP(ivfTYNl(xbU7b, 0));
                    nxhfvpq.XbU7b xbU7b2 = this.eszJ2B0a;
                    xbU7b2.ivfTYNl.ivfTYNl.zDWsfFRp(xbU7b2.akPTh9t());
                }
            } else if (z10 && aAnYcstSMxPLer2 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
                this.eszJ2B0a.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                nxhfvpq.XbU7b xbU7b3 = this.eszJ2B0a;
                xbU7b3.tV9jQB5(ivfTYNl(xbU7b3, 1));
                nxhfvpq.XbU7b xbU7b4 = this.eszJ2B0a;
                xbU7b4.osx7Pl0E.ivfTYNl.zDWsfFRp(xbU7b4.mK94T());
            }
        }
        if (i10 == 0) {
            nxhfvpq.XbU7b xbU7b5 = this.eszJ2B0a;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = xbU7b5.oqgjooY[0];
            if (aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT) {
                int iAkPTh9t = xbU7b5.akPTh9t() + iOqgjooY;
                this.eszJ2B0a.ivfTYNl.rjljd6i.zDWsfFRp(iAkPTh9t);
                this.eszJ2B0a.ivfTYNl.ivfTYNl.zDWsfFRp(iAkPTh9t - iOqgjooY);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            nxhfvpq.XbU7b xbU7b6 = this.eszJ2B0a;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = xbU7b6.oqgjooY[1];
            if (aAnYcst3 == nxhfvpq.N1vNRFSd.AAnYcst.FIXED || aAnYcst3 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT) {
                int iMK94T = xbU7b6.mK94T() + iHtsFy;
                this.eszJ2B0a.osx7Pl0E.rjljd6i.zDWsfFRp(iMK94T);
                this.eszJ2B0a.osx7Pl0E.ivfTYNl.zDWsfFRp(iMK94T - iHtsFy);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        uTIfLNK0();
        for (VI3TfJlk vI3TfJlk2 : this.ivfTYNl) {
            if (vI3TfJlk2.osx7Pl0E == i10 && (vI3TfJlk2.aXYSYCVY != this.eszJ2B0a || vI3TfJlk2.dUI84)) {
                vI3TfJlk2.ivfTYNl();
            }
        }
        for (VI3TfJlk vI3TfJlk3 : this.ivfTYNl) {
            if (vI3TfJlk3.osx7Pl0E == i10 && (z11 || vI3TfJlk3.aXYSYCVY != this.eszJ2B0a)) {
                if (!vI3TfJlk3.oZ7qYn.zPJpxWz || !vI3TfJlk3.rjljd6i.zPJpxWz || (!(vI3TfJlk3 instanceof RFQ3AA8) && !vI3TfJlk3.ivfTYNl.zPJpxWz)) {
                    this.eszJ2B0a.rxiMtKDl(aAnYcstSMxPLer);
                    this.eszJ2B0a.iQJlO(aAnYcstSMxPLer2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.eszJ2B0a.rxiMtKDl(aAnYcstSMxPLer);
        this.eszJ2B0a.iQJlO(aAnYcstSMxPLer2);
        return z12;
    }

    public boolean osx7Pl0E(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.aXYSYCVY || this.eLbhX59K) {
            for (nxhfvpq.N1vNRFSd n1vNRFSd : this.eszJ2B0a.rxiMtKDl) {
                n1vNRFSd.mTWLV();
                n1vNRFSd.eszJ2B0a = false;
                n1vNRFSd.ivfTYNl.jAM6dcNA();
                n1vNRFSd.osx7Pl0E.rJCQt16();
            }
            this.eszJ2B0a.mTWLV();
            nxhfvpq.XbU7b xbU7b = this.eszJ2B0a;
            xbU7b.eszJ2B0a = false;
            xbU7b.ivfTYNl.jAM6dcNA();
            this.eszJ2B0a.osx7Pl0E.rJCQt16();
            this.eLbhX59K = false;
        }
        if (aXYSYCVY(this.zDWsfFRp)) {
            return false;
        }
        this.eszJ2B0a.qTUhfZ(0);
        this.eszJ2B0a.eS7gMnr(0);
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer = this.eszJ2B0a.sMxPLer(0);
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer2 = this.eszJ2B0a.sMxPLer(1);
        if (this.aXYSYCVY) {
            eLbhX59K();
        }
        int iOqgjooY = this.eszJ2B0a.oqgjooY();
        int iHtsFy = this.eszJ2B0a.htsFy();
        this.eszJ2B0a.ivfTYNl.oZ7qYn.zDWsfFRp(iOqgjooY);
        this.eszJ2B0a.osx7Pl0E.oZ7qYn.zDWsfFRp(iHtsFy);
        uTIfLNK0();
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
        if (aAnYcstSMxPLer == aAnYcst || aAnYcstSMxPLer2 == aAnYcst) {
            if (z10) {
                Iterator it2 = this.ivfTYNl.iterator();
                while (it2.hasNext()) {
                    if (!((VI3TfJlk) it2.next()).uTIfLNK0()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && aAnYcstSMxPLer == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
                this.eszJ2B0a.rxiMtKDl(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                nxhfvpq.XbU7b xbU7b2 = this.eszJ2B0a;
                xbU7b2.tF6en9aP(ivfTYNl(xbU7b2, 0));
                nxhfvpq.XbU7b xbU7b3 = this.eszJ2B0a;
                xbU7b3.ivfTYNl.ivfTYNl.zDWsfFRp(xbU7b3.akPTh9t());
            }
            if (z10 && aAnYcstSMxPLer2 == nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT) {
                this.eszJ2B0a.iQJlO(nxhfvpq.N1vNRFSd.AAnYcst.FIXED);
                nxhfvpq.XbU7b xbU7b4 = this.eszJ2B0a;
                xbU7b4.tV9jQB5(ivfTYNl(xbU7b4, 1));
                nxhfvpq.XbU7b xbU7b5 = this.eszJ2B0a;
                xbU7b5.osx7Pl0E.ivfTYNl.zDWsfFRp(xbU7b5.mK94T());
            }
        }
        nxhfvpq.XbU7b xbU7b6 = this.eszJ2B0a;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = xbU7b6.oqgjooY[0];
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        if (aAnYcst2 == aAnYcst3 || aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT) {
            int iAkPTh9t = xbU7b6.akPTh9t() + iOqgjooY;
            this.eszJ2B0a.ivfTYNl.rjljd6i.zDWsfFRp(iAkPTh9t);
            this.eszJ2B0a.ivfTYNl.ivfTYNl.zDWsfFRp(iAkPTh9t - iOqgjooY);
            uTIfLNK0();
            nxhfvpq.XbU7b xbU7b7 = this.eszJ2B0a;
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = xbU7b7.oqgjooY[1];
            if (aAnYcst4 == aAnYcst3 || aAnYcst4 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_PARENT) {
                int iMK94T = xbU7b7.mK94T() + iHtsFy;
                this.eszJ2B0a.osx7Pl0E.rjljd6i.zDWsfFRp(iMK94T);
                this.eszJ2B0a.osx7Pl0E.ivfTYNl.zDWsfFRp(iMK94T - iHtsFy);
            }
            uTIfLNK0();
            z11 = true;
        } else {
            z11 = false;
        }
        for (VI3TfJlk vI3TfJlk : this.ivfTYNl) {
            if (vI3TfJlk.aXYSYCVY != this.eszJ2B0a || vI3TfJlk.dUI84) {
                vI3TfJlk.ivfTYNl();
            }
        }
        for (VI3TfJlk vI3TfJlk2 : this.ivfTYNl) {
            if (z11 || vI3TfJlk2.aXYSYCVY != this.eszJ2B0a) {
                if (!vI3TfJlk2.oZ7qYn.zPJpxWz || ((!vI3TfJlk2.rjljd6i.zPJpxWz && !(vI3TfJlk2 instanceof JQAVH)) || (!vI3TfJlk2.ivfTYNl.zPJpxWz && !(vI3TfJlk2 instanceof RFQ3AA8) && !(vI3TfJlk2 instanceof JQAVH)))) {
                    this.eszJ2B0a.rxiMtKDl(aAnYcstSMxPLer);
                    this.eszJ2B0a.iQJlO(aAnYcstSMxPLer2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.eszJ2B0a.rxiMtKDl(aAnYcstSMxPLer);
        this.eszJ2B0a.iQJlO(aAnYcstSMxPLer2);
        return z12;
    }

    public final void q1ORKN(nxhfvpq.N1vNRFSd n1vNRFSd, nxhfvpq.N1vNRFSd.AAnYcst aAnYcst, int i10, nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2, int i11) {
        AAnYcst.MY3jR mY3jR = this.oZ7qYn;
        mY3jR.eszJ2B0a = aAnYcst;
        mY3jR.aXYSYCVY = aAnYcst2;
        mY3jR.eLbhX59K = i10;
        mY3jR.zDWsfFRp = i11;
        this.dUI84.aXYSYCVY(n1vNRFSd, mY3jR);
        n1vNRFSd.tF6en9aP(this.oZ7qYn.ivfTYNl);
        n1vNRFSd.tV9jQB5(this.oZ7qYn.osx7Pl0E);
        n1vNRFSd.xAepMXB(this.oZ7qYn.oZ7qYn);
        n1vNRFSd.jwHWK(this.oZ7qYn.dUI84);
    }

    public void qLLw0g() {
        this.eLbhX59K = true;
    }

    public final void rjljd6i(VI3TfJlk vI3TfJlk, int i10, ArrayList arrayList) {
        for (LNd998w lNd998w : vI3TfJlk.oZ7qYn.qLLw0g) {
            if (lNd998w instanceof XbU7b) {
                eszJ2B0a((XbU7b) lNd998w, i10, 0, vI3TfJlk.rjljd6i, arrayList, null);
            } else if (lNd998w instanceof VI3TfJlk) {
                eszJ2B0a(((VI3TfJlk) lNd998w).oZ7qYn, i10, 0, vI3TfJlk.rjljd6i, arrayList, null);
            }
        }
        for (LNd998w lNd998w2 : vI3TfJlk.rjljd6i.qLLw0g) {
            if (lNd998w2 instanceof XbU7b) {
                eszJ2B0a((XbU7b) lNd998w2, i10, 1, vI3TfJlk.oZ7qYn, arrayList, null);
            } else if (lNd998w2 instanceof VI3TfJlk) {
                eszJ2B0a(((VI3TfJlk) lNd998w2).rjljd6i, i10, 1, vI3TfJlk.oZ7qYn, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (LNd998w lNd998w3 : ((SFMiYa) vI3TfJlk).qLLw0g.qLLw0g) {
                if (lNd998w3 instanceof XbU7b) {
                    eszJ2B0a((XbU7b) lNd998w3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    public void uTIfLNK0() {
        W7Cnq5 w7Cnq5;
        for (nxhfvpq.N1vNRFSd n1vNRFSd : this.eszJ2B0a.rxiMtKDl) {
            if (!n1vNRFSd.eszJ2B0a) {
                nxhfvpq.N1vNRFSd.AAnYcst[] aAnYcstArr = n1vNRFSd.oqgjooY;
                boolean z10 = false;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = aAnYcstArr[0];
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = aAnYcstArr[1];
                int i10 = n1vNRFSd.sMxPLer;
                int i11 = n1vNRFSd.c1pvtY;
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
                boolean z11 = aAnYcst == aAnYcst3 || (aAnYcst == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && i10 == 1);
                if (aAnYcst2 == aAnYcst3 || (aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                W7Cnq5 w7Cnq6 = n1vNRFSd.ivfTYNl.ivfTYNl;
                boolean z12 = w7Cnq6.zPJpxWz;
                W7Cnq5 w7Cnq7 = n1vNRFSd.osx7Pl0E.ivfTYNl;
                boolean z13 = w7Cnq7.zPJpxWz;
                if (z12 && z13) {
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst4 = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
                    q1ORKN(n1vNRFSd, aAnYcst4, w7Cnq6.dUI84, aAnYcst4, w7Cnq7.dUI84);
                    n1vNRFSd.eszJ2B0a = true;
                } else if (z12 && z10) {
                    q1ORKN(n1vNRFSd, nxhfvpq.N1vNRFSd.AAnYcst.FIXED, w7Cnq6.dUI84, aAnYcst3, w7Cnq7.dUI84);
                    if (aAnYcst2 == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                        n1vNRFSd.osx7Pl0E.ivfTYNl.uTIfLNK0 = n1vNRFSd.mK94T();
                    } else {
                        n1vNRFSd.osx7Pl0E.ivfTYNl.zDWsfFRp(n1vNRFSd.mK94T());
                        n1vNRFSd.eszJ2B0a = true;
                    }
                } else if (z13 && z11) {
                    q1ORKN(n1vNRFSd, aAnYcst3, w7Cnq6.dUI84, nxhfvpq.N1vNRFSd.AAnYcst.FIXED, w7Cnq7.dUI84);
                    if (aAnYcst == nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT) {
                        n1vNRFSd.ivfTYNl.ivfTYNl.uTIfLNK0 = n1vNRFSd.akPTh9t();
                    } else {
                        n1vNRFSd.ivfTYNl.ivfTYNl.zDWsfFRp(n1vNRFSd.akPTh9t());
                        n1vNRFSd.eszJ2B0a = true;
                    }
                }
                if (n1vNRFSd.eszJ2B0a && (w7Cnq5 = n1vNRFSd.osx7Pl0E.q1ORKN) != null) {
                    w7Cnq5.zDWsfFRp(n1vNRFSd.jAM6dcNA());
                }
            }
        }
    }

    public void uYRSwDm(AAnYcst.InterfaceC2225AAnYcst interfaceC2225AAnYcst) {
        this.dUI84 = interfaceC2225AAnYcst;
    }

    public void zDWsfFRp(ArrayList arrayList) {
        arrayList.clear();
        this.zDWsfFRp.ivfTYNl.osx7Pl0E();
        this.zDWsfFRp.osx7Pl0E.osx7Pl0E();
        arrayList.add(this.zDWsfFRp.ivfTYNl);
        arrayList.add(this.zDWsfFRp.osx7Pl0E);
        HashSet hashSet = null;
        for (nxhfvpq.N1vNRFSd n1vNRFSd : this.zDWsfFRp.rxiMtKDl) {
            if (n1vNRFSd instanceof nxhfvpq.GU39Hcg) {
                arrayList.add(new JQAVH(n1vNRFSd));
            } else {
                if (n1vNRFSd.e13FQ6()) {
                    if (n1vNRFSd.eLbhX59K == null) {
                        n1vNRFSd.eLbhX59K = new RFQ3AA8(n1vNRFSd, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(n1vNRFSd.eLbhX59K);
                } else {
                    arrayList.add(n1vNRFSd.ivfTYNl);
                }
                if (n1vNRFSd.yRhi0ouT()) {
                    if (n1vNRFSd.zDWsfFRp == null) {
                        n1vNRFSd.zDWsfFRp = new RFQ3AA8(n1vNRFSd, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(n1vNRFSd.zDWsfFRp);
                } else {
                    arrayList.add(n1vNRFSd.osx7Pl0E);
                }
                if (n1vNRFSd instanceof nxhfvpq.JQAVH) {
                    arrayList.add(new Lx1jI(n1vNRFSd));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((VI3TfJlk) it2.next()).osx7Pl0E();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) it3.next();
            if (vI3TfJlk.aXYSYCVY != this.zDWsfFRp) {
                vI3TfJlk.zDWsfFRp();
            }
        }
    }

    public void zPJpxWz() {
        this.aXYSYCVY = true;
    }
}
