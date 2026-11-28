package Kr;

import Or.Db8eU7XV;
import org.bouncycastle.crypto.CWlPQz9u;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends CWlPQz9u implements GU39Hcg {
    public byte[] aXYSYCVY;
    public org.bouncycastle.crypto.N1vNRFSd dUI84;
    public byte[] eLbhX59K;
    public byte[] ivfTYNl;
    public boolean oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public byte[] zDWsfFRp;

    public W7Cnq5(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        super(n1vNRFSd);
        this.dUI84 = null;
        if (i10 > n1vNRFSd.eszJ2B0a() * 8 || i10 < 8 || i10 % 8 != 0) {
            throw new IllegalArgumentException("CFB" + i10 + " not supported");
        }
        this.dUI84 = n1vNRFSd;
        this.osx7Pl0E = i10 / 8;
        this.aXYSYCVY = new byte[n1vNRFSd.eszJ2B0a()];
        this.eLbhX59K = new byte[n1vNRFSd.eszJ2B0a()];
        this.zDWsfFRp = new byte[n1vNRFSd.eszJ2B0a()];
        this.ivfTYNl = new byte[this.osx7Pl0E];
    }

    public static GU39Hcg qLLw0g(org.bouncycastle.crypto.N1vNRFSd n1vNRFSd, int i10) {
        return new W7Cnq5(n1vNRFSd, i10);
    }

    public final byte dUI84(byte b10) {
        if (this.rjljd6i == 0) {
            this.dUI84.eLbhX59K(this.eLbhX59K, 0, this.zDWsfFRp, 0);
        }
        byte[] bArr = this.ivfTYNl;
        int i10 = this.rjljd6i;
        bArr[i10] = b10;
        byte[] bArr2 = this.zDWsfFRp;
        int i11 = i10 + 1;
        this.rjljd6i = i11;
        byte b11 = (byte) (b10 ^ bArr2[i10]);
        int i12 = this.osx7Pl0E;
        if (i11 == i12) {
            this.rjljd6i = 0;
            byte[] bArr3 = this.eLbhX59K;
            System.arraycopy(bArr3, i12, bArr3, 0, bArr3.length - i12);
            byte[] bArr4 = this.ivfTYNl;
            byte[] bArr5 = this.eLbhX59K;
            int length = bArr5.length;
            int i13 = this.osx7Pl0E;
            System.arraycopy(bArr4, 0, bArr5, length - i13, i13);
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eLbhX59K(byte[] bArr, int i10, byte[] bArr2, int i11) {
        processBytes(bArr, i10, this.osx7Pl0E, bArr2, i11);
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public int eszJ2B0a() {
        return this.osx7Pl0E;
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public String getAlgorithmName() {
        return this.dUI84.getAlgorithmName() + "/CFB" + (this.osx7Pl0E * 8);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void init(boolean z10, org.bouncycastle.crypto.JQAVH jqavh) {
        org.bouncycastle.crypto.N1vNRFSd n1vNRFSd;
        this.oZ7qYn = z10;
        if (jqavh instanceof Db8eU7XV) {
            Db8eU7XV db8eU7XV = (Db8eU7XV) jqavh;
            byte[] bArrEszJ2B0a = db8eU7XV.eszJ2B0a();
            int length = bArrEszJ2B0a.length;
            byte[] bArr = this.aXYSYCVY;
            if (length < bArr.length) {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, bArr.length - bArrEszJ2B0a.length, bArrEszJ2B0a.length);
                int i10 = 0;
                while (true) {
                    byte[] bArr2 = this.aXYSYCVY;
                    if (i10 >= bArr2.length - bArrEszJ2B0a.length) {
                        break;
                    }
                    bArr2[i10] = 0;
                    i10++;
                }
            } else {
                System.arraycopy(bArrEszJ2B0a, 0, bArr, 0, bArr.length);
            }
            reset();
            if (db8eU7XV.aXYSYCVY() == null) {
                return;
            }
            n1vNRFSd = this.dUI84;
            jqavh = db8eU7XV.aXYSYCVY();
        } else {
            reset();
            if (jqavh == null) {
                return;
            } else {
                n1vNRFSd = this.dUI84;
            }
        }
        n1vNRFSd.init(true, jqavh);
    }

    public final byte oZ7qYn(byte b10) {
        if (this.rjljd6i == 0) {
            this.dUI84.eLbhX59K(this.eLbhX59K, 0, this.zDWsfFRp, 0);
        }
        byte[] bArr = this.zDWsfFRp;
        int i10 = this.rjljd6i;
        byte b11 = (byte) (b10 ^ bArr[i10]);
        byte[] bArr2 = this.ivfTYNl;
        int i11 = i10 + 1;
        this.rjljd6i = i11;
        bArr2[i10] = b11;
        int i12 = this.osx7Pl0E;
        if (i11 == i12) {
            this.rjljd6i = 0;
            byte[] bArr3 = this.eLbhX59K;
            System.arraycopy(bArr3, i12, bArr3, 0, bArr3.length - i12);
            byte[] bArr4 = this.ivfTYNl;
            byte[] bArr5 = this.eLbhX59K;
            int length = bArr5.length;
            int i13 = this.osx7Pl0E;
            System.arraycopy(bArr4, 0, bArr5, length - i13, i13);
        }
        return b11;
    }

    @Override // org.bouncycastle.crypto.CWlPQz9u
    public byte osx7Pl0E(byte b10) {
        return this.oZ7qYn ? oZ7qYn(b10) : dUI84(b10);
    }

    @Override // org.bouncycastle.crypto.N1vNRFSd
    public void reset() {
        byte[] bArr = this.aXYSYCVY;
        System.arraycopy(bArr, 0, this.eLbhX59K, 0, bArr.length);
        wt.MY3jR.mK94T(this.ivfTYNl, (byte) 0);
        this.rjljd6i = 0;
        this.dUI84.reset();
    }

    public byte[] zPJpxWz() {
        return wt.MY3jR.oZ7qYn(this.eLbhX59K);
    }
}
