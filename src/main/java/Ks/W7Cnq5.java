package Ks;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends N1vNRFSd {
    public final byte[] gmzPK;

    public W7Cnq5(XbU7b xbU7b, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, xbU7b);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.gmzPK = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    public byte[] dUI84() {
        byte[] bArr = this.gmzPK;
        return wt.MY3jR.c1pvtY(bArr, bArr.length - 32, bArr.length);
    }

    public byte[] eLbhX59K() {
        return wt.MY3jR.c1pvtY(this.gmzPK, (aXYSYCVY().eLbhX59K() * 2) + 40, this.gmzPK.length - 32);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.oZ7qYn(this.gmzPK);
    }

    public byte[] ivfTYNl() {
        return wt.MY3jR.c1pvtY(this.gmzPK, 0, 32);
    }

    public byte[] oZ7qYn() {
        LNd998w lNd998wEszJ2B0a = aXYSYCVY().eszJ2B0a();
        byte[] bArr = new byte[lNd998wEszJ2B0a.zDWsfFRp()];
        lNd998wEszJ2B0a.eLbhX59K(this.gmzPK);
        return bArr;
    }

    public byte[] osx7Pl0E() {
        return wt.MY3jR.c1pvtY(this.gmzPK, 40, (aXYSYCVY().eLbhX59K() * 2) + 40);
    }

    public byte[] zDWsfFRp() {
        return wt.MY3jR.c1pvtY(this.gmzPK, 32, 40);
    }
}
