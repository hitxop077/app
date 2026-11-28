package p153f;

import easypay.manager.Constants;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements b9h6jsx2.LNd998w {
    public final byte[] aXYSYCVY;
    public final NUIvmoc eszJ2B0a;
    public static final Collection eLbhX59K = Arrays.asList(64);
    public static final byte[] zDWsfFRp = new byte[16];
    public static final byte[] ivfTYNl = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1};

    public LNd998w(byte[] bArr) throws InvalidKeyException {
        if (eLbhX59K.contains(Integer.valueOf(bArr.length))) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
            this.aXYSYCVY = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
            this.eszJ2B0a = new NUIvmoc(bArrCopyOfRange);
        } else {
            throw new InvalidKeyException("invalid key size: " + bArr.length + " bytes; key must have 64 bytes");
        }
    }

    @Override // b9h6jsx2.LNd998w
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483631) {
            throw new GeneralSecurityException("plaintext too long");
        }
        Cipher cipher = (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/CTR/NoPadding");
        byte[] bArrELbhX59K = eLbhX59K(bArr2, bArr);
        byte[] bArr3 = (byte[]) bArrELbhX59K.clone();
        bArr3[8] = (byte) (bArr3[8] & ByteCompanionObject.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & ByteCompanionObject.MAX_VALUE);
        cipher.init(1, new SecretKeySpec(this.aXYSYCVY, Constants.ALGTHM_TYPE_AES), new IvParameterSpec(bArr3));
        return W7Cnq5.eszJ2B0a(bArrELbhX59K, cipher.doFinal(bArr));
    }

    public final byte[] eLbhX59K(byte[]... bArr) throws BadPaddingException, IllegalBlockSizeException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (bArr.length == 0) {
            return this.eszJ2B0a.eszJ2B0a(ivfTYNl, 16);
        }
        byte[] bArrEszJ2B0a = this.eszJ2B0a.eszJ2B0a(zDWsfFRp, 16);
        for (int i10 = 0; i10 < bArr.length - 1; i10++) {
            byte[] bArr2 = bArr[i10];
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            bArrEszJ2B0a = W7Cnq5.ivfTYNl(N1vNRFSd.aXYSYCVY(bArrEszJ2B0a), this.eszJ2B0a.eszJ2B0a(bArr2, 16));
        }
        byte[] bArr3 = bArr[bArr.length - 1];
        return this.eszJ2B0a.eszJ2B0a(bArr3.length >= 16 ? W7Cnq5.osx7Pl0E(bArr3, bArrEszJ2B0a) : W7Cnq5.ivfTYNl(N1vNRFSd.eszJ2B0a(bArr3), N1vNRFSd.aXYSYCVY(bArrEszJ2B0a)), 16);
    }

    @Override // b9h6jsx2.LNd998w
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Ciphertext too short.");
        }
        Cipher cipher = (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/CTR/NoPadding");
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArr3 = (byte[]) bArrCopyOfRange.clone();
        bArr3[8] = (byte) (bArr3[8] & ByteCompanionObject.MAX_VALUE);
        bArr3[12] = (byte) (bArr3[12] & ByteCompanionObject.MAX_VALUE);
        cipher.init(2, new SecretKeySpec(this.aXYSYCVY, Constants.ALGTHM_TYPE_AES), new IvParameterSpec(bArr3));
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        byte[] bArrDoFinal = cipher.doFinal(bArrCopyOfRange2);
        if (bArrCopyOfRange2.length == 0 && bArrDoFinal == null && Jg4Z0Io9.aXYSYCVY()) {
            bArrDoFinal = new byte[0];
        }
        if (W7Cnq5.aXYSYCVY(bArrCopyOfRange, eLbhX59K(bArr2, bArrDoFinal))) {
            return bArrDoFinal;
        }
        throw new AEADBadTagException("Integrity check failed.");
    }
}
