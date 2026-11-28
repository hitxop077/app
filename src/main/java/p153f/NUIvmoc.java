package p153f;

import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import p093d.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NUIvmoc implements MY3jR {
    public byte[] aXYSYCVY;
    public byte[] eLbhX59K;
    public final SecretKey eszJ2B0a;

    public NUIvmoc(byte[] bArr) throws InvalidKeyException, InvalidAlgorithmParameterException {
        XR9Xco.eszJ2B0a(bArr.length);
        this.eszJ2B0a = new SecretKeySpec(bArr, Constants.ALGTHM_TYPE_AES);
        aXYSYCVY();
    }

    public static Cipher eLbhX59K() {
        return (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/ECB/NoPadding");
    }

    public final void aXYSYCVY() throws InvalidKeyException {
        Cipher cipherELbhX59K = eLbhX59K();
        cipherELbhX59K.init(1, this.eszJ2B0a);
        byte[] bArrAXYSYCVY = N1vNRFSd.aXYSYCVY(cipherELbhX59K.doFinal(new byte[16]));
        this.aXYSYCVY = bArrAXYSYCVY;
        this.eLbhX59K = N1vNRFSd.aXYSYCVY(bArrAXYSYCVY);
    }

    @Override // p093d.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, int i10) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (i10 > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        Cipher cipherELbhX59K = eLbhX59K();
        cipherELbhX59K.init(1, this.eszJ2B0a);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        byte[] bArrZDWsfFRp = iMax * 16 == bArr.length ? W7Cnq5.zDWsfFRp(bArr, (iMax - 1) * 16, this.aXYSYCVY, 0, 16) : W7Cnq5.ivfTYNl(N1vNRFSd.eszJ2B0a(Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length)), this.eLbhX59K);
        byte[] bArrDoFinal = new byte[16];
        for (int i11 = 0; i11 < iMax - 1; i11++) {
            bArrDoFinal = cipherELbhX59K.doFinal(W7Cnq5.zDWsfFRp(bArrDoFinal, 0, bArr, i11 * 16, 16));
        }
        return Arrays.copyOf(cipherELbhX59K.doFinal(W7Cnq5.ivfTYNl(bArrZDWsfFRp, bArrDoFinal)), i10);
    }
}
