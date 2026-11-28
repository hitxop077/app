package com.aa.crypto;

import android.util.Base64;
import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.crypto.exceptions.CryptoException;
import com.aa.crypto.service.CipherService;
import com.aa.crypto.service.ECCService;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CryptoServiceImpl implements CryptoService {
    private static final String ERR_DATA_DECRYPTION = "Failed to decrypt data";
    private static final String ERR_DATA_ENCRYPTION = "Failed to encrypt data";
    private static final String ERR_KEY_PAIR_GENERATION = "Failed to generate a key pair";
    private static final int NONCE_SIZE = 32;

    @Override // com.aa.crypto.CryptoService
    public String decrypt(String str, String str2, String str3, String str4, String str5) throws CryptoException {
        ECCService eCCService = ECCService.getInstance();
        try {
            return CipherService.getInstance().decrypt((PrivateKey) eCCService.getPEMDecodedStream(str2), (PublicKey) eCCService.getPEMDecodedStream(str), str4, str3, str5);
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new CryptoException(ERR_DATA_DECRYPTION, e10);
        }
    }

    @Override // com.aa.crypto.CryptoService
    public String encrypt(String str, String str2, String str3, String str4, String str5) throws CryptoException {
        ECCService eCCService = ECCService.getInstance();
        try {
            return CipherService.getInstance().encrypt((PrivateKey) eCCService.getPEMDecodedStream(str2), (PublicKey) eCCService.getPEMDecodedStream(str), str4, str3, Base64.encodeToString(str5.getBytes(), 0));
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | InvalidKeySpecException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e10) {
            throw new CryptoException(ERR_DATA_ENCRYPTION, e10);
        }
    }

    @Override // com.aa.crypto.CryptoService
    public String generateEncodedNonce() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return Base64.encodeToString(bArr, 0);
    }

    @Override // com.aa.crypto.CryptoService
    public SerializedKeyPair generateKeyPair() {
        try {
            return ECCService.getInstance().generateKeyPair();
        } catch (InvalidAlgorithmParameterException | NoSuchAlgorithmException | NoSuchProviderException e10) {
            e10.printStackTrace();
            throw new IllegalStateException(ERR_KEY_PAIR_GENERATION);
        }
    }

    @Override // com.aa.crypto.CryptoService
    public boolean isValidNonce(String str) {
        try {
            return Base64.decode(str, 0).length == 32;
        } catch (Exception unused) {
        }
    }

    @Override // com.aa.crypto.CryptoService
    public boolean isValidPublicKey(String str) {
        try {
            ECCService.getInstance().getPEMDecodedStream(str);
            return true;
        } catch (IllegalArgumentException | NoSuchAlgorithmException | NoSuchProviderException | InvalidKeySpecException unused) {
            return false;
        }
    }
}
