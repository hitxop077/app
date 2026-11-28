package U9;

import com.aa.util.encryption.AESHelper;
import com.google.android.exoplayer2.WRf.SMGb;
import easypay.manager.Constants;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst {
    public SecretKeySpec eszJ2B0a = null;
    public Cipher aXYSYCVY = null;

    public final String eszJ2B0a(String str, String str2, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str == null || str.equals("")) {
            return "";
        }
        this.eszJ2B0a = new SecretKeySpec(str2.getBytes(), Constants.ALGTHM_TYPE_AES);
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(str3.length() * 8, str3.getBytes(StandardCharsets.UTF_8));
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        this.aXYSYCVY = cipher;
        cipher.init(2, this.eszJ2B0a, gCMParameterSpec);
        Cipher cipher2 = this.aXYSYCVY;
        int length = str.length();
        byte[] bArr = new byte[(length + 1) / 2];
        int i10 = 0;
        int i11 = 1;
        if (length % 2 == 1) {
            bArr[0] = (byte) MY3jR.eszJ2B0a(str.charAt(0));
            i10 = 1;
        } else {
            i11 = 0;
        }
        while (i10 < length) {
            int i12 = i10 + 1;
            int iEszJ2B0a = MY3jR.eszJ2B0a(str.charAt(i10)) << 4;
            i10 += 2;
            bArr[i11] = (byte) (MY3jR.eszJ2B0a(str.charAt(i12)) | iEszJ2B0a);
            i11++;
        }
        return new String(cipher2.doFinal(bArr), StandardCharsets.UTF_8);
    }

    public final String aXYSYCVY(String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        if (str == null || str.equals("")) {
            return "";
        }
        try {
            this.eszJ2B0a = new SecretKeySpec(str2.getBytes(), Constants.ALGTHM_TYPE_AES);
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(str3.length() * 8, str3.getBytes(StandardCharsets.UTF_8));
            Cipher cipher = Cipher.getInstance(SMGb.VMcKwVtNOesmf);
            this.aXYSYCVY = cipher;
            cipher.init(1, this.eszJ2B0a, gCMParameterSpec);
            byte[] bArrDoFinal = this.aXYSYCVY.doFinal(str.getBytes());
            char[] cArr = new char[bArrDoFinal.length * 2];
            int i10 = 0;
            for (byte b10 : bArrDoFinal) {
                int i11 = i10 + 1;
                char[] cArr2 = MY3jR.eszJ2B0a;
                cArr[i10] = cArr2[(b10 >>> 4) & 15];
                i10 += 2;
                cArr[i11] = cArr2[b10 & 15];
            }
            return new String(cArr);
        } catch (InvalidAlgorithmParameterException unused) {
            throw new InvalidAlgorithmParameterException("Invalid Algorithm Parameter Exception");
        } catch (InvalidKeyException unused2) {
            throw new InvalidKeyException("Invalid Key");
        } catch (NoSuchAlgorithmException unused3) {
            throw new NoSuchAlgorithmException("Invalid Java Version");
        } catch (NoSuchPaddingException unused4) {
            throw new NoSuchPaddingException("NO SuchPAdding Exception");
        }
    }
}
