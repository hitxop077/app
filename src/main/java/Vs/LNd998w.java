package Vs;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w {
    public JQAVH aXYSYCVY;
    public short[][][] bsO5Vo;
    public short[][][] c1pvtY;
    public int dUI84;
    public short[][][] eImdmIyv;
    public XbU7b eLbhX59K;
    public short[][][] eTQUrp;
    public int ivfTYNl;
    public short[][][] jAM6dcNA;
    public short[][][] mK94T;
    public short[][][] mTWLV;
    public short[][][] n84TFkA9;
    public short[][][] nyeBEo;
    public byte[] oZ7qYn;
    public int osx7Pl0E;
    public short[][][] oyaOvpOs;
    public short[][] q1ORKN;
    public short[][] qLLw0g;
    public short[][][] rJCQt16;
    public byte[] rjljd6i;
    public short[][][] rtsRj;
    public short[][][] sMxPLer;
    public short[][] uTIfLNK0;
    public short[][] uYRSwDm;
    public short[][][] yxejkub;
    public short[][] zPJpxWz;
    public MY3jR zDWsfFRp = new MY3jR();
    public SecureRandom eszJ2B0a = null;

    public LNd998w(XbU7b xbU7b, byte[] bArr, byte[] bArr2) {
        this.eLbhX59K = xbU7b;
        this.aXYSYCVY = xbU7b.rjljd6i();
        this.rjljd6i = bArr;
        this.oZ7qYn = bArr2;
        this.ivfTYNl = this.eLbhX59K.oZ7qYn();
        this.osx7Pl0E = this.eLbhX59K.osx7Pl0E();
        this.dUI84 = this.eLbhX59K.dUI84();
    }

    public final void aXYSYCVY() {
        this.uYRSwDm = this.zDWsfFRp.eszJ2B0a(this.zDWsfFRp.eLbhX59K(this.qLLw0g, this.uTIfLNK0), this.q1ORKN);
    }

    public final void eLbhX59K() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.oZ7qYn, this.eLbhX59K.eszJ2B0a());
        RFQ3AA8 rfq3aa9 = new RFQ3AA8(this.rjljd6i, this.eLbhX59K.eszJ2B0a());
        osx7Pl0E(rfq3aa8);
        aXYSYCVY();
        ivfTYNl(rfq3aa9);
        this.bsO5Vo = this.zDWsfFRp.zDWsfFRp(this.zPJpxWz, this.c1pvtY, this.bsO5Vo);
        this.sMxPLer = this.zDWsfFRp.zDWsfFRp(this.zPJpxWz, this.eImdmIyv, this.sMxPLer);
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        this.yxejkub = HicDZW.aXYSYCVY(this.bsO5Vo);
        this.mTWLV = new short[this.osx7Pl0E][][];
        for (int i10 = 0; i10 < this.osx7Pl0E; i10++) {
            this.mTWLV[i10] = this.zDWsfFRp.aXYSYCVY(this.bsO5Vo[i10]);
            short[][][] sArr = this.mTWLV;
            sArr[i10] = this.zDWsfFRp.eLbhX59K(sArr[i10], this.qLLw0g);
            short[][][] sArr2 = this.mTWLV;
            sArr2[i10] = this.zDWsfFRp.eszJ2B0a(sArr2[i10], this.sMxPLer[i10]);
        }
        int i11 = this.dUI84;
        this.jAM6dcNA = new short[i11][][];
        this.rtsRj = new short[i11][][];
        this.oyaOvpOs = new short[i11][][];
        this.n84TFkA9 = new short[i11][][];
        this.rJCQt16 = HicDZW.aXYSYCVY(this.c1pvtY);
        for (int i12 = 0; i12 < this.dUI84; i12++) {
            short[][] sArrAXYSYCVY = this.zDWsfFRp.aXYSYCVY(this.c1pvtY[i12]);
            this.jAM6dcNA[i12] = this.zDWsfFRp.eLbhX59K(sArrAXYSYCVY, this.qLLw0g);
            short[][][] sArr3 = this.jAM6dcNA;
            sArr3[i12] = this.zDWsfFRp.eszJ2B0a(sArr3[i12], this.eImdmIyv[i12]);
            this.rtsRj[i12] = this.zDWsfFRp.eLbhX59K(sArrAXYSYCVY, this.uYRSwDm);
            short[][] sArrELbhX59K = this.zDWsfFRp.eLbhX59K(this.eImdmIyv[i12], this.uTIfLNK0);
            short[][][] sArr4 = this.rtsRj;
            sArr4[i12] = this.zDWsfFRp.eszJ2B0a(sArr4[i12], sArrELbhX59K);
            short[][][] sArr5 = this.rtsRj;
            sArr5[i12] = this.zDWsfFRp.eszJ2B0a(sArr5[i12], this.mK94T[i12]);
            short[][] sArrEszJ2B0a = this.zDWsfFRp.eszJ2B0a(this.zDWsfFRp.eLbhX59K(this.c1pvtY[i12], this.qLLw0g), this.eImdmIyv[i12]);
            short[][] sArrOsx7Pl0E = this.zDWsfFRp.osx7Pl0E(this.qLLw0g);
            this.oyaOvpOs[i12] = this.zDWsfFRp.eLbhX59K(sArrOsx7Pl0E, sArrEszJ2B0a);
            short[][][] sArr6 = this.oyaOvpOs;
            sArr6[i12] = this.zDWsfFRp.eszJ2B0a(sArr6[i12], this.eTQUrp[i12]);
            short[][][] sArr7 = this.oyaOvpOs;
            sArr7[i12] = this.zDWsfFRp.ivfTYNl(sArr7[i12]);
            this.n84TFkA9[i12] = this.zDWsfFRp.eLbhX59K(sArrOsx7Pl0E, this.rtsRj[i12]);
            MY3jR mY3jR = this.zDWsfFRp;
            short[][] sArrELbhX59K2 = mY3jR.eLbhX59K(mY3jR.osx7Pl0E(this.eImdmIyv[i12]), this.uYRSwDm);
            short[][][] sArr8 = this.n84TFkA9;
            sArr8[i12] = this.zDWsfFRp.eszJ2B0a(sArr8[i12], sArrELbhX59K2);
            short[][] sArrELbhX59K3 = this.zDWsfFRp.eLbhX59K(this.zDWsfFRp.aXYSYCVY(this.eTQUrp[i12]), this.uTIfLNK0);
            short[][][] sArr9 = this.n84TFkA9;
            sArr9[i12] = this.zDWsfFRp.eszJ2B0a(sArr9[i12], sArrELbhX59K3);
            short[][][] sArr10 = this.n84TFkA9;
            sArr10[i12] = this.zDWsfFRp.eszJ2B0a(sArr10[i12], this.nyeBEo[i12]);
        }
    }

    public final void ivfTYNl(SecureRandom secureRandom) {
        int i10 = this.osx7Pl0E;
        int i11 = this.ivfTYNl;
        this.bsO5Vo = HicDZW.eLbhX59K(secureRandom, i10, i11, i11, true);
        int i12 = this.osx7Pl0E;
        this.sMxPLer = HicDZW.eLbhX59K(secureRandom, i12, this.ivfTYNl, i12, false);
        int i13 = this.dUI84;
        int i14 = this.ivfTYNl;
        this.c1pvtY = HicDZW.eLbhX59K(secureRandom, i13, i14, i14, true);
        this.eImdmIyv = HicDZW.eLbhX59K(secureRandom, this.dUI84, this.ivfTYNl, this.osx7Pl0E, false);
        int i15 = this.dUI84;
        this.mK94T = HicDZW.eLbhX59K(secureRandom, i15, this.ivfTYNl, i15, false);
        int i16 = this.dUI84;
        int i17 = this.osx7Pl0E;
        this.eTQUrp = HicDZW.eLbhX59K(secureRandom, i16, i17, i17, true);
        int i18 = this.dUI84;
        this.nyeBEo = HicDZW.eLbhX59K(secureRandom, i18, this.osx7Pl0E, i18, false);
    }

    public final void osx7Pl0E(SecureRandom secureRandom) {
        this.zPJpxWz = HicDZW.zDWsfFRp(secureRandom, this.osx7Pl0E, this.dUI84);
        this.qLLw0g = HicDZW.zDWsfFRp(secureRandom, this.ivfTYNl, this.osx7Pl0E);
        this.q1ORKN = HicDZW.zDWsfFRp(secureRandom, this.ivfTYNl, this.dUI84);
        this.uTIfLNK0 = HicDZW.zDWsfFRp(secureRandom, this.osx7Pl0E, this.dUI84);
    }

    public W7Cnq5 zDWsfFRp() {
        this.oZ7qYn = wt.MY3jR.oZ7qYn(this.oZ7qYn);
        this.rjljd6i = wt.MY3jR.oZ7qYn(this.rjljd6i);
        eLbhX59K();
        return new W7Cnq5(this.eLbhX59K, this.oZ7qYn, this.zPJpxWz, this.qLLw0g, this.uTIfLNK0, this.uYRSwDm, this.yxejkub, this.mTWLV, this.rJCQt16, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, this.n84TFkA9, null);
    }
}
