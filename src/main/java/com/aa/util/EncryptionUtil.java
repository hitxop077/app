package com.aa.util;

import android.util.Base64;
import android.util.Pair;
import com.aa.crypto.CryptoServiceImpl;
import com.aa.crypto.dto.SerializedKeyPair;
import com.aa.cryptography.Consent;
import com.aa.cryptography.DHPublicKey;
import com.aa.cryptography.FIDataRange;
import com.aa.cryptography.FiRequestIP;
import com.aa.cryptography.KeyMaterial;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class EncryptionUtil {
    public static final String CURVE25519 = "Curve25519";
    public static final String ECDH = "ECDH";
    public static final String PARAMS = "2";

    public static String addDays(Date date, int i10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(6, i10);
        return getSimpleDateFormat().format(new Date(calendar.getTimeInMillis()));
    }

    public static String decryptData(String str, String str2, String str3, String str4, String str5) {
        try {
            return new CryptoServiceImpl().decrypt(str, str2, str3, str4, str5);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String encodeBase64(byte[] bArr) {
        return Base64.encodeToString(bArr, 0);
    }

    public static String getISO8601Date(Date date) {
        return getSimpleDateFormat().format(date);
    }

    public static KeyMaterial getKeyMaterials(SecureRandom secureRandom, SerializedKeyPair serializedKeyPair) {
        DHPublicKey dHPublicKey = new DHPublicKey(serializedKeyPair.getPublicKey(), "string", addDays(DateUtil.now(), 1));
        byte[] bArr = new byte[32];
        secureRandom.nextBytes(bArr);
        return new KeyMaterial(dHPublicKey, encodeBase64(bArr).replace("\n", ""), ECDH, CURVE25519, "2");
    }

    public static Pair<FiRequestIP, SerializedKeyPair> getPayload(String str, String str2, int i10) {
        SecureRandom secureRandom = new SecureRandom();
        SerializedKeyPair serializedKeyPairGenerateKeyPair = new CryptoServiceImpl().generateKeyPair();
        KeyMaterial keyMaterials = getKeyMaterials(secureRandom, serializedKeyPairGenerateKeyPair);
        Consent consent = new Consent("digitalSignature", str2);
        String strAddDays = addDays(DateUtil.now(), -i10);
        String iSO8601Date = getISO8601Date(DateUtil.now());
        return Pair.create(new FiRequestIP(consent, new FIDataRange(strAddDays, iSO8601Date), keyMaterials, iSO8601Date, str, "1.1.3"), serializedKeyPairGenerateKeyPair);
    }

    private static SimpleDateFormat getSimpleDateFormat() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());
    }
}
