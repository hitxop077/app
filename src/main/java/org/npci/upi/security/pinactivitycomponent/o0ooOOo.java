package org.npci.upi.security.pinactivitycomponent;

import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0ooOOo {
    public byte[] OooO00o(String str, String str2) throws NoSuchAlgorithmException {
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrOooO00o);
        return messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
    }

    public byte[] OooO0O0(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr3));
        return cipher.doFinal(bArr);
    }

    public String OooO00o(String str, PublicKey publicKey) {
        byte[] bArrDoFinal;
        byte[] bytes = str.getBytes();
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
            cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
            bArrDoFinal = cipher.doFinal(bytes);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            bArrDoFinal = null;
        }
        return OooOO0O.OooO0OO(bArrDoFinal, 2);
    }

    public byte[] OooO0O0() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] bArr = new byte[Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM).getBlockSize()];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    public Boolean OooO00o(String str, String str2, PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        Signature signature = Signature.getInstance("SHA512withRSA/PSS");
        signature.initVerify(publicKey);
        signature.update(bytes);
        return Boolean.valueOf(signature.verify(bArrOooO00o));
    }

    public byte[] OooO00o(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) Integer.parseInt(str.substring(i11, i11 + 2), 16);
        }
        return bArr;
    }

    public byte[] OooO00o(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArr3));
        return cipher.doFinal(bArr);
    }

    public SecretKey OooO00o() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
            keyGenerator.init(256);
            return keyGenerator.generateKey();
        } catch (NoSuchAlgorithmException e10) {
            o000Oo0.OooO00o(e10);
            return null;
        }
    }
}
