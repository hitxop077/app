package p153f;

import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import easypay.manager.Constants;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements b9h6jsx2.MY3jR {
    public static final ThreadLocal ivfTYNl = new MY3jR();
    public static final ThreadLocal osx7Pl0E = new C1359AAnYcst();
    public final byte[] aXYSYCVY;
    public final SecretKeySpec eLbhX59K;
    public final byte[] eszJ2B0a;
    public final int zDWsfFRp;

    /* JADX INFO: renamed from: f.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1359AAnYcst extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return (Cipher) VVpVRy.osx7Pl0E.eszJ2B0a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public static byte[] eLbhX59K(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        while (i10 < 15) {
            int i11 = i10 + 1;
            bArr2[i10] = (byte) (((bArr[i10] << 1) ^ ((bArr[i11] & UByte.MAX_VALUE) >>> 7)) & 255);
            i10 = i11;
        }
        bArr2[15] = (byte) ((bArr[15] << 1) ^ ((bArr[0] & ByteCompanionObject.MIN_VALUE) != 0 ? 135 : 0));
        return bArr2;
    }

    public static byte[] osx7Pl0E(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] aXYSYCVY(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.zDWsfFRp) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = (Cipher) ivfTYNl.get();
        cipher.init(1, this.eLbhX59K);
        byte[] bArrZDWsfFRp = zDWsfFRp(cipher, 0, bArr, 0, this.zDWsfFRp);
        byte[] bArr3 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrZDWsfFRp2 = zDWsfFRp(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrZDWsfFRp3 = zDWsfFRp(cipher, 2, bArr, this.zDWsfFRp, length);
        int length2 = bArr.length - 16;
        byte b10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            b10 = (byte) (b10 | (((bArr[length2 + i10] ^ bArrZDWsfFRp2[i10]) ^ bArrZDWsfFRp[i10]) ^ bArrZDWsfFRp3[i10]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = (Cipher) osx7Pl0E.get();
        cipher2.init(1, this.eLbhX59K, new IvParameterSpec(bArrZDWsfFRp));
        return cipher2.doFinal(bArr, this.zDWsfFRp, length);
    }

    @Override // b9h6jsx2.MY3jR
    public byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.zDWsfFRp;
        if (length > 2147483631 - i10) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i10 + 16];
        byte[] bArrELbhX59K = JmXmcSi.eLbhX59K(i10);
        System.arraycopy(bArrELbhX59K, 0, bArr3, 0, this.zDWsfFRp);
        Cipher cipher = (Cipher) ivfTYNl.get();
        cipher.init(1, this.eLbhX59K);
        byte[] bArrZDWsfFRp = zDWsfFRp(cipher, 0, bArrELbhX59K, 0, bArrELbhX59K.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrZDWsfFRp2 = zDWsfFRp(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = (Cipher) osx7Pl0E.get();
        cipher2.init(1, this.eLbhX59K, new IvParameterSpec(bArrZDWsfFRp));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.zDWsfFRp);
        byte[] bArrZDWsfFRp3 = zDWsfFRp(cipher, 2, bArr3, this.zDWsfFRp, bArr.length);
        int length2 = bArr.length + this.zDWsfFRp;
        for (int i11 = 0; i11 < 16; i11++) {
            bArr3[length2 + i11] = (byte) ((bArrZDWsfFRp2[i11] ^ bArrZDWsfFRp[i11]) ^ bArrZDWsfFRp3[i11]);
        }
        return bArr3;
    }

    public final byte[] ivfTYNl(byte[] bArr) {
        if (bArr.length == 16) {
            return osx7Pl0E(bArr, this.eszJ2B0a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.aXYSYCVY, 16);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArrCopyOf[i10] = (byte) (bArrCopyOf[i10] ^ bArr[i10]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ ByteCompanionObject.MIN_VALUE);
        return bArrCopyOf;
    }

    public final byte[] zDWsfFRp(Cipher cipher, int i10, byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i10;
        if (i12 == 0) {
            return cipher.doFinal(osx7Pl0E(bArr2, this.eszJ2B0a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i13 = 0;
        while (i12 - i13 > 16) {
            for (int i14 = 0; i14 < 16; i14++) {
                bArrDoFinal[i14] = (byte) (bArrDoFinal[i14] ^ bArr[(i11 + i13) + i14]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i13 += 16;
        }
        return cipher.doFinal(osx7Pl0E(bArrDoFinal, ivfTYNl(Arrays.copyOfRange(bArr, i13 + i11, i11 + i12))));
    }

    public AAnYcst(byte[] bArr, int i10) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (i10 != 12 && i10 != 16) {
            throw new IllegalArgumentException(tqdchUKWAvwgVj.khvbhIczxrS);
        }
        this.zDWsfFRp = i10;
        XR9Xco.eszJ2B0a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, Constants.ALGTHM_TYPE_AES);
        this.eLbhX59K = secretKeySpec;
        Cipher cipher = (Cipher) ivfTYNl.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrELbhX59K = eLbhX59K(cipher.doFinal(new byte[16]));
        this.eszJ2B0a = bArrELbhX59K;
        this.aXYSYCVY = eLbhX59K(bArrELbhX59K);
    }
}
