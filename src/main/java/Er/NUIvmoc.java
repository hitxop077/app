package Er;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends JQAVH {
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int[] rjljd6i;
    public int zPJpxWz;

    public NUIvmoc() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private int oZ7qYn(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int rjljd6i(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    private int uTIfLNK0(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private int zPJpxWz(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new NUIvmoc(this);
    }

    @Override // Er.JQAVH
    public void dUI84(byte[] bArr, int i10) {
        int[] iArr = this.rjljd6i;
        int i11 = this.zPJpxWz;
        this.zPJpxWz = i11 + 1;
        iArr[i11] = wt.SFMiYa.uTIfLNK0(bArr, i10);
        if (this.zPJpxWz == 16) {
            ivfTYNl();
        }
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int doFinal(byte[] bArr, int i10) {
        zDWsfFRp();
        wt.SFMiYa.zPJpxWz(this.ivfTYNl, bArr, i10);
        wt.SFMiYa.zPJpxWz(this.osx7Pl0E, bArr, i10 + 4);
        wt.SFMiYa.zPJpxWz(this.dUI84, bArr, i10 + 8);
        wt.SFMiYa.zPJpxWz(this.oZ7qYn, bArr, i10 + 12);
        reset();
        return 16;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        q1ORKN((NUIvmoc) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "MD5";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 16;
    }

    @Override // Er.JQAVH
    public void ivfTYNl() {
        int i10 = this.ivfTYNl;
        int i11 = this.osx7Pl0E;
        int i12 = this.dUI84;
        int i13 = this.oZ7qYn;
        int iUTIfLNK0 = uTIfLNK0(((i10 + oZ7qYn(i11, i12, i13)) + this.rjljd6i[0]) - 680876936, 7) + i11;
        int iUTIfLNK1 = uTIfLNK0(((i13 + oZ7qYn(iUTIfLNK0, i11, i12)) + this.rjljd6i[1]) - 389564586, 12) + iUTIfLNK0;
        int iUTIfLNK2 = uTIfLNK0(i12 + oZ7qYn(iUTIfLNK1, iUTIfLNK0, i11) + this.rjljd6i[2] + 606105819, 17) + iUTIfLNK1;
        int iUTIfLNK3 = uTIfLNK0(((i11 + oZ7qYn(iUTIfLNK2, iUTIfLNK1, iUTIfLNK0)) + this.rjljd6i[3]) - 1044525330, 22) + iUTIfLNK2;
        int iUTIfLNK4 = uTIfLNK0(((iUTIfLNK0 + oZ7qYn(iUTIfLNK3, iUTIfLNK2, iUTIfLNK1)) + this.rjljd6i[4]) - 176418897, 7) + iUTIfLNK3;
        int iUTIfLNK5 = uTIfLNK0(iUTIfLNK1 + oZ7qYn(iUTIfLNK4, iUTIfLNK3, iUTIfLNK2) + this.rjljd6i[5] + 1200080426, 12) + iUTIfLNK4;
        int iUTIfLNK6 = uTIfLNK0(((iUTIfLNK2 + oZ7qYn(iUTIfLNK5, iUTIfLNK4, iUTIfLNK3)) + this.rjljd6i[6]) - 1473231341, 17) + iUTIfLNK5;
        int iUTIfLNK7 = uTIfLNK0(((iUTIfLNK3 + oZ7qYn(iUTIfLNK6, iUTIfLNK5, iUTIfLNK4)) + this.rjljd6i[7]) - 45705983, 22) + iUTIfLNK6;
        int iUTIfLNK8 = uTIfLNK0(iUTIfLNK4 + oZ7qYn(iUTIfLNK7, iUTIfLNK6, iUTIfLNK5) + this.rjljd6i[8] + 1770035416, 7) + iUTIfLNK7;
        int iUTIfLNK9 = uTIfLNK0(((iUTIfLNK5 + oZ7qYn(iUTIfLNK8, iUTIfLNK7, iUTIfLNK6)) + this.rjljd6i[9]) - 1958414417, 12) + iUTIfLNK8;
        int iUTIfLNK10 = uTIfLNK0(((iUTIfLNK6 + oZ7qYn(iUTIfLNK9, iUTIfLNK8, iUTIfLNK7)) + this.rjljd6i[10]) - 42063, 17) + iUTIfLNK9;
        int iUTIfLNK11 = uTIfLNK0(((iUTIfLNK7 + oZ7qYn(iUTIfLNK10, iUTIfLNK9, iUTIfLNK8)) + this.rjljd6i[11]) - 1990404162, 22) + iUTIfLNK10;
        int iUTIfLNK12 = uTIfLNK0(iUTIfLNK8 + oZ7qYn(iUTIfLNK11, iUTIfLNK10, iUTIfLNK9) + this.rjljd6i[12] + 1804603682, 7) + iUTIfLNK11;
        int iUTIfLNK13 = uTIfLNK0(((iUTIfLNK9 + oZ7qYn(iUTIfLNK12, iUTIfLNK11, iUTIfLNK10)) + this.rjljd6i[13]) - 40341101, 12) + iUTIfLNK12;
        int iUTIfLNK14 = uTIfLNK0(((iUTIfLNK10 + oZ7qYn(iUTIfLNK13, iUTIfLNK12, iUTIfLNK11)) + this.rjljd6i[14]) - 1502002290, 17) + iUTIfLNK13;
        int iUTIfLNK15 = uTIfLNK0(iUTIfLNK11 + oZ7qYn(iUTIfLNK14, iUTIfLNK13, iUTIfLNK12) + this.rjljd6i[15] + 1236535329, 22) + iUTIfLNK14;
        int iUTIfLNK16 = uTIfLNK0(((iUTIfLNK12 + rjljd6i(iUTIfLNK15, iUTIfLNK14, iUTIfLNK13)) + this.rjljd6i[1]) - 165796510, 5) + iUTIfLNK15;
        int iUTIfLNK17 = uTIfLNK0(((iUTIfLNK13 + rjljd6i(iUTIfLNK16, iUTIfLNK15, iUTIfLNK14)) + this.rjljd6i[6]) - 1069501632, 9) + iUTIfLNK16;
        int iUTIfLNK18 = uTIfLNK0(iUTIfLNK14 + rjljd6i(iUTIfLNK17, iUTIfLNK16, iUTIfLNK15) + this.rjljd6i[11] + 643717713, 14) + iUTIfLNK17;
        int iUTIfLNK19 = uTIfLNK0(((iUTIfLNK15 + rjljd6i(iUTIfLNK18, iUTIfLNK17, iUTIfLNK16)) + this.rjljd6i[0]) - 373897302, 20) + iUTIfLNK18;
        int iUTIfLNK20 = uTIfLNK0(((iUTIfLNK16 + rjljd6i(iUTIfLNK19, iUTIfLNK18, iUTIfLNK17)) + this.rjljd6i[5]) - 701558691, 5) + iUTIfLNK19;
        int iUTIfLNK21 = uTIfLNK0(iUTIfLNK17 + rjljd6i(iUTIfLNK20, iUTIfLNK19, iUTIfLNK18) + this.rjljd6i[10] + 38016083, 9) + iUTIfLNK20;
        int iUTIfLNK22 = uTIfLNK0(((iUTIfLNK18 + rjljd6i(iUTIfLNK21, iUTIfLNK20, iUTIfLNK19)) + this.rjljd6i[15]) - 660478335, 14) + iUTIfLNK21;
        int iUTIfLNK23 = uTIfLNK0(((iUTIfLNK19 + rjljd6i(iUTIfLNK22, iUTIfLNK21, iUTIfLNK20)) + this.rjljd6i[4]) - 405537848, 20) + iUTIfLNK22;
        int iUTIfLNK24 = uTIfLNK0(iUTIfLNK20 + rjljd6i(iUTIfLNK23, iUTIfLNK22, iUTIfLNK21) + this.rjljd6i[9] + 568446438, 5) + iUTIfLNK23;
        int iUTIfLNK25 = uTIfLNK0(((iUTIfLNK21 + rjljd6i(iUTIfLNK24, iUTIfLNK23, iUTIfLNK22)) + this.rjljd6i[14]) - 1019803690, 9) + iUTIfLNK24;
        int iUTIfLNK26 = uTIfLNK0(((iUTIfLNK22 + rjljd6i(iUTIfLNK25, iUTIfLNK24, iUTIfLNK23)) + this.rjljd6i[3]) - 187363961, 14) + iUTIfLNK25;
        int iUTIfLNK27 = uTIfLNK0(iUTIfLNK23 + rjljd6i(iUTIfLNK26, iUTIfLNK25, iUTIfLNK24) + this.rjljd6i[8] + 1163531501, 20) + iUTIfLNK26;
        int iUTIfLNK28 = uTIfLNK0(((iUTIfLNK24 + rjljd6i(iUTIfLNK27, iUTIfLNK26, iUTIfLNK25)) + this.rjljd6i[13]) - 1444681467, 5) + iUTIfLNK27;
        int iUTIfLNK29 = uTIfLNK0(((iUTIfLNK25 + rjljd6i(iUTIfLNK28, iUTIfLNK27, iUTIfLNK26)) + this.rjljd6i[2]) - 51403784, 9) + iUTIfLNK28;
        int iUTIfLNK30 = uTIfLNK0(iUTIfLNK26 + rjljd6i(iUTIfLNK29, iUTIfLNK28, iUTIfLNK27) + this.rjljd6i[7] + 1735328473, 14) + iUTIfLNK29;
        int iUTIfLNK31 = uTIfLNK0(((iUTIfLNK27 + rjljd6i(iUTIfLNK30, iUTIfLNK29, iUTIfLNK28)) + this.rjljd6i[12]) - 1926607734, 20) + iUTIfLNK30;
        int iUTIfLNK32 = uTIfLNK0(((iUTIfLNK28 + zPJpxWz(iUTIfLNK31, iUTIfLNK30, iUTIfLNK29)) + this.rjljd6i[5]) - 378558, 4) + iUTIfLNK31;
        int iUTIfLNK33 = uTIfLNK0(((iUTIfLNK29 + zPJpxWz(iUTIfLNK32, iUTIfLNK31, iUTIfLNK30)) + this.rjljd6i[8]) - 2022574463, 11) + iUTIfLNK32;
        int iUTIfLNK34 = uTIfLNK0(iUTIfLNK30 + zPJpxWz(iUTIfLNK33, iUTIfLNK32, iUTIfLNK31) + this.rjljd6i[11] + 1839030562, 16) + iUTIfLNK33;
        int iUTIfLNK35 = uTIfLNK0(((iUTIfLNK31 + zPJpxWz(iUTIfLNK34, iUTIfLNK33, iUTIfLNK32)) + this.rjljd6i[14]) - 35309556, 23) + iUTIfLNK34;
        int iUTIfLNK36 = uTIfLNK0(((iUTIfLNK32 + zPJpxWz(iUTIfLNK35, iUTIfLNK34, iUTIfLNK33)) + this.rjljd6i[1]) - 1530992060, 4) + iUTIfLNK35;
        int iUTIfLNK37 = uTIfLNK0(iUTIfLNK33 + zPJpxWz(iUTIfLNK36, iUTIfLNK35, iUTIfLNK34) + this.rjljd6i[4] + 1272893353, 11) + iUTIfLNK36;
        int iUTIfLNK38 = uTIfLNK0(((iUTIfLNK34 + zPJpxWz(iUTIfLNK37, iUTIfLNK36, iUTIfLNK35)) + this.rjljd6i[7]) - 155497632, 16) + iUTIfLNK37;
        int iUTIfLNK39 = uTIfLNK0(((iUTIfLNK35 + zPJpxWz(iUTIfLNK38, iUTIfLNK37, iUTIfLNK36)) + this.rjljd6i[10]) - 1094730640, 23) + iUTIfLNK38;
        int iUTIfLNK40 = uTIfLNK0(iUTIfLNK36 + zPJpxWz(iUTIfLNK39, iUTIfLNK38, iUTIfLNK37) + this.rjljd6i[13] + 681279174, 4) + iUTIfLNK39;
        int iUTIfLNK41 = uTIfLNK0(((iUTIfLNK37 + zPJpxWz(iUTIfLNK40, iUTIfLNK39, iUTIfLNK38)) + this.rjljd6i[0]) - 358537222, 11) + iUTIfLNK40;
        int iUTIfLNK42 = uTIfLNK0(((iUTIfLNK38 + zPJpxWz(iUTIfLNK41, iUTIfLNK40, iUTIfLNK39)) + this.rjljd6i[3]) - 722521979, 16) + iUTIfLNK41;
        int iUTIfLNK43 = uTIfLNK0(iUTIfLNK39 + zPJpxWz(iUTIfLNK42, iUTIfLNK41, iUTIfLNK40) + this.rjljd6i[6] + 76029189, 23) + iUTIfLNK42;
        int iUTIfLNK44 = uTIfLNK0(((iUTIfLNK40 + zPJpxWz(iUTIfLNK43, iUTIfLNK42, iUTIfLNK41)) + this.rjljd6i[9]) - 640364487, 4) + iUTIfLNK43;
        int iUTIfLNK45 = uTIfLNK0(((iUTIfLNK41 + zPJpxWz(iUTIfLNK44, iUTIfLNK43, iUTIfLNK42)) + this.rjljd6i[12]) - 421815835, 11) + iUTIfLNK44;
        int iUTIfLNK46 = uTIfLNK0(iUTIfLNK42 + zPJpxWz(iUTIfLNK45, iUTIfLNK44, iUTIfLNK43) + this.rjljd6i[15] + 530742520, 16) + iUTIfLNK45;
        int iUTIfLNK47 = uTIfLNK0(((iUTIfLNK43 + zPJpxWz(iUTIfLNK46, iUTIfLNK45, iUTIfLNK44)) + this.rjljd6i[2]) - 995338651, 23) + iUTIfLNK46;
        int iUTIfLNK48 = uTIfLNK0(((iUTIfLNK44 + qLLw0g(iUTIfLNK47, iUTIfLNK46, iUTIfLNK45)) + this.rjljd6i[0]) - 198630844, 6) + iUTIfLNK47;
        int iUTIfLNK49 = uTIfLNK0(iUTIfLNK45 + qLLw0g(iUTIfLNK48, iUTIfLNK47, iUTIfLNK46) + this.rjljd6i[7] + 1126891415, 10) + iUTIfLNK48;
        int iUTIfLNK50 = uTIfLNK0(((iUTIfLNK46 + qLLw0g(iUTIfLNK49, iUTIfLNK48, iUTIfLNK47)) + this.rjljd6i[14]) - 1416354905, 15) + iUTIfLNK49;
        int iUTIfLNK51 = uTIfLNK0(((iUTIfLNK47 + qLLw0g(iUTIfLNK50, iUTIfLNK49, iUTIfLNK48)) + this.rjljd6i[5]) - 57434055, 21) + iUTIfLNK50;
        int iUTIfLNK52 = uTIfLNK0(iUTIfLNK48 + qLLw0g(iUTIfLNK51, iUTIfLNK50, iUTIfLNK49) + this.rjljd6i[12] + 1700485571, 6) + iUTIfLNK51;
        int iUTIfLNK53 = uTIfLNK0(((iUTIfLNK49 + qLLw0g(iUTIfLNK52, iUTIfLNK51, iUTIfLNK50)) + this.rjljd6i[3]) - 1894986606, 10) + iUTIfLNK52;
        int iUTIfLNK54 = uTIfLNK0(((iUTIfLNK50 + qLLw0g(iUTIfLNK53, iUTIfLNK52, iUTIfLNK51)) + this.rjljd6i[10]) - 1051523, 15) + iUTIfLNK53;
        int iUTIfLNK55 = uTIfLNK0(((iUTIfLNK51 + qLLw0g(iUTIfLNK54, iUTIfLNK53, iUTIfLNK52)) + this.rjljd6i[1]) - 2054922799, 21) + iUTIfLNK54;
        int iUTIfLNK56 = uTIfLNK0(iUTIfLNK52 + qLLw0g(iUTIfLNK55, iUTIfLNK54, iUTIfLNK53) + this.rjljd6i[8] + 1873313359, 6) + iUTIfLNK55;
        int iUTIfLNK57 = uTIfLNK0(((iUTIfLNK53 + qLLw0g(iUTIfLNK56, iUTIfLNK55, iUTIfLNK54)) + this.rjljd6i[15]) - 30611744, 10) + iUTIfLNK56;
        int iUTIfLNK58 = uTIfLNK0(((iUTIfLNK54 + qLLw0g(iUTIfLNK57, iUTIfLNK56, iUTIfLNK55)) + this.rjljd6i[6]) - 1560198380, 15) + iUTIfLNK57;
        int iUTIfLNK59 = uTIfLNK0(iUTIfLNK55 + qLLw0g(iUTIfLNK58, iUTIfLNK57, iUTIfLNK56) + this.rjljd6i[13] + 1309151649, 21) + iUTIfLNK58;
        int iUTIfLNK60 = uTIfLNK0(((iUTIfLNK56 + qLLw0g(iUTIfLNK59, iUTIfLNK58, iUTIfLNK57)) + this.rjljd6i[4]) - 145523070, 6) + iUTIfLNK59;
        int iUTIfLNK61 = uTIfLNK0(((iUTIfLNK57 + qLLw0g(iUTIfLNK60, iUTIfLNK59, iUTIfLNK58)) + this.rjljd6i[11]) - 1120210379, 10) + iUTIfLNK60;
        int iUTIfLNK62 = uTIfLNK0(iUTIfLNK58 + qLLw0g(iUTIfLNK61, iUTIfLNK60, iUTIfLNK59) + this.rjljd6i[2] + 718787259, 15) + iUTIfLNK61;
        int iUTIfLNK63 = uTIfLNK0(((iUTIfLNK59 + qLLw0g(iUTIfLNK62, iUTIfLNK61, iUTIfLNK60)) + this.rjljd6i[9]) - 343485551, 21) + iUTIfLNK62;
        this.ivfTYNl += iUTIfLNK60;
        this.osx7Pl0E += iUTIfLNK63;
        this.dUI84 += iUTIfLNK62;
        this.oZ7qYn += iUTIfLNK61;
        this.zPJpxWz = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.rjljd6i;
            if (i14 == iArr.length) {
                return;
            }
            iArr[i14] = 0;
            i14++;
        }
    }

    @Override // Er.JQAVH
    public void osx7Pl0E(long j10) {
        if (this.zPJpxWz > 14) {
            ivfTYNl();
        }
        int[] iArr = this.rjljd6i;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    public final void q1ORKN(NUIvmoc nUIvmoc) {
        super.eLbhX59K(nUIvmoc);
        this.ivfTYNl = nUIvmoc.ivfTYNl;
        this.osx7Pl0E = nUIvmoc.osx7Pl0E;
        this.dUI84 = nUIvmoc.dUI84;
        this.oZ7qYn = nUIvmoc.oZ7qYn;
        int[] iArr = nUIvmoc.rjljd6i;
        System.arraycopy(iArr, 0, this.rjljd6i, 0, iArr.length);
        this.zPJpxWz = nUIvmoc.zPJpxWz;
    }

    public final int qLLw0g(int i10, int i11, int i12) {
        return (i10 | (~i12)) ^ i11;
    }

    @Override // Er.JQAVH, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.ivfTYNl = 1732584193;
        this.osx7Pl0E = -271733879;
        this.dUI84 = -1732584194;
        this.oZ7qYn = 271733878;
        this.zPJpxWz = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.rjljd6i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public NUIvmoc(NUIvmoc nUIvmoc) {
        super(nUIvmoc);
        this.rjljd6i = new int[16];
        q1ORKN(nUIvmoc);
    }

    public NUIvmoc(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.rjljd6i = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 64, sFMiYa));
        reset();
    }
}
