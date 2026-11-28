package Er;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends JQAVH {
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int qLLw0g;
    public int rjljd6i;
    public int[] zPJpxWz;

    public Jg4Z0Io9() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    private int oZ7qYn(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    private int q1ORKN(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int qLLw0g(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    private int uTIfLNK0(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    private int uYRSwDm(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new Jg4Z0Io9(this);
    }

    @Override // Er.JQAVH
    public void dUI84(byte[] bArr, int i10) {
        int[] iArr = this.zPJpxWz;
        int i11 = this.qLLw0g;
        this.qLLw0g = i11 + 1;
        iArr[i11] = wt.SFMiYa.uTIfLNK0(bArr, i10);
        if (this.qLLw0g == 16) {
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
        wt.SFMiYa.zPJpxWz(this.rjljd6i, bArr, i10 + 16);
        reset();
        return 20;
    }

    @Override // wt.Lx1jI
    public void eszJ2B0a(wt.Lx1jI lx1jI) {
        rjljd6i((Jg4Z0Io9) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "RIPEMD160";
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public int getDigestSize() {
        return 20;
    }

    @Override // Er.JQAVH
    public void ivfTYNl() {
        int i10 = this.ivfTYNl;
        int i11 = this.osx7Pl0E;
        int i12 = this.dUI84;
        int i13 = this.oZ7qYn;
        int i14 = this.rjljd6i;
        int iOZ7qYn = oZ7qYn(qLLw0g(i11, i12, i13) + i10 + this.zPJpxWz[0], 11) + i14;
        int iOZ7qYn2 = oZ7qYn(i12, 10);
        int iOZ7qYn3 = oZ7qYn(qLLw0g(iOZ7qYn, i11, iOZ7qYn2) + i14 + this.zPJpxWz[1], 14) + i13;
        int iOZ7qYn4 = oZ7qYn(i11, 10);
        int iOZ7qYn5 = oZ7qYn(qLLw0g(iOZ7qYn3, iOZ7qYn, iOZ7qYn4) + i13 + this.zPJpxWz[2], 15) + iOZ7qYn2;
        int iOZ7qYn6 = oZ7qYn(iOZ7qYn, 10);
        int iOZ7qYn7 = oZ7qYn(iOZ7qYn2 + qLLw0g(iOZ7qYn5, iOZ7qYn3, iOZ7qYn6) + this.zPJpxWz[3], 12) + iOZ7qYn4;
        int iOZ7qYn8 = oZ7qYn(iOZ7qYn3, 10);
        int iOZ7qYn9 = oZ7qYn(iOZ7qYn4 + qLLw0g(iOZ7qYn7, iOZ7qYn5, iOZ7qYn8) + this.zPJpxWz[4], 5) + iOZ7qYn6;
        int iOZ7qYn10 = oZ7qYn(iOZ7qYn5, 10);
        int iOZ7qYn11 = oZ7qYn(iOZ7qYn6 + qLLw0g(iOZ7qYn9, iOZ7qYn7, iOZ7qYn10) + this.zPJpxWz[5], 8) + iOZ7qYn8;
        int iOZ7qYn12 = oZ7qYn(iOZ7qYn7, 10);
        int iOZ7qYn13 = oZ7qYn(iOZ7qYn8 + qLLw0g(iOZ7qYn11, iOZ7qYn9, iOZ7qYn12) + this.zPJpxWz[6], 7) + iOZ7qYn10;
        int iOZ7qYn14 = oZ7qYn(iOZ7qYn9, 10);
        int iOZ7qYn15 = oZ7qYn(iOZ7qYn10 + qLLw0g(iOZ7qYn13, iOZ7qYn11, iOZ7qYn14) + this.zPJpxWz[7], 9) + iOZ7qYn12;
        int iOZ7qYn16 = oZ7qYn(iOZ7qYn11, 10);
        int iOZ7qYn17 = oZ7qYn(iOZ7qYn12 + qLLw0g(iOZ7qYn15, iOZ7qYn13, iOZ7qYn16) + this.zPJpxWz[8], 11) + iOZ7qYn14;
        int iOZ7qYn18 = oZ7qYn(iOZ7qYn13, 10);
        int iOZ7qYn19 = oZ7qYn(iOZ7qYn14 + qLLw0g(iOZ7qYn17, iOZ7qYn15, iOZ7qYn18) + this.zPJpxWz[9], 13) + iOZ7qYn16;
        int iOZ7qYn20 = oZ7qYn(iOZ7qYn15, 10);
        int iOZ7qYn21 = oZ7qYn(iOZ7qYn16 + qLLw0g(iOZ7qYn19, iOZ7qYn17, iOZ7qYn20) + this.zPJpxWz[10], 14) + iOZ7qYn18;
        int iOZ7qYn22 = oZ7qYn(iOZ7qYn17, 10);
        int iOZ7qYn23 = oZ7qYn(iOZ7qYn18 + qLLw0g(iOZ7qYn21, iOZ7qYn19, iOZ7qYn22) + this.zPJpxWz[11], 15) + iOZ7qYn20;
        int iOZ7qYn24 = oZ7qYn(iOZ7qYn19, 10);
        int iOZ7qYn25 = oZ7qYn(iOZ7qYn20 + qLLw0g(iOZ7qYn23, iOZ7qYn21, iOZ7qYn24) + this.zPJpxWz[12], 6) + iOZ7qYn22;
        int iOZ7qYn26 = oZ7qYn(iOZ7qYn21, 10);
        int iOZ7qYn27 = oZ7qYn(iOZ7qYn22 + qLLw0g(iOZ7qYn25, iOZ7qYn23, iOZ7qYn26) + this.zPJpxWz[13], 7) + iOZ7qYn24;
        int iOZ7qYn28 = oZ7qYn(iOZ7qYn23, 10);
        int iOZ7qYn29 = oZ7qYn(iOZ7qYn24 + qLLw0g(iOZ7qYn27, iOZ7qYn25, iOZ7qYn28) + this.zPJpxWz[14], 9) + iOZ7qYn26;
        int iOZ7qYn30 = oZ7qYn(iOZ7qYn25, 10);
        int iOZ7qYn31 = oZ7qYn(iOZ7qYn26 + qLLw0g(iOZ7qYn29, iOZ7qYn27, iOZ7qYn30) + this.zPJpxWz[15], 8) + iOZ7qYn28;
        int iOZ7qYn32 = oZ7qYn(iOZ7qYn27, 10);
        int iOZ7qYn33 = oZ7qYn(i10 + yxejkub(i11, i12, i13) + this.zPJpxWz[5] + 1352829926, 8) + i14;
        int iOZ7qYn34 = oZ7qYn(i12, 10);
        int iOZ7qYn35 = oZ7qYn(i14 + yxejkub(iOZ7qYn33, i11, iOZ7qYn34) + this.zPJpxWz[14] + 1352829926, 9) + i13;
        int iOZ7qYn36 = oZ7qYn(i11, 10);
        int iOZ7qYn37 = oZ7qYn(i13 + yxejkub(iOZ7qYn35, iOZ7qYn33, iOZ7qYn36) + this.zPJpxWz[7] + 1352829926, 9) + iOZ7qYn34;
        int iOZ7qYn38 = oZ7qYn(iOZ7qYn33, 10);
        int iOZ7qYn39 = oZ7qYn(iOZ7qYn34 + yxejkub(iOZ7qYn37, iOZ7qYn35, iOZ7qYn38) + this.zPJpxWz[0] + 1352829926, 11) + iOZ7qYn36;
        int iOZ7qYn40 = oZ7qYn(iOZ7qYn35, 10);
        int iOZ7qYn41 = oZ7qYn(iOZ7qYn36 + yxejkub(iOZ7qYn39, iOZ7qYn37, iOZ7qYn40) + this.zPJpxWz[9] + 1352829926, 13) + iOZ7qYn38;
        int iOZ7qYn42 = oZ7qYn(iOZ7qYn37, 10);
        int iOZ7qYn43 = oZ7qYn(iOZ7qYn38 + yxejkub(iOZ7qYn41, iOZ7qYn39, iOZ7qYn42) + this.zPJpxWz[2] + 1352829926, 15) + iOZ7qYn40;
        int iOZ7qYn44 = oZ7qYn(iOZ7qYn39, 10);
        int iOZ7qYn45 = oZ7qYn(iOZ7qYn40 + yxejkub(iOZ7qYn43, iOZ7qYn41, iOZ7qYn44) + this.zPJpxWz[11] + 1352829926, 15) + iOZ7qYn42;
        int iOZ7qYn46 = oZ7qYn(iOZ7qYn41, 10);
        int iOZ7qYn47 = oZ7qYn(iOZ7qYn42 + yxejkub(iOZ7qYn45, iOZ7qYn43, iOZ7qYn46) + this.zPJpxWz[4] + 1352829926, 5) + iOZ7qYn44;
        int iOZ7qYn48 = oZ7qYn(iOZ7qYn43, 10);
        int iOZ7qYn49 = oZ7qYn(iOZ7qYn44 + yxejkub(iOZ7qYn47, iOZ7qYn45, iOZ7qYn48) + this.zPJpxWz[13] + 1352829926, 7) + iOZ7qYn46;
        int iOZ7qYn50 = oZ7qYn(iOZ7qYn45, 10);
        int iOZ7qYn51 = oZ7qYn(iOZ7qYn46 + yxejkub(iOZ7qYn49, iOZ7qYn47, iOZ7qYn50) + this.zPJpxWz[6] + 1352829926, 7) + iOZ7qYn48;
        int iOZ7qYn52 = oZ7qYn(iOZ7qYn47, 10);
        int iOZ7qYn53 = oZ7qYn(iOZ7qYn48 + yxejkub(iOZ7qYn51, iOZ7qYn49, iOZ7qYn52) + this.zPJpxWz[15] + 1352829926, 8) + iOZ7qYn50;
        int iOZ7qYn54 = oZ7qYn(iOZ7qYn49, 10);
        int iOZ7qYn55 = oZ7qYn(iOZ7qYn50 + yxejkub(iOZ7qYn53, iOZ7qYn51, iOZ7qYn54) + this.zPJpxWz[8] + 1352829926, 11) + iOZ7qYn52;
        int iOZ7qYn56 = oZ7qYn(iOZ7qYn51, 10);
        int iOZ7qYn57 = oZ7qYn(iOZ7qYn52 + yxejkub(iOZ7qYn55, iOZ7qYn53, iOZ7qYn56) + this.zPJpxWz[1] + 1352829926, 14) + iOZ7qYn54;
        int iOZ7qYn58 = oZ7qYn(iOZ7qYn53, 10);
        int iOZ7qYn59 = oZ7qYn(iOZ7qYn54 + yxejkub(iOZ7qYn57, iOZ7qYn55, iOZ7qYn58) + this.zPJpxWz[10] + 1352829926, 14) + iOZ7qYn56;
        int iOZ7qYn60 = oZ7qYn(iOZ7qYn55, 10);
        int iOZ7qYn61 = oZ7qYn(iOZ7qYn56 + yxejkub(iOZ7qYn59, iOZ7qYn57, iOZ7qYn60) + this.zPJpxWz[3] + 1352829926, 12) + iOZ7qYn58;
        int iOZ7qYn62 = oZ7qYn(iOZ7qYn57, 10);
        int iOZ7qYn63 = oZ7qYn(iOZ7qYn58 + yxejkub(iOZ7qYn61, iOZ7qYn59, iOZ7qYn62) + this.zPJpxWz[12] + 1352829926, 6) + iOZ7qYn60;
        int iOZ7qYn64 = oZ7qYn(iOZ7qYn59, 10);
        int iOZ7qYn65 = oZ7qYn(iOZ7qYn28 + q1ORKN(iOZ7qYn31, iOZ7qYn29, iOZ7qYn32) + this.zPJpxWz[7] + 1518500249, 7) + iOZ7qYn30;
        int iOZ7qYn66 = oZ7qYn(iOZ7qYn29, 10);
        int iOZ7qYn67 = oZ7qYn(iOZ7qYn30 + q1ORKN(iOZ7qYn65, iOZ7qYn31, iOZ7qYn66) + this.zPJpxWz[4] + 1518500249, 6) + iOZ7qYn32;
        int iOZ7qYn68 = oZ7qYn(iOZ7qYn31, 10);
        int iOZ7qYn69 = oZ7qYn(iOZ7qYn32 + q1ORKN(iOZ7qYn67, iOZ7qYn65, iOZ7qYn68) + this.zPJpxWz[13] + 1518500249, 8) + iOZ7qYn66;
        int iOZ7qYn70 = oZ7qYn(iOZ7qYn65, 10);
        int iOZ7qYn71 = oZ7qYn(iOZ7qYn66 + q1ORKN(iOZ7qYn69, iOZ7qYn67, iOZ7qYn70) + this.zPJpxWz[1] + 1518500249, 13) + iOZ7qYn68;
        int iOZ7qYn72 = oZ7qYn(iOZ7qYn67, 10);
        int iOZ7qYn73 = oZ7qYn(iOZ7qYn68 + q1ORKN(iOZ7qYn71, iOZ7qYn69, iOZ7qYn72) + this.zPJpxWz[10] + 1518500249, 11) + iOZ7qYn70;
        int iOZ7qYn74 = oZ7qYn(iOZ7qYn69, 10);
        int iOZ7qYn75 = oZ7qYn(iOZ7qYn70 + q1ORKN(iOZ7qYn73, iOZ7qYn71, iOZ7qYn74) + this.zPJpxWz[6] + 1518500249, 9) + iOZ7qYn72;
        int iOZ7qYn76 = oZ7qYn(iOZ7qYn71, 10);
        int iOZ7qYn77 = oZ7qYn(iOZ7qYn72 + q1ORKN(iOZ7qYn75, iOZ7qYn73, iOZ7qYn76) + this.zPJpxWz[15] + 1518500249, 7) + iOZ7qYn74;
        int iOZ7qYn78 = oZ7qYn(iOZ7qYn73, 10);
        int iOZ7qYn79 = oZ7qYn(iOZ7qYn74 + q1ORKN(iOZ7qYn77, iOZ7qYn75, iOZ7qYn78) + this.zPJpxWz[3] + 1518500249, 15) + iOZ7qYn76;
        int iOZ7qYn80 = oZ7qYn(iOZ7qYn75, 10);
        int iOZ7qYn81 = oZ7qYn(iOZ7qYn76 + q1ORKN(iOZ7qYn79, iOZ7qYn77, iOZ7qYn80) + this.zPJpxWz[12] + 1518500249, 7) + iOZ7qYn78;
        int iOZ7qYn82 = oZ7qYn(iOZ7qYn77, 10);
        int iOZ7qYn83 = oZ7qYn(iOZ7qYn78 + q1ORKN(iOZ7qYn81, iOZ7qYn79, iOZ7qYn82) + this.zPJpxWz[0] + 1518500249, 12) + iOZ7qYn80;
        int iOZ7qYn84 = oZ7qYn(iOZ7qYn79, 10);
        int iOZ7qYn85 = oZ7qYn(iOZ7qYn80 + q1ORKN(iOZ7qYn83, iOZ7qYn81, iOZ7qYn84) + this.zPJpxWz[9] + 1518500249, 15) + iOZ7qYn82;
        int iOZ7qYn86 = oZ7qYn(iOZ7qYn81, 10);
        int iOZ7qYn87 = oZ7qYn(iOZ7qYn82 + q1ORKN(iOZ7qYn85, iOZ7qYn83, iOZ7qYn86) + this.zPJpxWz[5] + 1518500249, 9) + iOZ7qYn84;
        int iOZ7qYn88 = oZ7qYn(iOZ7qYn83, 10);
        int iOZ7qYn89 = oZ7qYn(iOZ7qYn84 + q1ORKN(iOZ7qYn87, iOZ7qYn85, iOZ7qYn88) + this.zPJpxWz[2] + 1518500249, 11) + iOZ7qYn86;
        int iOZ7qYn90 = oZ7qYn(iOZ7qYn85, 10);
        int iOZ7qYn91 = oZ7qYn(iOZ7qYn86 + q1ORKN(iOZ7qYn89, iOZ7qYn87, iOZ7qYn90) + this.zPJpxWz[14] + 1518500249, 7) + iOZ7qYn88;
        int iOZ7qYn92 = oZ7qYn(iOZ7qYn87, 10);
        int iOZ7qYn93 = oZ7qYn(iOZ7qYn88 + q1ORKN(iOZ7qYn91, iOZ7qYn89, iOZ7qYn92) + this.zPJpxWz[11] + 1518500249, 13) + iOZ7qYn90;
        int iOZ7qYn94 = oZ7qYn(iOZ7qYn89, 10);
        int iOZ7qYn95 = oZ7qYn(iOZ7qYn90 + q1ORKN(iOZ7qYn93, iOZ7qYn91, iOZ7qYn94) + this.zPJpxWz[8] + 1518500249, 12) + iOZ7qYn92;
        int iOZ7qYn96 = oZ7qYn(iOZ7qYn91, 10);
        int iOZ7qYn97 = oZ7qYn(iOZ7qYn60 + uYRSwDm(iOZ7qYn63, iOZ7qYn61, iOZ7qYn64) + this.zPJpxWz[6] + 1548603684, 9) + iOZ7qYn62;
        int iOZ7qYn98 = oZ7qYn(iOZ7qYn61, 10);
        int iOZ7qYn99 = oZ7qYn(iOZ7qYn62 + uYRSwDm(iOZ7qYn97, iOZ7qYn63, iOZ7qYn98) + this.zPJpxWz[11] + 1548603684, 13) + iOZ7qYn64;
        int iOZ7qYn100 = oZ7qYn(iOZ7qYn63, 10);
        int iOZ7qYn101 = oZ7qYn(iOZ7qYn64 + uYRSwDm(iOZ7qYn99, iOZ7qYn97, iOZ7qYn100) + this.zPJpxWz[3] + 1548603684, 15) + iOZ7qYn98;
        int iOZ7qYn102 = oZ7qYn(iOZ7qYn97, 10);
        int iOZ7qYn103 = oZ7qYn(iOZ7qYn98 + uYRSwDm(iOZ7qYn101, iOZ7qYn99, iOZ7qYn102) + this.zPJpxWz[7] + 1548603684, 7) + iOZ7qYn100;
        int iOZ7qYn104 = oZ7qYn(iOZ7qYn99, 10);
        int iOZ7qYn105 = oZ7qYn(iOZ7qYn100 + uYRSwDm(iOZ7qYn103, iOZ7qYn101, iOZ7qYn104) + this.zPJpxWz[0] + 1548603684, 12) + iOZ7qYn102;
        int iOZ7qYn106 = oZ7qYn(iOZ7qYn101, 10);
        int iOZ7qYn107 = oZ7qYn(iOZ7qYn102 + uYRSwDm(iOZ7qYn105, iOZ7qYn103, iOZ7qYn106) + this.zPJpxWz[13] + 1548603684, 8) + iOZ7qYn104;
        int iOZ7qYn108 = oZ7qYn(iOZ7qYn103, 10);
        int iOZ7qYn109 = oZ7qYn(iOZ7qYn104 + uYRSwDm(iOZ7qYn107, iOZ7qYn105, iOZ7qYn108) + this.zPJpxWz[5] + 1548603684, 9) + iOZ7qYn106;
        int iOZ7qYn110 = oZ7qYn(iOZ7qYn105, 10);
        int iOZ7qYn111 = oZ7qYn(iOZ7qYn106 + uYRSwDm(iOZ7qYn109, iOZ7qYn107, iOZ7qYn110) + this.zPJpxWz[10] + 1548603684, 11) + iOZ7qYn108;
        int iOZ7qYn112 = oZ7qYn(iOZ7qYn107, 10);
        int iOZ7qYn113 = oZ7qYn(iOZ7qYn108 + uYRSwDm(iOZ7qYn111, iOZ7qYn109, iOZ7qYn112) + this.zPJpxWz[14] + 1548603684, 7) + iOZ7qYn110;
        int iOZ7qYn114 = oZ7qYn(iOZ7qYn109, 10);
        int iOZ7qYn115 = oZ7qYn(iOZ7qYn110 + uYRSwDm(iOZ7qYn113, iOZ7qYn111, iOZ7qYn114) + this.zPJpxWz[15] + 1548603684, 7) + iOZ7qYn112;
        int iOZ7qYn116 = oZ7qYn(iOZ7qYn111, 10);
        int iOZ7qYn117 = oZ7qYn(iOZ7qYn112 + uYRSwDm(iOZ7qYn115, iOZ7qYn113, iOZ7qYn116) + this.zPJpxWz[8] + 1548603684, 12) + iOZ7qYn114;
        int iOZ7qYn118 = oZ7qYn(iOZ7qYn113, 10);
        int iOZ7qYn119 = oZ7qYn(iOZ7qYn114 + uYRSwDm(iOZ7qYn117, iOZ7qYn115, iOZ7qYn118) + this.zPJpxWz[12] + 1548603684, 7) + iOZ7qYn116;
        int iOZ7qYn120 = oZ7qYn(iOZ7qYn115, 10);
        int iOZ7qYn121 = oZ7qYn(iOZ7qYn116 + uYRSwDm(iOZ7qYn119, iOZ7qYn117, iOZ7qYn120) + this.zPJpxWz[4] + 1548603684, 6) + iOZ7qYn118;
        int iOZ7qYn122 = oZ7qYn(iOZ7qYn117, 10);
        int iOZ7qYn123 = oZ7qYn(iOZ7qYn118 + uYRSwDm(iOZ7qYn121, iOZ7qYn119, iOZ7qYn122) + this.zPJpxWz[9] + 1548603684, 15) + iOZ7qYn120;
        int iOZ7qYn124 = oZ7qYn(iOZ7qYn119, 10);
        int iOZ7qYn125 = oZ7qYn(iOZ7qYn120 + uYRSwDm(iOZ7qYn123, iOZ7qYn121, iOZ7qYn124) + this.zPJpxWz[1] + 1548603684, 13) + iOZ7qYn122;
        int iOZ7qYn126 = oZ7qYn(iOZ7qYn121, 10);
        int iOZ7qYn127 = oZ7qYn(iOZ7qYn122 + uYRSwDm(iOZ7qYn125, iOZ7qYn123, iOZ7qYn126) + this.zPJpxWz[2] + 1548603684, 11) + iOZ7qYn124;
        int iOZ7qYn128 = oZ7qYn(iOZ7qYn123, 10);
        int iOZ7qYn129 = oZ7qYn(iOZ7qYn92 + uTIfLNK0(iOZ7qYn95, iOZ7qYn93, iOZ7qYn96) + this.zPJpxWz[3] + 1859775393, 11) + iOZ7qYn94;
        int iOZ7qYn130 = oZ7qYn(iOZ7qYn93, 10);
        int iOZ7qYn131 = oZ7qYn(iOZ7qYn94 + uTIfLNK0(iOZ7qYn129, iOZ7qYn95, iOZ7qYn130) + this.zPJpxWz[10] + 1859775393, 13) + iOZ7qYn96;
        int iOZ7qYn132 = oZ7qYn(iOZ7qYn95, 10);
        int iOZ7qYn133 = oZ7qYn(iOZ7qYn96 + uTIfLNK0(iOZ7qYn131, iOZ7qYn129, iOZ7qYn132) + this.zPJpxWz[14] + 1859775393, 6) + iOZ7qYn130;
        int iOZ7qYn134 = oZ7qYn(iOZ7qYn129, 10);
        int iOZ7qYn135 = oZ7qYn(iOZ7qYn130 + uTIfLNK0(iOZ7qYn133, iOZ7qYn131, iOZ7qYn134) + this.zPJpxWz[4] + 1859775393, 7) + iOZ7qYn132;
        int iOZ7qYn136 = oZ7qYn(iOZ7qYn131, 10);
        int iOZ7qYn137 = oZ7qYn(iOZ7qYn132 + uTIfLNK0(iOZ7qYn135, iOZ7qYn133, iOZ7qYn136) + this.zPJpxWz[9] + 1859775393, 14) + iOZ7qYn134;
        int iOZ7qYn138 = oZ7qYn(iOZ7qYn133, 10);
        int iOZ7qYn139 = oZ7qYn(iOZ7qYn134 + uTIfLNK0(iOZ7qYn137, iOZ7qYn135, iOZ7qYn138) + this.zPJpxWz[15] + 1859775393, 9) + iOZ7qYn136;
        int iOZ7qYn140 = oZ7qYn(iOZ7qYn135, 10);
        int iOZ7qYn141 = oZ7qYn(iOZ7qYn136 + uTIfLNK0(iOZ7qYn139, iOZ7qYn137, iOZ7qYn140) + this.zPJpxWz[8] + 1859775393, 13) + iOZ7qYn138;
        int iOZ7qYn142 = oZ7qYn(iOZ7qYn137, 10);
        int iOZ7qYn143 = oZ7qYn(iOZ7qYn138 + uTIfLNK0(iOZ7qYn141, iOZ7qYn139, iOZ7qYn142) + this.zPJpxWz[1] + 1859775393, 15) + iOZ7qYn140;
        int iOZ7qYn144 = oZ7qYn(iOZ7qYn139, 10);
        int iOZ7qYn145 = oZ7qYn(iOZ7qYn140 + uTIfLNK0(iOZ7qYn143, iOZ7qYn141, iOZ7qYn144) + this.zPJpxWz[2] + 1859775393, 14) + iOZ7qYn142;
        int iOZ7qYn146 = oZ7qYn(iOZ7qYn141, 10);
        int iOZ7qYn147 = oZ7qYn(iOZ7qYn142 + uTIfLNK0(iOZ7qYn145, iOZ7qYn143, iOZ7qYn146) + this.zPJpxWz[7] + 1859775393, 8) + iOZ7qYn144;
        int iOZ7qYn148 = oZ7qYn(iOZ7qYn143, 10);
        int iOZ7qYn149 = oZ7qYn(iOZ7qYn144 + uTIfLNK0(iOZ7qYn147, iOZ7qYn145, iOZ7qYn148) + this.zPJpxWz[0] + 1859775393, 13) + iOZ7qYn146;
        int iOZ7qYn150 = oZ7qYn(iOZ7qYn145, 10);
        int iOZ7qYn151 = oZ7qYn(iOZ7qYn146 + uTIfLNK0(iOZ7qYn149, iOZ7qYn147, iOZ7qYn150) + this.zPJpxWz[6] + 1859775393, 6) + iOZ7qYn148;
        int iOZ7qYn152 = oZ7qYn(iOZ7qYn147, 10);
        int iOZ7qYn153 = oZ7qYn(iOZ7qYn148 + uTIfLNK0(iOZ7qYn151, iOZ7qYn149, iOZ7qYn152) + this.zPJpxWz[13] + 1859775393, 5) + iOZ7qYn150;
        int iOZ7qYn154 = oZ7qYn(iOZ7qYn149, 10);
        int iOZ7qYn155 = oZ7qYn(iOZ7qYn150 + uTIfLNK0(iOZ7qYn153, iOZ7qYn151, iOZ7qYn154) + this.zPJpxWz[11] + 1859775393, 12) + iOZ7qYn152;
        int iOZ7qYn156 = oZ7qYn(iOZ7qYn151, 10);
        int iOZ7qYn157 = oZ7qYn(iOZ7qYn152 + uTIfLNK0(iOZ7qYn155, iOZ7qYn153, iOZ7qYn156) + this.zPJpxWz[5] + 1859775393, 7) + iOZ7qYn154;
        int iOZ7qYn158 = oZ7qYn(iOZ7qYn153, 10);
        int iOZ7qYn159 = oZ7qYn(iOZ7qYn154 + uTIfLNK0(iOZ7qYn157, iOZ7qYn155, iOZ7qYn158) + this.zPJpxWz[12] + 1859775393, 5) + iOZ7qYn156;
        int iOZ7qYn160 = oZ7qYn(iOZ7qYn155, 10);
        int iOZ7qYn161 = oZ7qYn(iOZ7qYn124 + uTIfLNK0(iOZ7qYn127, iOZ7qYn125, iOZ7qYn128) + this.zPJpxWz[15] + 1836072691, 9) + iOZ7qYn126;
        int iOZ7qYn162 = oZ7qYn(iOZ7qYn125, 10);
        int iOZ7qYn163 = oZ7qYn(iOZ7qYn126 + uTIfLNK0(iOZ7qYn161, iOZ7qYn127, iOZ7qYn162) + this.zPJpxWz[5] + 1836072691, 7) + iOZ7qYn128;
        int iOZ7qYn164 = oZ7qYn(iOZ7qYn127, 10);
        int iOZ7qYn165 = oZ7qYn(iOZ7qYn128 + uTIfLNK0(iOZ7qYn163, iOZ7qYn161, iOZ7qYn164) + this.zPJpxWz[1] + 1836072691, 15) + iOZ7qYn162;
        int iOZ7qYn166 = oZ7qYn(iOZ7qYn161, 10);
        int iOZ7qYn167 = oZ7qYn(iOZ7qYn162 + uTIfLNK0(iOZ7qYn165, iOZ7qYn163, iOZ7qYn166) + this.zPJpxWz[3] + 1836072691, 11) + iOZ7qYn164;
        int iOZ7qYn168 = oZ7qYn(iOZ7qYn163, 10);
        int iOZ7qYn169 = oZ7qYn(iOZ7qYn164 + uTIfLNK0(iOZ7qYn167, iOZ7qYn165, iOZ7qYn168) + this.zPJpxWz[7] + 1836072691, 8) + iOZ7qYn166;
        int iOZ7qYn170 = oZ7qYn(iOZ7qYn165, 10);
        int iOZ7qYn171 = oZ7qYn(iOZ7qYn166 + uTIfLNK0(iOZ7qYn169, iOZ7qYn167, iOZ7qYn170) + this.zPJpxWz[14] + 1836072691, 6) + iOZ7qYn168;
        int iOZ7qYn172 = oZ7qYn(iOZ7qYn167, 10);
        int iOZ7qYn173 = oZ7qYn(iOZ7qYn168 + uTIfLNK0(iOZ7qYn171, iOZ7qYn169, iOZ7qYn172) + this.zPJpxWz[6] + 1836072691, 6) + iOZ7qYn170;
        int iOZ7qYn174 = oZ7qYn(iOZ7qYn169, 10);
        int iOZ7qYn175 = oZ7qYn(iOZ7qYn170 + uTIfLNK0(iOZ7qYn173, iOZ7qYn171, iOZ7qYn174) + this.zPJpxWz[9] + 1836072691, 14) + iOZ7qYn172;
        int iOZ7qYn176 = oZ7qYn(iOZ7qYn171, 10);
        int iOZ7qYn177 = oZ7qYn(iOZ7qYn172 + uTIfLNK0(iOZ7qYn175, iOZ7qYn173, iOZ7qYn176) + this.zPJpxWz[11] + 1836072691, 12) + iOZ7qYn174;
        int iOZ7qYn178 = oZ7qYn(iOZ7qYn173, 10);
        int iOZ7qYn179 = oZ7qYn(iOZ7qYn174 + uTIfLNK0(iOZ7qYn177, iOZ7qYn175, iOZ7qYn178) + this.zPJpxWz[8] + 1836072691, 13) + iOZ7qYn176;
        int iOZ7qYn180 = oZ7qYn(iOZ7qYn175, 10);
        int iOZ7qYn181 = oZ7qYn(iOZ7qYn176 + uTIfLNK0(iOZ7qYn179, iOZ7qYn177, iOZ7qYn180) + this.zPJpxWz[12] + 1836072691, 5) + iOZ7qYn178;
        int iOZ7qYn182 = oZ7qYn(iOZ7qYn177, 10);
        int iOZ7qYn183 = oZ7qYn(iOZ7qYn178 + uTIfLNK0(iOZ7qYn181, iOZ7qYn179, iOZ7qYn182) + this.zPJpxWz[2] + 1836072691, 14) + iOZ7qYn180;
        int iOZ7qYn184 = oZ7qYn(iOZ7qYn179, 10);
        int iOZ7qYn185 = oZ7qYn(iOZ7qYn180 + uTIfLNK0(iOZ7qYn183, iOZ7qYn181, iOZ7qYn184) + this.zPJpxWz[10] + 1836072691, 13) + iOZ7qYn182;
        int iOZ7qYn186 = oZ7qYn(iOZ7qYn181, 10);
        int iOZ7qYn187 = oZ7qYn(iOZ7qYn182 + uTIfLNK0(iOZ7qYn185, iOZ7qYn183, iOZ7qYn186) + this.zPJpxWz[0] + 1836072691, 13) + iOZ7qYn184;
        int iOZ7qYn188 = oZ7qYn(iOZ7qYn183, 10);
        int iOZ7qYn189 = oZ7qYn(iOZ7qYn184 + uTIfLNK0(iOZ7qYn187, iOZ7qYn185, iOZ7qYn188) + this.zPJpxWz[4] + 1836072691, 7) + iOZ7qYn186;
        int iOZ7qYn190 = oZ7qYn(iOZ7qYn185, 10);
        int iOZ7qYn191 = oZ7qYn(iOZ7qYn186 + uTIfLNK0(iOZ7qYn189, iOZ7qYn187, iOZ7qYn190) + this.zPJpxWz[13] + 1836072691, 5) + iOZ7qYn188;
        int iOZ7qYn192 = oZ7qYn(iOZ7qYn187, 10);
        int iOZ7qYn193 = oZ7qYn(((iOZ7qYn156 + uYRSwDm(iOZ7qYn159, iOZ7qYn157, iOZ7qYn160)) + this.zPJpxWz[1]) - 1894007588, 11) + iOZ7qYn158;
        int iOZ7qYn194 = oZ7qYn(iOZ7qYn157, 10);
        int iOZ7qYn195 = oZ7qYn(((iOZ7qYn158 + uYRSwDm(iOZ7qYn193, iOZ7qYn159, iOZ7qYn194)) + this.zPJpxWz[9]) - 1894007588, 12) + iOZ7qYn160;
        int iOZ7qYn196 = oZ7qYn(iOZ7qYn159, 10);
        int iOZ7qYn197 = oZ7qYn(((iOZ7qYn160 + uYRSwDm(iOZ7qYn195, iOZ7qYn193, iOZ7qYn196)) + this.zPJpxWz[11]) - 1894007588, 14) + iOZ7qYn194;
        int iOZ7qYn198 = oZ7qYn(iOZ7qYn193, 10);
        int iOZ7qYn199 = oZ7qYn(((iOZ7qYn194 + uYRSwDm(iOZ7qYn197, iOZ7qYn195, iOZ7qYn198)) + this.zPJpxWz[10]) - 1894007588, 15) + iOZ7qYn196;
        int iOZ7qYn200 = oZ7qYn(iOZ7qYn195, 10);
        int iOZ7qYn201 = oZ7qYn(((iOZ7qYn196 + uYRSwDm(iOZ7qYn199, iOZ7qYn197, iOZ7qYn200)) + this.zPJpxWz[0]) - 1894007588, 14) + iOZ7qYn198;
        int iOZ7qYn202 = oZ7qYn(iOZ7qYn197, 10);
        int iOZ7qYn203 = oZ7qYn(((iOZ7qYn198 + uYRSwDm(iOZ7qYn201, iOZ7qYn199, iOZ7qYn202)) + this.zPJpxWz[8]) - 1894007588, 15) + iOZ7qYn200;
        int iOZ7qYn204 = oZ7qYn(iOZ7qYn199, 10);
        int iOZ7qYn205 = oZ7qYn(((iOZ7qYn200 + uYRSwDm(iOZ7qYn203, iOZ7qYn201, iOZ7qYn204)) + this.zPJpxWz[12]) - 1894007588, 9) + iOZ7qYn202;
        int iOZ7qYn206 = oZ7qYn(iOZ7qYn201, 10);
        int iOZ7qYn207 = oZ7qYn(((iOZ7qYn202 + uYRSwDm(iOZ7qYn205, iOZ7qYn203, iOZ7qYn206)) + this.zPJpxWz[4]) - 1894007588, 8) + iOZ7qYn204;
        int iOZ7qYn208 = oZ7qYn(iOZ7qYn203, 10);
        int iOZ7qYn209 = oZ7qYn(((iOZ7qYn204 + uYRSwDm(iOZ7qYn207, iOZ7qYn205, iOZ7qYn208)) + this.zPJpxWz[13]) - 1894007588, 9) + iOZ7qYn206;
        int iOZ7qYn210 = oZ7qYn(iOZ7qYn205, 10);
        int iOZ7qYn211 = oZ7qYn(((iOZ7qYn206 + uYRSwDm(iOZ7qYn209, iOZ7qYn207, iOZ7qYn210)) + this.zPJpxWz[3]) - 1894007588, 14) + iOZ7qYn208;
        int iOZ7qYn212 = oZ7qYn(iOZ7qYn207, 10);
        int iOZ7qYn213 = oZ7qYn(((iOZ7qYn208 + uYRSwDm(iOZ7qYn211, iOZ7qYn209, iOZ7qYn212)) + this.zPJpxWz[7]) - 1894007588, 5) + iOZ7qYn210;
        int iOZ7qYn214 = oZ7qYn(iOZ7qYn209, 10);
        int iOZ7qYn215 = oZ7qYn(((iOZ7qYn210 + uYRSwDm(iOZ7qYn213, iOZ7qYn211, iOZ7qYn214)) + this.zPJpxWz[15]) - 1894007588, 6) + iOZ7qYn212;
        int iOZ7qYn216 = oZ7qYn(iOZ7qYn211, 10);
        int iOZ7qYn217 = oZ7qYn(((iOZ7qYn212 + uYRSwDm(iOZ7qYn215, iOZ7qYn213, iOZ7qYn216)) + this.zPJpxWz[14]) - 1894007588, 8) + iOZ7qYn214;
        int iOZ7qYn218 = oZ7qYn(iOZ7qYn213, 10);
        int iOZ7qYn219 = oZ7qYn(((iOZ7qYn214 + uYRSwDm(iOZ7qYn217, iOZ7qYn215, iOZ7qYn218)) + this.zPJpxWz[5]) - 1894007588, 6) + iOZ7qYn216;
        int iOZ7qYn220 = oZ7qYn(iOZ7qYn215, 10);
        int iOZ7qYn221 = oZ7qYn(((iOZ7qYn216 + uYRSwDm(iOZ7qYn219, iOZ7qYn217, iOZ7qYn220)) + this.zPJpxWz[6]) - 1894007588, 5) + iOZ7qYn218;
        int iOZ7qYn222 = oZ7qYn(iOZ7qYn217, 10);
        int iOZ7qYn223 = oZ7qYn(((iOZ7qYn218 + uYRSwDm(iOZ7qYn221, iOZ7qYn219, iOZ7qYn222)) + this.zPJpxWz[2]) - 1894007588, 12) + iOZ7qYn220;
        int iOZ7qYn224 = oZ7qYn(iOZ7qYn219, 10);
        int iOZ7qYn225 = oZ7qYn(iOZ7qYn188 + q1ORKN(iOZ7qYn191, iOZ7qYn189, iOZ7qYn192) + this.zPJpxWz[8] + 2053994217, 15) + iOZ7qYn190;
        int iOZ7qYn226 = oZ7qYn(iOZ7qYn189, 10);
        int iOZ7qYn227 = oZ7qYn(iOZ7qYn190 + q1ORKN(iOZ7qYn225, iOZ7qYn191, iOZ7qYn226) + this.zPJpxWz[6] + 2053994217, 5) + iOZ7qYn192;
        int iOZ7qYn228 = oZ7qYn(iOZ7qYn191, 10);
        int iOZ7qYn229 = oZ7qYn(iOZ7qYn192 + q1ORKN(iOZ7qYn227, iOZ7qYn225, iOZ7qYn228) + this.zPJpxWz[4] + 2053994217, 8) + iOZ7qYn226;
        int iOZ7qYn230 = oZ7qYn(iOZ7qYn225, 10);
        int iOZ7qYn231 = oZ7qYn(iOZ7qYn226 + q1ORKN(iOZ7qYn229, iOZ7qYn227, iOZ7qYn230) + this.zPJpxWz[1] + 2053994217, 11) + iOZ7qYn228;
        int iOZ7qYn232 = oZ7qYn(iOZ7qYn227, 10);
        int iOZ7qYn233 = oZ7qYn(iOZ7qYn228 + q1ORKN(iOZ7qYn231, iOZ7qYn229, iOZ7qYn232) + this.zPJpxWz[3] + 2053994217, 14) + iOZ7qYn230;
        int iOZ7qYn234 = oZ7qYn(iOZ7qYn229, 10);
        int iOZ7qYn235 = oZ7qYn(iOZ7qYn230 + q1ORKN(iOZ7qYn233, iOZ7qYn231, iOZ7qYn234) + this.zPJpxWz[11] + 2053994217, 14) + iOZ7qYn232;
        int iOZ7qYn236 = oZ7qYn(iOZ7qYn231, 10);
        int iOZ7qYn237 = oZ7qYn(iOZ7qYn232 + q1ORKN(iOZ7qYn235, iOZ7qYn233, iOZ7qYn236) + this.zPJpxWz[15] + 2053994217, 6) + iOZ7qYn234;
        int iOZ7qYn238 = oZ7qYn(iOZ7qYn233, 10);
        int iOZ7qYn239 = oZ7qYn(iOZ7qYn234 + q1ORKN(iOZ7qYn237, iOZ7qYn235, iOZ7qYn238) + this.zPJpxWz[0] + 2053994217, 14) + iOZ7qYn236;
        int iOZ7qYn240 = oZ7qYn(iOZ7qYn235, 10);
        int iOZ7qYn241 = oZ7qYn(iOZ7qYn236 + q1ORKN(iOZ7qYn239, iOZ7qYn237, iOZ7qYn240) + this.zPJpxWz[5] + 2053994217, 6) + iOZ7qYn238;
        int iOZ7qYn242 = oZ7qYn(iOZ7qYn237, 10);
        int iOZ7qYn243 = oZ7qYn(iOZ7qYn238 + q1ORKN(iOZ7qYn241, iOZ7qYn239, iOZ7qYn242) + this.zPJpxWz[12] + 2053994217, 9) + iOZ7qYn240;
        int iOZ7qYn244 = oZ7qYn(iOZ7qYn239, 10);
        int iOZ7qYn245 = oZ7qYn(iOZ7qYn240 + q1ORKN(iOZ7qYn243, iOZ7qYn241, iOZ7qYn244) + this.zPJpxWz[2] + 2053994217, 12) + iOZ7qYn242;
        int iOZ7qYn246 = oZ7qYn(iOZ7qYn241, 10);
        int iOZ7qYn247 = oZ7qYn(iOZ7qYn242 + q1ORKN(iOZ7qYn245, iOZ7qYn243, iOZ7qYn246) + this.zPJpxWz[13] + 2053994217, 9) + iOZ7qYn244;
        int iOZ7qYn248 = oZ7qYn(iOZ7qYn243, 10);
        int iOZ7qYn249 = oZ7qYn(iOZ7qYn244 + q1ORKN(iOZ7qYn247, iOZ7qYn245, iOZ7qYn248) + this.zPJpxWz[9] + 2053994217, 12) + iOZ7qYn246;
        int iOZ7qYn250 = oZ7qYn(iOZ7qYn245, 10);
        int iOZ7qYn251 = oZ7qYn(iOZ7qYn246 + q1ORKN(iOZ7qYn249, iOZ7qYn247, iOZ7qYn250) + this.zPJpxWz[7] + 2053994217, 5) + iOZ7qYn248;
        int iOZ7qYn252 = oZ7qYn(iOZ7qYn247, 10);
        int iOZ7qYn253 = oZ7qYn(iOZ7qYn248 + q1ORKN(iOZ7qYn251, iOZ7qYn249, iOZ7qYn252) + this.zPJpxWz[10] + 2053994217, 15) + iOZ7qYn250;
        int iOZ7qYn254 = oZ7qYn(iOZ7qYn249, 10);
        int iOZ7qYn255 = oZ7qYn(iOZ7qYn250 + q1ORKN(iOZ7qYn253, iOZ7qYn251, iOZ7qYn254) + this.zPJpxWz[14] + 2053994217, 8) + iOZ7qYn252;
        int iOZ7qYn256 = oZ7qYn(iOZ7qYn251, 10);
        int iOZ7qYn257 = oZ7qYn(((iOZ7qYn220 + yxejkub(iOZ7qYn223, iOZ7qYn221, iOZ7qYn224)) + this.zPJpxWz[4]) - 1454113458, 9) + iOZ7qYn222;
        int iOZ7qYn258 = oZ7qYn(iOZ7qYn221, 10);
        int iOZ7qYn259 = oZ7qYn(((iOZ7qYn222 + yxejkub(iOZ7qYn257, iOZ7qYn223, iOZ7qYn258)) + this.zPJpxWz[0]) - 1454113458, 15) + iOZ7qYn224;
        int iOZ7qYn260 = oZ7qYn(iOZ7qYn223, 10);
        int iOZ7qYn261 = oZ7qYn(((iOZ7qYn224 + yxejkub(iOZ7qYn259, iOZ7qYn257, iOZ7qYn260)) + this.zPJpxWz[5]) - 1454113458, 5) + iOZ7qYn258;
        int iOZ7qYn262 = oZ7qYn(iOZ7qYn257, 10);
        int iOZ7qYn263 = oZ7qYn(((iOZ7qYn258 + yxejkub(iOZ7qYn261, iOZ7qYn259, iOZ7qYn262)) + this.zPJpxWz[9]) - 1454113458, 11) + iOZ7qYn260;
        int iOZ7qYn264 = oZ7qYn(iOZ7qYn259, 10);
        int iOZ7qYn265 = oZ7qYn(((iOZ7qYn260 + yxejkub(iOZ7qYn263, iOZ7qYn261, iOZ7qYn264)) + this.zPJpxWz[7]) - 1454113458, 6) + iOZ7qYn262;
        int iOZ7qYn266 = oZ7qYn(iOZ7qYn261, 10);
        int iOZ7qYn267 = oZ7qYn(((iOZ7qYn262 + yxejkub(iOZ7qYn265, iOZ7qYn263, iOZ7qYn266)) + this.zPJpxWz[12]) - 1454113458, 8) + iOZ7qYn264;
        int iOZ7qYn268 = oZ7qYn(iOZ7qYn263, 10);
        int iOZ7qYn269 = oZ7qYn(((iOZ7qYn264 + yxejkub(iOZ7qYn267, iOZ7qYn265, iOZ7qYn268)) + this.zPJpxWz[2]) - 1454113458, 13) + iOZ7qYn266;
        int iOZ7qYn270 = oZ7qYn(iOZ7qYn265, 10);
        int iOZ7qYn271 = oZ7qYn(((iOZ7qYn266 + yxejkub(iOZ7qYn269, iOZ7qYn267, iOZ7qYn270)) + this.zPJpxWz[10]) - 1454113458, 12) + iOZ7qYn268;
        int iOZ7qYn272 = oZ7qYn(iOZ7qYn267, 10);
        int iOZ7qYn273 = oZ7qYn(((iOZ7qYn268 + yxejkub(iOZ7qYn271, iOZ7qYn269, iOZ7qYn272)) + this.zPJpxWz[14]) - 1454113458, 5) + iOZ7qYn270;
        int iOZ7qYn274 = oZ7qYn(iOZ7qYn269, 10);
        int iOZ7qYn275 = oZ7qYn(((iOZ7qYn270 + yxejkub(iOZ7qYn273, iOZ7qYn271, iOZ7qYn274)) + this.zPJpxWz[1]) - 1454113458, 12) + iOZ7qYn272;
        int iOZ7qYn276 = oZ7qYn(iOZ7qYn271, 10);
        int iOZ7qYn277 = oZ7qYn(((iOZ7qYn272 + yxejkub(iOZ7qYn275, iOZ7qYn273, iOZ7qYn276)) + this.zPJpxWz[3]) - 1454113458, 13) + iOZ7qYn274;
        int iOZ7qYn278 = oZ7qYn(iOZ7qYn273, 10);
        int iOZ7qYn279 = oZ7qYn(((iOZ7qYn274 + yxejkub(iOZ7qYn277, iOZ7qYn275, iOZ7qYn278)) + this.zPJpxWz[8]) - 1454113458, 14) + iOZ7qYn276;
        int iOZ7qYn280 = oZ7qYn(iOZ7qYn275, 10);
        int iOZ7qYn281 = oZ7qYn(((iOZ7qYn276 + yxejkub(iOZ7qYn279, iOZ7qYn277, iOZ7qYn280)) + this.zPJpxWz[11]) - 1454113458, 11) + iOZ7qYn278;
        int iOZ7qYn282 = oZ7qYn(iOZ7qYn277, 10);
        int iOZ7qYn283 = oZ7qYn(((iOZ7qYn278 + yxejkub(iOZ7qYn281, iOZ7qYn279, iOZ7qYn282)) + this.zPJpxWz[6]) - 1454113458, 8) + iOZ7qYn280;
        int iOZ7qYn284 = oZ7qYn(iOZ7qYn279, 10);
        int iOZ7qYn285 = oZ7qYn(((iOZ7qYn280 + yxejkub(iOZ7qYn283, iOZ7qYn281, iOZ7qYn284)) + this.zPJpxWz[15]) - 1454113458, 5) + iOZ7qYn282;
        int iOZ7qYn286 = oZ7qYn(iOZ7qYn281, 10);
        int iOZ7qYn287 = oZ7qYn(((iOZ7qYn282 + yxejkub(iOZ7qYn285, iOZ7qYn283, iOZ7qYn286)) + this.zPJpxWz[13]) - 1454113458, 6) + iOZ7qYn284;
        int iOZ7qYn288 = oZ7qYn(iOZ7qYn283, 10);
        int iOZ7qYn289 = oZ7qYn(iOZ7qYn252 + qLLw0g(iOZ7qYn255, iOZ7qYn253, iOZ7qYn256) + this.zPJpxWz[12], 8) + iOZ7qYn254;
        int iOZ7qYn290 = oZ7qYn(iOZ7qYn253, 10);
        int iOZ7qYn291 = oZ7qYn(iOZ7qYn254 + qLLw0g(iOZ7qYn289, iOZ7qYn255, iOZ7qYn290) + this.zPJpxWz[15], 5) + iOZ7qYn256;
        int iOZ7qYn292 = oZ7qYn(iOZ7qYn255, 10);
        int iOZ7qYn293 = oZ7qYn(iOZ7qYn256 + qLLw0g(iOZ7qYn291, iOZ7qYn289, iOZ7qYn292) + this.zPJpxWz[10], 12) + iOZ7qYn290;
        int iOZ7qYn294 = oZ7qYn(iOZ7qYn289, 10);
        int iOZ7qYn295 = oZ7qYn(iOZ7qYn290 + qLLw0g(iOZ7qYn293, iOZ7qYn291, iOZ7qYn294) + this.zPJpxWz[4], 9) + iOZ7qYn292;
        int iOZ7qYn296 = oZ7qYn(iOZ7qYn291, 10);
        int iOZ7qYn297 = oZ7qYn(iOZ7qYn292 + qLLw0g(iOZ7qYn295, iOZ7qYn293, iOZ7qYn296) + this.zPJpxWz[1], 12) + iOZ7qYn294;
        int iOZ7qYn298 = oZ7qYn(iOZ7qYn293, 10);
        int iOZ7qYn299 = oZ7qYn(iOZ7qYn294 + qLLw0g(iOZ7qYn297, iOZ7qYn295, iOZ7qYn298) + this.zPJpxWz[5], 5) + iOZ7qYn296;
        int iOZ7qYn300 = oZ7qYn(iOZ7qYn295, 10);
        int iOZ7qYn301 = oZ7qYn(iOZ7qYn296 + qLLw0g(iOZ7qYn299, iOZ7qYn297, iOZ7qYn300) + this.zPJpxWz[8], 14) + iOZ7qYn298;
        int iOZ7qYn302 = oZ7qYn(iOZ7qYn297, 10);
        int iOZ7qYn303 = oZ7qYn(iOZ7qYn298 + qLLw0g(iOZ7qYn301, iOZ7qYn299, iOZ7qYn302) + this.zPJpxWz[7], 6) + iOZ7qYn300;
        int iOZ7qYn304 = oZ7qYn(iOZ7qYn299, 10);
        int iOZ7qYn305 = oZ7qYn(iOZ7qYn300 + qLLw0g(iOZ7qYn303, iOZ7qYn301, iOZ7qYn304) + this.zPJpxWz[6], 8) + iOZ7qYn302;
        int iOZ7qYn306 = oZ7qYn(iOZ7qYn301, 10);
        int iOZ7qYn307 = oZ7qYn(iOZ7qYn302 + qLLw0g(iOZ7qYn305, iOZ7qYn303, iOZ7qYn306) + this.zPJpxWz[2], 13) + iOZ7qYn304;
        int iOZ7qYn308 = oZ7qYn(iOZ7qYn303, 10);
        int iOZ7qYn309 = oZ7qYn(iOZ7qYn304 + qLLw0g(iOZ7qYn307, iOZ7qYn305, iOZ7qYn308) + this.zPJpxWz[13], 6) + iOZ7qYn306;
        int iOZ7qYn310 = oZ7qYn(iOZ7qYn305, 10);
        int iOZ7qYn311 = oZ7qYn(iOZ7qYn306 + qLLw0g(iOZ7qYn309, iOZ7qYn307, iOZ7qYn310) + this.zPJpxWz[14], 5) + iOZ7qYn308;
        int iOZ7qYn312 = oZ7qYn(iOZ7qYn307, 10);
        int iOZ7qYn313 = oZ7qYn(iOZ7qYn308 + qLLw0g(iOZ7qYn311, iOZ7qYn309, iOZ7qYn312) + this.zPJpxWz[0], 15) + iOZ7qYn310;
        int iOZ7qYn314 = oZ7qYn(iOZ7qYn309, 10);
        int iOZ7qYn315 = oZ7qYn(iOZ7qYn310 + qLLw0g(iOZ7qYn313, iOZ7qYn311, iOZ7qYn314) + this.zPJpxWz[3], 13) + iOZ7qYn312;
        int iOZ7qYn316 = oZ7qYn(iOZ7qYn311, 10);
        int iOZ7qYn317 = oZ7qYn(iOZ7qYn312 + qLLw0g(iOZ7qYn315, iOZ7qYn313, iOZ7qYn316) + this.zPJpxWz[9], 11) + iOZ7qYn314;
        int iOZ7qYn318 = oZ7qYn(iOZ7qYn313, 10);
        int iOZ7qYn319 = oZ7qYn(iOZ7qYn314 + qLLw0g(iOZ7qYn317, iOZ7qYn315, iOZ7qYn318) + this.zPJpxWz[11], 11) + iOZ7qYn316;
        int iOZ7qYn320 = oZ7qYn(iOZ7qYn315, 10) + iOZ7qYn285 + this.osx7Pl0E;
        this.osx7Pl0E = this.dUI84 + iOZ7qYn288 + iOZ7qYn318;
        this.dUI84 = this.oZ7qYn + iOZ7qYn286 + iOZ7qYn316;
        this.oZ7qYn = this.rjljd6i + iOZ7qYn284 + iOZ7qYn319;
        this.rjljd6i = this.ivfTYNl + iOZ7qYn287 + iOZ7qYn317;
        this.ivfTYNl = iOZ7qYn320;
        this.qLLw0g = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.zPJpxWz;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    @Override // Er.JQAVH
    public void osx7Pl0E(long j10) {
        if (this.qLLw0g > 14) {
            ivfTYNl();
        }
        int[] iArr = this.zPJpxWz;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // Er.JQAVH, org.bouncycastle.crypto.LksRT6
    public void reset() {
        super.reset();
        this.ivfTYNl = 1732584193;
        this.osx7Pl0E = -271733879;
        this.dUI84 = -1732584194;
        this.oZ7qYn = 271733878;
        this.rjljd6i = -1009589776;
        this.qLLw0g = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.zPJpxWz;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    public final void rjljd6i(Jg4Z0Io9 jg4Z0Io9) {
        super.eLbhX59K(jg4Z0Io9);
        this.ivfTYNl = jg4Z0Io9.ivfTYNl;
        this.osx7Pl0E = jg4Z0Io9.osx7Pl0E;
        this.dUI84 = jg4Z0Io9.dUI84;
        this.oZ7qYn = jg4Z0Io9.oZ7qYn;
        this.rjljd6i = jg4Z0Io9.rjljd6i;
        int[] iArr = jg4Z0Io9.zPJpxWz;
        System.arraycopy(iArr, 0, this.zPJpxWz, 0, iArr.length);
        this.qLLw0g = jg4Z0Io9.qLLw0g;
    }

    public final int yxejkub(int i10, int i11, int i12) {
        return i10 ^ (i11 | (~i12));
    }

    public org.bouncycastle.crypto.VVpVRy zPJpxWz() {
        return UjGBKKw.eszJ2B0a(this, 128, this.eszJ2B0a);
    }

    public Jg4Z0Io9(Jg4Z0Io9 jg4Z0Io9) {
        super(jg4Z0Io9);
        this.zPJpxWz = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(zPJpxWz());
        rjljd6i(jg4Z0Io9);
    }

    public Jg4Z0Io9(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.zPJpxWz = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(zPJpxWz());
        reset();
    }
}
