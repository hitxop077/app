package Er;

/* JADX INFO: loaded from: classes5.dex */
public class IMpOqqn extends JQAVH implements org.bouncycastle.crypto.UvR31Td {
    public static final int[] yxejkub = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int q1ORKN;
    public int qLLw0g;
    public int rjljd6i;
    public int[] uTIfLNK0;
    public int uYRSwDm;
    public int zPJpxWz;

    public IMpOqqn() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    public static org.bouncycastle.crypto.UvR31Td mTWLV() {
        return new IMpOqqn();
    }

    public static int oZ7qYn(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    public static int q1ORKN(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    public static int qLLw0g(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    public static org.bouncycastle.crypto.UvR31Td rJCQt16(org.bouncycastle.crypto.LksRT6 lksRT6) {
        if (lksRT6 instanceof IMpOqqn) {
            return new IMpOqqn((IMpOqqn) lksRT6);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("receiver digest not available for input type ");
        sb2.append(lksRT6 != null ? lksRT6.getClass().getName() : p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int rjljd6i(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    public static int uTIfLNK0(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    public static int zPJpxWz(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new IMpOqqn(this);
    }

    @Override // Er.JQAVH
    public void dUI84(byte[] bArr, int i10) {
        this.uTIfLNK0[this.uYRSwDm] = wt.SFMiYa.eszJ2B0a(bArr, i10);
        int i11 = this.uYRSwDm + 1;
        this.uYRSwDm = i11;
        if (i11 == 16) {
            ivfTYNl();
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        zDWsfFRp();
        wt.SFMiYa.dUI84(this.ivfTYNl, bArr, i10);
        wt.SFMiYa.dUI84(this.osx7Pl0E, bArr, i10 + 4);
        wt.SFMiYa.dUI84(this.dUI84, bArr, i10 + 8);
        wt.SFMiYa.dUI84(this.oZ7qYn, bArr, i10 + 12);
        wt.SFMiYa.dUI84(this.rjljd6i, bArr, i10 + 16);
        wt.SFMiYa.dUI84(this.zPJpxWz, bArr, i10 + 20);
        wt.SFMiYa.dUI84(this.qLLw0g, bArr, i10 + 24);
        wt.SFMiYa.dUI84(this.q1ORKN, bArr, i10 + 28);
        reset();
        return 32;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        uYRSwDm((IMpOqqn) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "SHA-256";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 32;
    }

    @Override // Er.JQAVH
    public void ivfTYNl() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.uTIfLNK0;
            int iUTIfLNK0 = uTIfLNK0(iArr[i10 - 2]);
            int[] iArr2 = this.uTIfLNK0;
            iArr[i10] = iUTIfLNK0 + iArr2[i10 - 7] + q1ORKN(iArr2[i10 - 15]) + this.uTIfLNK0[i10 - 16];
        }
        int iZPJpxWz = this.ivfTYNl;
        int iZPJpxWz2 = this.osx7Pl0E;
        int iZPJpxWz3 = this.dUI84;
        int iZPJpxWz4 = this.oZ7qYn;
        int i11 = this.rjljd6i;
        int i12 = this.zPJpxWz;
        int i13 = this.qLLw0g;
        int i14 = this.q1ORKN;
        int i15 = 0;
        for (int i16 = 0; i16 < 8; i16++) {
            int iQLLw0g = qLLw0g(i11) + oZ7qYn(i11, i12, i13);
            int[] iArr3 = yxejkub;
            int i17 = i14 + iQLLw0g + iArr3[i15] + this.uTIfLNK0[i15];
            int i18 = iZPJpxWz4 + i17;
            int iZPJpxWz5 = i17 + zPJpxWz(iZPJpxWz) + rjljd6i(iZPJpxWz, iZPJpxWz2, iZPJpxWz3);
            int i19 = i15 + 1;
            int iQLLw0g2 = i13 + qLLw0g(i18) + oZ7qYn(i18, i11, i12) + iArr3[i19] + this.uTIfLNK0[i19];
            int i20 = iZPJpxWz3 + iQLLw0g2;
            int iZPJpxWz6 = iQLLw0g2 + zPJpxWz(iZPJpxWz5) + rjljd6i(iZPJpxWz5, iZPJpxWz, iZPJpxWz2);
            int i21 = i15 + 2;
            int iQLLw0g3 = i12 + qLLw0g(i20) + oZ7qYn(i20, i18, i11) + iArr3[i21] + this.uTIfLNK0[i21];
            int i22 = iZPJpxWz2 + iQLLw0g3;
            int iZPJpxWz7 = iQLLw0g3 + zPJpxWz(iZPJpxWz6) + rjljd6i(iZPJpxWz6, iZPJpxWz5, iZPJpxWz);
            int i23 = i15 + 3;
            int iQLLw0g4 = i11 + qLLw0g(i22) + oZ7qYn(i22, i20, i18) + iArr3[i23] + this.uTIfLNK0[i23];
            int i24 = iZPJpxWz + iQLLw0g4;
            int iZPJpxWz8 = iQLLw0g4 + zPJpxWz(iZPJpxWz7) + rjljd6i(iZPJpxWz7, iZPJpxWz6, iZPJpxWz5);
            int i25 = i15 + 4;
            int iQLLw0g5 = i18 + qLLw0g(i24) + oZ7qYn(i24, i22, i20) + iArr3[i25] + this.uTIfLNK0[i25];
            i14 = iZPJpxWz5 + iQLLw0g5;
            iZPJpxWz4 = iQLLw0g5 + zPJpxWz(iZPJpxWz8) + rjljd6i(iZPJpxWz8, iZPJpxWz7, iZPJpxWz6);
            int i26 = i15 + 5;
            int iQLLw0g6 = i20 + qLLw0g(i14) + oZ7qYn(i14, i24, i22) + iArr3[i26] + this.uTIfLNK0[i26];
            i13 = iZPJpxWz6 + iQLLw0g6;
            iZPJpxWz3 = iQLLw0g6 + zPJpxWz(iZPJpxWz4) + rjljd6i(iZPJpxWz4, iZPJpxWz8, iZPJpxWz7);
            int i27 = i15 + 6;
            int iQLLw0g7 = i22 + qLLw0g(i13) + oZ7qYn(i13, i14, i24) + iArr3[i27] + this.uTIfLNK0[i27];
            i12 = iZPJpxWz7 + iQLLw0g7;
            iZPJpxWz2 = iQLLw0g7 + zPJpxWz(iZPJpxWz3) + rjljd6i(iZPJpxWz3, iZPJpxWz4, iZPJpxWz8);
            int i28 = i15 + 7;
            int iQLLw0g8 = i24 + qLLw0g(i12) + oZ7qYn(i12, i13, i14) + iArr3[i28] + this.uTIfLNK0[i28];
            i11 = iZPJpxWz8 + iQLLw0g8;
            iZPJpxWz = iQLLw0g8 + zPJpxWz(iZPJpxWz2) + rjljd6i(iZPJpxWz2, iZPJpxWz3, iZPJpxWz4);
            i15 += 8;
        }
        this.ivfTYNl += iZPJpxWz;
        this.osx7Pl0E += iZPJpxWz2;
        this.dUI84 += iZPJpxWz3;
        this.oZ7qYn += iZPJpxWz4;
        this.rjljd6i += i11;
        this.zPJpxWz += i12;
        this.qLLw0g += i13;
        this.q1ORKN += i14;
        this.uYRSwDm = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.uTIfLNK0[i29] = 0;
        }
    }

    @Override // Er.JQAVH
    public void osx7Pl0E(long j10) {
        if (this.uYRSwDm > 14) {
            ivfTYNl();
        }
        int[] iArr = this.uTIfLNK0;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // Er.JQAVH, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.ivfTYNl = 1779033703;
        this.osx7Pl0E = -1150833019;
        this.dUI84 = 1013904242;
        this.oZ7qYn = -1521486534;
        this.rjljd6i = 1359893119;
        this.zPJpxWz = -1694144372;
        this.qLLw0g = 528734635;
        this.q1ORKN = 1541459225;
        this.uYRSwDm = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.uTIfLNK0;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public final void uYRSwDm(IMpOqqn iMpOqqn) {
        super.eLbhX59K(iMpOqqn);
        this.ivfTYNl = iMpOqqn.ivfTYNl;
        this.osx7Pl0E = iMpOqqn.osx7Pl0E;
        this.dUI84 = iMpOqqn.dUI84;
        this.oZ7qYn = iMpOqqn.oZ7qYn;
        this.rjljd6i = iMpOqqn.rjljd6i;
        this.zPJpxWz = iMpOqqn.zPJpxWz;
        this.qLLw0g = iMpOqqn.qLLw0g;
        this.q1ORKN = iMpOqqn.q1ORKN;
        int[] iArr = iMpOqqn.uTIfLNK0;
        System.arraycopy(iArr, 0, this.uTIfLNK0, 0, iArr.length);
        this.uYRSwDm = iMpOqqn.uYRSwDm;
    }

    public org.bouncycastle.crypto.VVpVRy yxejkub() {
        return UjGBKKw.eszJ2B0a(this, 256, this.eszJ2B0a);
    }

    public IMpOqqn(IMpOqqn iMpOqqn) {
        super(iMpOqqn);
        this.uTIfLNK0 = new int[64];
        uYRSwDm(iMpOqqn);
    }

    public IMpOqqn(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.uTIfLNK0 = new int[64];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(yxejkub());
        reset();
    }
}
