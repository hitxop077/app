package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.FjpcyPCD;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final float[] eszJ2B0a = new float[0];

    public static final void aXYSYCVY(FjpcyPCD fjpcyPCD, double d10, double d11, double d12, double d13, double d14, double d15, double d16, boolean z10, boolean z11) {
        double d17;
        double d18;
        double d19 = (d16 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d19);
        double dSin = Math.sin(d19);
        double d20 = ((d10 * dCos) + (d11 * dSin)) / d14;
        double d21 = (((-d10) * dSin) + (d11 * dCos)) / d15;
        double d22 = ((d12 * dCos) + (d13 * dSin)) / d14;
        double d23 = (((-d12) * dSin) + (d13 * dCos)) / d15;
        double d24 = d20 - d22;
        double d25 = d21 - d23;
        double d26 = 2;
        double d27 = (d20 + d22) / d26;
        double d28 = (d21 + d23) / d26;
        double d29 = (d24 * d24) + (d25 * d25);
        if (d29 == 0.0d) {
            return;
        }
        double d30 = (1.0d / d29) - 0.25d;
        if (d30 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d29) / 1.99999d);
            aXYSYCVY(fjpcyPCD, d10, d11, d12, d13, d14 * dSqrt, d15 * dSqrt, d16, z10, z11);
            return;
        }
        double dSqrt2 = Math.sqrt(d30);
        double d31 = d24 * dSqrt2;
        double d32 = dSqrt2 * d25;
        if (z10 == z11) {
            d17 = d27 - d32;
            d18 = d28 + d31;
        } else {
            d17 = d27 + d32;
            d18 = d28 - d31;
        }
        double dAtan2 = Math.atan2(d21 - d18, d20 - d17);
        double dAtan3 = Math.atan2(d23 - d18, d22 - d17) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d33 = d17 * d14;
        double d34 = d18 * d15;
        eszJ2B0a(fjpcyPCD, (d33 * dCos) - (d34 * dSin), (d33 * dSin) + (d34 * dCos), d14, d15, d10, d11, d19, dAtan2, dAtan3);
    }

    public static final FjpcyPCD eLbhX59K(List list, FjpcyPCD fjpcyPCD) {
        float f10;
        float f11;
        float fELbhX59K;
        float fZDWsfFRp;
        float fOsx7Pl0E;
        float fOsx7Pl0E2;
        float f12;
        float f13;
        float fELbhX59K2;
        float fIvfTYNl;
        float fOsx7Pl0E3;
        List list2 = list;
        FjpcyPCD fjpcyPCD2 = fjpcyPCD;
        int iQ1ORKN = fjpcyPCD2.q1ORKN();
        fjpcyPCD2.oZ7qYn();
        fjpcyPCD2.rJCQt16(iQ1ORKN);
        GU39Hcg gU39Hcg = list2.isEmpty() ? GU39Hcg.AAnYcst.eLbhX59K : (GU39Hcg) list2.get(0);
        int size = list2.size();
        float f14 = 0.0f;
        int i10 = 0;
        float fELbhX59K3 = 0.0f;
        float fZDWsfFRp2 = 0.0f;
        float fELbhX59K4 = 0.0f;
        float fZDWsfFRp3 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        while (i10 < size) {
            GU39Hcg gU39Hcg2 = (GU39Hcg) list2.get(i10);
            if (gU39Hcg2 instanceof GU39Hcg.AAnYcst) {
                fjpcyPCD2.close();
                size = size;
                f14 = f14;
                i10 = i10;
                gU39Hcg2 = gU39Hcg2;
                fELbhX59K3 = f15;
                fELbhX59K4 = fELbhX59K3;
                fZDWsfFRp2 = f16;
            } else {
                if (gU39Hcg2 instanceof GU39Hcg.SFMiYa) {
                    GU39Hcg.SFMiYa sFMiYa = (GU39Hcg.SFMiYa) gU39Hcg2;
                    fELbhX59K4 += sFMiYa.eLbhX59K();
                    fZDWsfFRp3 += sFMiYa.zDWsfFRp();
                    fjpcyPCD2.zDWsfFRp(sFMiYa.eLbhX59K(), sFMiYa.zDWsfFRp());
                    f15 = fELbhX59K4;
                    f16 = fZDWsfFRp3;
                } else if (gU39Hcg2 instanceof GU39Hcg.XbU7b) {
                    GU39Hcg.XbU7b xbU7b = (GU39Hcg.XbU7b) gU39Hcg2;
                    float fELbhX59K5 = xbU7b.eLbhX59K();
                    float fZDWsfFRp4 = xbU7b.zDWsfFRp();
                    fjpcyPCD2.eszJ2B0a(xbU7b.eLbhX59K(), xbU7b.zDWsfFRp());
                    fELbhX59K4 = fELbhX59K5;
                    f15 = fELbhX59K4;
                    fZDWsfFRp3 = fZDWsfFRp4;
                    f16 = fZDWsfFRp3;
                } else {
                    if (gU39Hcg2 instanceof GU39Hcg.VVpVRy) {
                        GU39Hcg.VVpVRy vVpVRy = (GU39Hcg.VVpVRy) gU39Hcg2;
                        fjpcyPCD2.n84TFkA9(vVpVRy.eLbhX59K(), vVpVRy.zDWsfFRp());
                        fELbhX59K4 += vVpVRy.eLbhX59K();
                        fOsx7Pl0E2 = vVpVRy.zDWsfFRp();
                    } else {
                        if (gU39Hcg2 instanceof GU39Hcg.N1vNRFSd) {
                            GU39Hcg.N1vNRFSd n1vNRFSd = (GU39Hcg.N1vNRFSd) gU39Hcg2;
                            fjpcyPCD2.aXYSYCVY(n1vNRFSd.eLbhX59K(), n1vNRFSd.zDWsfFRp());
                            fZDWsfFRp = n1vNRFSd.eLbhX59K();
                            fOsx7Pl0E = n1vNRFSd.zDWsfFRp();
                        } else if (gU39Hcg2 instanceof GU39Hcg.Bv3FS) {
                            GU39Hcg.Bv3FS bv3FS = (GU39Hcg.Bv3FS) gU39Hcg2;
                            fjpcyPCD2.n84TFkA9(bv3FS.eLbhX59K(), f14);
                            fELbhX59K4 += bv3FS.eLbhX59K();
                        } else if (gU39Hcg2 instanceof GU39Hcg.LNd998w) {
                            GU39Hcg.LNd998w lNd998w = (GU39Hcg.LNd998w) gU39Hcg2;
                            fjpcyPCD2.aXYSYCVY(lNd998w.eLbhX59K(), fZDWsfFRp3);
                            fELbhX59K4 = lNd998w.eLbhX59K();
                        } else if (gU39Hcg2 instanceof GU39Hcg.NUIvmoc) {
                            GU39Hcg.NUIvmoc nUIvmoc = (GU39Hcg.NUIvmoc) gU39Hcg2;
                            fjpcyPCD2.n84TFkA9(f14, nUIvmoc.eLbhX59K());
                            fOsx7Pl0E2 = nUIvmoc.eLbhX59K();
                        } else if (gU39Hcg2 instanceof GU39Hcg.O5Z56VT6) {
                            GU39Hcg.O5Z56VT6 o5z56vt6 = (GU39Hcg.O5Z56VT6) gU39Hcg2;
                            fjpcyPCD2.aXYSYCVY(fELbhX59K4, o5z56vt6.eLbhX59K());
                            fZDWsfFRp3 = o5z56vt6.eLbhX59K();
                        } else {
                            if (gU39Hcg2 instanceof GU39Hcg.Lx1jI) {
                                GU39Hcg.Lx1jI lx1jI = (GU39Hcg.Lx1jI) gU39Hcg2;
                                fjpcyPCD2.ivfTYNl(lx1jI.eLbhX59K(), lx1jI.osx7Pl0E(), lx1jI.zDWsfFRp(), lx1jI.dUI84(), lx1jI.ivfTYNl(), lx1jI.oZ7qYn());
                                fELbhX59K2 = lx1jI.zDWsfFRp() + fELbhX59K4;
                                fIvfTYNl = lx1jI.dUI84() + fZDWsfFRp3;
                                fELbhX59K4 += lx1jI.ivfTYNl();
                                fOsx7Pl0E3 = lx1jI.oZ7qYn();
                            } else {
                                if (gU39Hcg2 instanceof GU39Hcg.RFQ3AA8) {
                                    GU39Hcg.RFQ3AA8 rfq3aa8 = (GU39Hcg.RFQ3AA8) gU39Hcg2;
                                    fjpcyPCD.eLbhX59K(rfq3aa8.eLbhX59K(), rfq3aa8.osx7Pl0E(), rfq3aa8.zDWsfFRp(), rfq3aa8.dUI84(), rfq3aa8.ivfTYNl(), rfq3aa8.oZ7qYn());
                                    float fZDWsfFRp5 = rfq3aa8.zDWsfFRp();
                                    float fDUI84 = rfq3aa8.dUI84();
                                    float fIvfTYNl2 = rfq3aa8.ivfTYNl();
                                    float fOZ7qYn = rfq3aa8.oZ7qYn();
                                    fELbhX59K4 = fIvfTYNl2;
                                    fZDWsfFRp3 = fOZ7qYn;
                                    size = size;
                                    f14 = f14;
                                    i10 = i10;
                                    gU39Hcg2 = gU39Hcg2;
                                    fELbhX59K3 = fZDWsfFRp5;
                                    fZDWsfFRp2 = fDUI84;
                                } else if (gU39Hcg2 instanceof GU39Hcg.VI3TfJlk) {
                                    if (gU39Hcg.eszJ2B0a()) {
                                        float f17 = fELbhX59K4 - fELbhX59K3;
                                        f13 = fZDWsfFRp3 - fZDWsfFRp2;
                                        f12 = f17;
                                    } else {
                                        f12 = f14;
                                        f13 = f12;
                                    }
                                    GU39Hcg.VI3TfJlk vI3TfJlk = (GU39Hcg.VI3TfJlk) gU39Hcg2;
                                    fjpcyPCD.ivfTYNl(f12, f13, vI3TfJlk.eLbhX59K(), vI3TfJlk.ivfTYNl(), vI3TfJlk.zDWsfFRp(), vI3TfJlk.osx7Pl0E());
                                    fELbhX59K2 = vI3TfJlk.eLbhX59K() + fELbhX59K4;
                                    fIvfTYNl = vI3TfJlk.ivfTYNl() + fZDWsfFRp3;
                                    fELbhX59K4 += vI3TfJlk.zDWsfFRp();
                                    fOsx7Pl0E3 = vI3TfJlk.osx7Pl0E();
                                } else {
                                    if (gU39Hcg2 instanceof GU39Hcg.C0511GU39Hcg) {
                                        if (gU39Hcg.eszJ2B0a()) {
                                            float f18 = 2;
                                            fELbhX59K4 = (fELbhX59K4 * f18) - fELbhX59K3;
                                            fZDWsfFRp3 = (f18 * fZDWsfFRp3) - fZDWsfFRp2;
                                        }
                                        GU39Hcg.C0511GU39Hcg c0511GU39Hcg = (GU39Hcg.C0511GU39Hcg) gU39Hcg2;
                                        fjpcyPCD.eLbhX59K(fELbhX59K4, fZDWsfFRp3, c0511GU39Hcg.eLbhX59K(), c0511GU39Hcg.ivfTYNl(), c0511GU39Hcg.zDWsfFRp(), c0511GU39Hcg.osx7Pl0E());
                                        fELbhX59K = c0511GU39Hcg.eLbhX59K();
                                        float fIvfTYNl3 = c0511GU39Hcg.ivfTYNl();
                                        float fZDWsfFRp6 = c0511GU39Hcg.zDWsfFRp();
                                        float fOsx7Pl0E4 = c0511GU39Hcg.osx7Pl0E();
                                        fELbhX59K4 = fZDWsfFRp6;
                                        fZDWsfFRp3 = fOsx7Pl0E4;
                                        fZDWsfFRp2 = fIvfTYNl3;
                                    } else if (gU39Hcg2 instanceof GU39Hcg.U080F) {
                                        GU39Hcg.U080F u080f = (GU39Hcg.U080F) gU39Hcg2;
                                        fjpcyPCD.zPJpxWz(u080f.eLbhX59K(), u080f.ivfTYNl(), u080f.zDWsfFRp(), u080f.osx7Pl0E());
                                        fELbhX59K3 = u080f.eLbhX59K() + fELbhX59K4;
                                        fZDWsfFRp2 = u080f.ivfTYNl() + fZDWsfFRp3;
                                        fELbhX59K4 += u080f.zDWsfFRp();
                                        fOsx7Pl0E2 = u080f.osx7Pl0E();
                                    } else if (gU39Hcg2 instanceof GU39Hcg.W7Cnq5) {
                                        GU39Hcg.W7Cnq5 w7Cnq5 = (GU39Hcg.W7Cnq5) gU39Hcg2;
                                        fjpcyPCD.jAM6dcNA(w7Cnq5.eLbhX59K(), w7Cnq5.ivfTYNl(), w7Cnq5.zDWsfFRp(), w7Cnq5.osx7Pl0E());
                                        fELbhX59K3 = w7Cnq5.eLbhX59K();
                                        fZDWsfFRp2 = w7Cnq5.ivfTYNl();
                                        fZDWsfFRp = w7Cnq5.zDWsfFRp();
                                        fOsx7Pl0E = w7Cnq5.osx7Pl0E();
                                    } else if (gU39Hcg2 instanceof GU39Hcg.Gyx10a) {
                                        if (gU39Hcg.aXYSYCVY()) {
                                            f10 = fELbhX59K4 - fELbhX59K3;
                                            f11 = fZDWsfFRp3 - fZDWsfFRp2;
                                        } else {
                                            f10 = f14;
                                            f11 = f10;
                                        }
                                        GU39Hcg.Gyx10a gyx10a = (GU39Hcg.Gyx10a) gU39Hcg2;
                                        fjpcyPCD.zPJpxWz(f10, f11, gyx10a.eLbhX59K(), gyx10a.zDWsfFRp());
                                        fELbhX59K = f10 + fELbhX59K4;
                                        float f19 = f11 + fZDWsfFRp3;
                                        fELbhX59K4 += gyx10a.eLbhX59K();
                                        fZDWsfFRp3 += gyx10a.zDWsfFRp();
                                        fZDWsfFRp2 = f19;
                                    } else if (gU39Hcg2 instanceof GU39Hcg.HicDZW) {
                                        if (gU39Hcg.aXYSYCVY()) {
                                            float f20 = 2;
                                            fELbhX59K4 = (fELbhX59K4 * f20) - fELbhX59K3;
                                            fZDWsfFRp3 = (f20 * fZDWsfFRp3) - fZDWsfFRp2;
                                        }
                                        GU39Hcg.HicDZW hicDZW = (GU39Hcg.HicDZW) gU39Hcg2;
                                        fjpcyPCD.jAM6dcNA(fELbhX59K4, fZDWsfFRp3, hicDZW.eLbhX59K(), hicDZW.zDWsfFRp());
                                        float f21 = fELbhX59K4;
                                        fELbhX59K4 = hicDZW.eLbhX59K();
                                        fELbhX59K3 = f21;
                                        size = size;
                                        f14 = f14;
                                        i10 = i10;
                                        fZDWsfFRp2 = fZDWsfFRp3;
                                        gU39Hcg2 = gU39Hcg2;
                                        fZDWsfFRp3 = hicDZW.zDWsfFRp();
                                    } else if (gU39Hcg2 instanceof GU39Hcg.JQAVH) {
                                        GU39Hcg.JQAVH jqavh = (GU39Hcg.JQAVH) gU39Hcg2;
                                        float fELbhX59K6 = jqavh.eLbhX59K() + fELbhX59K4;
                                        float fZDWsfFRp7 = jqavh.zDWsfFRp() + fZDWsfFRp3;
                                        gU39Hcg2 = gU39Hcg2;
                                        size = size;
                                        i10 = i10;
                                        f14 = f14;
                                        aXYSYCVY(fjpcyPCD, fELbhX59K4, fZDWsfFRp3, fELbhX59K6, fZDWsfFRp7, jqavh.ivfTYNl(), jqavh.dUI84(), jqavh.osx7Pl0E(), jqavh.oZ7qYn(), jqavh.rjljd6i());
                                        fELbhX59K3 = fELbhX59K6;
                                        fELbhX59K4 = fELbhX59K3;
                                        fZDWsfFRp2 = fZDWsfFRp7;
                                    } else {
                                        size = size;
                                        f14 = f14;
                                        i10 = i10;
                                        gU39Hcg2 = gU39Hcg2;
                                        if (gU39Hcg2 instanceof GU39Hcg.MY3jR) {
                                            GU39Hcg.MY3jR mY3jR = (GU39Hcg.MY3jR) gU39Hcg2;
                                            aXYSYCVY(fjpcyPCD, fELbhX59K4, fZDWsfFRp3, mY3jR.eLbhX59K(), mY3jR.zDWsfFRp(), mY3jR.ivfTYNl(), mY3jR.dUI84(), mY3jR.osx7Pl0E(), mY3jR.oZ7qYn(), mY3jR.rjljd6i());
                                            fELbhX59K3 = mY3jR.eLbhX59K();
                                            fELbhX59K4 = fELbhX59K3;
                                            fZDWsfFRp2 = mY3jR.zDWsfFRp();
                                        }
                                    }
                                    fELbhX59K3 = fELbhX59K;
                                }
                                i10++;
                                fjpcyPCD2 = fjpcyPCD;
                                gU39Hcg = gU39Hcg2;
                                f14 = f14;
                                size = size;
                                list2 = list;
                            }
                            fZDWsfFRp3 += fOsx7Pl0E3;
                            fELbhX59K3 = fELbhX59K2;
                            fZDWsfFRp2 = fIvfTYNl;
                        }
                        fZDWsfFRp3 = fOsx7Pl0E;
                        fELbhX59K4 = fZDWsfFRp;
                    }
                    fZDWsfFRp3 += fOsx7Pl0E2;
                }
                gU39Hcg2 = gU39Hcg2;
                i10++;
                fjpcyPCD2 = fjpcyPCD;
                gU39Hcg = gU39Hcg2;
                f14 = f14;
                size = size;
                list2 = list;
            }
            fZDWsfFRp3 = fZDWsfFRp2;
            i10++;
            fjpcyPCD2 = fjpcyPCD;
            gU39Hcg = gU39Hcg2;
            f14 = f14;
            size = size;
            list2 = list;
        }
        return fjpcyPCD;
    }

    public static final void eszJ2B0a(FjpcyPCD fjpcyPCD, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, double d18) {
        double d19 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d18 * d19) / 3.141592653589793d));
        double dCos = Math.cos(d16);
        double dSin = Math.sin(d16);
        double dCos2 = Math.cos(d17);
        double dSin2 = Math.sin(d17);
        double d20 = -d12;
        double d21 = d20 * dCos;
        double d22 = d13 * dSin;
        double d23 = (d21 * dSin2) - (d22 * dCos2);
        double d24 = d20 * dSin;
        double d25 = d13 * dCos;
        double d26 = (dSin2 * d24) + (dCos2 * d25);
        double d27 = d18 / ((double) iCeil);
        double d28 = d26;
        double d29 = d23;
        int i10 = 0;
        double d30 = d14;
        double d31 = d15;
        double d32 = d17;
        while (i10 < iCeil) {
            double d33 = d32 + d27;
            double dSin3 = Math.sin(d33);
            double dCos3 = Math.cos(d33);
            int i11 = i10;
            double d34 = (d10 + ((d12 * dCos) * dCos3)) - (d22 * dSin3);
            double d35 = d19;
            double d36 = d11 + (d12 * dSin * dCos3) + (d25 * dSin3);
            double d37 = (d21 * dSin3) - (d22 * dCos3);
            double d38 = (dSin3 * d24) + (dCos3 * d25);
            double d39 = d33 - d32;
            int i12 = iCeil;
            double dTan = Math.tan(d39 / ((double) 2));
            double dSin4 = (Math.sin(d39) * (Math.sqrt(d35 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            fjpcyPCD.eLbhX59K((float) (d30 + (d29 * dSin4)), (float) (d31 + (d28 * dSin4)), (float) (d34 - (dSin4 * d37)), (float) (d36 - (dSin4 * d38)), (float) d34, (float) d36);
            dSin = dSin;
            d27 = d27;
            d30 = d34;
            d31 = d36;
            i10 = i11 + 1;
            d32 = d33;
            d28 = d38;
            iCeil = i12;
            d29 = d37;
            dCos = dCos;
            d19 = d35;
        }
    }
}
