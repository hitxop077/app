package Er;

/* JADX INFO: loaded from: classes5.dex */
public class GMtmhHQ extends U080F {
    public long bsO5Vo;
    public long c1pvtY;
    public long eImdmIyv;
    public long jAM6dcNA;
    public long n84TFkA9;
    public long oyaOvpOs;
    public int rJCQt16;
    public long rtsRj;
    public long sMxPLer;

    public GMtmhHQ(int i10) {
        this(i10, org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public static void mTWLV(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(4, i12);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i11 + iMin] = (byte) (i10 >>> ((3 - iMin) * 8));
            }
        }
    }

    public static void rJCQt16(long j10, byte[] bArr, int i10, int i11) {
        if (i11 > 0) {
            mTWLV((int) (j10 >>> 32), bArr, i10, i11);
            if (i11 > 4) {
                mTWLV((int) (j10 & 4294967295L), bArr, i10 + 4, i11 - 4);
            }
        }
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new GMtmhHQ(this);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        qLLw0g();
        rJCQt16(this.osx7Pl0E, bArr, i10, this.rJCQt16);
        rJCQt16(this.dUI84, bArr, i10 + 8, this.rJCQt16 - 8);
        rJCQt16(this.oZ7qYn, bArr, i10 + 16, this.rJCQt16 - 16);
        rJCQt16(this.rjljd6i, bArr, i10 + 24, this.rJCQt16 - 24);
        rJCQt16(this.zPJpxWz, bArr, i10 + 32, this.rJCQt16 - 32);
        rJCQt16(this.qLLw0g, bArr, i10 + 40, this.rJCQt16 - 40);
        rJCQt16(this.q1ORKN, bArr, i10 + 48, this.rJCQt16 - 48);
        rJCQt16(this.uTIfLNK0, bArr, i10 + 56, this.rJCQt16 - 56);
        reset();
        return this.rJCQt16;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        GMtmhHQ gMtmhHQ = (GMtmhHQ) lx1jI;
        if (this.rJCQt16 != gMtmhHQ.rJCQt16) {
            throw new wt.Bv3FS("digestLength inappropriate in other");
        }
        super.zPJpxWz(gMtmhHQ);
        this.jAM6dcNA = gMtmhHQ.jAM6dcNA;
        this.rtsRj = gMtmhHQ.rtsRj;
        this.oyaOvpOs = gMtmhHQ.oyaOvpOs;
        this.n84TFkA9 = gMtmhHQ.n84TFkA9;
        this.bsO5Vo = gMtmhHQ.bsO5Vo;
        this.sMxPLer = gMtmhHQ.sMxPLer;
        this.c1pvtY = gMtmhHQ.c1pvtY;
        this.eImdmIyv = gMtmhHQ.eImdmIyv;
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.rJCQt16 * 8);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return this.rJCQt16;
    }

    public final void jAM6dcNA(int i10) {
        this.osx7Pl0E = -3482333909917012819L;
        this.dUI84 = 2216346199247487646L;
        this.oZ7qYn = -7364697282686394994L;
        this.rjljd6i = 65953792586715988L;
        this.zPJpxWz = -816286391624063116L;
        this.qLLw0g = 4512832404995164602L;
        this.q1ORKN = -5033199132376557362L;
        this.uTIfLNK0 = -124578254951840548L;
        update((byte) 83);
        update((byte) 72);
        update((byte) 65);
        update((byte) 45);
        update((byte) 53);
        update((byte) 49);
        update((byte) 50);
        update((byte) 47);
        if (i10 <= 100) {
            if (i10 > 10) {
            }
            update((byte) (i10 + 48));
            qLLw0g();
            this.jAM6dcNA = this.osx7Pl0E;
            this.rtsRj = this.dUI84;
            this.oyaOvpOs = this.oZ7qYn;
            this.n84TFkA9 = this.rjljd6i;
            this.bsO5Vo = this.zPJpxWz;
            this.sMxPLer = this.qLLw0g;
            this.c1pvtY = this.q1ORKN;
            this.eImdmIyv = this.uTIfLNK0;
        }
        update((byte) ((i10 / 100) + 48));
        i10 %= 100;
        update((byte) ((i10 / 10) + 48));
        i10 %= 10;
        update((byte) (i10 + 48));
        qLLw0g();
        this.jAM6dcNA = this.osx7Pl0E;
        this.rtsRj = this.dUI84;
        this.oyaOvpOs = this.oZ7qYn;
        this.n84TFkA9 = this.rjljd6i;
        this.bsO5Vo = this.zPJpxWz;
        this.sMxPLer = this.qLLw0g;
        this.c1pvtY = this.q1ORKN;
        this.eImdmIyv = this.uTIfLNK0;
    }

    @Override // Er.U080F, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.osx7Pl0E = this.jAM6dcNA;
        this.dUI84 = this.rtsRj;
        this.oZ7qYn = this.oyaOvpOs;
        this.rjljd6i = this.n84TFkA9;
        this.zPJpxWz = this.bsO5Vo;
        this.qLLw0g = this.sMxPLer;
        this.q1ORKN = this.c1pvtY;
        this.uTIfLNK0 = this.eImdmIyv;
    }

    public org.bouncycastle.crypto.VVpVRy yxejkub() {
        return UjGBKKw.eszJ2B0a(this, getDigestSize() * 8, this.eszJ2B0a);
    }

    public GMtmhHQ(int i10, org.bouncycastle.crypto.SFMiYa sFMiYa) {
        if (i10 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i10 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i10 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        this.rJCQt16 = i10 / 8;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        jAM6dcNA(this.rJCQt16 * 8);
        reset();
    }

    public GMtmhHQ(GMtmhHQ gMtmhHQ) {
        super(gMtmhHQ);
        this.rJCQt16 = gMtmhHQ.rJCQt16;
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        eszJ2B0a(gMtmhHQ);
    }
}
