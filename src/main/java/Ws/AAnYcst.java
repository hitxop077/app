package Ws;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst {
    public final int aXYSYCVY;
    public final boolean bsO5Vo;
    public final int dUI84;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final int ivfTYNl;
    public final int jAM6dcNA;
    public final int mTWLV;
    public final boolean n84TFkA9;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final MY3jR oyaOvpOs;
    public final int q1ORKN;
    public final int qLLw0g;
    public final int rJCQt16;
    public final int rjljd6i;
    public final GU39Hcg rtsRj;
    public final W7Cnq5 sMxPLer;
    public final int uTIfLNK0;
    public final int uYRSwDm;
    public final int yxejkub;
    public final int zDWsfFRp;
    public final int zPJpxWz;

    public AAnYcst(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        this.mTWLV = i11;
        this.n84TFkA9 = z10;
        this.bsO5Vo = z11;
        this.eszJ2B0a = i10;
        if (i10 == 2) {
            this.aXYSYCVY = 10;
            this.eLbhX59K = 3;
        } else {
            if (i10 == 3) {
                this.aXYSYCVY = 8;
                i12 = 4;
            } else {
                i12 = 6;
                this.aXYSYCVY = 6;
            }
            this.eLbhX59K = i12;
        }
        this.sMxPLer = z10 ? new W7Cnq5.MY3jR() : new W7Cnq5.AAnYcst();
        if (z11) {
            this.ivfTYNl = 12;
            this.zDWsfFRp = 64;
        } else {
            this.ivfTYNl = 13;
            this.zDWsfFRp = (this.aXYSYCVY * 256) / 8;
        }
        int i13 = this.ivfTYNl;
        int i14 = (i13 * 256) / 8;
        this.osx7Pl0E = i14;
        int i15 = i14 * i10;
        this.dUI84 = i15;
        this.oZ7qYn = 320;
        int i16 = i10 * 320;
        this.rjljd6i = i16;
        int i17 = this.eLbhX59K;
        int i18 = (i17 * 256) / 8;
        this.zPJpxWz = i18;
        int i19 = i16 + 32;
        this.qLLw0g = i19;
        this.q1ORKN = i15;
        this.uTIfLNK0 = i19;
        this.uYRSwDm = i15 + i19 + 64;
        this.yxejkub = i16 + i18;
        this.rJCQt16 = 1 << (i13 - 11);
        this.jAM6dcNA = (256 - (1 << (9 - i17))) + (1 << (i13 - 11));
        this.rtsRj = new GU39Hcg(this);
        this.oyaOvpOs = new MY3jR(this);
    }

    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public GU39Hcg dUI84() {
        return this.rtsRj;
    }

    public int eLbhX59K() {
        return 32;
    }

    public int eszJ2B0a() {
        return 10;
    }

    public int ivfTYNl() {
        return 256;
    }

    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public int zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
