package p032at;

import wt.MY3jR;

/* JADX INFO: loaded from: classes5.dex */
public final class Lx1jI {
    public final GU39Hcg aXYSYCVY;
    public byte[] eLbhX59K;
    public final VVpVRy eszJ2B0a;
    public byte[] zDWsfFRp;

    public Lx1jI(VVpVRy vVpVRy) {
        if (vVpVRy == null) {
            throw new NullPointerException("params == null");
        }
        this.eszJ2B0a = vVpVRy;
        int iELbhX59K = vVpVRy.eLbhX59K();
        this.aXYSYCVY = new GU39Hcg(vVpVRy.aXYSYCVY(), iELbhX59K);
        this.eLbhX59K = new byte[iELbhX59K];
        this.zDWsfFRp = new byte[iELbhX59K];
    }

    public final byte[] aXYSYCVY(int i10) {
        if (i10 < 0 || i10 >= this.eszJ2B0a.eszJ2B0a()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.aXYSYCVY.eLbhX59K(this.eLbhX59K, IMpOqqn.rJCQt16(i10, 32));
    }

    public byte[] dUI84(byte[] bArr, JQAVH jqavh) {
        return this.aXYSYCVY.eLbhX59K(bArr, ((JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(jqavh.dUI84()).q1ORKN()).zDWsfFRp());
    }

    public GU39Hcg eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final byte[] eszJ2B0a(byte[] bArr, int i10, int i11, JQAVH jqavh) {
        int iELbhX59K = this.eszJ2B0a.eLbhX59K();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != iELbhX59K) {
            throw new IllegalArgumentException("startHash needs to be " + iELbhX59K + "bytes");
        }
        if (jqavh == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (jqavh.zDWsfFRp() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i12 = i10 + i11;
        if (i12 > this.eszJ2B0a.zDWsfFRp() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] bArrEszJ2B0a = eszJ2B0a(bArr, i10, i11 - 1, jqavh);
        JQAVH jqavh2 = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(jqavh.dUI84()).uYRSwDm(jqavh.ivfTYNl()).yxejkub(i12 - 1).osx7Pl0E(0)).q1ORKN();
        byte[] bArrELbhX59K = this.aXYSYCVY.eLbhX59K(this.zDWsfFRp, jqavh2.zDWsfFRp());
        byte[] bArrELbhX59K2 = this.aXYSYCVY.eLbhX59K(this.zDWsfFRp, ((JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh2.aXYSYCVY())).oZ7qYn(jqavh2.eLbhX59K())).mTWLV(jqavh2.dUI84()).uYRSwDm(jqavh2.ivfTYNl()).yxejkub(jqavh2.osx7Pl0E()).osx7Pl0E(1)).q1ORKN()).zDWsfFRp());
        byte[] bArr2 = new byte[iELbhX59K];
        for (int i13 = 0; i13 < iELbhX59K; i13++) {
            bArr2[i13] = (byte) (bArrEszJ2B0a[i13] ^ bArrELbhX59K2[i13]);
        }
        return this.aXYSYCVY.eszJ2B0a(bArrELbhX59K, bArr2);
    }

    public SFMiYa ivfTYNl(JQAVH jqavh) {
        if (jqavh == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.eszJ2B0a.eszJ2B0a()][];
        for (int i10 = 0; i10 < this.eszJ2B0a.eszJ2B0a(); i10++) {
            jqavh = (JQAVH) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) ((JQAVH.AAnYcst) new JQAVH.AAnYcst().dUI84(jqavh.aXYSYCVY())).oZ7qYn(jqavh.eLbhX59K())).mTWLV(jqavh.dUI84()).uYRSwDm(i10).yxejkub(jqavh.osx7Pl0E()).osx7Pl0E(jqavh.eszJ2B0a())).q1ORKN();
            bArr[i10] = eszJ2B0a(aXYSYCVY(i10), 0, this.eszJ2B0a.zDWsfFRp() - 1, jqavh);
        }
        return new SFMiYa(this.eszJ2B0a, bArr);
    }

    public void oZ7qYn(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.eszJ2B0a.eLbhX59K()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.eszJ2B0a.eLbhX59K()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.eLbhX59K = bArr;
        this.zDWsfFRp = bArr2;
    }

    public byte[] osx7Pl0E() {
        return MY3jR.oZ7qYn(this.zDWsfFRp);
    }

    public VVpVRy zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
