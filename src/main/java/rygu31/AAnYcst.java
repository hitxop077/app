package rygu31;

import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public nxhfvpq.XbU7b eLbhX59K;
    public final ArrayList eszJ2B0a = new ArrayList();
    public MY3jR aXYSYCVY = new MY3jR();

    /* JADX INFO: renamed from: rygu31.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC2225AAnYcst {
        void aXYSYCVY(nxhfvpq.N1vNRFSd n1vNRFSd, MY3jR mY3jR);

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static int q1ORKN = 1;
        public static int qLLw0g = 0;
        public static int uTIfLNK0 = 2;
        public nxhfvpq.N1vNRFSd.AAnYcst aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public nxhfvpq.N1vNRFSd.AAnYcst eszJ2B0a;
        public int ivfTYNl;
        public boolean oZ7qYn;
        public int osx7Pl0E;
        public boolean rjljd6i;
        public int zDWsfFRp;
        public int zPJpxWz;
    }

    public AAnYcst(nxhfvpq.XbU7b xbU7b) {
        this.eLbhX59K = xbU7b;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void aXYSYCVY(nxhfvpq.XbU7b xbU7b) {
        boolean z10;
        Bv3FS bv3FS;
        SFMiYa sFMiYa;
        int size = xbU7b.rxiMtKDl.size();
        boolean zLRish = xbU7b.lRish(64);
        InterfaceC2225AAnYcst interfaceC2225AAnYcstPYrsb = xbU7b.pYrsb();
        for (int i10 = 0; i10 < size; i10++) {
            nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) xbU7b.rxiMtKDl.get(i10);
            if (!(n1vNRFSd instanceof nxhfvpq.GU39Hcg) && !(n1vNRFSd instanceof nxhfvpq.MY3jR) && !n1vNRFSd.iQPti() && (!zLRish || (bv3FS = n1vNRFSd.ivfTYNl) == null || (sFMiYa = n1vNRFSd.osx7Pl0E) == null || !bv3FS.ivfTYNl.zPJpxWz || !sFMiYa.ivfTYNl.zPJpxWz)) {
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer = n1vNRFSd.sMxPLer(0);
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcstSMxPLer2 = n1vNRFSd.sMxPLer(1);
                nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                boolean z11 = aAnYcstSMxPLer == aAnYcst && n1vNRFSd.sMxPLer != 1 && aAnYcstSMxPLer2 == aAnYcst && n1vNRFSd.c1pvtY != 1;
                if (!z11 && xbU7b.lRish(1) && !(n1vNRFSd instanceof nxhfvpq.VVpVRy)) {
                    if (aAnYcstSMxPLer == aAnYcst && n1vNRFSd.sMxPLer == 0 && aAnYcstSMxPLer2 != aAnYcst && !n1vNRFSd.e13FQ6()) {
                        z11 = true;
                    }
                    if (aAnYcstSMxPLer2 == aAnYcst && n1vNRFSd.c1pvtY == 0 && aAnYcstSMxPLer != aAnYcst && !n1vNRFSd.e13FQ6()) {
                        z11 = true;
                    }
                    z10 = (!(aAnYcstSMxPLer == aAnYcst || aAnYcstSMxPLer2 == aAnYcst) || n1vNRFSd.baBvqf <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    eszJ2B0a(interfaceC2225AAnYcstPYrsb, n1vNRFSd, MY3jR.qLLw0g);
                }
            }
        }
        interfaceC2225AAnYcstPYrsb.eszJ2B0a();
    }

    public final void eLbhX59K(nxhfvpq.XbU7b xbU7b, String str, int i10, int i11, int i12) {
        int iMyMyVU = xbU7b.myMyVU();
        int iF4bPf = xbU7b.f4bPf();
        xbU7b.e0iijGfH(0);
        xbU7b.fDw2PHn(0);
        xbU7b.tF6en9aP(i11);
        xbU7b.tV9jQB5(i12);
        xbU7b.e0iijGfH(iMyMyVU);
        xbU7b.fDw2PHn(iF4bPf);
        this.eLbhX59K.rGuJugJ(i10);
        this.eLbhX59K.jAMNa31d();
    }

    public final boolean eszJ2B0a(InterfaceC2225AAnYcst interfaceC2225AAnYcst, nxhfvpq.N1vNRFSd n1vNRFSd, int i10) {
        this.aXYSYCVY.eszJ2B0a = n1vNRFSd.wtGiK9b();
        this.aXYSYCVY.aXYSYCVY = n1vNRFSd.jNLC3lHE();
        this.aXYSYCVY.eLbhX59K = n1vNRFSd.akPTh9t();
        this.aXYSYCVY.zDWsfFRp = n1vNRFSd.mK94T();
        MY3jR mY3jR = this.aXYSYCVY;
        mY3jR.rjljd6i = false;
        mY3jR.zPJpxWz = i10;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = mY3jR.eszJ2B0a;
        nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
        boolean z10 = aAnYcst == aAnYcst2;
        boolean z11 = mY3jR.aXYSYCVY == aAnYcst2;
        boolean z12 = z10 && n1vNRFSd.baBvqf > 0.0f;
        boolean z13 = z11 && n1vNRFSd.baBvqf > 0.0f;
        if (z12 && n1vNRFSd.eImdmIyv[0] == 4) {
            mY3jR.eszJ2B0a = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        }
        if (z13 && n1vNRFSd.eImdmIyv[1] == 4) {
            mY3jR.aXYSYCVY = nxhfvpq.N1vNRFSd.AAnYcst.FIXED;
        }
        interfaceC2225AAnYcst.aXYSYCVY(n1vNRFSd, mY3jR);
        n1vNRFSd.tF6en9aP(this.aXYSYCVY.ivfTYNl);
        n1vNRFSd.tV9jQB5(this.aXYSYCVY.osx7Pl0E);
        n1vNRFSd.xAepMXB(this.aXYSYCVY.oZ7qYn);
        n1vNRFSd.jwHWK(this.aXYSYCVY.dUI84);
        MY3jR mY3jR2 = this.aXYSYCVY;
        mY3jR2.zPJpxWz = MY3jR.qLLw0g;
        return mY3jR2.rjljd6i;
    }

    public void ivfTYNl(nxhfvpq.XbU7b xbU7b) {
        this.eszJ2B0a.clear();
        int size = xbU7b.rxiMtKDl.size();
        for (int i10 = 0; i10 < size; i10++) {
            nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) xbU7b.rxiMtKDl.get(i10);
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = n1vNRFSd.wtGiK9b();
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
            if (aAnYcstWtGiK9b == aAnYcst || n1vNRFSd.jNLC3lHE() == aAnYcst) {
                this.eszJ2B0a.add(n1vNRFSd);
            }
        }
        xbU7b.mO2eijT();
    }

    public long zDWsfFRp(nxhfvpq.XbU7b xbU7b, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int i19;
        boolean zHk3cm;
        int i20;
        int i21;
        int i22;
        long j10;
        boolean z10;
        int i23;
        boolean zHk3cm2;
        AAnYcst aAnYcst = this;
        InterfaceC2225AAnYcst interfaceC2225AAnYcstPYrsb = xbU7b.pYrsb();
        int size = xbU7b.rxiMtKDl.size();
        int iAkPTh9t = xbU7b.akPTh9t();
        int iMK94T = xbU7b.mK94T();
        boolean zAXYSYCVY = nxhfvpq.Lx1jI.aXYSYCVY(i10, 128);
        int i24 = (zAXYSYCVY || nxhfvpq.Lx1jI.aXYSYCVY(i10, 64)) ? 1 : 0;
        if (i24 != 0) {
            int i25 = 0;
            while (true) {
                if (i25 < size) {
                    nxhfvpq.N1vNRFSd n1vNRFSd = (nxhfvpq.N1vNRFSd) xbU7b.rxiMtKDl.get(i25);
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b = n1vNRFSd.wtGiK9b();
                    nxhfvpq.N1vNRFSd.AAnYcst aAnYcst2 = nxhfvpq.N1vNRFSd.AAnYcst.MATCH_CONSTRAINT;
                    i19 = 1;
                    boolean z11 = (aAnYcstWtGiK9b == aAnYcst2) && (n1vNRFSd.jNLC3lHE() == aAnYcst2) && n1vNRFSd.c1pvtY() > 0.0f;
                    if ((n1vNRFSd.e13FQ6() && z11) || ((n1vNRFSd.yRhi0ouT() && z11) || (n1vNRFSd instanceof nxhfvpq.VVpVRy) || n1vNRFSd.e13FQ6() || n1vNRFSd.yRhi0ouT())) {
                        i24 = 0;
                    } else {
                        i25++;
                    }
                } else {
                    i19 = 1;
                }
            }
        } else {
            i19 = 1;
        }
        if (i24 != 0) {
            boolean z12 = olb60wb.LNd998w.jAM6dcNA;
        }
        int i26 = i24 & (((i13 == 1073741824 && i15 == 1073741824) || zAXYSYCVY) ? i19 : 0);
        int i27 = 2;
        if (i26 != 0) {
            int iMin = Math.min(xbU7b.d3penA(), i14);
            int iMin2 = Math.min(xbU7b.ceTXybVl(), i16);
            if (i13 == 1073741824 && xbU7b.akPTh9t() != iMin) {
                xbU7b.tF6en9aP(iMin);
                xbU7b.mO2eijT();
            }
            if (i15 == 1073741824 && xbU7b.mK94T() != iMin2) {
                xbU7b.tV9jQB5(iMin2);
                xbU7b.mO2eijT();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zHk3cm = xbU7b.i8UtiT(zAXYSYCVY);
                i20 = 2;
            } else {
                boolean zVZ7b2 = xbU7b.vZ7b2(zAXYSYCVY);
                if (i13 == 1073741824) {
                    zHk3cm2 = zVZ7b2 & xbU7b.hk3cm(zAXYSYCVY, 0);
                    i20 = i19;
                } else {
                    zHk3cm2 = zVZ7b2;
                    i20 = 0;
                }
                if (i15 == 1073741824) {
                    int i28 = i19;
                    zHk3cm = xbU7b.hk3cm(zAXYSYCVY, i28) & zHk3cm2;
                    i20 += i28;
                } else {
                    zHk3cm = zHk3cm2;
                }
            }
            if (zHk3cm) {
                xbU7b.tLvuDX9(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zHk3cm = false;
            i20 = 0;
        }
        long j11 = 0;
        if (zHk3cm && i20 == 2) {
            return 0L;
        }
        int iT6NhO2 = xbU7b.t6NhO2();
        if (size > 0) {
            aXYSYCVY(xbU7b);
        }
        ivfTYNl(xbU7b);
        int size2 = aAnYcst.eszJ2B0a.size();
        if (size > 0) {
            aAnYcst.eLbhX59K(xbU7b, "First pass", 0, iAkPTh9t, iMK94T);
            i21 = iAkPTh9t;
            i22 = iMK94T;
        } else {
            i21 = iAkPTh9t;
            i22 = iMK94T;
        }
        if (size2 > 0) {
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcstWtGiK9b2 = xbU7b.wtGiK9b();
            nxhfvpq.N1vNRFSd.AAnYcst aAnYcst3 = nxhfvpq.N1vNRFSd.AAnYcst.WRAP_CONTENT;
            boolean z13 = aAnYcstWtGiK9b2 == aAnYcst3;
            boolean z14 = xbU7b.jNLC3lHE() == aAnYcst3;
            int iMax = Math.max(xbU7b.akPTh9t(), aAnYcst.eLbhX59K.myMyVU());
            int iMax2 = Math.max(xbU7b.mK94T(), aAnYcst.eLbhX59K.f4bPf());
            int i29 = 0;
            boolean zI8UtiT = false;
            while (i29 < size2) {
                long j12 = j11;
                nxhfvpq.N1vNRFSd n1vNRFSd2 = (nxhfvpq.N1vNRFSd) aAnYcst.eszJ2B0a.get(i29);
                if (n1vNRFSd2 instanceof nxhfvpq.VVpVRy) {
                    int iAkPTh9t2 = n1vNRFSd2.akPTh9t();
                    int iMK94T2 = n1vNRFSd2.mK94T();
                    boolean zEszJ2B0a = zI8UtiT | aAnYcst.eszJ2B0a(interfaceC2225AAnYcstPYrsb, n1vNRFSd2, MY3jR.q1ORKN);
                    int iAkPTh9t3 = n1vNRFSd2.akPTh9t();
                    int iMK94T3 = n1vNRFSd2.mK94T();
                    if (iAkPTh9t3 != iAkPTh9t2) {
                        n1vNRFSd2.tF6en9aP(iAkPTh9t3);
                        if (z13 && n1vNRFSd2.fIz14cTt() > iMax) {
                            iMax = Math.max(iMax, n1vNRFSd2.fIz14cTt() + n1vNRFSd2.rJCQt16(nxhfvpq.LNd998w.AAnYcst.RIGHT).osx7Pl0E());
                        }
                        zEszJ2B0a = true;
                    }
                    if (iMK94T3 != iMK94T2) {
                        n1vNRFSd2.tV9jQB5(iMK94T3);
                        if (z14 && n1vNRFSd2.oyaOvpOs() > iMax2) {
                            iMax2 = Math.max(iMax2, n1vNRFSd2.oyaOvpOs() + n1vNRFSd2.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM).osx7Pl0E());
                        }
                        zEszJ2B0a = true;
                    }
                    zI8UtiT = zEszJ2B0a | ((nxhfvpq.VVpVRy) n1vNRFSd2).i8UtiT();
                }
                i29++;
                i21 = i21;
                j11 = j12;
                i26 = i26;
                i27 = 2;
            }
            int i30 = i21;
            int i31 = i26;
            j10 = j11;
            int i32 = i27;
            int i33 = 0;
            while (i33 < i32) {
                int i34 = 0;
                while (i34 < size2) {
                    nxhfvpq.N1vNRFSd n1vNRFSd3 = (nxhfvpq.N1vNRFSd) aAnYcst.eszJ2B0a.get(i34);
                    if (((n1vNRFSd3 instanceof nxhfvpq.HicDZW) && !(n1vNRFSd3 instanceof nxhfvpq.VVpVRy)) || (n1vNRFSd3 instanceof nxhfvpq.GU39Hcg) || n1vNRFSd3.wZvYQ() == 8 || ((i31 != 0 && n1vNRFSd3.ivfTYNl.ivfTYNl.zPJpxWz && n1vNRFSd3.osx7Pl0E.ivfTYNl.zPJpxWz) || (n1vNRFSd3 instanceof nxhfvpq.VVpVRy))) {
                        i23 = 1;
                    } else {
                        int iAkPTh9t4 = n1vNRFSd3.akPTh9t();
                        int iMK94T4 = n1vNRFSd3.mK94T();
                        int iJAM6dcNA = n1vNRFSd3.jAM6dcNA();
                        int i35 = MY3jR.q1ORKN;
                        if (i33 == 1) {
                            i35 = MY3jR.uTIfLNK0;
                        }
                        boolean zEszJ2B0a2 = zI8UtiT | aAnYcst.eszJ2B0a(interfaceC2225AAnYcstPYrsb, n1vNRFSd3, i35);
                        int iAkPTh9t5 = n1vNRFSd3.akPTh9t();
                        int iMK94T5 = n1vNRFSd3.mK94T();
                        if (iAkPTh9t5 != iAkPTh9t4) {
                            n1vNRFSd3.tF6en9aP(iAkPTh9t5);
                            if (z13 && n1vNRFSd3.fIz14cTt() > iMax) {
                                iMax = Math.max(iMax, n1vNRFSd3.fIz14cTt() + n1vNRFSd3.rJCQt16(nxhfvpq.LNd998w.AAnYcst.RIGHT).osx7Pl0E());
                            }
                            z10 = true;
                        } else {
                            z10 = zEszJ2B0a2;
                        }
                        if (iMK94T5 != iMK94T4) {
                            n1vNRFSd3.tV9jQB5(iMK94T5);
                            if (z14 && n1vNRFSd3.oyaOvpOs() > iMax2) {
                                iMax2 = Math.max(iMax2, n1vNRFSd3.oyaOvpOs() + n1vNRFSd3.rJCQt16(nxhfvpq.LNd998w.AAnYcst.BOTTOM).osx7Pl0E());
                            }
                            z10 = true;
                        }
                        if (!n1vNRFSd3.dhljW() || iJAM6dcNA == n1vNRFSd3.jAM6dcNA()) {
                            zI8UtiT = z10;
                            i23 = 1;
                        } else {
                            i23 = 1;
                            zI8UtiT = true;
                        }
                    }
                    i34 += i23;
                    aAnYcst = this;
                }
                if (!zI8UtiT) {
                    break;
                }
                i33++;
                eLbhX59K(xbU7b, "intermediate pass", i33, i30, i22);
                i32 = 2;
                zI8UtiT = false;
                aAnYcst = this;
            }
        } else {
            j10 = 0;
        }
        xbU7b.dQccS3(iT6NhO2);
        return j10;
    }
}
