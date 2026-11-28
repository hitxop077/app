package olb60wb;

import com.paytm.network.utils.CJRNetworkConstants;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements LNd998w.MY3jR {
    public MY3jR ivfTYNl;
    public HicDZW eszJ2B0a = null;
    public float aXYSYCVY = 0.0f;
    public boolean eLbhX59K = false;
    public ArrayList zDWsfFRp = new ArrayList();
    public boolean osx7Pl0E = false;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY(HicDZW hicDZW, float f10);

        void clear();

        int dUI84();

        boolean eLbhX59K(HicDZW hicDZW);

        HicDZW eszJ2B0a(int i10);

        void ivfTYNl();

        float oZ7qYn(HicDZW hicDZW, boolean z10);

        float osx7Pl0E(AAnYcst aAnYcst, boolean z10);

        void qLLw0g(HicDZW hicDZW, float f10, boolean z10);

        float rjljd6i(int i10);

        void zDWsfFRp(float f10);

        float zPJpxWz(HicDZW hicDZW);
    }

    public AAnYcst() {
    }

    @Override // olb60wb.LNd998w.MY3jR
    public void aXYSYCVY(LNd998w.MY3jR mY3jR) {
        if (mY3jR instanceof AAnYcst) {
            AAnYcst aAnYcst = (AAnYcst) mY3jR;
            this.eszJ2B0a = null;
            this.ivfTYNl.clear();
            for (int i10 = 0; i10 < aAnYcst.ivfTYNl.dUI84(); i10++) {
                this.ivfTYNl.qLLw0g(aAnYcst.ivfTYNl.eszJ2B0a(i10), aAnYcst.ivfTYNl.rjljd6i(i10), true);
            }
        }
    }

    public HicDZW bsO5Vo(HicDZW hicDZW) {
        return sMxPLer(null, hicDZW);
    }

    public void c1pvtY(HicDZW hicDZW) {
        HicDZW hicDZW2 = this.eszJ2B0a;
        if (hicDZW2 != null) {
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            this.eszJ2B0a.zYD7SXW6 = -1;
            this.eszJ2B0a = null;
        }
        float fOZ7qYn = this.ivfTYNl.oZ7qYn(hicDZW, true) * (-1.0f);
        this.eszJ2B0a = hicDZW;
        if (fOZ7qYn == 1.0f) {
            return;
        }
        this.aXYSYCVY /= fOZ7qYn;
        this.ivfTYNl.zDWsfFRp(fOZ7qYn);
    }

    @Override // olb60wb.LNd998w.MY3jR
    public void clear() {
        this.ivfTYNl.clear();
        this.eszJ2B0a = null;
        this.aXYSYCVY = 0.0f;
    }

    public HicDZW dUI84(LNd998w lNd998w) {
        int iDUI84 = this.ivfTYNl.dUI84();
        HicDZW hicDZW = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        HicDZW hicDZW2 = null;
        for (int i10 = 0; i10 < iDUI84; i10++) {
            float fRjljd6i = this.ivfTYNl.rjljd6i(i10);
            HicDZW hicDZWEszJ2B0a = this.ivfTYNl.eszJ2B0a(i10);
            if (hicDZWEszJ2B0a.i2VlO == HicDZW.MY3jR.UNRESTRICTED) {
                if (hicDZW == null || f10 > fRjljd6i) {
                    boolean zN84TFkA9 = n84TFkA9(hicDZWEszJ2B0a, lNd998w);
                    z10 = zN84TFkA9;
                    f10 = fRjljd6i;
                    hicDZW = hicDZWEszJ2B0a;
                } else if (!z10 && n84TFkA9(hicDZWEszJ2B0a, lNd998w)) {
                    f10 = fRjljd6i;
                    hicDZW = hicDZWEszJ2B0a;
                    z10 = true;
                }
            } else if (hicDZW == null && fRjljd6i < 0.0f) {
                if (hicDZW2 == null || f11 > fRjljd6i) {
                    boolean zN84TFkA10 = n84TFkA9(hicDZWEszJ2B0a, lNd998w);
                    z11 = zN84TFkA10;
                    f11 = fRjljd6i;
                    hicDZW2 = hicDZWEszJ2B0a;
                } else if (!z11 && n84TFkA9(hicDZWEszJ2B0a, lNd998w)) {
                    f11 = fRjljd6i;
                    hicDZW2 = hicDZWEszJ2B0a;
                    z11 = true;
                }
            }
        }
        return hicDZW != null ? hicDZW : hicDZW2;
    }

    public void eImdmIyv() {
        this.eszJ2B0a = null;
        this.ivfTYNl.clear();
        this.aXYSYCVY = 0.0f;
        this.osx7Pl0E = false;
    }

    @Override // olb60wb.LNd998w.MY3jR
    public HicDZW eLbhX59K(LNd998w lNd998w, boolean[] zArr) {
        return sMxPLer(zArr, null);
    }

    public void eTQUrp(LNd998w lNd998w, HicDZW hicDZW, boolean z10) {
        if (hicDZW == null || !hicDZW.vskcqLTQ) {
            return;
        }
        this.aXYSYCVY += hicDZW.fdmP9GD * this.ivfTYNl.zPJpxWz(hicDZW);
        this.ivfTYNl.oZ7qYn(hicDZW, z10);
        if (z10) {
            hicDZW.oZ7qYn(this);
        }
        if (LNd998w.oyaOvpOs && this.ivfTYNl.dUI84() == 0) {
            this.osx7Pl0E = true;
            lNd998w.eszJ2B0a = true;
        }
    }

    @Override // olb60wb.LNd998w.MY3jR
    public void eszJ2B0a(HicDZW hicDZW) {
        int i10 = hicDZW.xINpNt2d;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.ivfTYNl.aXYSYCVY(hicDZW, f10);
    }

    @Override // olb60wb.LNd998w.MY3jR
    public HicDZW getKey() {
        return this.eszJ2B0a;
    }

    @Override // olb60wb.LNd998w.MY3jR
    public boolean isEmpty() {
        return this.eszJ2B0a == null && this.aXYSYCVY == 0.0f && this.ivfTYNl.dUI84() == 0;
    }

    public AAnYcst ivfTYNl(HicDZW hicDZW, int i10) {
        this.ivfTYNl.aXYSYCVY(hicDZW, i10);
        return this;
    }

    public void jAM6dcNA() {
        float f10 = this.aXYSYCVY;
        if (f10 < 0.0f) {
            this.aXYSYCVY = f10 * (-1.0f);
            this.ivfTYNl.ivfTYNl();
        }
    }

    public void jdF33N(LNd998w lNd998w) {
        if (lNd998w.dUI84.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iDUI84 = this.ivfTYNl.dUI84();
            for (int i10 = 0; i10 < iDUI84; i10++) {
                HicDZW hicDZWEszJ2B0a = this.ivfTYNl.eszJ2B0a(i10);
                if (hicDZWEszJ2B0a.zYD7SXW6 != -1 || hicDZWEszJ2B0a.vskcqLTQ || hicDZWEszJ2B0a.xnFvJEz) {
                    this.zDWsfFRp.add(hicDZWEszJ2B0a);
                }
            }
            int size = this.zDWsfFRp.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    HicDZW hicDZW = (HicDZW) this.zDWsfFRp.get(i11);
                    if (hicDZW.vskcqLTQ) {
                        eTQUrp(lNd998w, hicDZW, true);
                    } else if (hicDZW.xnFvJEz) {
                        wtGiK9b(lNd998w, hicDZW, true);
                    } else {
                        nyeBEo(lNd998w, lNd998w.dUI84[hicDZW.zYD7SXW6], true);
                    }
                }
                this.zDWsfFRp.clear();
            } else {
                z10 = true;
            }
        }
        if (LNd998w.oyaOvpOs && this.eszJ2B0a != null && this.ivfTYNl.dUI84() == 0) {
            this.osx7Pl0E = true;
            lNd998w.eszJ2B0a = true;
        }
    }

    public String mK94T() {
        boolean z10;
        String str = (this.eszJ2B0a == null ? "0" : "" + this.eszJ2B0a) + " = ";
        if (this.aXYSYCVY != 0.0f) {
            str = str + this.aXYSYCVY;
            z10 = true;
        } else {
            z10 = false;
        }
        int iDUI84 = this.ivfTYNl.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            HicDZW hicDZWEszJ2B0a = this.ivfTYNl.eszJ2B0a(i10);
            if (hicDZWEszJ2B0a != null) {
                float fRjljd6i = this.ivfTYNl.rjljd6i(i10);
                if (fRjljd6i != 0.0f) {
                    String string = hicDZWEszJ2B0a.toString();
                    if (z10) {
                        if (fRjljd6i > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fRjljd6i *= -1.0f;
                        }
                    } else if (fRjljd6i < 0.0f) {
                        str = str + "- ";
                        fRjljd6i *= -1.0f;
                    }
                    str = fRjljd6i == 1.0f ? str + string : str + fRjljd6i + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
    }

    public AAnYcst mTWLV(HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.aXYSYCVY = i10;
        }
        if (z10) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW3, 1.0f);
            return this;
        }
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, 1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW3, -1.0f);
        return this;
    }

    public final boolean n84TFkA9(HicDZW hicDZW, LNd998w lNd998w) {
        return hicDZW.bBHqyf <= 1;
    }

    public void nyeBEo(LNd998w lNd998w, AAnYcst aAnYcst, boolean z10) {
        this.aXYSYCVY += aAnYcst.aXYSYCVY * this.ivfTYNl.osx7Pl0E(aAnYcst, z10);
        if (z10) {
            aAnYcst.eszJ2B0a.oZ7qYn(this);
        }
        if (LNd998w.oyaOvpOs && this.eszJ2B0a != null && this.ivfTYNl.dUI84() == 0) {
            this.osx7Pl0E = true;
            lNd998w.eszJ2B0a = true;
        }
    }

    public AAnYcst oZ7qYn(HicDZW hicDZW, HicDZW hicDZW2, int i10, float f10, HicDZW hicDZW3, HicDZW hicDZW4, int i11) {
        if (hicDZW2 == hicDZW3) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW4, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW3, -1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.aXYSYCVY = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
                this.ivfTYNl.aXYSYCVY(hicDZW2, 1.0f);
                this.aXYSYCVY = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.ivfTYNl.aXYSYCVY(hicDZW4, -1.0f);
                this.ivfTYNl.aXYSYCVY(hicDZW3, 1.0f);
                this.aXYSYCVY = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.ivfTYNl.aXYSYCVY(hicDZW, f11 * 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, f11 * (-1.0f));
            this.ivfTYNl.aXYSYCVY(hicDZW3, (-1.0f) * f10);
            this.ivfTYNl.aXYSYCVY(hicDZW4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.aXYSYCVY = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    public boolean osx7Pl0E(LNd998w lNd998w) {
        boolean z10;
        HicDZW hicDZWDUI84 = dUI84(lNd998w);
        if (hicDZWDUI84 == null) {
            z10 = true;
        } else {
            c1pvtY(hicDZWDUI84);
            z10 = false;
        }
        if (this.ivfTYNl.dUI84() == 0) {
            this.osx7Pl0E = true;
        }
        return z10;
    }

    public boolean oyaOvpOs(HicDZW hicDZW) {
        return this.ivfTYNl.eLbhX59K(hicDZW);
    }

    public AAnYcst q1ORKN(float f10, float f11, float f12, HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, HicDZW hicDZW4) {
        this.aXYSYCVY = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW4, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.ivfTYNl.aXYSYCVY(hicDZW3, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW4, f13);
        this.ivfTYNl.aXYSYCVY(hicDZW3, -f13);
        return this;
    }

    public AAnYcst qLLw0g(HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, HicDZW hicDZW4, float f10) {
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, 1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW3, f10);
        this.ivfTYNl.aXYSYCVY(hicDZW4, -f10);
        return this;
    }

    public AAnYcst rJCQt16(HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, HicDZW hicDZW4, float f10) {
        this.ivfTYNl.aXYSYCVY(hicDZW3, 0.5f);
        this.ivfTYNl.aXYSYCVY(hicDZW4, 0.5f);
        this.ivfTYNl.aXYSYCVY(hicDZW, -0.5f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, -0.5f);
        this.aXYSYCVY = -f10;
        return this;
    }

    public AAnYcst rjljd6i(HicDZW hicDZW, int i10) {
        this.eszJ2B0a = hicDZW;
        float f10 = i10;
        hicDZW.fdmP9GD = f10;
        this.aXYSYCVY = f10;
        this.osx7Pl0E = true;
        return this;
    }

    public boolean rtsRj() {
        HicDZW hicDZW = this.eszJ2B0a;
        if (hicDZW != null) {
            return hicDZW.i2VlO == HicDZW.MY3jR.UNRESTRICTED || this.aXYSYCVY >= 0.0f;
        }
        return false;
    }

    public final HicDZW sMxPLer(boolean[] zArr, HicDZW hicDZW) {
        HicDZW.MY3jR mY3jR;
        int iDUI84 = this.ivfTYNl.dUI84();
        HicDZW hicDZW2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iDUI84; i10++) {
            float fRjljd6i = this.ivfTYNl.rjljd6i(i10);
            if (fRjljd6i < 0.0f) {
                HicDZW hicDZWEszJ2B0a = this.ivfTYNl.eszJ2B0a(i10);
                if ((zArr == null || !zArr[hicDZWEszJ2B0a.gmzPK]) && hicDZWEszJ2B0a != hicDZW && (((mY3jR = hicDZWEszJ2B0a.i2VlO) == HicDZW.MY3jR.SLACK || mY3jR == HicDZW.MY3jR.ERROR) && fRjljd6i < f10)) {
                    f10 = fRjljd6i;
                    hicDZW2 = hicDZWEszJ2B0a;
                }
            }
        }
        return hicDZW2;
    }

    public String toString() {
        return mK94T();
    }

    public AAnYcst uTIfLNK0(HicDZW hicDZW, int i10) {
        if (i10 < 0) {
            this.aXYSYCVY = i10 * (-1);
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            return this;
        }
        this.aXYSYCVY = i10;
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        return this;
    }

    public AAnYcst uYRSwDm(HicDZW hicDZW, HicDZW hicDZW2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.aXYSYCVY = i10;
        }
        if (z10) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            return this;
        }
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, 1.0f);
        return this;
    }

    public void wtGiK9b(LNd998w lNd998w, HicDZW hicDZW, boolean z10) {
        if (hicDZW == null || !hicDZW.xnFvJEz) {
            return;
        }
        float fZPJpxWz = this.ivfTYNl.zPJpxWz(hicDZW);
        this.aXYSYCVY += hicDZW.sRtu3PUY * fZPJpxWz;
        this.ivfTYNl.oZ7qYn(hicDZW, z10);
        if (z10) {
            hicDZW.oZ7qYn(this);
        }
        this.ivfTYNl.qLLw0g(lNd998w.uYRSwDm.zDWsfFRp[hicDZW.cOkM2], fZPJpxWz, z10);
        if (LNd998w.oyaOvpOs && this.ivfTYNl.dUI84() == 0) {
            this.osx7Pl0E = true;
            lNd998w.eszJ2B0a = true;
        }
    }

    public AAnYcst yxejkub(HicDZW hicDZW, HicDZW hicDZW2, HicDZW hicDZW3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.aXYSYCVY = i10;
        }
        if (z10) {
            this.ivfTYNl.aXYSYCVY(hicDZW, 1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW2, -1.0f);
            this.ivfTYNl.aXYSYCVY(hicDZW3, -1.0f);
            return this;
        }
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, 1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW3, 1.0f);
        return this;
    }

    public AAnYcst zDWsfFRp(LNd998w lNd998w, int i10) {
        this.ivfTYNl.aXYSYCVY(lNd998w.yxejkub(i10, "ep"), 1.0f);
        this.ivfTYNl.aXYSYCVY(lNd998w.yxejkub(i10, "em"), -1.0f);
        return this;
    }

    public AAnYcst zPJpxWz(HicDZW hicDZW, HicDZW hicDZW2, float f10) {
        this.ivfTYNl.aXYSYCVY(hicDZW, -1.0f);
        this.ivfTYNl.aXYSYCVY(hicDZW2, f10);
        return this;
    }

    public AAnYcst(RFQ3AA8 rfq3aa8) {
        this.ivfTYNl = new olb60wb.MY3jR(this, rfq3aa8);
    }
}
