package Er;

/* JADX INFO: loaded from: classes5.dex */
public class JmXmcSi extends JQAVH {
    public int dUI84;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int[] rjljd6i;
    public int zPJpxWz;

    public JmXmcSi() {
        this(org.bouncycastle.crypto.SFMiYa.ANY);
    }

    @Override // wt.Lx1jI
    public wt.Lx1jI copy() {
        return new JmXmcSi(this);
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
        rJCQt16((JmXmcSi) lx1jI);
    }

    @Override // org.bouncycastle.crypto.LksRT6
    public String getAlgorithmName() {
        return "RIPEMD128";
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
        int iOZ7qYn = oZ7qYn(i10, i11, i12, i13, this.rjljd6i[0], 11);
        int iOZ7qYn2 = oZ7qYn(i13, iOZ7qYn, i11, i12, this.rjljd6i[1], 14);
        int iOZ7qYn3 = oZ7qYn(i12, iOZ7qYn2, iOZ7qYn, i11, this.rjljd6i[2], 15);
        int iOZ7qYn4 = oZ7qYn(i11, iOZ7qYn3, iOZ7qYn2, iOZ7qYn, this.rjljd6i[3], 12);
        int iOZ7qYn5 = oZ7qYn(iOZ7qYn, iOZ7qYn4, iOZ7qYn3, iOZ7qYn2, this.rjljd6i[4], 5);
        int iOZ7qYn6 = oZ7qYn(iOZ7qYn2, iOZ7qYn5, iOZ7qYn4, iOZ7qYn3, this.rjljd6i[5], 8);
        int iOZ7qYn7 = oZ7qYn(iOZ7qYn3, iOZ7qYn6, iOZ7qYn5, iOZ7qYn4, this.rjljd6i[6], 7);
        int iOZ7qYn8 = oZ7qYn(iOZ7qYn4, iOZ7qYn7, iOZ7qYn6, iOZ7qYn5, this.rjljd6i[7], 9);
        int iOZ7qYn9 = oZ7qYn(iOZ7qYn5, iOZ7qYn8, iOZ7qYn7, iOZ7qYn6, this.rjljd6i[8], 11);
        int iOZ7qYn10 = oZ7qYn(iOZ7qYn6, iOZ7qYn9, iOZ7qYn8, iOZ7qYn7, this.rjljd6i[9], 13);
        int iOZ7qYn11 = oZ7qYn(iOZ7qYn7, iOZ7qYn10, iOZ7qYn9, iOZ7qYn8, this.rjljd6i[10], 14);
        int iOZ7qYn12 = oZ7qYn(iOZ7qYn8, iOZ7qYn11, iOZ7qYn10, iOZ7qYn9, this.rjljd6i[11], 15);
        int iOZ7qYn13 = oZ7qYn(iOZ7qYn9, iOZ7qYn12, iOZ7qYn11, iOZ7qYn10, this.rjljd6i[12], 6);
        int iOZ7qYn14 = oZ7qYn(iOZ7qYn10, iOZ7qYn13, iOZ7qYn12, iOZ7qYn11, this.rjljd6i[13], 7);
        int iOZ7qYn15 = oZ7qYn(iOZ7qYn11, iOZ7qYn14, iOZ7qYn13, iOZ7qYn12, this.rjljd6i[14], 9);
        int iOZ7qYn16 = oZ7qYn(iOZ7qYn12, iOZ7qYn15, iOZ7qYn14, iOZ7qYn13, this.rjljd6i[15], 8);
        int iRjljd6i = rjljd6i(iOZ7qYn13, iOZ7qYn16, iOZ7qYn15, iOZ7qYn14, this.rjljd6i[7], 7);
        int iRjljd6i2 = rjljd6i(iOZ7qYn14, iRjljd6i, iOZ7qYn16, iOZ7qYn15, this.rjljd6i[4], 6);
        int iRjljd6i3 = rjljd6i(iOZ7qYn15, iRjljd6i2, iRjljd6i, iOZ7qYn16, this.rjljd6i[13], 8);
        int iRjljd6i4 = rjljd6i(iOZ7qYn16, iRjljd6i3, iRjljd6i2, iRjljd6i, this.rjljd6i[1], 13);
        int iRjljd6i5 = rjljd6i(iRjljd6i, iRjljd6i4, iRjljd6i3, iRjljd6i2, this.rjljd6i[10], 11);
        int iRjljd6i6 = rjljd6i(iRjljd6i2, iRjljd6i5, iRjljd6i4, iRjljd6i3, this.rjljd6i[6], 9);
        int iRjljd6i7 = rjljd6i(iRjljd6i3, iRjljd6i6, iRjljd6i5, iRjljd6i4, this.rjljd6i[15], 7);
        int iRjljd6i8 = rjljd6i(iRjljd6i4, iRjljd6i7, iRjljd6i6, iRjljd6i5, this.rjljd6i[3], 15);
        int iRjljd6i9 = rjljd6i(iRjljd6i5, iRjljd6i8, iRjljd6i7, iRjljd6i6, this.rjljd6i[12], 7);
        int iRjljd6i10 = rjljd6i(iRjljd6i6, iRjljd6i9, iRjljd6i8, iRjljd6i7, this.rjljd6i[0], 12);
        int iRjljd6i11 = rjljd6i(iRjljd6i7, iRjljd6i10, iRjljd6i9, iRjljd6i8, this.rjljd6i[9], 15);
        int iRjljd6i12 = rjljd6i(iRjljd6i8, iRjljd6i11, iRjljd6i10, iRjljd6i9, this.rjljd6i[5], 9);
        int iRjljd6i13 = rjljd6i(iRjljd6i9, iRjljd6i12, iRjljd6i11, iRjljd6i10, this.rjljd6i[2], 11);
        int iRjljd6i14 = rjljd6i(iRjljd6i10, iRjljd6i13, iRjljd6i12, iRjljd6i11, this.rjljd6i[14], 7);
        int iRjljd6i15 = rjljd6i(iRjljd6i11, iRjljd6i14, iRjljd6i13, iRjljd6i12, this.rjljd6i[11], 13);
        int iRjljd6i16 = rjljd6i(iRjljd6i12, iRjljd6i15, iRjljd6i14, iRjljd6i13, this.rjljd6i[8], 12);
        int iZPJpxWz = zPJpxWz(iRjljd6i13, iRjljd6i16, iRjljd6i15, iRjljd6i14, this.rjljd6i[3], 11);
        int iZPJpxWz2 = zPJpxWz(iRjljd6i14, iZPJpxWz, iRjljd6i16, iRjljd6i15, this.rjljd6i[10], 13);
        int iZPJpxWz3 = zPJpxWz(iRjljd6i15, iZPJpxWz2, iZPJpxWz, iRjljd6i16, this.rjljd6i[14], 6);
        int iZPJpxWz4 = zPJpxWz(iRjljd6i16, iZPJpxWz3, iZPJpxWz2, iZPJpxWz, this.rjljd6i[4], 7);
        int iZPJpxWz5 = zPJpxWz(iZPJpxWz, iZPJpxWz4, iZPJpxWz3, iZPJpxWz2, this.rjljd6i[9], 14);
        int iZPJpxWz6 = zPJpxWz(iZPJpxWz2, iZPJpxWz5, iZPJpxWz4, iZPJpxWz3, this.rjljd6i[15], 9);
        int iZPJpxWz7 = zPJpxWz(iZPJpxWz3, iZPJpxWz6, iZPJpxWz5, iZPJpxWz4, this.rjljd6i[8], 13);
        int iZPJpxWz8 = zPJpxWz(iZPJpxWz4, iZPJpxWz7, iZPJpxWz6, iZPJpxWz5, this.rjljd6i[1], 15);
        int iZPJpxWz9 = zPJpxWz(iZPJpxWz5, iZPJpxWz8, iZPJpxWz7, iZPJpxWz6, this.rjljd6i[2], 14);
        int iZPJpxWz10 = zPJpxWz(iZPJpxWz6, iZPJpxWz9, iZPJpxWz8, iZPJpxWz7, this.rjljd6i[7], 8);
        int iZPJpxWz11 = zPJpxWz(iZPJpxWz7, iZPJpxWz10, iZPJpxWz9, iZPJpxWz8, this.rjljd6i[0], 13);
        int iZPJpxWz12 = zPJpxWz(iZPJpxWz8, iZPJpxWz11, iZPJpxWz10, iZPJpxWz9, this.rjljd6i[6], 6);
        int iZPJpxWz13 = zPJpxWz(iZPJpxWz9, iZPJpxWz12, iZPJpxWz11, iZPJpxWz10, this.rjljd6i[13], 5);
        int iZPJpxWz14 = zPJpxWz(iZPJpxWz10, iZPJpxWz13, iZPJpxWz12, iZPJpxWz11, this.rjljd6i[11], 12);
        int iZPJpxWz15 = zPJpxWz(iZPJpxWz11, iZPJpxWz14, iZPJpxWz13, iZPJpxWz12, this.rjljd6i[5], 7);
        int iZPJpxWz16 = zPJpxWz(iZPJpxWz12, iZPJpxWz15, iZPJpxWz14, iZPJpxWz13, this.rjljd6i[12], 5);
        int iQLLw0g = qLLw0g(iZPJpxWz13, iZPJpxWz16, iZPJpxWz15, iZPJpxWz14, this.rjljd6i[1], 11);
        int iQLLw0g2 = qLLw0g(iZPJpxWz14, iQLLw0g, iZPJpxWz16, iZPJpxWz15, this.rjljd6i[9], 12);
        int iQLLw0g3 = qLLw0g(iZPJpxWz15, iQLLw0g2, iQLLw0g, iZPJpxWz16, this.rjljd6i[11], 14);
        int iQLLw0g4 = qLLw0g(iZPJpxWz16, iQLLw0g3, iQLLw0g2, iQLLw0g, this.rjljd6i[10], 15);
        int iQLLw0g5 = qLLw0g(iQLLw0g, iQLLw0g4, iQLLw0g3, iQLLw0g2, this.rjljd6i[0], 14);
        int iQLLw0g6 = qLLw0g(iQLLw0g2, iQLLw0g5, iQLLw0g4, iQLLw0g3, this.rjljd6i[8], 15);
        int iQLLw0g7 = qLLw0g(iQLLw0g3, iQLLw0g6, iQLLw0g5, iQLLw0g4, this.rjljd6i[12], 9);
        int iQLLw0g8 = qLLw0g(iQLLw0g4, iQLLw0g7, iQLLw0g6, iQLLw0g5, this.rjljd6i[4], 8);
        int iQLLw0g9 = qLLw0g(iQLLw0g5, iQLLw0g8, iQLLw0g7, iQLLw0g6, this.rjljd6i[13], 9);
        int iQLLw0g10 = qLLw0g(iQLLw0g6, iQLLw0g9, iQLLw0g8, iQLLw0g7, this.rjljd6i[3], 14);
        int iQLLw0g11 = qLLw0g(iQLLw0g7, iQLLw0g10, iQLLw0g9, iQLLw0g8, this.rjljd6i[7], 5);
        int iQLLw0g12 = qLLw0g(iQLLw0g8, iQLLw0g11, iQLLw0g10, iQLLw0g9, this.rjljd6i[15], 6);
        int iQLLw0g13 = qLLw0g(iQLLw0g9, iQLLw0g12, iQLLw0g11, iQLLw0g10, this.rjljd6i[14], 8);
        int iQLLw0g14 = qLLw0g(iQLLw0g10, iQLLw0g13, iQLLw0g12, iQLLw0g11, this.rjljd6i[5], 6);
        int iQLLw0g15 = qLLw0g(iQLLw0g11, iQLLw0g14, iQLLw0g13, iQLLw0g12, this.rjljd6i[6], 5);
        int iQLLw0g16 = qLLw0g(iQLLw0g12, iQLLw0g15, iQLLw0g14, iQLLw0g13, this.rjljd6i[2], 12);
        int iYxejkub = yxejkub(i10, i11, i12, i13, this.rjljd6i[5], 8);
        int iYxejkub2 = yxejkub(i13, iYxejkub, i11, i12, this.rjljd6i[14], 9);
        int iYxejkub3 = yxejkub(i12, iYxejkub2, iYxejkub, i11, this.rjljd6i[7], 9);
        int iYxejkub4 = yxejkub(i11, iYxejkub3, iYxejkub2, iYxejkub, this.rjljd6i[0], 11);
        int iYxejkub5 = yxejkub(iYxejkub, iYxejkub4, iYxejkub3, iYxejkub2, this.rjljd6i[9], 13);
        int iYxejkub6 = yxejkub(iYxejkub2, iYxejkub5, iYxejkub4, iYxejkub3, this.rjljd6i[2], 15);
        int iYxejkub7 = yxejkub(iYxejkub3, iYxejkub6, iYxejkub5, iYxejkub4, this.rjljd6i[11], 15);
        int iYxejkub8 = yxejkub(iYxejkub4, iYxejkub7, iYxejkub6, iYxejkub5, this.rjljd6i[4], 5);
        int iYxejkub9 = yxejkub(iYxejkub5, iYxejkub8, iYxejkub7, iYxejkub6, this.rjljd6i[13], 7);
        int iYxejkub10 = yxejkub(iYxejkub6, iYxejkub9, iYxejkub8, iYxejkub7, this.rjljd6i[6], 7);
        int iYxejkub11 = yxejkub(iYxejkub7, iYxejkub10, iYxejkub9, iYxejkub8, this.rjljd6i[15], 8);
        int iYxejkub12 = yxejkub(iYxejkub8, iYxejkub11, iYxejkub10, iYxejkub9, this.rjljd6i[8], 11);
        int iYxejkub13 = yxejkub(iYxejkub9, iYxejkub12, iYxejkub11, iYxejkub10, this.rjljd6i[1], 14);
        int iYxejkub14 = yxejkub(iYxejkub10, iYxejkub13, iYxejkub12, iYxejkub11, this.rjljd6i[10], 14);
        int iYxejkub15 = yxejkub(iYxejkub11, iYxejkub14, iYxejkub13, iYxejkub12, this.rjljd6i[3], 12);
        int iYxejkub16 = yxejkub(iYxejkub12, iYxejkub15, iYxejkub14, iYxejkub13, this.rjljd6i[12], 6);
        int iUYRSwDm = uYRSwDm(iYxejkub13, iYxejkub16, iYxejkub15, iYxejkub14, this.rjljd6i[6], 9);
        int iUYRSwDm2 = uYRSwDm(iYxejkub14, iUYRSwDm, iYxejkub16, iYxejkub15, this.rjljd6i[11], 13);
        int iUYRSwDm3 = uYRSwDm(iYxejkub15, iUYRSwDm2, iUYRSwDm, iYxejkub16, this.rjljd6i[3], 15);
        int iUYRSwDm4 = uYRSwDm(iYxejkub16, iUYRSwDm3, iUYRSwDm2, iUYRSwDm, this.rjljd6i[7], 7);
        int iUYRSwDm5 = uYRSwDm(iUYRSwDm, iUYRSwDm4, iUYRSwDm3, iUYRSwDm2, this.rjljd6i[0], 12);
        int iUYRSwDm6 = uYRSwDm(iUYRSwDm2, iUYRSwDm5, iUYRSwDm4, iUYRSwDm3, this.rjljd6i[13], 8);
        int iUYRSwDm7 = uYRSwDm(iUYRSwDm3, iUYRSwDm6, iUYRSwDm5, iUYRSwDm4, this.rjljd6i[5], 9);
        int iUYRSwDm8 = uYRSwDm(iUYRSwDm4, iUYRSwDm7, iUYRSwDm6, iUYRSwDm5, this.rjljd6i[10], 11);
        int iUYRSwDm9 = uYRSwDm(iUYRSwDm5, iUYRSwDm8, iUYRSwDm7, iUYRSwDm6, this.rjljd6i[14], 7);
        int iUYRSwDm10 = uYRSwDm(iUYRSwDm6, iUYRSwDm9, iUYRSwDm8, iUYRSwDm7, this.rjljd6i[15], 7);
        int iUYRSwDm11 = uYRSwDm(iUYRSwDm7, iUYRSwDm10, iUYRSwDm9, iUYRSwDm8, this.rjljd6i[8], 12);
        int iUYRSwDm12 = uYRSwDm(iUYRSwDm8, iUYRSwDm11, iUYRSwDm10, iUYRSwDm9, this.rjljd6i[12], 7);
        int iUYRSwDm13 = uYRSwDm(iUYRSwDm9, iUYRSwDm12, iUYRSwDm11, iUYRSwDm10, this.rjljd6i[4], 6);
        int iUYRSwDm14 = uYRSwDm(iUYRSwDm10, iUYRSwDm13, iUYRSwDm12, iUYRSwDm11, this.rjljd6i[9], 15);
        int iUYRSwDm15 = uYRSwDm(iUYRSwDm11, iUYRSwDm14, iUYRSwDm13, iUYRSwDm12, this.rjljd6i[1], 13);
        int iUYRSwDm16 = uYRSwDm(iUYRSwDm12, iUYRSwDm15, iUYRSwDm14, iUYRSwDm13, this.rjljd6i[2], 11);
        int iUTIfLNK0 = uTIfLNK0(iUYRSwDm13, iUYRSwDm16, iUYRSwDm15, iUYRSwDm14, this.rjljd6i[15], 9);
        int iUTIfLNK1 = uTIfLNK0(iUYRSwDm14, iUTIfLNK0, iUYRSwDm16, iUYRSwDm15, this.rjljd6i[5], 7);
        int iUTIfLNK2 = uTIfLNK0(iUYRSwDm15, iUTIfLNK1, iUTIfLNK0, iUYRSwDm16, this.rjljd6i[1], 15);
        int iUTIfLNK3 = uTIfLNK0(iUYRSwDm16, iUTIfLNK2, iUTIfLNK1, iUTIfLNK0, this.rjljd6i[3], 11);
        int iUTIfLNK4 = uTIfLNK0(iUTIfLNK0, iUTIfLNK3, iUTIfLNK2, iUTIfLNK1, this.rjljd6i[7], 8);
        int iUTIfLNK5 = uTIfLNK0(iUTIfLNK1, iUTIfLNK4, iUTIfLNK3, iUTIfLNK2, this.rjljd6i[14], 6);
        int iUTIfLNK6 = uTIfLNK0(iUTIfLNK2, iUTIfLNK5, iUTIfLNK4, iUTIfLNK3, this.rjljd6i[6], 6);
        int iUTIfLNK7 = uTIfLNK0(iUTIfLNK3, iUTIfLNK6, iUTIfLNK5, iUTIfLNK4, this.rjljd6i[9], 14);
        int iUTIfLNK8 = uTIfLNK0(iUTIfLNK4, iUTIfLNK7, iUTIfLNK6, iUTIfLNK5, this.rjljd6i[11], 12);
        int iUTIfLNK9 = uTIfLNK0(iUTIfLNK5, iUTIfLNK8, iUTIfLNK7, iUTIfLNK6, this.rjljd6i[8], 13);
        int iUTIfLNK10 = uTIfLNK0(iUTIfLNK6, iUTIfLNK9, iUTIfLNK8, iUTIfLNK7, this.rjljd6i[12], 5);
        int iUTIfLNK11 = uTIfLNK0(iUTIfLNK7, iUTIfLNK10, iUTIfLNK9, iUTIfLNK8, this.rjljd6i[2], 14);
        int iUTIfLNK12 = uTIfLNK0(iUTIfLNK8, iUTIfLNK11, iUTIfLNK10, iUTIfLNK9, this.rjljd6i[10], 13);
        int iUTIfLNK13 = uTIfLNK0(iUTIfLNK9, iUTIfLNK12, iUTIfLNK11, iUTIfLNK10, this.rjljd6i[0], 13);
        int iUTIfLNK14 = uTIfLNK0(iUTIfLNK10, iUTIfLNK13, iUTIfLNK12, iUTIfLNK11, this.rjljd6i[4], 7);
        int iUTIfLNK15 = uTIfLNK0(iUTIfLNK11, iUTIfLNK14, iUTIfLNK13, iUTIfLNK12, this.rjljd6i[13], 5);
        int iQ1ORKN = q1ORKN(iUTIfLNK12, iUTIfLNK15, iUTIfLNK14, iUTIfLNK13, this.rjljd6i[8], 15);
        int iQ1ORKN2 = q1ORKN(iUTIfLNK13, iQ1ORKN, iUTIfLNK15, iUTIfLNK14, this.rjljd6i[6], 5);
        int iQ1ORKN3 = q1ORKN(iUTIfLNK14, iQ1ORKN2, iQ1ORKN, iUTIfLNK15, this.rjljd6i[4], 8);
        int iQ1ORKN4 = q1ORKN(iUTIfLNK15, iQ1ORKN3, iQ1ORKN2, iQ1ORKN, this.rjljd6i[1], 11);
        int iQ1ORKN5 = q1ORKN(iQ1ORKN, iQ1ORKN4, iQ1ORKN3, iQ1ORKN2, this.rjljd6i[3], 14);
        int iQ1ORKN6 = q1ORKN(iQ1ORKN2, iQ1ORKN5, iQ1ORKN4, iQ1ORKN3, this.rjljd6i[11], 14);
        int iQ1ORKN7 = q1ORKN(iQ1ORKN3, iQ1ORKN6, iQ1ORKN5, iQ1ORKN4, this.rjljd6i[15], 6);
        int iQ1ORKN8 = q1ORKN(iQ1ORKN4, iQ1ORKN7, iQ1ORKN6, iQ1ORKN5, this.rjljd6i[0], 14);
        int iQ1ORKN9 = q1ORKN(iQ1ORKN5, iQ1ORKN8, iQ1ORKN7, iQ1ORKN6, this.rjljd6i[5], 6);
        int iQ1ORKN10 = q1ORKN(iQ1ORKN6, iQ1ORKN9, iQ1ORKN8, iQ1ORKN7, this.rjljd6i[12], 9);
        int iQ1ORKN11 = q1ORKN(iQ1ORKN7, iQ1ORKN10, iQ1ORKN9, iQ1ORKN8, this.rjljd6i[2], 12);
        int iQ1ORKN12 = q1ORKN(iQ1ORKN8, iQ1ORKN11, iQ1ORKN10, iQ1ORKN9, this.rjljd6i[13], 9);
        int iQ1ORKN13 = q1ORKN(iQ1ORKN9, iQ1ORKN12, iQ1ORKN11, iQ1ORKN10, this.rjljd6i[9], 12);
        int iQ1ORKN14 = q1ORKN(iQ1ORKN10, iQ1ORKN13, iQ1ORKN12, iQ1ORKN11, this.rjljd6i[7], 5);
        int iQ1ORKN15 = q1ORKN(iQ1ORKN11, iQ1ORKN14, iQ1ORKN13, iQ1ORKN12, this.rjljd6i[10], 15);
        int iQ1ORKN16 = q1ORKN(iQ1ORKN12, iQ1ORKN15, iQ1ORKN14, iQ1ORKN13, this.rjljd6i[14], 8);
        int i14 = iQ1ORKN14 + iQLLw0g15 + this.osx7Pl0E;
        this.osx7Pl0E = this.dUI84 + iQLLw0g14 + iQ1ORKN13;
        this.dUI84 = this.oZ7qYn + iQLLw0g13 + iQ1ORKN16;
        this.oZ7qYn = this.ivfTYNl + iQLLw0g16 + iQ1ORKN15;
        this.ivfTYNl = i14;
        this.zPJpxWz = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.rjljd6i;
            if (i15 == iArr.length) {
                return;
            }
            iArr[i15] = 0;
            i15++;
        }
    }

    public final int jAM6dcNA(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    public final int mTWLV(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public final int n84TFkA9(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    public final int oZ7qYn(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + jAM6dcNA(i11, i12, i13) + i14, i15);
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

    public final int oyaOvpOs(int i10, int i11, int i12) {
        return (i10 | (~i11)) ^ i12;
    }

    public final int q1ORKN(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + jAM6dcNA(i11, i12, i13) + i14, i15);
    }

    public final int qLLw0g(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(((i10 + n84TFkA9(i11, i12, i13)) + i14) - 1894007588, i15);
    }

    public final void rJCQt16(JmXmcSi jmXmcSi) {
        super.eLbhX59K(jmXmcSi);
        this.ivfTYNl = jmXmcSi.ivfTYNl;
        this.osx7Pl0E = jmXmcSi.osx7Pl0E;
        this.dUI84 = jmXmcSi.dUI84;
        this.oZ7qYn = jmXmcSi.oZ7qYn;
        int[] iArr = jmXmcSi.rjljd6i;
        System.arraycopy(iArr, 0, this.rjljd6i, 0, iArr.length);
        this.zPJpxWz = jmXmcSi.zPJpxWz;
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

    public final int rjljd6i(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + rtsRj(i11, i12, i13) + i14 + 1518500249, i15);
    }

    public final int rtsRj(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public final int uTIfLNK0(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + rtsRj(i11, i12, i13) + i14 + 1836072691, i15);
    }

    public final int uYRSwDm(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + oyaOvpOs(i11, i12, i13) + i14 + 1548603684, i15);
    }

    public final int yxejkub(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + n84TFkA9(i11, i12, i13) + i14 + 1352829926, i15);
    }

    public final int zPJpxWz(int i10, int i11, int i12, int i13, int i14, int i15) {
        return mTWLV(i10 + oyaOvpOs(i11, i12, i13) + i14 + 1859775393, i15);
    }

    public JmXmcSi(JmXmcSi jmXmcSi) {
        super(jmXmcSi.eszJ2B0a);
        this.rjljd6i = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 128, this.eszJ2B0a));
        rJCQt16(jmXmcSi);
    }

    public JmXmcSi(org.bouncycastle.crypto.SFMiYa sFMiYa) {
        super(sFMiYa);
        this.rjljd6i = new int[16];
        org.bouncycastle.crypto.Gyx10a.eszJ2B0a(UjGBKKw.eszJ2B0a(this, 128, sFMiYa));
        reset();
    }
}
