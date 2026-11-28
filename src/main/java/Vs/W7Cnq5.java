package Vs;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends N1vNRFSd {
    public final short[][][] bBHqyf;
    public final short[][][] cOkM2;
    public final short[][][] ca3iT;
    public final short[][][] dNE3s;
    public final short[][] fdmP9GD;
    public final short[][][] i2VlO;
    public final short[][] pz7TsV;
    public final byte[] sRtu3PUY;
    public final short[][] vskcqLTQ;
    public final short[][] xINpNt2d;
    public final short[][][] xnFvJEz;
    public byte[] ytgMq;
    public final byte[] zYD7SXW6;
    public final short[][][] zigsCJW;

    public W7Cnq5(XbU7b xbU7b, byte[] bArr) {
        super(true, xbU7b);
        if (xbU7b.rjljd6i() == JQAVH.COMPRESSED) {
            byte[] bArrC1pvtY = wt.MY3jR.c1pvtY(bArr, 0, xbU7b.aXYSYCVY());
            this.sRtu3PUY = bArrC1pvtY;
            byte[] bArrC1pvtY2 = wt.MY3jR.c1pvtY(bArr, xbU7b.aXYSYCVY(), xbU7b.aXYSYCVY() + xbU7b.eLbhX59K());
            this.zYD7SXW6 = bArrC1pvtY2;
            W7Cnq5 w7Cnq5ZDWsfFRp = new LNd998w(xbU7b, bArrC1pvtY, bArrC1pvtY2).zDWsfFRp();
            this.ytgMq = w7Cnq5ZDWsfFRp.ytgMq;
            this.xINpNt2d = w7Cnq5ZDWsfFRp.xINpNt2d;
            this.fdmP9GD = w7Cnq5ZDWsfFRp.fdmP9GD;
            this.vskcqLTQ = w7Cnq5ZDWsfFRp.vskcqLTQ;
            this.pz7TsV = w7Cnq5ZDWsfFRp.pz7TsV;
            this.dNE3s = w7Cnq5ZDWsfFRp.dNE3s;
            this.i2VlO = w7Cnq5ZDWsfFRp.i2VlO;
            this.zigsCJW = w7Cnq5ZDWsfFRp.zigsCJW;
            this.ca3iT = w7Cnq5ZDWsfFRp.ca3iT;
            this.bBHqyf = w7Cnq5ZDWsfFRp.bBHqyf;
            this.xnFvJEz = w7Cnq5ZDWsfFRp.xnFvJEz;
            this.cOkM2 = w7Cnq5ZDWsfFRp.cOkM2;
            return;
        }
        int iOZ7qYn = xbU7b.oZ7qYn();
        int iOsx7Pl0E = xbU7b.osx7Pl0E();
        int iDUI84 = xbU7b.dUI84();
        Class cls = Short.TYPE;
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) cls, iOsx7Pl0E, iDUI84);
        this.xINpNt2d = sArr;
        short[][] sArr2 = (short[][]) Array.newInstance((Class<?>) cls, iOZ7qYn, iOsx7Pl0E);
        this.fdmP9GD = sArr2;
        short[][] sArr3 = (short[][]) Array.newInstance((Class<?>) cls, iOZ7qYn, iDUI84);
        this.pz7TsV = sArr3;
        short[][] sArr4 = (short[][]) Array.newInstance((Class<?>) cls, iOsx7Pl0E, iDUI84);
        this.vskcqLTQ = sArr4;
        short[][][] sArr5 = (short[][][]) Array.newInstance((Class<?>) cls, iOsx7Pl0E, iOZ7qYn, iOZ7qYn);
        this.dNE3s = sArr5;
        short[][][] sArr6 = (short[][][]) Array.newInstance((Class<?>) cls, iOsx7Pl0E, iOZ7qYn, iOsx7Pl0E);
        this.i2VlO = sArr6;
        short[][][] sArr7 = (short[][][]) Array.newInstance((Class<?>) cls, iDUI84, iOZ7qYn, iOZ7qYn);
        this.zigsCJW = sArr7;
        short[][][] sArr8 = (short[][][]) Array.newInstance((Class<?>) cls, iDUI84, iOZ7qYn, iOsx7Pl0E);
        this.ca3iT = sArr8;
        short[][][] sArr9 = (short[][][]) Array.newInstance((Class<?>) cls, iDUI84, iOZ7qYn, iDUI84);
        this.bBHqyf = sArr9;
        short[][][] sArr10 = (short[][][]) Array.newInstance((Class<?>) cls, iDUI84, iOsx7Pl0E, iOsx7Pl0E);
        this.xnFvJEz = sArr10;
        short[][][] sArr11 = (short[][][]) Array.newInstance((Class<?>) cls, iDUI84, iOsx7Pl0E, iDUI84);
        this.cOkM2 = sArr11;
        this.sRtu3PUY = null;
        byte[] bArrC1pvtY3 = wt.MY3jR.c1pvtY(bArr, 0, xbU7b.eLbhX59K());
        this.zYD7SXW6 = bArrC1pvtY3;
        int length = bArrC1pvtY3.length;
        int iOZ7qYn2 = length + HicDZW.oZ7qYn(sArr, bArr, length);
        int iOZ7qYn3 = iOZ7qYn2 + HicDZW.oZ7qYn(sArr2, bArr, iOZ7qYn2);
        int iOZ7qYn4 = iOZ7qYn3 + HicDZW.oZ7qYn(sArr3, bArr, iOZ7qYn3);
        int iOZ7qYn5 = iOZ7qYn4 + HicDZW.oZ7qYn(sArr4, bArr, iOZ7qYn4);
        int iRjljd6i = iOZ7qYn5 + HicDZW.rjljd6i(sArr5, bArr, iOZ7qYn5, true);
        int iRjljd6i2 = iRjljd6i + HicDZW.rjljd6i(sArr6, bArr, iRjljd6i, false);
        int iRjljd6i3 = iRjljd6i2 + HicDZW.rjljd6i(sArr7, bArr, iRjljd6i2, true);
        int iRjljd6i4 = iRjljd6i3 + HicDZW.rjljd6i(sArr8, bArr, iRjljd6i3, false);
        int iRjljd6i5 = iRjljd6i4 + HicDZW.rjljd6i(sArr9, bArr, iRjljd6i4, false);
        int iRjljd6i6 = iRjljd6i5 + HicDZW.rjljd6i(sArr10, bArr, iRjljd6i5, true);
        this.ytgMq = wt.MY3jR.c1pvtY(bArr, iRjljd6i6 + HicDZW.rjljd6i(sArr11, bArr, iRjljd6i6, false), bArr.length);
    }

    public byte[] eLbhX59K() {
        return aXYSYCVY().rjljd6i() == JQAVH.COMPRESSED ? wt.MY3jR.mTWLV(this.sRtu3PUY, this.zYD7SXW6) : wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(wt.MY3jR.mTWLV(this.zYD7SXW6, HicDZW.ivfTYNl(this.xINpNt2d)), HicDZW.ivfTYNl(this.fdmP9GD)), HicDZW.ivfTYNl(this.pz7TsV)), HicDZW.ivfTYNl(this.vskcqLTQ)), HicDZW.osx7Pl0E(this.dNE3s, true)), HicDZW.osx7Pl0E(this.i2VlO, false)), HicDZW.osx7Pl0E(this.zigsCJW, true)), HicDZW.osx7Pl0E(this.ca3iT, false)), HicDZW.osx7Pl0E(this.bBHqyf, false)), HicDZW.osx7Pl0E(this.xnFvJEz, true)), HicDZW.osx7Pl0E(this.cOkM2, false));
    }

    public byte[] getEncoded() {
        return aXYSYCVY().rjljd6i() == JQAVH.COMPRESSED ? wt.MY3jR.mTWLV(this.sRtu3PUY, this.zYD7SXW6) : wt.MY3jR.mTWLV(eLbhX59K(), this.ytgMq);
    }

    public W7Cnq5(XbU7b xbU7b, byte[] bArr, short[][] sArr, short[][] sArr2, short[][] sArr3, short[][] sArr4, short[][][] sArr5, short[][][] sArr6, short[][][] sArr7, short[][][] sArr8, short[][][] sArr9, short[][][] sArr10, short[][][] sArr11, byte[] bArr2) {
        super(true, xbU7b);
        this.sRtu3PUY = null;
        this.ytgMq = bArr2;
        this.zYD7SXW6 = (byte[]) bArr.clone();
        this.xINpNt2d = HicDZW.eszJ2B0a(sArr);
        this.fdmP9GD = HicDZW.eszJ2B0a(sArr2);
        this.vskcqLTQ = HicDZW.eszJ2B0a(sArr3);
        this.pz7TsV = HicDZW.eszJ2B0a(sArr4);
        this.dNE3s = HicDZW.aXYSYCVY(sArr5);
        this.i2VlO = HicDZW.aXYSYCVY(sArr6);
        this.zigsCJW = HicDZW.aXYSYCVY(sArr7);
        this.ca3iT = HicDZW.aXYSYCVY(sArr8);
        this.bBHqyf = HicDZW.aXYSYCVY(sArr9);
        this.xnFvJEz = HicDZW.aXYSYCVY(sArr10);
        this.cOkM2 = HicDZW.aXYSYCVY(sArr11);
    }
}
