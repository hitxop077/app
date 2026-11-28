package Or;

/* JADX INFO: loaded from: classes5.dex */
public class ECK8f implements org.bouncycastle.crypto.H8UuVVi {
    public final boolean aXYSYCVY;
    public final byte[] eLbhX59K;
    public final byte[] eszJ2B0a;
    public final byte[] zDWsfFRp;

    public ECK8f(byte[] bArr, boolean z10, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            throw new IllegalArgumentException("IKM (input keying material) should not be null");
        }
        this.eszJ2B0a = wt.MY3jR.oZ7qYn(bArr);
        this.aXYSYCVY = z10;
        if (bArr2 == null || bArr2.length == 0) {
            this.eLbhX59K = null;
        } else {
            this.eLbhX59K = wt.MY3jR.oZ7qYn(bArr2);
        }
        if (bArr3 == null) {
            this.zDWsfFRp = new byte[0];
        } else {
            this.zDWsfFRp = wt.MY3jR.oZ7qYn(bArr3);
        }
    }

    public byte[] aXYSYCVY() {
        return wt.MY3jR.oZ7qYn(this.zDWsfFRp);
    }

    public byte[] eLbhX59K() {
        return wt.MY3jR.oZ7qYn(this.eLbhX59K);
    }

    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.eszJ2B0a);
    }

    public boolean zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public ECK8f(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this(bArr, false, bArr2, bArr3);
    }
}
