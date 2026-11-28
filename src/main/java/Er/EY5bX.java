package Er;

/* JADX INFO: loaded from: classes5.dex */
public class EY5bX extends JQAVH {
    public static final int[] rjljd6i = new int[64];
    public int dUI84;
    public int[] ivfTYNl;
    public int[] oZ7qYn;
    public int[] osx7Pl0E;

    static {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            rjljd6i[i11] = (2043430169 >>> (32 - i11)) | (2043430169 << i11);
            i11++;
        }
        for (i10 = 16; i10 < 64; i10++) {
            int i12 = i10 % 32;
            rjljd6i[i10] = (2055708042 >>> (32 - i12)) | (2055708042 << i12);
        }
    }

    public EY5bX() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new EY5bX(this);
    }

    @Override // Er.JQAVH
    public void dUI84(byte[] bArr, int i10) {
        int[] iArr = this.osx7Pl0E;
        int i11 = this.dUI84;
        this.dUI84 = i11 + 1;
        iArr[i11] = wt.SFMiYa.eszJ2B0a(bArr, i10);
        if (this.dUI84 >= 16) {
            ivfTYNl();
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        zDWsfFRp();
        wt.SFMiYa.oZ7qYn(this.ivfTYNl, bArr, i10);
        reset();
        return 32;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        EY5bX eY5bX = (EY5bX) lx1jI;
        super.eLbhX59K(eY5bX);
        uYRSwDm(eY5bX);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SM3";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 32;
    }

    @Override // Er.JQAVH
    public void ivfTYNl() {
        int i10;
        int i11 = 0;
        while (true) {
            if (i11 >= 16) {
                break;
            }
            this.oZ7qYn[i11] = this.osx7Pl0E[i11];
            i11++;
        }
        for (int i12 = 16; i12 < 68; i12++) {
            int[] iArr = this.oZ7qYn;
            int i13 = iArr[i12 - 3];
            int i14 = iArr[i12 - 13];
            iArr[i12] = (uTIfLNK0(((i13 >>> 17) | (i13 << 15)) ^ (iArr[i12 - 16] ^ iArr[i12 - 9])) ^ ((i14 >>> 25) | (i14 << 7))) ^ this.oZ7qYn[i12 - 6];
        }
        int[] iArr2 = this.ivfTYNl;
        int i15 = iArr2[0];
        int i16 = iArr2[1];
        int i17 = iArr2[2];
        char c10 = 3;
        int i18 = iArr2[3];
        int iQ1ORKN = iArr2[4];
        int i19 = iArr2[5];
        int i20 = iArr2[6];
        int i21 = iArr2[7];
        int i22 = i20;
        int i23 = 0;
        for (i10 = 16; i23 < i10; i10 = 16) {
            int i24 = (i15 << 12) | (i15 >>> 20);
            int i25 = i24 + iQ1ORKN + rjljd6i[i23];
            int i26 = (i25 << 7) | (i25 >>> 25);
            int[] iArr3 = this.oZ7qYn;
            int i27 = iArr3[i23];
            int i28 = i27 ^ iArr3[i23 + 4];
            int iOZ7qYn = oZ7qYn(i15, i16, i17) + i18;
            int iZPJpxWz = zPJpxWz(iQ1ORKN, i19, i22) + i21 + i26 + i27;
            int i29 = (i16 << 9) | (i16 >>> 23);
            int i30 = (i19 << 19) | (i19 >>> 13);
            i23++;
            i19 = iQ1ORKN;
            iQ1ORKN = q1ORKN(iZPJpxWz);
            i18 = i17;
            i17 = i29;
            i21 = i22;
            i22 = i30;
            i16 = i15;
            i15 = iOZ7qYn + (i26 ^ i24) + i28;
        }
        int i31 = i21;
        int i32 = i22;
        int i33 = i15;
        int i34 = 16;
        while (i34 < 64) {
            int i35 = (i33 << 12) | (i33 >>> 20);
            int i36 = i35 + iQ1ORKN + rjljd6i[i34];
            int i37 = (i36 << 7) | (i36 >>> 25);
            char c11 = c10;
            int[] iArr4 = this.oZ7qYn;
            int i38 = iArr4[i34];
            int iRjljd6i = rjljd6i(i33, i16, i17) + i18 + (i37 ^ i35) + (i38 ^ iArr4[i34 + 4]);
            int iQLLw0g = qLLw0g(iQ1ORKN, i19, i32) + i31 + i37 + i38;
            int i39 = (i16 << 9) | (i16 >>> 23);
            int i40 = (i19 << 19) | (i19 >>> 13);
            i34++;
            i18 = i17;
            i19 = iQ1ORKN;
            i17 = i39;
            iQ1ORKN = q1ORKN(iQLLw0g);
            c10 = c11;
            i31 = i32;
            i32 = i40;
            i16 = i33;
            i33 = iRjljd6i;
        }
        char c12 = c10;
        int[] iArr5 = this.ivfTYNl;
        iArr5[0] = i33 ^ iArr5[0];
        iArr5[1] = iArr5[1] ^ i16;
        iArr5[2] = iArr5[2] ^ i17;
        iArr5[c12] = iArr5[c12] ^ i18;
        iArr5[4] = iArr5[4] ^ iQ1ORKN;
        iArr5[5] = iArr5[5] ^ i19;
        iArr5[6] = i32 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i31;
        this.dUI84 = 0;
    }

    public final int oZ7qYn(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // Er.JQAVH
    public void osx7Pl0E(long j10) {
        int i10 = this.dUI84;
        if (i10 > 14) {
            this.osx7Pl0E[i10] = 0;
            this.dUI84 = i10 + 1;
            ivfTYNl();
        }
        while (true) {
            int i11 = this.dUI84;
            if (i11 >= 14) {
                int[] iArr = this.osx7Pl0E;
                int i12 = i11 + 1;
                this.dUI84 = i12;
                iArr[i11] = (int) (j10 >>> 32);
                this.dUI84 = i11 + 2;
                iArr[i12] = (int) j10;
                return;
            }
            this.osx7Pl0E[i11] = 0;
            this.dUI84 = i11 + 1;
        }
    }

    public final int q1ORKN(int i10) {
        return (i10 ^ ((i10 << 9) | (i10 >>> 23))) ^ ((i10 << 17) | (i10 >>> 15));
    }

    public final int qLLw0g(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    @Override // Er.JQAVH, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        int[] iArr = this.ivfTYNl;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.dUI84 = 0;
    }

    public final int rjljd6i(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    public final int uTIfLNK0(int i10) {
        return (i10 ^ ((i10 << 15) | (i10 >>> 17))) ^ ((i10 << 23) | (i10 >>> 9));
    }

    public final void uYRSwDm(EY5bX eY5bX) {
        int[] iArr = eY5bX.ivfTYNl;
        int[] iArr2 = this.ivfTYNl;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = eY5bX.osx7Pl0E;
        int[] iArr4 = this.osx7Pl0E;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.dUI84 = eY5bX.dUI84;
    }

    public org.bouncycastle.crypto.VVpVRy yxejkub() {
        return UjGBKKw.eszJ2B0a(this, 256, this.eszJ2B0a);
    }

    public final int zPJpxWz(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public EY5bX(EY5bX eY5bX) {
        super(eY5bX);
        this.ivfTYNl = new int[8];
        this.osx7Pl0E = new int[16];
        this.oZ7qYn = new int[68];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        uYRSwDm(eY5bX);
    }

    public EY5bX(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.ivfTYNl = new int[8];
        this.osx7Pl0E = new int[16];
        this.oZ7qYn = new int[68];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        reset();
    }
}
