package p153f;

import easypay.manager.Constants;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements VI3TfJlk {
    public static final ThreadLocal zDWsfFRp = new C1360MY3jR();
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final SecretKeySpec eszJ2B0a;

    /* JADX INFO: renamed from: f.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1360MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/CTR/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public MY3jR(byte[] bArr, int i10) throws GeneralSecurityException {
        XR9Xco.eszJ2B0a(bArr.length);
        this.eszJ2B0a = new SecretKeySpec(bArr, Constants.ALGTHM_TYPE_AES);
        int blockSize = ((Cipher) zDWsfFRp.get()).getBlockSize();
        this.eLbhX59K = blockSize;
        if (i10 < 12 || i10 > blockSize) {
            throw new GeneralSecurityException("invalid IV size");
        }
        this.aXYSYCVY = i10;
    }

    @Override // p153f.VI3TfJlk
    public byte[] aXYSYCVY(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.aXYSYCVY;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArr2 = new byte[i10];
        System.arraycopy(bArr, 0, bArr2, 0, i10);
        int length2 = bArr.length;
        int i11 = this.aXYSYCVY;
        byte[] bArr3 = new byte[length2 - i11];
        eLbhX59K(bArr, i11, bArr.length - i11, bArr3, 0, bArr2, false);
        return bArr3;
    }

    public final void eLbhX59K(byte[] bArr, int i10, int i11, byte[] bArr2, int i12, byte[] bArr3, boolean z10) throws GeneralSecurityException {
        Cipher cipher = (Cipher) zDWsfFRp.get();
        byte[] bArr4 = new byte[this.eLbhX59K];
        System.arraycopy(bArr3, 0, bArr4, 0, this.aXYSYCVY);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr4);
        if (z10) {
            cipher.init(1, this.eszJ2B0a, ivParameterSpec);
        } else {
            cipher.init(2, this.eszJ2B0a, ivParameterSpec);
        }
        if (cipher.doFinal(bArr, i10, i11, bArr2, i12) != i11) {
            throw new GeneralSecurityException("stored output's length does not match input's length");
        }
    }

    @Override // p153f.VI3TfJlk
    public byte[] eszJ2B0a(byte[] bArr) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.aXYSYCVY;
        if (length > IntCompanionObject.MAX_VALUE - i10) {
            throw new GeneralSecurityException("plaintext length can not exceed " + (IntCompanionObject.MAX_VALUE - this.aXYSYCVY));
        }
        byte[] bArr2 = new byte[bArr.length + i10];
        byte[] bArrELbhX59K = JmXmcSi.eLbhX59K(i10);
        System.arraycopy(bArrELbhX59K, 0, bArr2, 0, this.aXYSYCVY);
        eLbhX59K(bArr, 0, bArr.length, bArr2, this.aXYSYCVY, bArrELbhX59K, true);
        return bArr2;
    }
}
