package Ps;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst {
    public int aXYSYCVY;
    public int bsO5Vo;
    public int c1pvtY;
    public int dUI84;
    public int eImdmIyv;
    public int eLbhX59K;
    public int eszJ2B0a;
    public long fk0tr;
    public int ivfTYNl;
    public int jAM6dcNA;
    public int[] jdF33N;
    public int n84TFkA9;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int oyaOvpOs;
    public int q1ORKN;
    public int qLLw0g;
    public int rJCQt16;
    public int rjljd6i;
    public int rtsRj;
    public int sMxPLer;
    public MY3jR z3luKc;
    public int zDWsfFRp;
    public int zPJpxWz;
    public int uTIfLNK0 = 40;
    public byte uYRSwDm = 3;
    public byte yxejkub = 4;
    public byte mTWLV = 5;
    public int mK94T = 5;
    public int eTQUrp = 4;
    public int nyeBEo = 16;
    public int wtGiK9b = 2;
    public int gA0EO = 64;

    public AAnYcst(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int[] iArr) {
        this.eszJ2B0a = i10;
        this.zDWsfFRp = i13;
        this.ivfTYNl = i15;
        this.osx7Pl0E = i16;
        this.dUI84 = i17;
        this.oZ7qYn = i18;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        int i21 = i11 * i12;
        this.jAM6dcNA = i21;
        this.jdF33N = iArr;
        this.rjljd6i = i14;
        this.zPJpxWz = i19;
        this.qLLw0g = i20;
        this.q1ORKN = (int) Math.ceil(i12 / 128);
        this.rJCQt16 = W7Cnq5.aXYSYCVY(i10);
        this.oyaOvpOs = i13;
        this.rtsRj = W7Cnq5.eszJ2B0a(i10);
        this.n84TFkA9 = W7Cnq5.aXYSYCVY(i13);
        this.bsO5Vo = W7Cnq5.aXYSYCVY(i11);
        this.sMxPLer = W7Cnq5.eszJ2B0a(i21);
        this.c1pvtY = W7Cnq5.aXYSYCVY(i21);
        this.eImdmIyv = W7Cnq5.aXYSYCVY(i11);
        long j10 = (1 << ((int) (((long) i10) % 64))) - 1;
        this.fk0tr = j10;
        this.z3luKc = new MY3jR(this.rtsRj, i10, j10);
    }
}
