package Sr;

import Or.VX4rr;
import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS implements RFQ3AA8 {
    public final byte[] aXYSYCVY;
    public final byte[] eLbhX59K;
    public final Jr.W7Cnq5 eszJ2B0a;
    public BigInteger zDWsfFRp;

    public Bv3FS(LksRT6 lksRT6) {
        Jr.W7Cnq5 w7Cnq5 = new Jr.W7Cnq5(lksRT6);
        this.eszJ2B0a = w7Cnq5;
        int macSize = w7Cnq5.getMacSize();
        this.eLbhX59K = new byte[macSize];
        this.aXYSYCVY = new byte[macSize];
    }

    @Override // Sr.RFQ3AA8
    public BigInteger aXYSYCVY() {
        int iZPJpxWz = wt.AAnYcst.zPJpxWz(this.zDWsfFRp);
        byte[] bArr = new byte[iZPJpxWz];
        while (true) {
            int i10 = 0;
            while (i10 < iZPJpxWz) {
                Jr.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
                byte[] bArr2 = this.eLbhX59K;
                w7Cnq5.update(bArr2, 0, bArr2.length);
                this.eszJ2B0a.doFinal(this.eLbhX59K, 0);
                int iMin = Math.min(iZPJpxWz - i10, this.eLbhX59K.length);
                System.arraycopy(this.eLbhX59K, 0, bArr, i10, iMin);
                i10 += iMin;
            }
            BigInteger bigIntegerIvfTYNl = ivfTYNl(bArr);
            if (bigIntegerIvfTYNl.signum() > 0 && bigIntegerIvfTYNl.compareTo(this.zDWsfFRp) < 0) {
                return bigIntegerIvfTYNl;
            }
            Jr.W7Cnq5 w7Cnq6 = this.eszJ2B0a;
            byte[] bArr3 = this.eLbhX59K;
            w7Cnq6.update(bArr3, 0, bArr3.length);
            this.eszJ2B0a.update((byte) 0);
            this.eszJ2B0a.doFinal(this.aXYSYCVY, 0);
            this.eszJ2B0a.init(new VX4rr(this.aXYSYCVY));
            Jr.W7Cnq5 w7Cnq7 = this.eszJ2B0a;
            byte[] bArr4 = this.eLbhX59K;
            w7Cnq7.update(bArr4, 0, bArr4.length);
            this.eszJ2B0a.doFinal(this.eLbhX59K, 0);
        }
    }

    @Override // Sr.RFQ3AA8
    public boolean eLbhX59K() {
        return true;
    }

    @Override // Sr.RFQ3AA8
    public void eszJ2B0a(BigInteger bigInteger, SecureRandom secureRandom) {
        throw new IllegalStateException("Operation not supported");
    }

    public final BigInteger ivfTYNl(byte[] bArr) {
        int length = bArr.length * 8;
        int iBitLength = this.zDWsfFRp.bitLength();
        BigInteger bigIntegerOZ7qYn = wt.AAnYcst.oZ7qYn(bArr);
        return length > iBitLength ? bigIntegerOZ7qYn.shiftRight(length - iBitLength) : bigIntegerOZ7qYn;
    }

    @Override // Sr.RFQ3AA8
    public void zDWsfFRp(BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.zDWsfFRp = bigInteger;
        BigInteger bigIntegerIvfTYNl = ivfTYNl(bArr);
        if (bigIntegerIvfTYNl.compareTo(bigInteger) >= 0) {
            bigIntegerIvfTYNl = bigIntegerIvfTYNl.subtract(bigInteger);
        }
        int iZPJpxWz = wt.AAnYcst.zPJpxWz(bigInteger);
        byte[] bArrAXYSYCVY = wt.AAnYcst.aXYSYCVY(iZPJpxWz, bigInteger2);
        byte[] bArrAXYSYCVY2 = wt.AAnYcst.aXYSYCVY(iZPJpxWz, bigIntegerIvfTYNl);
        wt.MY3jR.mK94T(this.aXYSYCVY, (byte) 0);
        wt.MY3jR.mK94T(this.eLbhX59K, (byte) 1);
        this.eszJ2B0a.init(new VX4rr(this.aXYSYCVY));
        Jr.W7Cnq5 w7Cnq5 = this.eszJ2B0a;
        byte[] bArr2 = this.eLbhX59K;
        w7Cnq5.update(bArr2, 0, bArr2.length);
        this.eszJ2B0a.update((byte) 0);
        this.eszJ2B0a.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
        this.eszJ2B0a.update(bArrAXYSYCVY2, 0, bArrAXYSYCVY2.length);
        osx7Pl0E(this.eszJ2B0a);
        this.eszJ2B0a.doFinal(this.aXYSYCVY, 0);
        this.eszJ2B0a.init(new VX4rr(this.aXYSYCVY));
        Jr.W7Cnq5 w7Cnq6 = this.eszJ2B0a;
        byte[] bArr3 = this.eLbhX59K;
        w7Cnq6.update(bArr3, 0, bArr3.length);
        this.eszJ2B0a.doFinal(this.eLbhX59K, 0);
        Jr.W7Cnq5 w7Cnq7 = this.eszJ2B0a;
        byte[] bArr4 = this.eLbhX59K;
        w7Cnq7.update(bArr4, 0, bArr4.length);
        this.eszJ2B0a.update((byte) 1);
        this.eszJ2B0a.update(bArrAXYSYCVY, 0, bArrAXYSYCVY.length);
        this.eszJ2B0a.update(bArrAXYSYCVY2, 0, bArrAXYSYCVY2.length);
        dUI84(this.eszJ2B0a);
        this.eszJ2B0a.doFinal(this.aXYSYCVY, 0);
        this.eszJ2B0a.init(new VX4rr(this.aXYSYCVY));
        Jr.W7Cnq5 w7Cnq8 = this.eszJ2B0a;
        byte[] bArr5 = this.eLbhX59K;
        w7Cnq8.update(bArr5, 0, bArr5.length);
        this.eszJ2B0a.doFinal(this.eLbhX59K, 0);
    }

    public void dUI84(Jr.W7Cnq5 w7Cnq5) {
    }

    public void osx7Pl0E(Jr.W7Cnq5 w7Cnq5) {
    }
}
