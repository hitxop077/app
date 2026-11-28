package olb60wb;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public static boolean bsO5Vo = false;
    public static long c1pvtY = 0;
    public static long eImdmIyv = 0;
    public static boolean jAM6dcNA = false;
    public static boolean n84TFkA9 = true;
    public static boolean oyaOvpOs = true;
    public static boolean rtsRj = true;
    public static int sMxPLer = 1000;
    public olb60wb.AAnYcst[] dUI84;
    public MY3jR rJCQt16;
    public final RFQ3AA8 uYRSwDm;
    public MY3jR zDWsfFRp;
    public boolean eszJ2B0a = false;
    public int aXYSYCVY = 0;
    public HashMap eLbhX59K = null;
    public int ivfTYNl = 32;
    public int osx7Pl0E = 32;
    public boolean oZ7qYn = false;
    public boolean rjljd6i = false;
    public boolean[] zPJpxWz = new boolean[32];
    public int qLLw0g = 1;
    public int q1ORKN = 0;
    public int uTIfLNK0 = 32;
    public HicDZW[] yxejkub = new HicDZW[sMxPLer];
    public int mTWLV = 0;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst extends olb60wb.AAnYcst {
        public AAnYcst(RFQ3AA8 rfq3aa8) {
            this.ivfTYNl = new JQAVH(this, rfq3aa8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(MY3jR mY3jR);

        void clear();

        HicDZW eLbhX59K(LNd998w lNd998w, boolean[] zArr);

        void eszJ2B0a(HicDZW hicDZW);

        HicDZW getKey();

        boolean isEmpty();
    }

    public LNd998w() {
        this.dUI84 = null;
        this.dUI84 = new olb60wb.AAnYcst[32];
        jdF33N();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.uYRSwDm = rfq3aa8;
        this.zDWsfFRp = new GU39Hcg(rfq3aa8);
        if (bsO5Vo) {
            this.rJCQt16 = new AAnYcst(rfq3aa8);
        } else {
            this.rJCQt16 = new olb60wb.AAnYcst(rfq3aa8);
        }
    }

    public static N1vNRFSd c1pvtY() {
        return null;
    }

    public static olb60wb.AAnYcst rtsRj(LNd998w lNd998w, HicDZW hicDZW, HicDZW hicDZW2, float f10) {
        return lNd998w.jAM6dcNA().zPJpxWz(hicDZW, hicDZW2, f10);
    }

    public void aXYSYCVY(nxhfvpq.N1vNRFSd n1vNRFSd, nxhfvpq.N1vNRFSd n1vNRFSd2, float f10, int i10) {
        nxhfvpq.LNd998w.AAnYcst aAnYcst = nxhfvpq.LNd998w.AAnYcst.LEFT;
        HicDZW hicDZWRJCQt16 = rJCQt16(n1vNRFSd.rJCQt16(aAnYcst));
        nxhfvpq.LNd998w.AAnYcst aAnYcst2 = nxhfvpq.LNd998w.AAnYcst.TOP;
        HicDZW hicDZWRJCQt17 = rJCQt16(n1vNRFSd.rJCQt16(aAnYcst2));
        nxhfvpq.LNd998w.AAnYcst aAnYcst3 = nxhfvpq.LNd998w.AAnYcst.RIGHT;
        HicDZW hicDZWRJCQt18 = rJCQt16(n1vNRFSd.rJCQt16(aAnYcst3));
        nxhfvpq.LNd998w.AAnYcst aAnYcst4 = nxhfvpq.LNd998w.AAnYcst.BOTTOM;
        HicDZW hicDZWRJCQt19 = rJCQt16(n1vNRFSd.rJCQt16(aAnYcst4));
        HicDZW hicDZWRJCQt110 = rJCQt16(n1vNRFSd2.rJCQt16(aAnYcst));
        HicDZW hicDZWRJCQt111 = rJCQt16(n1vNRFSd2.rJCQt16(aAnYcst2));
        HicDZW hicDZWRJCQt112 = rJCQt16(n1vNRFSd2.rJCQt16(aAnYcst3));
        HicDZW hicDZWRJCQt113 = rJCQt16(n1vNRFSd2.rJCQt16(aAnYcst4));
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        double d10 = f10;
        double d11 = i10;
        aAnYcstJAM6dcNA.rJCQt16(hicDZWRJCQt17, hicDZWRJCQt19, hicDZWRJCQt111, hicDZWRJCQt113, (float) (Math.sin(d10) * d11));
        zDWsfFRp(aAnYcstJAM6dcNA);
        olb60wb.AAnYcst aAnYcstJAM6dcNA2 = jAM6dcNA();
        aAnYcstJAM6dcNA2.rJCQt16(hicDZWRJCQt16, hicDZWRJCQt18, hicDZWRJCQt110, hicDZWRJCQt112, (float) (Math.cos(d10) * d11));
        zDWsfFRp(aAnYcstJAM6dcNA2);
    }

    public void dUI84(HicDZW hicDZW, HicDZW hicDZW2, int i10, boolean z10) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        HicDZW hicDZWOyaOvpOs = oyaOvpOs();
        hicDZWOyaOvpOs.xINpNt2d = 0;
        aAnYcstJAM6dcNA.yxejkub(hicDZW, hicDZW2, hicDZWOyaOvpOs, i10);
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public int eImdmIyv(Object obj) {
        HicDZW hicDZWRjljd6i = ((nxhfvpq.LNd998w) obj).rjljd6i();
        if (hicDZWRjljd6i != null) {
            return (int) (hicDZWRjljd6i.fdmP9GD + 0.5f);
        }
        return 0;
    }

    public void eLbhX59K(HicDZW hicDZW, HicDZW hicDZW2, int i10, float f10, HicDZW hicDZW3, HicDZW hicDZW4, int i11, int i12) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        aAnYcstJAM6dcNA.oZ7qYn(hicDZW, hicDZW2, i10, f10, hicDZW3, hicDZW4, i11);
        if (i12 != 8) {
            aAnYcstJAM6dcNA.zDWsfFRp(this, i12);
        }
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public void eTQUrp() {
        if (this.zDWsfFRp.isEmpty()) {
            uYRSwDm();
            return;
        }
        if (!this.oZ7qYn && !this.rjljd6i) {
            nyeBEo(this.zDWsfFRp);
            return;
        }
        for (int i10 = 0; i10 < this.q1ORKN; i10++) {
            if (!this.dUI84[i10].osx7Pl0E) {
                nyeBEo(this.zDWsfFRp);
                return;
            }
        }
        uYRSwDm();
    }

    public final HicDZW eszJ2B0a(HicDZW.MY3jR mY3jR, String str) {
        HicDZW hicDZW = (HicDZW) this.uYRSwDm.eLbhX59K.acquire();
        if (hicDZW == null) {
            hicDZW = new HicDZW(mY3jR, str);
            hicDZW.qLLw0g(mY3jR, str);
        } else {
            hicDZW.rjljd6i();
            hicDZW.qLLw0g(mY3jR, str);
        }
        int i10 = this.mTWLV;
        int i11 = sMxPLer;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            sMxPLer = i12;
            this.yxejkub = (HicDZW[]) Arrays.copyOf(this.yxejkub, i12);
        }
        HicDZW[] hicDZWArr = this.yxejkub;
        int i13 = this.mTWLV;
        this.mTWLV = i13 + 1;
        hicDZWArr[i13] = hicDZW;
        return hicDZW;
    }

    public void gA0EO() {
        RFQ3AA8 rfq3aa8;
        int i10 = 0;
        while (true) {
            rfq3aa8 = this.uYRSwDm;
            HicDZW[] hicDZWArr = rfq3aa8.zDWsfFRp;
            if (i10 >= hicDZWArr.length) {
                break;
            }
            HicDZW hicDZW = hicDZWArr[i10];
            if (hicDZW != null) {
                hicDZW.rjljd6i();
            }
            i10++;
        }
        rfq3aa8.eLbhX59K.aXYSYCVY(this.yxejkub, this.mTWLV);
        this.mTWLV = 0;
        Arrays.fill(this.uYRSwDm.zDWsfFRp, (Object) null);
        HashMap map = this.eLbhX59K;
        if (map != null) {
            map.clear();
        }
        this.aXYSYCVY = 0;
        this.zDWsfFRp.clear();
        this.qLLw0g = 1;
        for (int i11 = 0; i11 < this.q1ORKN; i11++) {
            olb60wb.AAnYcst aAnYcst = this.dUI84[i11];
            if (aAnYcst != null) {
                aAnYcst.eLbhX59K = false;
            }
        }
        jdF33N();
        this.q1ORKN = 0;
        if (bsO5Vo) {
            this.rJCQt16 = new AAnYcst(this.uYRSwDm);
        } else {
            this.rJCQt16 = new olb60wb.AAnYcst(this.uYRSwDm);
        }
    }

    public olb60wb.AAnYcst ivfTYNl(HicDZW hicDZW, HicDZW hicDZW2, int i10, int i11) {
        if (rtsRj && i11 == 8 && hicDZW2.vskcqLTQ && hicDZW.zYD7SXW6 == -1) {
            hicDZW.zPJpxWz(this, hicDZW2.fdmP9GD + i10);
            return null;
        }
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        aAnYcstJAM6dcNA.uYRSwDm(hicDZW, hicDZW2, i10);
        if (i11 != 8) {
            aAnYcstJAM6dcNA.zDWsfFRp(this, i11);
        }
        zDWsfFRp(aAnYcstJAM6dcNA);
        return aAnYcstJAM6dcNA;
    }

    public olb60wb.AAnYcst jAM6dcNA() {
        olb60wb.AAnYcst aAnYcst;
        if (bsO5Vo) {
            aAnYcst = (olb60wb.AAnYcst) this.uYRSwDm.eszJ2B0a.acquire();
            if (aAnYcst == null) {
                aAnYcst = new AAnYcst(this.uYRSwDm);
                eImdmIyv++;
            } else {
                aAnYcst.eImdmIyv();
            }
        } else {
            aAnYcst = (olb60wb.AAnYcst) this.uYRSwDm.aXYSYCVY.acquire();
            if (aAnYcst == null) {
                aAnYcst = new olb60wb.AAnYcst(this.uYRSwDm);
                c1pvtY++;
            } else {
                aAnYcst.eImdmIyv();
            }
        }
        HicDZW.dUI84();
        return aAnYcst;
    }

    public final void jdF33N() {
        int i10 = 0;
        if (bsO5Vo) {
            while (i10 < this.q1ORKN) {
                olb60wb.AAnYcst aAnYcst = this.dUI84[i10];
                if (aAnYcst != null) {
                    this.uYRSwDm.eszJ2B0a.eszJ2B0a(aAnYcst);
                }
                this.dUI84[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.q1ORKN) {
            olb60wb.AAnYcst aAnYcst2 = this.dUI84[i10];
            if (aAnYcst2 != null) {
                this.uYRSwDm.aXYSYCVY.eszJ2B0a(aAnYcst2);
            }
            this.dUI84[i10] = null;
            i10++;
        }
    }

    public final void mK94T() {
        int i10 = this.ivfTYNl * 2;
        this.ivfTYNl = i10;
        this.dUI84 = (olb60wb.AAnYcst[]) Arrays.copyOf(this.dUI84, i10);
        RFQ3AA8 rfq3aa8 = this.uYRSwDm;
        rfq3aa8.zDWsfFRp = (HicDZW[]) Arrays.copyOf(rfq3aa8.zDWsfFRp, this.ivfTYNl);
        int i11 = this.ivfTYNl;
        this.zPJpxWz = new boolean[i11];
        this.osx7Pl0E = i11;
        this.uTIfLNK0 = i11;
    }

    public HicDZW mTWLV() {
        if (this.qLLw0g + 1 >= this.osx7Pl0E) {
            mK94T();
        }
        HicDZW hicDZWEszJ2B0a = eszJ2B0a(HicDZW.MY3jR.SLACK, null);
        int i10 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i10;
        this.qLLw0g++;
        hicDZWEszJ2B0a.gmzPK = i10;
        this.uYRSwDm.zDWsfFRp[i10] = hicDZWEszJ2B0a;
        return hicDZWEszJ2B0a;
    }

    public final int n84TFkA9(MY3jR mY3jR) {
        float f10;
        for (int i10 = 0; i10 < this.q1ORKN; i10++) {
            olb60wb.AAnYcst aAnYcst = this.dUI84[i10];
            if (aAnYcst.eszJ2B0a.i2VlO != HicDZW.MY3jR.UNRESTRICTED) {
                float f11 = 0.0f;
                if (aAnYcst.aXYSYCVY < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.q1ORKN) {
                                break;
                            }
                            olb60wb.AAnYcst aAnYcst2 = this.dUI84[i12];
                            if (aAnYcst2.eszJ2B0a.i2VlO == HicDZW.MY3jR.UNRESTRICTED || aAnYcst2.osx7Pl0E || aAnYcst2.aXYSYCVY >= f11) {
                                f10 = f11;
                            } else if (n84TFkA9) {
                                int iDUI84 = aAnYcst2.ivfTYNl.dUI84();
                                int i16 = 0;
                                while (i16 < iDUI84) {
                                    HicDZW hicDZWEszJ2B0a = aAnYcst2.ivfTYNl.eszJ2B0a(i16);
                                    float fZPJpxWz = aAnYcst2.ivfTYNl.zPJpxWz(hicDZWEszJ2B0a);
                                    if (fZPJpxWz > f11) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f13 = hicDZWEszJ2B0a.pz7TsV[i17] / fZPJpxWz;
                                            if ((f13 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = hicDZWEszJ2B0a.gmzPK;
                                                i13 = i12;
                                                f12 = f13;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f11;
                                }
                                f10 = f11;
                            } else {
                                f10 = f11;
                                for (int i18 = 1; i18 < this.qLLw0g; i18++) {
                                    HicDZW hicDZW = this.uYRSwDm.zDWsfFRp[i18];
                                    float fZPJpxWz2 = aAnYcst2.ivfTYNl.zPJpxWz(hicDZW);
                                    if (fZPJpxWz2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f14 = hicDZW.pz7TsV[i19] / fZPJpxWz2;
                                            if ((f14 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                i13 = i12;
                                                i14 = i18;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                        }
                        float f15 = f11;
                        if (i13 != -1) {
                            olb60wb.AAnYcst aAnYcst3 = this.dUI84[i13];
                            aAnYcst3.eszJ2B0a.zYD7SXW6 = -1;
                            aAnYcst3.c1pvtY(this.uYRSwDm.zDWsfFRp[i14]);
                            HicDZW hicDZW2 = aAnYcst3.eszJ2B0a;
                            hicDZW2.zYD7SXW6 = i13;
                            hicDZW2.q1ORKN(this, aAnYcst3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.qLLw0g / 2) {
                            z10 = true;
                        }
                        f11 = f15;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    public void nyeBEo(MY3jR mY3jR) {
        n84TFkA9(mY3jR);
        wtGiK9b(mY3jR, false);
        uYRSwDm();
    }

    public void oZ7qYn(HicDZW hicDZW, HicDZW hicDZW2, int i10, int i11) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        HicDZW hicDZWOyaOvpOs = oyaOvpOs();
        hicDZWOyaOvpOs.xINpNt2d = 0;
        aAnYcstJAM6dcNA.yxejkub(hicDZW, hicDZW2, hicDZWOyaOvpOs, i10);
        if (i11 != 8) {
            uTIfLNK0(aAnYcstJAM6dcNA, (int) (aAnYcstJAM6dcNA.ivfTYNl.zPJpxWz(hicDZWOyaOvpOs) * (-1.0f)), i11);
        }
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public void osx7Pl0E(HicDZW hicDZW, int i10) {
        if (rtsRj && hicDZW.zYD7SXW6 == -1) {
            float f10 = i10;
            hicDZW.zPJpxWz(this, f10);
            for (int i11 = 0; i11 < this.aXYSYCVY + 1; i11++) {
                HicDZW hicDZW2 = this.uYRSwDm.zDWsfFRp[i11];
                if (hicDZW2 != null && hicDZW2.xnFvJEz && hicDZW2.cOkM2 == hicDZW.gmzPK) {
                    hicDZW2.zPJpxWz(this, hicDZW2.sRtu3PUY + f10);
                }
            }
            return;
        }
        int i12 = hicDZW.zYD7SXW6;
        if (i12 == -1) {
            olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
            aAnYcstJAM6dcNA.rjljd6i(hicDZW, i10);
            zDWsfFRp(aAnYcstJAM6dcNA);
            return;
        }
        olb60wb.AAnYcst aAnYcst = this.dUI84[i12];
        if (aAnYcst.osx7Pl0E) {
            aAnYcst.aXYSYCVY = i10;
            return;
        }
        if (aAnYcst.ivfTYNl.dUI84() == 0) {
            aAnYcst.osx7Pl0E = true;
            aAnYcst.aXYSYCVY = i10;
        } else {
            olb60wb.AAnYcst aAnYcstJAM6dcNA2 = jAM6dcNA();
            aAnYcstJAM6dcNA2.uTIfLNK0(hicDZW, i10);
            zDWsfFRp(aAnYcstJAM6dcNA2);
        }
    }

    public HicDZW oyaOvpOs() {
        if (this.qLLw0g + 1 >= this.osx7Pl0E) {
            mK94T();
        }
        HicDZW hicDZWEszJ2B0a = eszJ2B0a(HicDZW.MY3jR.SLACK, null);
        int i10 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i10;
        this.qLLw0g++;
        hicDZWEszJ2B0a.gmzPK = i10;
        this.uYRSwDm.zDWsfFRp[i10] = hicDZWEszJ2B0a;
        return hicDZWEszJ2B0a;
    }

    public final void q1ORKN(olb60wb.AAnYcst aAnYcst) {
        int i10;
        if (oyaOvpOs && aAnYcst.osx7Pl0E) {
            aAnYcst.eszJ2B0a.zPJpxWz(this, aAnYcst.aXYSYCVY);
        } else {
            olb60wb.AAnYcst[] aAnYcstArr = this.dUI84;
            int i11 = this.q1ORKN;
            aAnYcstArr[i11] = aAnYcst;
            HicDZW hicDZW = aAnYcst.eszJ2B0a;
            hicDZW.zYD7SXW6 = i11;
            this.q1ORKN = i11 + 1;
            hicDZW.q1ORKN(this, aAnYcst);
        }
        if (oyaOvpOs && this.eszJ2B0a) {
            int i12 = 0;
            while (i12 < this.q1ORKN) {
                if (this.dUI84[i12] == null) {
                    System.out.getClass();
                }
                olb60wb.AAnYcst aAnYcst2 = this.dUI84[i12];
                if (aAnYcst2 != null && aAnYcst2.osx7Pl0E) {
                    aAnYcst2.eszJ2B0a.zPJpxWz(this, aAnYcst2.aXYSYCVY);
                    if (bsO5Vo) {
                        this.uYRSwDm.eszJ2B0a.eszJ2B0a(aAnYcst2);
                    } else {
                        this.uYRSwDm.aXYSYCVY.eszJ2B0a(aAnYcst2);
                    }
                    this.dUI84[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.q1ORKN;
                        if (i13 >= i10) {
                            break;
                        }
                        olb60wb.AAnYcst[] aAnYcstArr2 = this.dUI84;
                        int i15 = i13 - 1;
                        olb60wb.AAnYcst aAnYcst3 = aAnYcstArr2[i13];
                        aAnYcstArr2[i15] = aAnYcst3;
                        HicDZW hicDZW2 = aAnYcst3.eszJ2B0a;
                        if (hicDZW2.zYD7SXW6 == i13) {
                            hicDZW2.zYD7SXW6 = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.dUI84[i14] = null;
                    }
                    this.q1ORKN = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.eszJ2B0a = false;
        }
    }

    public void qLLw0g(HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, HicDZW hicDZW4, float f10, int i10) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        aAnYcstJAM6dcNA.qLLw0g(hicDZW, hicDZW2, hicDZW3, hicDZW4, f10);
        if (i10 != 8) {
            aAnYcstJAM6dcNA.zDWsfFRp(this, i10);
        }
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public HicDZW rJCQt16(Object obj) {
        HicDZW hicDZWRjljd6i = null;
        if (obj == null) {
            return null;
        }
        if (this.qLLw0g + 1 >= this.osx7Pl0E) {
            mK94T();
        }
        if (obj instanceof nxhfvpq.LNd998w) {
            nxhfvpq.LNd998w lNd998w = (nxhfvpq.LNd998w) obj;
            hicDZWRjljd6i = lNd998w.rjljd6i();
            if (hicDZWRjljd6i == null) {
                lNd998w.rtsRj(this.uYRSwDm);
                hicDZWRjljd6i = lNd998w.rjljd6i();
            }
            int i10 = hicDZWRjljd6i.gmzPK;
            if (i10 != -1 && i10 <= this.aXYSYCVY && this.uYRSwDm.zDWsfFRp[i10] != null) {
                return hicDZWRjljd6i;
            }
            if (i10 != -1) {
                hicDZWRjljd6i.rjljd6i();
            }
            int i11 = this.aXYSYCVY + 1;
            this.aXYSYCVY = i11;
            this.qLLw0g++;
            hicDZWRjljd6i.gmzPK = i11;
            hicDZWRjljd6i.i2VlO = HicDZW.MY3jR.UNRESTRICTED;
            this.uYRSwDm.zDWsfFRp[i11] = hicDZWRjljd6i;
        }
        return hicDZWRjljd6i;
    }

    public void rjljd6i(HicDZW hicDZW, HicDZW hicDZW2, int i10, boolean z10) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        HicDZW hicDZWOyaOvpOs = oyaOvpOs();
        hicDZWOyaOvpOs.xINpNt2d = 0;
        aAnYcstJAM6dcNA.mTWLV(hicDZW, hicDZW2, hicDZWOyaOvpOs, i10);
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public RFQ3AA8 sMxPLer() {
        return this.uYRSwDm;
    }

    public void uTIfLNK0(olb60wb.AAnYcst aAnYcst, int i10, int i11) {
        aAnYcst.ivfTYNl(yxejkub(i11, null), i10);
    }

    public final void uYRSwDm() {
        for (int i10 = 0; i10 < this.q1ORKN; i10++) {
            olb60wb.AAnYcst aAnYcst = this.dUI84[i10];
            aAnYcst.eszJ2B0a.fdmP9GD = aAnYcst.aXYSYCVY;
        }
    }

    public final int wtGiK9b(MY3jR mY3jR, boolean z10) {
        for (int i10 = 0; i10 < this.qLLw0g; i10++) {
            this.zPJpxWz[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.qLLw0g * 2) {
                if (mY3jR.getKey() != null) {
                    this.zPJpxWz[mY3jR.getKey().gmzPK] = true;
                }
                HicDZW hicDZWELbhX59K = mY3jR.eLbhX59K(this, this.zPJpxWz);
                if (hicDZWELbhX59K != null) {
                    boolean[] zArr = this.zPJpxWz;
                    int i12 = hicDZWELbhX59K.gmzPK;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (hicDZWELbhX59K != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.q1ORKN; i14++) {
                        olb60wb.AAnYcst aAnYcst = this.dUI84[i14];
                        if (aAnYcst.eszJ2B0a.i2VlO != HicDZW.MY3jR.UNRESTRICTED && !aAnYcst.osx7Pl0E && aAnYcst.oyaOvpOs(hicDZWELbhX59K)) {
                            float fZPJpxWz = aAnYcst.ivfTYNl.zPJpxWz(hicDZWELbhX59K);
                            if (fZPJpxWz < 0.0f) {
                                float f11 = (-aAnYcst.aXYSYCVY) / fZPJpxWz;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        olb60wb.AAnYcst aAnYcst2 = this.dUI84[i13];
                        aAnYcst2.eszJ2B0a.zYD7SXW6 = -1;
                        aAnYcst2.c1pvtY(hicDZWELbhX59K);
                        HicDZW hicDZW = aAnYcst2.eszJ2B0a;
                        hicDZW.zYD7SXW6 = i13;
                        hicDZW.q1ORKN(this, aAnYcst2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    public HicDZW yxejkub(int i10, String str) {
        if (this.qLLw0g + 1 >= this.osx7Pl0E) {
            mK94T();
        }
        HicDZW hicDZWEszJ2B0a = eszJ2B0a(HicDZW.MY3jR.ERROR, str);
        int i11 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i11;
        this.qLLw0g++;
        hicDZWEszJ2B0a.gmzPK = i11;
        hicDZWEszJ2B0a.xINpNt2d = i10;
        this.uYRSwDm.zDWsfFRp[i11] = hicDZWEszJ2B0a;
        this.zDWsfFRp.eszJ2B0a(hicDZWEszJ2B0a);
        return hicDZWEszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void zDWsfFRp(olb60wb.AAnYcst aAnYcst) {
        HicDZW hicDZWBsO5Vo;
        if (aAnYcst == null) {
            return;
        }
        boolean z10 = true;
        if (this.q1ORKN + 1 >= this.uTIfLNK0 || this.qLLw0g + 1 >= this.osx7Pl0E) {
            mK94T();
        }
        boolean z11 = false;
        if (!aAnYcst.osx7Pl0E) {
            aAnYcst.jdF33N(this);
            if (aAnYcst.isEmpty()) {
                return;
            }
            aAnYcst.jAM6dcNA();
            if (aAnYcst.osx7Pl0E(this)) {
                HicDZW hicDZWMTWLV = mTWLV();
                aAnYcst.eszJ2B0a = hicDZWMTWLV;
                int i10 = this.q1ORKN;
                q1ORKN(aAnYcst);
                if (this.q1ORKN == i10 + 1) {
                    this.rJCQt16.aXYSYCVY(aAnYcst);
                    wtGiK9b(this.rJCQt16, true);
                    if (hicDZWMTWLV.zYD7SXW6 == -1) {
                        if (aAnYcst.eszJ2B0a == hicDZWMTWLV && (hicDZWBsO5Vo = aAnYcst.bsO5Vo(hicDZWMTWLV)) != null) {
                            aAnYcst.c1pvtY(hicDZWBsO5Vo);
                        }
                        if (!aAnYcst.osx7Pl0E) {
                            aAnYcst.eszJ2B0a.q1ORKN(this, aAnYcst);
                        }
                        if (bsO5Vo) {
                            this.uYRSwDm.eszJ2B0a.eszJ2B0a(aAnYcst);
                        } else {
                            this.uYRSwDm.aXYSYCVY.eszJ2B0a(aAnYcst);
                        }
                        this.q1ORKN--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!aAnYcst.rtsRj()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        q1ORKN(aAnYcst);
    }

    public void zPJpxWz(HicDZW hicDZW, HicDZW hicDZW2, int i10, int i11) {
        olb60wb.AAnYcst aAnYcstJAM6dcNA = jAM6dcNA();
        HicDZW hicDZWOyaOvpOs = oyaOvpOs();
        hicDZWOyaOvpOs.xINpNt2d = 0;
        aAnYcstJAM6dcNA.mTWLV(hicDZW, hicDZW2, hicDZWOyaOvpOs, i10);
        if (i11 != 8) {
            uTIfLNK0(aAnYcstJAM6dcNA, (int) (aAnYcstJAM6dcNA.ivfTYNl.zPJpxWz(hicDZWOyaOvpOs) * (-1.0f)), i11);
        }
        zDWsfFRp(aAnYcstJAM6dcNA);
    }

    public void bsO5Vo(N1vNRFSd n1vNRFSd) {
    }
}
