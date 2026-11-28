package p428ns;

import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes5.dex */
public class MY3jR extends IvParameterSpec {
    public final byte[] njNibPNp;
    public final int vo5p9AUA;

    public MY3jR(byte[] bArr, int i10) {
        this(bArr, i10, null);
    }

    public int aXYSYCVY() {
        return this.vo5p9AUA;
    }

    public byte[] eLbhX59K() {
        return getIV();
    }

    public byte[] eszJ2B0a() {
        return wt.MY3jR.oZ7qYn(this.njNibPNp);
    }

    public MY3jR(byte[] bArr, int i10, byte[] bArr2) {
        super(bArr);
        this.vo5p9AUA = i10;
        this.njNibPNp = wt.MY3jR.oZ7qYn(bArr2);
    }
}
