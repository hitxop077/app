package com.aa.crypto.service;

import Er.IMpOqqn;
import Or.ECK8f;
import android.os.Build;
import com.aa.util.EncryptionUtil;
import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.bouncycastle.crypto.generators.SFMiYa;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CipherService {
    final String algorithm;
    DHEService dheService;
    final int gcmTagLength;
    final int ivLength;
    String provider;
    final int saltIVOffset;

    /* JADX INFO: compiled from: Obfuscated */
    public static class CipherServiceFactory {
        private static final CipherService INSTANCE = new CipherService();

        private CipherServiceFactory() {
        }
    }

    public static CipherService getInstance() {
        return CipherServiceFactory.INSTANCE;
    }

    private byte[] xor(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10 % bArr2.length]);
        }
        return bArr3;
    }

    public String decrypt(PrivateKey privateKey, PublicKey publicKey, String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String sharedSecret = this.dheService.getSharedSecret(privateKey, publicKey);
        int i10 = Build.VERSION.SDK_INT;
        byte[] bArrXor = i10 >= 26 ? xor(Base64.getDecoder().decode(str), Base64.getDecoder().decode(str2)) : xor(android.util.Base64.decode(str, 0), android.util.Base64.decode(str2, 0));
        String sessionKey = i10 >= 26 ? getSessionKey(Base64.getDecoder().decode(sharedSecret), bArrXor) : getSessionKey(android.util.Base64.decode(sharedSecret, 0), bArrXor);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM, this.provider);
        SecretKeySpec secretKeySpec = i10 >= 26 ? new SecretKeySpec(Base64.getDecoder().decode(sessionKey), Constants.ALGTHM_TYPE_AES) : new SecretKeySpec(android.util.Base64.decode(sessionKey, 0), Constants.ALGTHM_TYPE_AES);
        byte[] bArr = new byte[12];
        System.arraycopy(bArrXor, 20, bArr, 0, 12);
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArr));
        return new String(i10 >= 26 ? cipher.doFinal(Base64.getDecoder().decode(str3)) : cipher.doFinal(android.util.Base64.decode(str3, 0)));
    }

    public String encrypt(PrivateKey privateKey, PublicKey publicKey, String str, String str2, String str3) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String sharedSecret = this.dheService.getSharedSecret(privateKey, publicKey);
        int i10 = Build.VERSION.SDK_INT;
        byte[] bArrXor = i10 >= 26 ? xor(Base64.getDecoder().decode(str), Base64.getDecoder().decode(str2)) : android.util.Base64.decode(str, 0);
        String sessionKey = i10 >= 26 ? getSessionKey(Base64.getDecoder().decode(sharedSecret), bArrXor) : getSessionKey(android.util.Base64.decode(sharedSecret, 0), bArrXor);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM, this.provider);
        SecretKeySpec secretKeySpec = i10 >= 26 ? new SecretKeySpec(Base64.getDecoder().decode(sessionKey), Constants.ALGTHM_TYPE_AES) : new SecretKeySpec(android.util.Base64.decode(sessionKey, 0), Constants.ALGTHM_TYPE_AES);
        byte[] bArr = new byte[12];
        System.arraycopy(bArrXor, 20, bArr, 0, 12);
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr));
        byte[] bArrDoFinal = i10 >= 26 ? cipher.doFinal(Base64.getDecoder().decode(str3)) : cipher.doFinal(android.util.Base64.decode(str3, 0));
        return i10 >= 26 ? Base64.getEncoder().encodeToString(bArrDoFinal) : android.util.Base64.encodeToString(bArrDoFinal, 0);
    }

    public String getSessionKey(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[20];
        System.arraycopy(bArr2, 0, bArr3, 0, 20);
        ECK8f eCK8f = new ECK8f(bArr, bArr3, null);
        SFMiYa sFMiYa = new SFMiYa(new IMpOqqn());
        sFMiYa.init(eCK8f);
        byte[] bArr4 = new byte[32];
        sFMiYa.generateBytes(bArr4, 0, 32);
        return Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArr4) : android.util.Base64.encodeToString(bArr4, 0);
    }

    private CipherService() {
        this.algorithm = EncryptionUtil.ECDH;
        this.provider = BouncyCastleProvider.PROVIDER_NAME;
        this.gcmTagLength = 16;
        this.ivLength = 12;
        this.saltIVOffset = 20;
        this.dheService = new DHEService();
    }
}
