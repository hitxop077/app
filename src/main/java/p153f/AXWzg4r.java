package p153f;

import b9h6jsx2.U080F;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import p093d.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AXWzg4r implements U080F {
    public final int aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public AXWzg4r(MY3jR mY3jR, int i10) throws InvalidAlgorithmParameterException {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = i10;
        if (i10 < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        mY3jR.eszJ2B0a(new byte[0], i10);
    }

    @Override // b9h6jsx2.U080F
    public byte[] aXYSYCVY(byte[] bArr) {
        return this.eszJ2B0a.eszJ2B0a(bArr, this.aXYSYCVY);
    }

    @Override // b9h6jsx2.U080F
    public void eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (!W7Cnq5.aXYSYCVY(aXYSYCVY(bArr2), bArr)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }
}
