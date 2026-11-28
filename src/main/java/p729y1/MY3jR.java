package p729y1;

import com.google.zxing.GU39Hcg;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public JQAVH aXYSYCVY;
    public W7Cnq5 eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public boolean zDWsfFRp;

    public MY3jR(AAnYcst aAnYcst) throws GU39Hcg {
        int iRjljd6i = aAnYcst.rjljd6i();
        if (iRjljd6i < 21 || (iRjljd6i & 3) != 1) {
            throw GU39Hcg.getFormatInstance();
        }
        this.eszJ2B0a = aAnYcst;
    }

    public void aXYSYCVY() {
        int i10 = 0;
        while (i10 < this.eszJ2B0a.uYRSwDm()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.eszJ2B0a.rjljd6i(); i12++) {
                if (this.eszJ2B0a.ivfTYNl(i10, i12) != this.eszJ2B0a.ivfTYNl(i12, i10)) {
                    this.eszJ2B0a.zDWsfFRp(i12, i10);
                    this.eszJ2B0a.zDWsfFRp(i10, i12);
                }
            }
            i10 = i11;
        }
    }

    public void dUI84(boolean z10) {
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
        this.zDWsfFRp = z10;
    }

    public byte[] eLbhX59K() throws GU39Hcg {
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp();
        JQAVH jqavhIvfTYNl = ivfTYNl();
        RFQ3AA8 rfq3aa8 = RFQ3AA8.values()[w7Cnq5ZDWsfFRp.eLbhX59K()];
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        rfq3aa8.unmaskBitMatrix(this.eszJ2B0a, iRjljd6i);
        AAnYcst aAnYcstEszJ2B0a = jqavhIvfTYNl.eszJ2B0a();
        byte[] bArr = new byte[jqavhIvfTYNl.oZ7qYn()];
        int i10 = iRjljd6i - 1;
        boolean z10 = true;
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i11 > 0) {
            if (i11 == 6) {
                i11--;
            }
            for (int i15 = 0; i15 < iRjljd6i; i15++) {
                int i16 = z10 ? i10 - i15 : i15;
                for (int i17 = 0; i17 < 2; i17++) {
                    int i18 = i11 - i17;
                    if (!aAnYcstEszJ2B0a.ivfTYNl(i18, i16)) {
                        i13++;
                        i14 <<= 1;
                        if (this.eszJ2B0a.ivfTYNl(i18, i16)) {
                            i14 |= 1;
                        }
                        if (i13 == 8) {
                            bArr[i12] = (byte) i14;
                            i12++;
                            i13 = 0;
                            i14 = 0;
                        }
                    }
                }
            }
            z10 = !z10;
            i11 -= 2;
        }
        if (i12 == jqavhIvfTYNl.oZ7qYn()) {
            return bArr;
        }
        throw GU39Hcg.getFormatInstance();
    }

    public final int eszJ2B0a(int i10, int i11, int i12) {
        return this.zDWsfFRp ? this.eszJ2B0a.ivfTYNl(i11, i10) : this.eszJ2B0a.ivfTYNl(i10, i11) ? (i12 << 1) | 1 : i12 << 1;
    }

    public JQAVH ivfTYNl() throws GU39Hcg {
        JQAVH jqavh = this.aXYSYCVY;
        if (jqavh != null) {
            return jqavh;
        }
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        int i10 = (iRjljd6i - 17) / 4;
        if (i10 <= 6) {
            return JQAVH.rjljd6i(i10);
        }
        int i11 = iRjljd6i - 11;
        int iEszJ2B0a = 0;
        int iEszJ2B0a2 = 0;
        for (int i12 = 5; i12 >= 0; i12--) {
            for (int i13 = iRjljd6i - 9; i13 >= i11; i13--) {
                iEszJ2B0a2 = eszJ2B0a(i13, i12, iEszJ2B0a2);
            }
        }
        JQAVH jqavhELbhX59K = JQAVH.eLbhX59K(iEszJ2B0a2);
        if (jqavhELbhX59K != null && jqavhELbhX59K.ivfTYNl() == iRjljd6i) {
            this.aXYSYCVY = jqavhELbhX59K;
            return jqavhELbhX59K;
        }
        for (int i14 = 5; i14 >= 0; i14--) {
            for (int i15 = iRjljd6i - 9; i15 >= i11; i15--) {
                iEszJ2B0a = eszJ2B0a(i14, i15, iEszJ2B0a);
            }
        }
        JQAVH jqavhELbhX59K2 = JQAVH.eLbhX59K(iEszJ2B0a);
        if (jqavhELbhX59K2 == null || jqavhELbhX59K2.ivfTYNl() != iRjljd6i) {
            throw GU39Hcg.getFormatInstance();
        }
        this.aXYSYCVY = jqavhELbhX59K2;
        return jqavhELbhX59K2;
    }

    public void osx7Pl0E() {
        if (this.eLbhX59K == null) {
            return;
        }
        RFQ3AA8.values()[this.eLbhX59K.eLbhX59K()].unmaskBitMatrix(this.eszJ2B0a, this.eszJ2B0a.rjljd6i());
    }

    public W7Cnq5 zDWsfFRp() throws GU39Hcg {
        W7Cnq5 w7Cnq5 = this.eLbhX59K;
        if (w7Cnq5 != null) {
            return w7Cnq5;
        }
        int iEszJ2B0a = 0;
        int iEszJ2B0a2 = 0;
        for (int i10 = 0; i10 < 6; i10++) {
            iEszJ2B0a2 = eszJ2B0a(i10, 8, iEszJ2B0a2);
        }
        int iEszJ2B0a3 = eszJ2B0a(8, 7, eszJ2B0a(8, 8, eszJ2B0a(7, 8, iEszJ2B0a2)));
        for (int i11 = 5; i11 >= 0; i11--) {
            iEszJ2B0a3 = eszJ2B0a(8, i11, iEszJ2B0a3);
        }
        int iRjljd6i = this.eszJ2B0a.rjljd6i();
        int i12 = iRjljd6i - 7;
        for (int i13 = iRjljd6i - 1; i13 >= i12; i13--) {
            iEszJ2B0a = eszJ2B0a(8, i13, iEszJ2B0a);
        }
        for (int i14 = iRjljd6i - 8; i14 < iRjljd6i; i14++) {
            iEszJ2B0a = eszJ2B0a(i14, 8, iEszJ2B0a);
        }
        W7Cnq5 w7Cnq5EszJ2B0a = W7Cnq5.eszJ2B0a(iEszJ2B0a3, iEszJ2B0a);
        this.eLbhX59K = w7Cnq5EszJ2B0a;
        if (w7Cnq5EszJ2B0a != null) {
            return w7Cnq5EszJ2B0a;
        }
        throw GU39Hcg.getFormatInstance();
    }
}
