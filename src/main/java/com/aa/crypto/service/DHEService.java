package com.aa.crypto.service;

import android.os.Build;
import com.aa.util.EncryptionUtil;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import javax.crypto.KeyAgreement;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DHEService {
    final String algorithm = EncryptionUtil.ECDH;
    String provider = BouncyCastleProvider.PROVIDER_NAME;

    public String getSharedSecret(PrivateKey privateKey, PublicKey publicKey) throws NoSuchAlgorithmException, InvalidKeyException, NoSuchProviderException {
        KeyAgreement keyAgreement = KeyAgreement.getInstance(EncryptionUtil.ECDH, this.provider);
        keyAgreement.init(privateKey);
        keyAgreement.doPhase(publicKey, true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        return Build.VERSION.SDK_INT >= 26 ? Base64.getEncoder().encodeToString(bArrGenerateSecret) : android.util.Base64.encodeToString(bArrGenerateSecret, 0);
    }
}
