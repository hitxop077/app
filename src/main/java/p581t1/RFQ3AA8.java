package p581t1;

import com.google.zxing.Bv3FS;
import com.google.zxing.NUIvmoc;
import p095d1.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public final NUIvmoc aXYSYCVY;
    public final int dUI84;
    public final NUIvmoc eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final NUIvmoc ivfTYNl;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final int rjljd6i;
    public final NUIvmoc zDWsfFRp;

    public RFQ3AA8(AAnYcst aAnYcst, NUIvmoc nUIvmoc, NUIvmoc nUIvmoc2, NUIvmoc nUIvmoc3, NUIvmoc nUIvmoc4) throws Bv3FS {
        boolean z10 = nUIvmoc == null || nUIvmoc2 == null;
        boolean z11 = nUIvmoc3 == null || nUIvmoc4 == null;
        if (z10 && z11) {
            throw Bv3FS.getNotFoundInstance();
        }
        if (z10) {
            nUIvmoc = new NUIvmoc(0.0f, nUIvmoc3.zDWsfFRp());
            nUIvmoc2 = new NUIvmoc(0.0f, nUIvmoc4.zDWsfFRp());
        } else if (z11) {
            nUIvmoc3 = new NUIvmoc(aAnYcst.uYRSwDm() - 1, nUIvmoc.zDWsfFRp());
            nUIvmoc4 = new NUIvmoc(aAnYcst.uYRSwDm() - 1, nUIvmoc2.zDWsfFRp());
        }
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = nUIvmoc;
        this.eLbhX59K = nUIvmoc2;
        this.zDWsfFRp = nUIvmoc3;
        this.ivfTYNl = nUIvmoc4;
        this.osx7Pl0E = (int) Math.min(nUIvmoc.eLbhX59K(), nUIvmoc2.eLbhX59K());
        this.dUI84 = (int) Math.max(nUIvmoc3.eLbhX59K(), nUIvmoc4.eLbhX59K());
        this.oZ7qYn = (int) Math.min(nUIvmoc.zDWsfFRp(), nUIvmoc3.zDWsfFRp());
        this.rjljd6i = (int) Math.max(nUIvmoc2.zDWsfFRp(), nUIvmoc4.zDWsfFRp());
    }

    public static RFQ3AA8 zPJpxWz(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
        if (rfq3aa8 == null) {
            return rfq3aa9;
        }
        return rfq3aa9 == null ? rfq3aa8 : new RFQ3AA8(rfq3aa8.eszJ2B0a, rfq3aa8.aXYSYCVY, rfq3aa8.eLbhX59K, rfq3aa9.zDWsfFRp, rfq3aa9.ivfTYNl);
    }

    public NUIvmoc aXYSYCVY() {
        return this.eLbhX59K;
    }

    public int dUI84() {
        return this.oZ7qYn;
    }

    public NUIvmoc eLbhX59K() {
        return this.ivfTYNl;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    public RFQ3AA8 eszJ2B0a(int i10, int i11, boolean z10) {
        NUIvmoc nUIvmoc;
        NUIvmoc nUIvmoc2;
        NUIvmoc nUIvmoc3;
        NUIvmoc nUIvmoc4;
        NUIvmoc nUIvmoc5;
        int iZDWsfFRp;
        NUIvmoc nUIvmoc6;
        NUIvmoc nUIvmoc7 = this.aXYSYCVY;
        NUIvmoc nUIvmoc8 = this.eLbhX59K;
        NUIvmoc nUIvmoc9 = this.zDWsfFRp;
        NUIvmoc nUIvmoc10 = this.ivfTYNl;
        if (i10 > 0) {
            NUIvmoc nUIvmoc11 = z10 ? nUIvmoc7 : nUIvmoc9;
            int iZDWsfFRp2 = ((int) nUIvmoc11.zDWsfFRp()) - i10;
            if (iZDWsfFRp2 < 0) {
                iZDWsfFRp2 = 0;
            }
            NUIvmoc nUIvmoc12 = new NUIvmoc(nUIvmoc11.eLbhX59K(), iZDWsfFRp2);
            if (z10) {
                nUIvmoc = nUIvmoc12;
            } else {
                nUIvmoc2 = nUIvmoc12;
                nUIvmoc = nUIvmoc7;
            }
            if (i11 > 0) {
                if (z10) {
                    nUIvmoc5 = this.eLbhX59K;
                } else {
                    nUIvmoc5 = this.ivfTYNl;
                }
                iZDWsfFRp = ((int) nUIvmoc5.zDWsfFRp()) + i11;
                if (iZDWsfFRp >= this.eszJ2B0a.rjljd6i()) {
                    iZDWsfFRp = this.eszJ2B0a.rjljd6i() - 1;
                }
                nUIvmoc6 = new NUIvmoc(nUIvmoc5.eLbhX59K(), iZDWsfFRp);
                if (z10) {
                    nUIvmoc3 = nUIvmoc6;
                } else {
                    nUIvmoc4 = nUIvmoc6;
                    nUIvmoc3 = nUIvmoc8;
                }
                return new RFQ3AA8(this.eszJ2B0a, nUIvmoc, nUIvmoc3, nUIvmoc2, nUIvmoc4);
            }
            nUIvmoc3 = nUIvmoc8;
            nUIvmoc4 = nUIvmoc10;
            return new RFQ3AA8(this.eszJ2B0a, nUIvmoc, nUIvmoc3, nUIvmoc2, nUIvmoc4);
        }
        nUIvmoc = nUIvmoc7;
        nUIvmoc2 = nUIvmoc9;
        if (i11 > 0) {
            if (z10) {
                nUIvmoc5 = this.eLbhX59K;
            } else {
                nUIvmoc5 = this.ivfTYNl;
            }
            iZDWsfFRp = ((int) nUIvmoc5.zDWsfFRp()) + i11;
            if (iZDWsfFRp >= this.eszJ2B0a.rjljd6i()) {
                iZDWsfFRp = this.eszJ2B0a.rjljd6i() - 1;
            }
            nUIvmoc6 = new NUIvmoc(nUIvmoc5.eLbhX59K(), iZDWsfFRp);
            if (z10) {
                nUIvmoc3 = nUIvmoc6;
            } else {
                nUIvmoc4 = nUIvmoc6;
                nUIvmoc3 = nUIvmoc8;
            }
            return new RFQ3AA8(this.eszJ2B0a, nUIvmoc, nUIvmoc3, nUIvmoc2, nUIvmoc4);
        }
        nUIvmoc3 = nUIvmoc8;
        nUIvmoc4 = nUIvmoc10;
        return new RFQ3AA8(this.eszJ2B0a, nUIvmoc, nUIvmoc3, nUIvmoc2, nUIvmoc4);
    }

    public int ivfTYNl() {
        return this.rjljd6i;
    }

    public NUIvmoc oZ7qYn() {
        return this.aXYSYCVY;
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public NUIvmoc rjljd6i() {
        return this.zDWsfFRp;
    }

    public int zDWsfFRp() {
        return this.dUI84;
    }

    public RFQ3AA8(RFQ3AA8 rfq3aa8) {
        this.eszJ2B0a = rfq3aa8.eszJ2B0a;
        this.aXYSYCVY = rfq3aa8.oZ7qYn();
        this.eLbhX59K = rfq3aa8.aXYSYCVY();
        this.zDWsfFRp = rfq3aa8.rjljd6i();
        this.ivfTYNl = rfq3aa8.eLbhX59K();
        this.osx7Pl0E = rfq3aa8.osx7Pl0E();
        this.dUI84 = rfq3aa8.zDWsfFRp();
        this.oZ7qYn = rfq3aa8.dUI84();
        this.rjljd6i = rfq3aa8.ivfTYNl();
    }
}
