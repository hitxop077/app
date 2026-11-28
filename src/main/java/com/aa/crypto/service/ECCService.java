package com.aa.crypto.service;

import android.util.Base64;
import com.aa.crypto.dto.DHPublicKey;
import com.aa.crypto.dto.KeyMaterial;
import com.aa.crypto.dto.SerializedKeyMaterial;
import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.util.EncryptionUtil;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import org.bouncycastle.crypto.ec.CustomNamedCurves;
import org.bouncycastle.jcajce.provider.asymmetric.util.EC5Util;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ECCService {
    private String curve = "curve25519";
    private String algorithm = "EC";
    private String keyDerivationAlgorithm = EncryptionUtil.ECDH;
    private String provider = BouncyCastleProvider.PROVIDER_NAME;
    private int keyExpiry = 24;

    /* JADX INFO: compiled from: Obfuscated */
    public static class ECCServiceFactory {
        private static final ECCService INSTANCE = new ECCService();

        private ECCServiceFactory() {
        }
    }

    private KeyPair generateKey() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(this.algorithm, this.provider);
        keyPairGenerator.initialize(EC5Util.convertToSpec(CustomNamedCurves.getByName(this.curve)));
        return keyPairGenerator.genKeyPair();
    }

    public static ECCService getInstance() {
        return ECCServiceFactory.INSTANCE;
    }

    private String getPEMEncodedStream(Key key, boolean z10) {
        PKCS8EncodedKeySpec pKCS8EncodedKeySpec = new PKCS8EncodedKeySpec(key.getEncoded());
        StringBuilder sb2 = new StringBuilder();
        String str = z10 ? "PRIVATE" : "PUBLIC";
        sb2.append("-----BEGIN " + str + " KEY-----");
        sb2.append(new String(Base64.encodeToString(pKCS8EncodedKeySpec.getEncoded(), 0)));
        sb2.append("-----END " + str + " KEY-----");
        return sb2.toString();
    }

    public SerializedKeyPair generateKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPair keyPairGenerateKey = generateKey();
        return new SerializedKeyPair(getPEMEncodedStream(keyPairGenerateKey.getPrivate(), true), getPEMEncodedStream(keyPairGenerateKey.getPublic(), false));
    }

    public SerializedKeyMaterial getKeyPair() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPair keyPairGenerateKey = generateKey();
        String pEMEncodedStream = getPEMEncodedStream(keyPairGenerateKey.getPrivate(), true);
        String pEMEncodedStream2 = getPEMEncodedStream(keyPairGenerateKey.getPublic(), false);
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(10, this.keyExpiry);
        TimeZone timeZone = TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        simpleDateFormat.setTimeZone(timeZone);
        return new SerializedKeyMaterial(pEMEncodedStream, new KeyMaterial(this.keyDerivationAlgorithm, this.curve, "", new DHPublicKey(simpleDateFormat.format(calendar.getTime()), "", pEMEncodedStream2)));
    }

    public Key getPEMDecodedStream(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException {
        String strReplaceAll;
        boolean z10;
        if (str.startsWith("-----BEGIN PRIVATE KEY-----")) {
            strReplaceAll = str.replaceAll("-----BEGIN PRIVATE KEY-----", "").replaceAll("-----END PRIVATE KEY-----", "");
            z10 = true;
        } else {
            strReplaceAll = str.replaceAll("-----BEGIN PUBLIC KEY-----", "").replaceAll("-----END PUBLIC KEY-----", "");
            z10 = false;
        }
        byte[] bArrDecode = Base64.decode(strReplaceAll, 0);
        KeyFactory keyFactory = KeyFactory.getInstance(this.algorithm, this.provider);
        return z10 ? keyFactory.generatePrivate(new PKCS8EncodedKeySpec(bArrDecode)) : keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode));
    }
}
