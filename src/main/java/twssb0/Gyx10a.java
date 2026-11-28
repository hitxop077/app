package twssb0;

import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a {
    public long aXYSYCVY;
    public long eLbhX59K;
    public RFQ3AA8 eszJ2B0a;
    public int ivfTYNl;
    public boolean jAM6dcNA;
    public boolean mTWLV;
    public int osx7Pl0E;
    public boolean q1ORKN;
    public long rJCQt16;
    public VI3TfJlk uYRSwDm;
    public long zDWsfFRp;
    public long[] dUI84 = new long[0];
    public int[] oZ7qYn = new int[0];
    public int[] rjljd6i = new int[0];
    public long[] zPJpxWz = new long[0];
    public boolean[] qLLw0g = new boolean[0];
    public boolean[] uTIfLNK0 = new boolean[0];
    public final ZKBAd yxejkub = new ZKBAd();

    public void aXYSYCVY(ZKBAd zKBAd) {
        zKBAd.zPJpxWz(this.yxejkub.zDWsfFRp(), 0, this.yxejkub.osx7Pl0E());
        this.yxejkub.fIz14cTt(0);
        this.mTWLV = false;
    }

    public boolean dUI84(int i10) {
        return this.q1ORKN && this.uTIfLNK0[i10];
    }

    public long eLbhX59K(int i10) {
        return this.zPJpxWz[i10];
    }

    public void eszJ2B0a(l1vhbl.HicDZW hicDZW) {
        hicDZW.readFully(this.yxejkub.zDWsfFRp(), 0, this.yxejkub.osx7Pl0E());
        this.yxejkub.fIz14cTt(0);
        this.mTWLV = false;
    }

    public void ivfTYNl(int i10, int i11) {
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        if (this.oZ7qYn.length < i10) {
            this.dUI84 = new long[i10];
            this.oZ7qYn = new int[i10];
        }
        if (this.rjljd6i.length < i11) {
            int i12 = (i11 * 125) / 100;
            this.rjljd6i = new int[i12];
            this.zPJpxWz = new long[i12];
            this.qLLw0g = new boolean[i12];
            this.uTIfLNK0 = new boolean[i12];
        }
    }

    public void osx7Pl0E() {
        this.ivfTYNl = 0;
        this.rJCQt16 = 0L;
        this.jAM6dcNA = false;
        this.q1ORKN = false;
        this.mTWLV = false;
        this.uYRSwDm = null;
    }

    public void zDWsfFRp(int i10) {
        this.yxejkub.myMyVU(i10);
        this.q1ORKN = true;
        this.mTWLV = true;
    }
}
