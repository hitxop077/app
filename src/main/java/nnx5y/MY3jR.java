package nnx5y;

import easypay.manager.Constants;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p153f.Jg4Z0Io9;
import p153f.JmXmcSi;
import p153f.VVpVRy;
import p153f.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements b9h6jsx2.MY3jR {
    public static final ThreadLocal aXYSYCVY = new C2135MY3jR();
    public final SecretKey eszJ2B0a;

    /* JADX INFO: renamed from: nnx5y.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2135MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/GCM-SIV/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public MY3jR(byte[] bArr) throws InvalidAlgorithmParameterException {
        XR9Xco.eszJ2B0a(bArr.length);
        this.eszJ2B0a = new SecretKeySpec(bArr, Constants.ALGTHM_TYPE_AES);
    }

    public static AlgorithmParameterSpec eLbhX59K(byte[] bArr) {
        return zDWsfFRp(bArr, 0, bArr.length);
    }

    public static AlgorithmParameterSpec zDWsfFRp(byte[] bArr, int i10, int i11) throws GeneralSecurityException {
        try {
            Class.forName("javax.crypto.spec.GCMParameterSpec");
            return new GCMParameterSpec(128, bArr, i10, i11);
        } catch (ClassNotFoundException unused) {
            if (Jg4Z0Io9.aXYSYCVY()) {
                return new IvParameterSpec(bArr, i10, i11);
            }
            throw new GeneralSecurityException("cannot use AES-GCM: javax.crypto.spec.GCMParameterSpec not found");
        }
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecZDWsfFRp = zDWsfFRp(bArr, 0, 12);
        ThreadLocal threadLocal = aXYSYCVY;
        ((Cipher) threadLocal.get()).init(2, this.eszJ2B0a, algorithmParameterSpecZDWsfFRp);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        return ((Cipher) threadLocal.get()).doFinal(bArr, 12, bArr.length - 12);
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        byte[] bArrELbhX59K = JmXmcSi.eLbhX59K(12);
        System.arraycopy(bArrELbhX59K, 0, bArr3, 0, 12);
        AlgorithmParameterSpec algorithmParameterSpecELbhX59K = eLbhX59K(bArrELbhX59K);
        ThreadLocal threadLocal = aXYSYCVY;
        ((Cipher) threadLocal.get()).init(1, this.eszJ2B0a, algorithmParameterSpecELbhX59K);
        if (bArr2 != null && bArr2.length != 0) {
            ((Cipher) threadLocal.get()).updateAAD(bArr2);
        }
        int iDoFinal = ((Cipher) threadLocal.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
        if (iDoFinal == bArr.length + 16) {
            return bArr3;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr.length)));
    }
}
