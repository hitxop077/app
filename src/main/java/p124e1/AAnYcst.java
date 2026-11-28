package p124e1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final p095d1.AAnYcst eszJ2B0a;
    public final int ivfTYNl;
    public final int osx7Pl0E;
    public final int zDWsfFRp;

    public AAnYcst(p095d1.AAnYcst aAnYcst) {
        this(aAnYcst, 10, aAnYcst.uYRSwDm() / 2, aAnYcst.rjljd6i() / 2);
    }

    public final boolean aXYSYCVY(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            while (i10 <= i11) {
                if (this.eszJ2B0a.ivfTYNl(i10, i12)) {
                    return true;
                }
                i10++;
            }
            return false;
        }
        while (i10 <= i11) {
            if (this.eszJ2B0a.ivfTYNl(i12, i10)) {
                return true;
            }
            i10++;
        }
        return false;
    }

    public NUIvmoc[] eLbhX59K() throws Bv3FS {
        int i10 = this.zDWsfFRp;
        int i11 = this.ivfTYNl;
        int i12 = this.dUI84;
        int i13 = this.osx7Pl0E;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = true;
        while (z16) {
            boolean z17 = false;
            boolean zAXYSYCVY = true;
            while (true) {
                if ((!zAXYSYCVY && z11) || i11 >= this.eLbhX59K) {
                    break;
                }
                zAXYSYCVY = aXYSYCVY(i12, i13, i11, false);
                if (zAXYSYCVY) {
                    i11++;
                    z11 = true;
                    z17 = true;
                } else if (!z11) {
                    i11++;
                }
            }
            if (i11 < this.eLbhX59K) {
                boolean zAXYSYCVY2 = true;
                while (true) {
                    if ((!zAXYSYCVY2 && z12) || i13 >= this.aXYSYCVY) {
                        break;
                    }
                    zAXYSYCVY2 = aXYSYCVY(i10, i11, i13, true);
                    if (zAXYSYCVY2) {
                        i13++;
                        z12 = true;
                        z17 = true;
                    } else if (!z12) {
                        i13++;
                    }
                }
                if (i13 < this.aXYSYCVY) {
                    boolean zAXYSYCVY3 = true;
                    while (true) {
                        if ((!zAXYSYCVY3 && z13) || i10 < 0) {
                            break;
                        }
                        zAXYSYCVY3 = aXYSYCVY(i12, i13, i10, false);
                        if (zAXYSYCVY3) {
                            i10--;
                            z13 = true;
                            z17 = true;
                        } else if (!z13) {
                            i10--;
                        }
                    }
                    if (i10 >= 0) {
                        z16 = z17;
                        boolean zAXYSYCVY4 = true;
                        while (true) {
                            if ((!zAXYSYCVY4 && z15) || i12 < 0) {
                                break;
                            }
                            zAXYSYCVY4 = aXYSYCVY(i10, i11, i12, true);
                            if (zAXYSYCVY4) {
                                i12--;
                                z16 = true;
                                z15 = true;
                            } else if (!z15) {
                                i12--;
                            }
                        }
                        if (i12 >= 0) {
                            if (z16) {
                                z14 = true;
                            }
                        }
                    }
                }
            }
            z10 = true;
            break;
        }
        if (z10 || !z14) {
            throw Bv3FS.getNotFoundInstance();
        }
        int i14 = i11 - i10;
        NUIvmoc nUIvmocZDWsfFRp = null;
        NUIvmoc nUIvmocZDWsfFRp2 = null;
        for (int i15 = 1; nUIvmocZDWsfFRp2 == null && i15 < i14; i15++) {
            nUIvmocZDWsfFRp2 = zDWsfFRp(i10, i13 - i15, i10 + i15, i13);
        }
        if (nUIvmocZDWsfFRp2 == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        NUIvmoc nUIvmocZDWsfFRp3 = null;
        for (int i16 = 1; nUIvmocZDWsfFRp3 == null && i16 < i14; i16++) {
            nUIvmocZDWsfFRp3 = zDWsfFRp(i10, i12 + i16, i10 + i16, i12);
        }
        if (nUIvmocZDWsfFRp3 == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        NUIvmoc nUIvmocZDWsfFRp4 = null;
        for (int i17 = 1; nUIvmocZDWsfFRp4 == null && i17 < i14; i17++) {
            nUIvmocZDWsfFRp4 = zDWsfFRp(i11, i12 + i17, i11 - i17, i12);
        }
        if (nUIvmocZDWsfFRp4 == null) {
            throw Bv3FS.getNotFoundInstance();
        }
        for (int i18 = 1; nUIvmocZDWsfFRp == null && i18 < i14; i18++) {
            nUIvmocZDWsfFRp = zDWsfFRp(i11, i13 - i18, i11 - i18, i13);
        }
        if (nUIvmocZDWsfFRp != null) {
            return eszJ2B0a(nUIvmocZDWsfFRp, nUIvmocZDWsfFRp2, nUIvmocZDWsfFRp4, nUIvmocZDWsfFRp3);
        }
        throw Bv3FS.getNotFoundInstance();
    }

    public final NUIvmoc[] eszJ2B0a(NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4) {
        float fELbhX59K = nUIvmoc.eLbhX59K();
        float fZDWsfFRp = nUIvmoc.zDWsfFRp();
        float fELbhX59K2 = nUIvmoc2.eLbhX59K();
        float fZDWsfFRp2 = nUIvmoc2.zDWsfFRp();
        float fELbhX59K3 = nUIvmoc3.eLbhX59K();
        float fZDWsfFRp3 = nUIvmoc3.zDWsfFRp();
        float fELbhX59K4 = nUIvmoc4.eLbhX59K();
        float fZDWsfFRp4 = nUIvmoc4.zDWsfFRp();
        return fELbhX59K < ((float) this.eLbhX59K) / 2.0f ? new NUIvmoc[]{new NUIvmoc(fELbhX59K4 - 1.0f, fZDWsfFRp4 + 1.0f), new NUIvmoc(fELbhX59K2 + 1.0f, fZDWsfFRp2 + 1.0f), new NUIvmoc(fELbhX59K3 - 1.0f, fZDWsfFRp3 - 1.0f), new NUIvmoc(fELbhX59K + 1.0f, fZDWsfFRp - 1.0f)} : new NUIvmoc[]{new NUIvmoc(fELbhX59K4 + 1.0f, fZDWsfFRp4 + 1.0f), new NUIvmoc(fELbhX59K2 + 1.0f, fZDWsfFRp2 - 1.0f), new NUIvmoc(fELbhX59K3 - 1.0f, fZDWsfFRp3 + 1.0f), new NUIvmoc(fELbhX59K - 1.0f, fZDWsfFRp - 1.0f)};
    }

    public final NUIvmoc zDWsfFRp(float f10, float f11, float f12, float f13) {
        int iELbhX59K = MY3jR.eLbhX59K(MY3jR.eszJ2B0a(f10, f11, f12, f13));
        float f14 = iELbhX59K;
        float f15 = (f12 - f10) / f14;
        float f16 = (f13 - f11) / f14;
        for (int i10 = 0; i10 < iELbhX59K; i10++) {
            float f17 = i10;
            int iELbhX59K2 = MY3jR.eLbhX59K((f17 * f15) + f10);
            int iELbhX59K3 = MY3jR.eLbhX59K((f17 * f16) + f11);
            if (this.eszJ2B0a.ivfTYNl(iELbhX59K2, iELbhX59K3)) {
                return new NUIvmoc(iELbhX59K2, iELbhX59K3);
            }
        }
        return null;
    }

    public AAnYcst(p095d1.AAnYcst aAnYcst, int i10, int i11, int i12) throws Bv3FS {
        this.eszJ2B0a = aAnYcst;
        int iRjljd6i = aAnYcst.rjljd6i();
        this.aXYSYCVY = iRjljd6i;
        int iUYRSwDm = aAnYcst.uYRSwDm();
        this.eLbhX59K = iUYRSwDm;
        int i13 = i10 / 2;
        int i14 = i11 - i13;
        this.zDWsfFRp = i14;
        int i15 = i11 + i13;
        this.ivfTYNl = i15;
        int i16 = i12 - i13;
        this.dUI84 = i16;
        int i17 = i12 + i13;
        this.osx7Pl0E = i17;
        if (i16 < 0 || i14 < 0 || i17 >= iRjljd6i || i15 >= iUYRSwDm) {
            throw Bv3FS.getNotFoundInstance();
        }
    }
}
