package olb60wb;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg extends olb60wb.AAnYcst {
    public int dUI84;
    public HicDZW[] oZ7qYn;
    public RFQ3AA8 q1ORKN;
    public AAnYcst qLLw0g;
    public HicDZW[] rjljd6i;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst {
        public GU39Hcg aXYSYCVY;
        public HicDZW eszJ2B0a;

        public AAnYcst(GU39Hcg gU39Hcg) {
            this.aXYSYCVY = gU39Hcg;
        }

        public void aXYSYCVY(HicDZW hicDZW) {
            this.eszJ2B0a = hicDZW;
        }

        public final boolean eLbhX59K() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.eszJ2B0a.dNE3s[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public boolean eszJ2B0a(HicDZW hicDZW, float f10) {
            boolean z10 = true;
            if (!this.eszJ2B0a.njNibPNp) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = hicDZW.dNE3s[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.eszJ2B0a.dNE3s[i10] = f12;
                    } else {
                        this.eszJ2B0a.dNE3s[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.eszJ2B0a.dNE3s;
                float f13 = fArr[i11] + (hicDZW.dNE3s[i11] * f10);
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.eszJ2B0a.dNE3s[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                GU39Hcg.this.z3luKc(this.eszJ2B0a);
            }
            return false;
        }

        public void ivfTYNl() {
            Arrays.fill(this.eszJ2B0a.dNE3s, 0.0f);
        }

        public String toString() {
            String str = "[ ";
            if (this.eszJ2B0a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    str = str + this.eszJ2B0a.dNE3s[i10] + " ";
                }
            }
            return str + "] " + this.eszJ2B0a;
        }

        public final boolean zDWsfFRp(HicDZW hicDZW) {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = hicDZW.dNE3s[i10];
                float f11 = this.eszJ2B0a.dNE3s[i10];
                if (f11 != f10) {
                    if (f11 < f10) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR implements Comparator {
        public MY3jR() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(HicDZW hicDZW, HicDZW hicDZW2) {
            return hicDZW.gmzPK - hicDZW2.gmzPK;
        }
    }

    public GU39Hcg(RFQ3AA8 rfq3aa8) {
        super(rfq3aa8);
        this.dUI84 = 128;
        this.oZ7qYn = new HicDZW[128];
        this.rjljd6i = new HicDZW[128];
        this.zPJpxWz = 0;
        this.qLLw0g = new AAnYcst(this);
        this.q1ORKN = rfq3aa8;
    }

    @Override // olb60wb.AAnYcst, olb60wb.LNd998w.MY3jR
    public void clear() {
        this.zPJpxWz = 0;
        this.aXYSYCVY = 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // olb60wb.AAnYcst, olb60wb.LNd998w.MY3jR
    public HicDZW eLbhX59K(LNd998w lNd998w, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.zPJpxWz; i11++) {
            HicDZW hicDZW = this.oZ7qYn[i11];
            if (!zArr[hicDZW.gmzPK]) {
                this.qLLw0g.aXYSYCVY(hicDZW);
                if (i10 == -1) {
                    if (this.qLLw0g.eLbhX59K()) {
                        i10 = i11;
                    }
                } else if (this.qLLw0g.zDWsfFRp(this.oZ7qYn[i10])) {
                    i10 = i11;
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.oZ7qYn[i10];
    }

    @Override // olb60wb.AAnYcst, olb60wb.LNd998w.MY3jR
    public void eszJ2B0a(HicDZW hicDZW) {
        this.qLLw0g.aXYSYCVY(hicDZW);
        this.qLLw0g.ivfTYNl();
        hicDZW.dNE3s[hicDZW.xINpNt2d] = 1.0f;
        fk0tr(hicDZW);
    }

    public final void fk0tr(HicDZW hicDZW) {
        int i10;
        int i11 = this.zPJpxWz + 1;
        HicDZW[] hicDZWArr = this.oZ7qYn;
        if (i11 > hicDZWArr.length) {
            HicDZW[] hicDZWArr2 = (HicDZW[]) Arrays.copyOf(hicDZWArr, hicDZWArr.length * 2);
            this.oZ7qYn = hicDZWArr2;
            this.rjljd6i = (HicDZW[]) Arrays.copyOf(hicDZWArr2, hicDZWArr2.length * 2);
        }
        HicDZW[] hicDZWArr3 = this.oZ7qYn;
        int i12 = this.zPJpxWz;
        hicDZWArr3[i12] = hicDZW;
        int i13 = i12 + 1;
        this.zPJpxWz = i13;
        if (i13 > 1 && hicDZWArr3[i12].gmzPK > hicDZW.gmzPK) {
            int i14 = 0;
            while (true) {
                i10 = this.zPJpxWz;
                if (i14 >= i10) {
                    break;
                }
                this.rjljd6i[i14] = this.oZ7qYn[i14];
                i14++;
            }
            Arrays.sort(this.rjljd6i, 0, i10, new MY3jR());
            for (int i15 = 0; i15 < this.zPJpxWz; i15++) {
                this.oZ7qYn[i15] = this.rjljd6i[i15];
            }
        }
        hicDZW.njNibPNp = true;
        hicDZW.eszJ2B0a(this);
    }

    @Override // olb60wb.AAnYcst, olb60wb.LNd998w.MY3jR
    public boolean isEmpty() {
        return this.zPJpxWz == 0;
    }

    @Override // olb60wb.AAnYcst
    public void nyeBEo(LNd998w lNd998w, olb60wb.AAnYcst aAnYcst, boolean z10) {
        HicDZW hicDZW = aAnYcst.eszJ2B0a;
        if (hicDZW == null) {
            return;
        }
        olb60wb.AAnYcst.MY3jR mY3jR = aAnYcst.ivfTYNl;
        int iDUI84 = mY3jR.dUI84();
        for (int i10 = 0; i10 < iDUI84; i10++) {
            HicDZW hicDZWEszJ2B0a = mY3jR.eszJ2B0a(i10);
            float fRjljd6i = mY3jR.rjljd6i(i10);
            this.qLLw0g.aXYSYCVY(hicDZWEszJ2B0a);
            if (this.qLLw0g.eszJ2B0a(hicDZW, fRjljd6i)) {
                fk0tr(hicDZWEszJ2B0a);
            }
            this.aXYSYCVY += aAnYcst.aXYSYCVY * fRjljd6i;
        }
        z3luKc(hicDZW);
    }

    @Override // olb60wb.AAnYcst
    public String toString() {
        String str = " goal -> (" + this.aXYSYCVY + ") : ";
        for (int i10 = 0; i10 < this.zPJpxWz; i10++) {
            this.qLLw0g.aXYSYCVY(this.oZ7qYn[i10]);
            str = str + this.qLLw0g + " ";
        }
        return str;
    }

    public final void z3luKc(HicDZW hicDZW) {
        int i10 = 0;
        while (i10 < this.zPJpxWz) {
            if (this.oZ7qYn[i10] == hicDZW) {
                while (true) {
                    int i11 = this.zPJpxWz;
                    if (i10 >= i11 - 1) {
                        this.zPJpxWz = i11 - 1;
                        hicDZW.njNibPNp = false;
                        return;
                    } else {
                        HicDZW[] hicDZWArr = this.oZ7qYn;
                        int i12 = i10 + 1;
                        hicDZWArr[i10] = hicDZWArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }
}
