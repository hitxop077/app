package Rr;

import Or.VX4rr;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR implements RFQ3AA8 {
    public byte[] aXYSYCVY;
    public long eLbhX59K;
    public byte[] eszJ2B0a;
    public ZKBAd ivfTYNl;
    public int osx7Pl0E;
    public Qr.AAnYcst zDWsfFRp;

    public MY3jR(ZKBAd zKBAd, int i10, Qr.AAnYcst aAnYcst, byte[] bArr, byte[] bArr2) {
        if (i10 > LNd998w.aXYSYCVY(zKBAd)) {
            throw new IllegalArgumentException("Requested security strength is not supported by the derivation function");
        }
        if (aAnYcst.entropySize() < i10) {
            throw new IllegalArgumentException("Not enough entropy for security strength required");
        }
        this.osx7Pl0E = i10;
        this.zDWsfFRp = aAnYcst;
        this.ivfTYNl = zKBAd;
        byte[] bArrRJCQt16 = wt.MY3jR.rJCQt16(eLbhX59K(), bArr2, bArr);
        byte[] bArr3 = new byte[zKBAd.getMacSize()];
        this.eszJ2B0a = bArr3;
        byte[] bArr4 = new byte[bArr3.length];
        this.aXYSYCVY = bArr4;
        wt.MY3jR.mK94T(bArr4, (byte) 1);
        zDWsfFRp(bArrRJCQt16);
        this.eLbhX59K = 1L;
    }

    @Override // Rr.RFQ3AA8
    public void aXYSYCVY(byte[] bArr) {
        zDWsfFRp(wt.MY3jR.mTWLV(eLbhX59K(), bArr));
        this.eLbhX59K = 1L;
    }

    public final byte[] eLbhX59K() {
        byte[] entropy = this.zDWsfFRp.getEntropy();
        if (entropy.length >= (this.osx7Pl0E + 7) / 8) {
            return entropy;
        }
        throw new IllegalStateException("Insufficient entropy provided by entropy source");
    }

    @Override // Rr.RFQ3AA8
    public int eszJ2B0a(byte[] bArr, byte[] bArr2, boolean z10) {
        int length = bArr.length * 8;
        if (length > 262144) {
            throw new IllegalArgumentException("Number of bits per request limited to 262144");
        }
        if (this.eLbhX59K > 140737488355328L) {
            return -1;
        }
        if (z10) {
            aXYSYCVY(bArr2);
            bArr2 = null;
        }
        if (bArr2 != null) {
            zDWsfFRp(bArr2);
        }
        int length2 = bArr.length;
        byte[] bArr3 = new byte[length2];
        int length3 = bArr.length / this.aXYSYCVY.length;
        this.ivfTYNl.init(new VX4rr(this.eszJ2B0a));
        for (int i10 = 0; i10 < length3; i10++) {
            ZKBAd zKBAd = this.ivfTYNl;
            byte[] bArr4 = this.aXYSYCVY;
            zKBAd.update(bArr4, 0, bArr4.length);
            this.ivfTYNl.doFinal(this.aXYSYCVY, 0);
            byte[] bArr5 = this.aXYSYCVY;
            System.arraycopy(bArr5, 0, bArr3, bArr5.length * i10, bArr5.length);
        }
        byte[] bArr6 = this.aXYSYCVY;
        if (bArr6.length * length3 < length2) {
            this.ivfTYNl.update(bArr6, 0, bArr6.length);
            this.ivfTYNl.doFinal(this.aXYSYCVY, 0);
            byte[] bArr7 = this.aXYSYCVY;
            System.arraycopy(bArr7, 0, bArr3, bArr7.length * length3, length2 - (length3 * bArr7.length));
        }
        zDWsfFRp(bArr2);
        this.eLbhX59K++;
        System.arraycopy(bArr3, 0, bArr, 0, bArr.length);
        return length;
    }

    public final void ivfTYNl(byte[] bArr, byte b10) {
        this.ivfTYNl.init(new VX4rr(this.eszJ2B0a));
        ZKBAd zKBAd = this.ivfTYNl;
        byte[] bArr2 = this.aXYSYCVY;
        zKBAd.update(bArr2, 0, bArr2.length);
        this.ivfTYNl.update(b10);
        if (bArr != null) {
            this.ivfTYNl.update(bArr, 0, bArr.length);
        }
        this.ivfTYNl.doFinal(this.eszJ2B0a, 0);
        this.ivfTYNl.init(new VX4rr(this.eszJ2B0a));
        ZKBAd zKBAd2 = this.ivfTYNl;
        byte[] bArr3 = this.aXYSYCVY;
        zKBAd2.update(bArr3, 0, bArr3.length);
        this.ivfTYNl.doFinal(this.aXYSYCVY, 0);
    }

    public final void zDWsfFRp(byte[] bArr) {
        ivfTYNl(bArr, (byte) 0);
        if (bArr != null) {
            ivfTYNl(bArr, (byte) 1);
        }
    }
}
