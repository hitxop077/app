package Er;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends JQAVH {
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int[] rjljd6i;
    public int zPJpxWz;

    public Gyx10a() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private int q1ORKN(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new Gyx10a(this);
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
        qLLw0g((Gyx10a) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "MD4";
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
        int iQ1ORKN = q1ORKN(i10 + oZ7qYn(i11, i12, i13) + this.rjljd6i[0], 3);
        int iQ1ORKN2 = q1ORKN(i13 + oZ7qYn(iQ1ORKN, i11, i12) + this.rjljd6i[1], 7);
        int iQ1ORKN3 = q1ORKN(i12 + oZ7qYn(iQ1ORKN2, iQ1ORKN, i11) + this.rjljd6i[2], 11);
        int iQ1ORKN4 = q1ORKN(i11 + oZ7qYn(iQ1ORKN3, iQ1ORKN2, iQ1ORKN) + this.rjljd6i[3], 19);
        int iQ1ORKN5 = q1ORKN(iQ1ORKN + oZ7qYn(iQ1ORKN4, iQ1ORKN3, iQ1ORKN2) + this.rjljd6i[4], 3);
        int iQ1ORKN6 = q1ORKN(iQ1ORKN2 + oZ7qYn(iQ1ORKN5, iQ1ORKN4, iQ1ORKN3) + this.rjljd6i[5], 7);
        int iQ1ORKN7 = q1ORKN(iQ1ORKN3 + oZ7qYn(iQ1ORKN6, iQ1ORKN5, iQ1ORKN4) + this.rjljd6i[6], 11);
        int iQ1ORKN8 = q1ORKN(iQ1ORKN4 + oZ7qYn(iQ1ORKN7, iQ1ORKN6, iQ1ORKN5) + this.rjljd6i[7], 19);
        int iQ1ORKN9 = q1ORKN(iQ1ORKN5 + oZ7qYn(iQ1ORKN8, iQ1ORKN7, iQ1ORKN6) + this.rjljd6i[8], 3);
        int iQ1ORKN10 = q1ORKN(iQ1ORKN6 + oZ7qYn(iQ1ORKN9, iQ1ORKN8, iQ1ORKN7) + this.rjljd6i[9], 7);
        int iQ1ORKN11 = q1ORKN(iQ1ORKN7 + oZ7qYn(iQ1ORKN10, iQ1ORKN9, iQ1ORKN8) + this.rjljd6i[10], 11);
        int iQ1ORKN12 = q1ORKN(iQ1ORKN8 + oZ7qYn(iQ1ORKN11, iQ1ORKN10, iQ1ORKN9) + this.rjljd6i[11], 19);
        int iQ1ORKN13 = q1ORKN(iQ1ORKN9 + oZ7qYn(iQ1ORKN12, iQ1ORKN11, iQ1ORKN10) + this.rjljd6i[12], 3);
        int iQ1ORKN14 = q1ORKN(iQ1ORKN10 + oZ7qYn(iQ1ORKN13, iQ1ORKN12, iQ1ORKN11) + this.rjljd6i[13], 7);
        int iQ1ORKN15 = q1ORKN(iQ1ORKN11 + oZ7qYn(iQ1ORKN14, iQ1ORKN13, iQ1ORKN12) + this.rjljd6i[14], 11);
        int iQ1ORKN16 = q1ORKN(iQ1ORKN12 + oZ7qYn(iQ1ORKN15, iQ1ORKN14, iQ1ORKN13) + this.rjljd6i[15], 19);
        int iQ1ORKN17 = q1ORKN(iQ1ORKN13 + rjljd6i(iQ1ORKN16, iQ1ORKN15, iQ1ORKN14) + this.rjljd6i[0] + 1518500249, 3);
        int iQ1ORKN18 = q1ORKN(iQ1ORKN14 + rjljd6i(iQ1ORKN17, iQ1ORKN16, iQ1ORKN15) + this.rjljd6i[4] + 1518500249, 5);
        int iQ1ORKN19 = q1ORKN(iQ1ORKN15 + rjljd6i(iQ1ORKN18, iQ1ORKN17, iQ1ORKN16) + this.rjljd6i[8] + 1518500249, 9);
        int iQ1ORKN20 = q1ORKN(iQ1ORKN16 + rjljd6i(iQ1ORKN19, iQ1ORKN18, iQ1ORKN17) + this.rjljd6i[12] + 1518500249, 13);
        int iQ1ORKN21 = q1ORKN(iQ1ORKN17 + rjljd6i(iQ1ORKN20, iQ1ORKN19, iQ1ORKN18) + this.rjljd6i[1] + 1518500249, 3);
        int iQ1ORKN22 = q1ORKN(iQ1ORKN18 + rjljd6i(iQ1ORKN21, iQ1ORKN20, iQ1ORKN19) + this.rjljd6i[5] + 1518500249, 5);
        int iQ1ORKN23 = q1ORKN(iQ1ORKN19 + rjljd6i(iQ1ORKN22, iQ1ORKN21, iQ1ORKN20) + this.rjljd6i[9] + 1518500249, 9);
        int iQ1ORKN24 = q1ORKN(iQ1ORKN20 + rjljd6i(iQ1ORKN23, iQ1ORKN22, iQ1ORKN21) + this.rjljd6i[13] + 1518500249, 13);
        int iQ1ORKN25 = q1ORKN(iQ1ORKN21 + rjljd6i(iQ1ORKN24, iQ1ORKN23, iQ1ORKN22) + this.rjljd6i[2] + 1518500249, 3);
        int iQ1ORKN26 = q1ORKN(iQ1ORKN22 + rjljd6i(iQ1ORKN25, iQ1ORKN24, iQ1ORKN23) + this.rjljd6i[6] + 1518500249, 5);
        int iQ1ORKN27 = q1ORKN(iQ1ORKN23 + rjljd6i(iQ1ORKN26, iQ1ORKN25, iQ1ORKN24) + this.rjljd6i[10] + 1518500249, 9);
        int iQ1ORKN28 = q1ORKN(iQ1ORKN24 + rjljd6i(iQ1ORKN27, iQ1ORKN26, iQ1ORKN25) + this.rjljd6i[14] + 1518500249, 13);
        int iQ1ORKN29 = q1ORKN(iQ1ORKN25 + rjljd6i(iQ1ORKN28, iQ1ORKN27, iQ1ORKN26) + this.rjljd6i[3] + 1518500249, 3);
        int iQ1ORKN30 = q1ORKN(iQ1ORKN26 + rjljd6i(iQ1ORKN29, iQ1ORKN28, iQ1ORKN27) + this.rjljd6i[7] + 1518500249, 5);
        int iQ1ORKN31 = q1ORKN(iQ1ORKN27 + rjljd6i(iQ1ORKN30, iQ1ORKN29, iQ1ORKN28) + this.rjljd6i[11] + 1518500249, 9);
        int iQ1ORKN32 = q1ORKN(iQ1ORKN28 + rjljd6i(iQ1ORKN31, iQ1ORKN30, iQ1ORKN29) + this.rjljd6i[15] + 1518500249, 13);
        int iQ1ORKN33 = q1ORKN(iQ1ORKN29 + zPJpxWz(iQ1ORKN32, iQ1ORKN31, iQ1ORKN30) + this.rjljd6i[0] + 1859775393, 3);
        int iQ1ORKN34 = q1ORKN(iQ1ORKN30 + zPJpxWz(iQ1ORKN33, iQ1ORKN32, iQ1ORKN31) + this.rjljd6i[8] + 1859775393, 9);
        int iQ1ORKN35 = q1ORKN(iQ1ORKN31 + zPJpxWz(iQ1ORKN34, iQ1ORKN33, iQ1ORKN32) + this.rjljd6i[4] + 1859775393, 11);
        int iQ1ORKN36 = q1ORKN(iQ1ORKN32 + zPJpxWz(iQ1ORKN35, iQ1ORKN34, iQ1ORKN33) + this.rjljd6i[12] + 1859775393, 15);
        int iQ1ORKN37 = q1ORKN(iQ1ORKN33 + zPJpxWz(iQ1ORKN36, iQ1ORKN35, iQ1ORKN34) + this.rjljd6i[2] + 1859775393, 3);
        int iQ1ORKN38 = q1ORKN(iQ1ORKN34 + zPJpxWz(iQ1ORKN37, iQ1ORKN36, iQ1ORKN35) + this.rjljd6i[10] + 1859775393, 9);
        int iQ1ORKN39 = q1ORKN(iQ1ORKN35 + zPJpxWz(iQ1ORKN38, iQ1ORKN37, iQ1ORKN36) + this.rjljd6i[6] + 1859775393, 11);
        int iQ1ORKN40 = q1ORKN(iQ1ORKN36 + zPJpxWz(iQ1ORKN39, iQ1ORKN38, iQ1ORKN37) + this.rjljd6i[14] + 1859775393, 15);
        int iQ1ORKN41 = q1ORKN(iQ1ORKN37 + zPJpxWz(iQ1ORKN40, iQ1ORKN39, iQ1ORKN38) + this.rjljd6i[1] + 1859775393, 3);
        int iQ1ORKN42 = q1ORKN(iQ1ORKN38 + zPJpxWz(iQ1ORKN41, iQ1ORKN40, iQ1ORKN39) + this.rjljd6i[9] + 1859775393, 9);
        int iQ1ORKN43 = q1ORKN(iQ1ORKN39 + zPJpxWz(iQ1ORKN42, iQ1ORKN41, iQ1ORKN40) + this.rjljd6i[5] + 1859775393, 11);
        int iQ1ORKN44 = q1ORKN(iQ1ORKN40 + zPJpxWz(iQ1ORKN43, iQ1ORKN42, iQ1ORKN41) + this.rjljd6i[13] + 1859775393, 15);
        int iQ1ORKN45 = q1ORKN(iQ1ORKN41 + zPJpxWz(iQ1ORKN44, iQ1ORKN43, iQ1ORKN42) + this.rjljd6i[3] + 1859775393, 3);
        int iQ1ORKN46 = q1ORKN(iQ1ORKN42 + zPJpxWz(iQ1ORKN45, iQ1ORKN44, iQ1ORKN43) + this.rjljd6i[11] + 1859775393, 9);
        int iQ1ORKN47 = q1ORKN(iQ1ORKN43 + zPJpxWz(iQ1ORKN46, iQ1ORKN45, iQ1ORKN44) + this.rjljd6i[7] + 1859775393, 11);
        int iQ1ORKN48 = q1ORKN(iQ1ORKN44 + zPJpxWz(iQ1ORKN47, iQ1ORKN46, iQ1ORKN45) + this.rjljd6i[15] + 1859775393, 15);
        this.ivfTYNl += iQ1ORKN45;
        this.osx7Pl0E += iQ1ORKN48;
        this.dUI84 += iQ1ORKN47;
        this.oZ7qYn += iQ1ORKN46;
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

    public final int oZ7qYn(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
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

    public final void qLLw0g(Gyx10a gyx10a) {
        super.eLbhX59K(gyx10a);
        this.ivfTYNl = gyx10a.ivfTYNl;
        this.osx7Pl0E = gyx10a.osx7Pl0E;
        this.dUI84 = gyx10a.dUI84;
        this.oZ7qYn = gyx10a.oZ7qYn;
        int[] iArr = gyx10a.rjljd6i;
        System.arraycopy(iArr, 0, this.rjljd6i, 0, iArr.length);
        this.zPJpxWz = gyx10a.zPJpxWz;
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

    public final int rjljd6i(int i10, int i11, int i12) {
        return (i10 & (i11 | i12)) | (i11 & i12);
    }

    public final int zPJpxWz(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public Gyx10a(Gyx10a gyx10a) {
        super(gyx10a.eszJ2B0a);
        this.rjljd6i = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 64, this.eszJ2B0a));
        qLLw0g(gyx10a);
    }

    public Gyx10a(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.rjljd6i = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 64, sFMiYa));
        reset();
    }
}
