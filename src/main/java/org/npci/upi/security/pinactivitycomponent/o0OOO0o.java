package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import com.aa.util.encryption.AESHelper;
import easypay.manager.Constants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;
import kotlin.UByte;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class o0OOO0o {
    public o0OOO0o(Context context) {
    }

    public String OooO(String str) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-1");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        byte[] bArrDigest = messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArrDigest) {
            sb2.append(String.format("%02x", Byte.valueOf(b10)));
        }
        return sb2.substring(0, 35);
    }

    public byte[] OooO00o(String str, String str2) {
        try {
            byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArrOooO00o);
            return messageDigest.digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception unused) {
            return null;
        }
    }

    public String OooO0O0(String str) {
        return OooOO0O.OooO0OO(OooO00o(str), 2);
    }

    public String OooO0OO(String str, String str2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String[] strArrSplit = str.split("\\|");
        byte[] bArrOooO00o = OooOO0O.OooO00o(strArrSplit[0], 2);
        byte[] bArrOooO00o2 = OooOO0O.OooO00o(str2, 2);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(2, new SecretKeySpec(bArrOooO00o2, Constants.ALGTHM_TYPE_AES), new GCMParameterSpec(128, OooOO0O.OooO00o(strArrSplit[1], 2)));
        return new String(cipher.doFinal(bArrOooO00o));
    }

    public String OooO0Oo(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bytes = str.getBytes();
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        byte[] bArrOooO0O0 = OooO0O0();
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, new SecretKeySpec(bArrOooO00o, Constants.ALGTHM_TYPE_AES), new GCMParameterSpec(128, bArrOooO0O0));
        return OooOO0O.OooO0OO(cipher.doFinal(bytes), 2) + "|" + OooOO0O.OooO0OO(bArrOooO0O0, 2);
    }

    public String OooO0o(String str) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 12);
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        builder.setAttestationChallenge(simpleDateFormat.format(date).getBytes());
        keyPairGenerator.initialize(builder.setKeySize(256).setDigests("SHA-256").setAlgorithmParameterSpec(new ECGenParameterSpec(OooOOO.OooO0O0)).setUserAuthenticationRequired(false).setCertificateSubject(new X500Principal("CN=NPCI_CERT")).setCertificateSerialNumber(BigInteger.ONE).build());
        KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
        PrivateKey privateKey = keyPairGenKeyPair.getPrivate();
        if (((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware()) {
            return OooOO0O.OooO0OO(keyPairGenKeyPair.getPublic().getEncoded(), 2);
        }
        throw new InvalidKeySpecException("TEE is unavailable");
    }

    public String OooO0o0(String str) {
        return OooOO0O.OooO0OO(str.getBytes(StandardCharsets.UTF_8), 2);
    }

    public String OooO0oO(String str) {
        String strOooOOOO = OooOOOO(OooOO0O.OooO0OO(OooO00o(str), 2));
        oo0o0Oo.OooO0O0(str, strOooOOOO);
        return strOooOOOO;
    }

    public SecretKey OooO0oo(String str) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES, "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes("GCM").setUserAuthenticationRequired(false).setEncryptionPaddings("NoPadding").build());
            return keyGenerator.generateKey();
        } catch (Exception e10) {
            throw new RuntimeException("Failed to create symmetric key ", e10);
        }
    }

    public X509Certificate OooOO0(String str) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(str.getBytes());
            try {
                X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(byteArrayInputStream);
                byteArrayInputStream.close();
                return x509Certificate;
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
    }

    public String OooOO0O(String str) {
        return "2.0-01-" + o000O00O.OooO00o(str);
    }

    public String OooOO0o(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Certificate[] certificateChain = keyStore.getCertificateChain(str);
        ArrayList arrayList = new ArrayList();
        if (certificateChain == null) {
            throw new CertificateException("Unable to get certificate chain");
        }
        ArrayList arrayList2 = new ArrayList(certificateChain.length);
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        int i10 = 0;
        for (Certificate certificate : certificateChain) {
            arrayList2.add(certificateFactory.generateCertificate(new ByteArrayInputStream(certificate.getEncoded())));
        }
        int size = arrayList2.size();
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            Certificate certificate2 = (Certificate) obj;
            if (certificate2 instanceof X509Certificate) {
                arrayList.add((X509Certificate) certificate2);
            }
        }
        return OooO00o(arrayList);
    }

    public PublicKey OooOOO(String str) {
        return KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(OooOO0O.OooO00o(str.getBytes(StandardCharsets.UTF_8), 2)));
    }

    public byte[] OooOOO0(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) Integer.parseInt(str.substring(i11, i11 + 2), 16);
        }
        return bArr;
    }

    public String OooOOOO(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (Character.isAlphabetic(str.charAt(i10))) {
                sb2.append(str.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public byte[] OooO0O0(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, bArr3));
        return cipher.doFinal(bArr);
    }

    public byte[] OooO00o(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (NoSuchAlgorithmException e10) {
            o000Oo0.OooO00o("CommonLibrary", e10);
            return null;
        }
    }

    public Boolean OooO0O0(String str, String str2, PublicKey publicKey) {
        try {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
            Signature signature = Signature.getInstance(OooOOO.OooO00o);
            signature.initVerify(publicKey);
            signature.update(bytes);
            return Boolean.valueOf(signature.verify(bArrOooO00o));
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public String OooO00o(String str, Boolean bool) throws InvalidKeySpecException, NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
        KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 12);
        int i10 = Build.VERSION.SDK_INT;
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
        builder.setAttestationChallenge(simpleDateFormat.format(date).getBytes());
        if (i10 >= 30) {
            builder.setUserAuthenticationParameters(15, 3);
        } else {
            builder.setUserAuthenticationValidityDurationSeconds(15);
        }
        keyPairGenerator.initialize(builder.setKeySize(EmiUtil.EMI_PLAN_REQUEST_CODE).setDigests("SHA-512").setUserAuthenticationRequired(bool.booleanValue()).setSignaturePaddings("PSS").setCertificateSubject(new X500Principal("CN=NPCI_CERT")).setCertificateSerialNumber(BigInteger.ONE).build());
        KeyPair keyPairGenKeyPair = keyPairGenerator.genKeyPair();
        PrivateKey privateKey = keyPairGenKeyPair.getPrivate();
        if (((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware()) {
            return OooOO0O.OooO0OO(keyPairGenKeyPair.getPublic().getEncoded(), 2);
        }
        throw new InvalidKeySpecException("TEE is unavailable");
    }

    public Boolean OooO0OO(String str, String str2, PublicKey publicKey) {
        try {
            return Boolean.valueOf(OfflineNativeDefenderService.getInstance().verifyEcSignature(str, str2, publicKey));
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public String OooO0Oo(String str) {
        return new String(OooOO0O.OooO00o(str, 2), StandardCharsets.UTF_8);
    }

    public JSONObject OooO0OO(o00O00O o00o00o) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("exceptionCount", "" + o00o00o.OooO0o0("exceptionLogs"));
        } catch (JSONException unused) {
        }
        try {
            JSONObject jSONObjectOooO0o0 = o00o00o.OooO0o0();
            jSONObject.put("debitCount", jSONObjectOooO0o0.optString("debitCount", "0"));
            jSONObject.put("creditCount", jSONObjectOooO0o0.optString("creditCount", "0"));
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public String OooO0O0(String str, String str2, Boolean bool) {
        try {
            return OooOO0O.OooO0OO(OfflineNativeDefenderService.getInstance().signWithKey(str, str2, bool.booleanValue()), 2);
        } catch (Exception e10) {
            o000Oo0.OooO00o("NativeDefenderLog", e10.getMessage());
            return "";
        }
    }

    public byte[] OooO0O0() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            byte[] bArr = new byte[Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM).getBlockSize()];
            secureRandom.nextBytes(bArr);
            return bArr;
        } catch (Exception unused) {
            byte[] bArr2 = new byte[16];
            secureRandom.nextBytes(bArr2);
            return bArr2;
        }
    }

    public JSONObject OooO0OO(String str) {
        return new JSONObject(new String(OooOO0O.OooO00o(str, 2), StandardCharsets.UTF_8));
    }

    public int OooO0O0(o00O00O o00o00o) {
        return o00o00o.OooO0o0("transactionLogs") + o00o00o.OooO0o0("exceptionLogs");
    }

    public static String OooO0O0(String str, String str2) throws NoSuchAlgorithmException {
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(bArrOooO00o);
        byte[] bArrDigest = messageDigest.digest(str.getBytes());
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArrDigest) {
            String hexString = Integer.toHexString(b10 & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public final String OooO00o(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            X509Certificate x509Certificate = (X509Certificate) it2.next();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("-----BEGIN CERTIFICATE-----\n");
            sb3.append(new String(OooOO0O.OooO0O0(x509Certificate.getEncoded(), 0)));
            sb3.append("-----END CERTIFICATE-----\n");
            sb2.append((CharSequence) sb3);
        }
        return OooO0o0(sb2.toString());
    }

    public SecretKey OooO00o() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
        keyGenerator.init(256);
        return keyGenerator.generateKey();
    }

    public byte[] OooO00o(byte[] bArr, byte[] bArr2, byte[] bArr3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, Constants.ALGTHM_TYPE_AES);
        Cipher cipher = Cipher.getInstance(AESHelper.AES_GCM_ALGORITHM);
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, bArr3));
        return cipher.doFinal(bArr);
    }

    public String OooO00o(String str, PublicKey publicKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bytes = str.getBytes();
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
        cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT));
        return OooOO0O.OooO0OO(cipher.doFinal(bytes), 2);
    }

    public String OooO00o(String str, String str2, SecretKey secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        Cipher cipher = Cipher.getInstance(str);
        cipher.init(1, secretKey);
        byte[] iv = cipher.getIV();
        return OooOO0O.OooO0OO(cipher.doFinal(bytes), 2) + "|" + OooOO0O.OooO0OO(iv, 2);
    }

    public String OooO00o(String str, String str2, SecretKey secretKey, String str3) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        byte[] bArrOooO00o2 = OooOO0O.OooO00o(str3, 2);
        Cipher cipher = Cipher.getInstance(str);
        cipher.init(2, secretKey, new GCMParameterSpec(128, bArrOooO00o2));
        return new String(cipher.doFinal(bArrOooO00o), StandardCharsets.UTF_8);
    }

    public Boolean OooO00o(String str, String str2, PublicKey publicKey) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        byte[] bArrOooO00o = OooOO0O.OooO00o(str2, 2);
        Signature signature = Signature.getInstance("SHA512withRSA/PSS");
        signature.initVerify(publicKey);
        signature.update(bytes);
        return Boolean.valueOf(signature.verify(bArrOooO00o));
    }

    public Boolean OooO00o(String str, String str2, String str3) {
        String str4;
        if (str3.equals("ERUPEE")) {
            str4 = "c2lnbmVyLWVydXBlZS5jcnQ=";
        } else {
            str4 = "c2lnbmVyLXVwaS5jcnQ=";
        }
        try {
            return OooO00o(str, str2, o00Ooo.OooO0O0(new String(OooOO0O.OooO00o(str4, 2))).getPublicKey());
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public Boolean OooO00o(JSONObject jSONObject, String str, String str2, String str3) {
        try {
            return OooO00o(jSONObject.getString(str2), jSONObject.getString(str3), str);
        } catch (JSONException unused) {
            return Boolean.FALSE;
        }
    }

    public Boolean OooO00o(X509Certificate x509Certificate, String str, String str2) {
        try {
            try {
                x509Certificate.verify(OooOO0(str).getPublicKey());
                return Boolean.TRUE;
            } catch (Exception unused) {
                x509Certificate.verify(OooOO0(str2).getPublicKey());
                return Boolean.TRUE;
            }
        } catch (Exception unused2) {
            return Boolean.FALSE;
        }
    }

    public boolean OooO00o(String str, String str2, String str3, String str4, Context context) {
        try {
            boolean z10 = context.getSharedPreferences("DataERUPEE", 0).getBoolean("EC_SUPPORTED", false);
            String strOooO0OO = OooOO0O.OooO0OO(OooO00o(str2, str3), 0);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            PublicKey publicKey = keyStore.getCertificate(str + "-SIGNATURE").getPublicKey();
            if (z10) {
                return OooO0O0(strOooO0OO, str4, publicKey).booleanValue();
            }
            return OooO00o(strOooO0OO, str4, publicKey).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public String OooO00o(String str, String str2, String str3, Boolean bool, Context context) {
        try {
            boolean z10 = context.getSharedPreferences("DataERUPEE", 0).getBoolean("EC_SUPPORTED", false);
            o000Oo0.OooO00o("isECSupported = " + z10);
            String strOooO0OO = OooOO0O.OooO0OO(OooO00o(str2, str3), 0);
            if (bool.booleanValue()) {
                if (z10) {
                    OooO0o(str + "-SIGNATURE");
                } else {
                    OooO00o(str + "-SIGNATURE", Boolean.FALSE);
                }
            }
            if (z10) {
                return OooO00o(strOooO0OO, str + "-SIGNATURE", Boolean.TRUE);
            }
            return OooO00o(strOooO0OO, str + "-SIGNATURE", Boolean.FALSE);
        } catch (Exception e10) {
            o000Oo0.OooO00o("NativeDefenderLog", e10.getMessage());
            return "";
        }
    }

    public Boolean OooO00o(Context context) {
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        int iCheckPermission = packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", packageName);
        if (packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", packageName) != 0 && iCheckPermission != 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(((LocationManager) context.getSystemService("location")).isProviderEnabled("gps"));
    }

    public Boolean OooO00o(X509Certificate x509Certificate) {
        try {
            x509Certificate.checkValidity();
            return Boolean.TRUE;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public String OooO00o(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Integer.valueOf(b10 & UByte.MAX_VALUE)));
        }
        return sb2.toString();
    }

    public JSONObject OooO00o(o00O00O o00o00o, String str, String str2, String str3) throws JSONException {
        String str4;
        JSONObject jSONObject = new JSONObject();
        if (str2.equals("denyList")) {
            str4 = "ServerDenyList";
        } else {
            str4 = "ServerRiskParams";
        }
        JSONObject jSONObject2 = new JSONObject(o00o00o.OooO0Oo(str4));
        boolean zBooleanValue = OooO00o(jSONObject2, str, str2, str3).booleanValue();
        jSONObject.put("isSignatureVerified", zBooleanValue);
        if (zBooleanValue) {
            if (str2.equals("denyList")) {
                jSONObject.put(str2, OooO0Oo(jSONObject2.getString(str2)));
                return jSONObject;
            }
            jSONObject.put(str2, OooO0OO(jSONObject2.getString(str2)));
        }
        return jSONObject;
    }

    public void OooO00o(o00O00O o00o00o) throws OooOo00 {
        oOO00O ooo00oOooO00o = oOO00O.OooO00o(o00o00o);
        ooo00oOooO00o.OooO00o();
        try {
            ooo00oOooO00o.OooO00o(true);
            if (OooO0O0(o00o00o) >= 1) {
                throw new OooOo00("LOGS_SYNC_REQUIRED");
            }
        } catch (o000OO0O.OooO00o e10) {
            if (e10.getMessage().equals("Invalid State")) {
                throw new OooOo00("INVALID_STATE");
            }
            throw new OooOo00("TECHNICAL_ERROR");
        }
    }

    public String OooO00o(String str, String str2, Boolean bool) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        Signature signature;
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        PrivateKey privateKey = (PrivateKey) keyStore.getKey(str2, null);
        if (bool.booleanValue()) {
            signature = Signature.getInstance(OooOOO.OooO00o);
        } else {
            signature = Signature.getInstance("SHA512withRSA/PSS");
        }
        signature.initSign(privateKey);
        signature.update(str.getBytes(StandardCharsets.UTF_8));
        return OooOO0O.OooO0OO(signature.sign(), 2);
    }
}
