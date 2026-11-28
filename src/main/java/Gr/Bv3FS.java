package Gr;

/* JADX INFO: loaded from: classes5.dex */
public class Bv3FS extends ECK8f {
    @Override // Gr.ECK8f
    public void aXYSYCVY(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 > 0) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
        int[] iArr = this.eLbhX59K;
        int i12 = iArr[12];
        int i13 = i11 + i12;
        iArr[12] = i13;
        if (i12 != 0 && i13 < i12) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
    }

    @Override // Gr.ECK8f
    public void eLbhX59K(byte[] bArr) {
        VVpVRy.rJCQt16(this.eszJ2B0a, this.eLbhX59K, this.zDWsfFRp);
        wt.SFMiYa.q1ORKN(this.zDWsfFRp, bArr, 0);
    }

    @Override // Gr.ECK8f
    public void eszJ2B0a() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[12] + 1;
        iArr[12] = i10;
        if (i10 == 0) {
            throw new IllegalStateException("attempt to increase counter past 2^32.");
        }
    }

    @Override // Gr.ECK8f, org.bouncycastle.crypto.BgOcqi
    public String getAlgorithmName() {
        return "ChaCha7539";
    }

    @Override // Gr.ECK8f
    public void mTWLV(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 32) {
                throw new IllegalArgumentException(getAlgorithmName() + " requires 256 bit key");
            }
            zPJpxWz(bArr.length, this.eLbhX59K, 0);
            wt.SFMiYa.yxejkub(bArr, 0, this.eLbhX59K, 4, 8);
        }
        wt.SFMiYa.yxejkub(bArr2, 0, this.eLbhX59K, 13, 3);
    }

    @Override // Gr.ECK8f
    public int osx7Pl0E() {
        return 12;
    }

    @Override // Gr.ECK8f
    public void qLLw0g() {
        this.eLbhX59K[12] = 0;
    }

    @Override // Gr.ECK8f
    public void uTIfLNK0() {
        int[] iArr = this.eLbhX59K;
        int i10 = iArr[12];
        if (i10 == 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr[12] = i10 - 1;
    }

    @Override // Gr.ECK8f
    public void uYRSwDm(long j10) {
        int i10 = (int) (j10 >>> 32);
        int i11 = (int) j10;
        if (i10 != 0) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        int[] iArr = this.eLbhX59K;
        int i12 = iArr[12];
        if ((((long) i12) & 4294967295L) < (4294967295L & ((long) i11))) {
            throw new IllegalStateException("attempt to reduce counter past zero.");
        }
        iArr[12] = i12 - i11;
    }

    @Override // Gr.ECK8f
    public long zDWsfFRp() {
        return ((long) this.eLbhX59K[12]) & 4294967295L;
    }
}
