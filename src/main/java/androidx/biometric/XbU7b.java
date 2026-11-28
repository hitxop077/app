package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import easypay.manager.Constants;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static BiometricPrompt.CryptoObject aXYSYCVY(Cipher cipher) {
            return new BiometricPrompt.CryptoObject(cipher);
        }

        public static BiometricPrompt.CryptoObject eLbhX59K(Mac mac) {
            return new BiometricPrompt.CryptoObject(mac);
        }

        public static BiometricPrompt.CryptoObject eszJ2B0a(Signature signature) {
            return new BiometricPrompt.CryptoObject(signature);
        }

        public static Mac ivfTYNl(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getMac();
        }

        public static Signature osx7Pl0E(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getSignature();
        }

        public static Cipher zDWsfFRp(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getCipher();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static KeyGenParameterSpec.Builder aXYSYCVY(String str, int i10) {
            return new KeyGenParameterSpec.Builder(str, i10);
        }

        public static void eLbhX59K(KeyGenerator keyGenerator, KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
            keyGenerator.init(keyGenParameterSpec);
        }

        public static KeyGenParameterSpec eszJ2B0a(KeyGenParameterSpec.Builder builder) {
            return builder.build();
        }

        public static void ivfTYNl(KeyGenParameterSpec.Builder builder) {
            builder.setEncryptionPaddings("PKCS7Padding");
        }

        public static void zDWsfFRp(KeyGenParameterSpec.Builder builder) {
            builder.setBlockModes("CBC");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public static IdentityCredential aXYSYCVY(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getIdentityCredential();
        }

        public static BiometricPrompt.CryptoObject eszJ2B0a(IdentityCredential identityCredential) {
            return new BiometricPrompt.CryptoObject(identityCredential);
        }
    }

    public static N1vNRFSd.RFQ3AA8 aXYSYCVY(BiometricPrompt.CryptoObject cryptoObject) {
        IdentityCredential identityCredentialAXYSYCVY;
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipherZDWsfFRp = AAnYcst.zDWsfFRp(cryptoObject);
        if (cipherZDWsfFRp != null) {
            return new N1vNRFSd.RFQ3AA8(cipherZDWsfFRp);
        }
        Signature signatureOsx7Pl0E = AAnYcst.osx7Pl0E(cryptoObject);
        if (signatureOsx7Pl0E != null) {
            return new N1vNRFSd.RFQ3AA8(signatureOsx7Pl0E);
        }
        Mac macIvfTYNl = AAnYcst.ivfTYNl(cryptoObject);
        if (macIvfTYNl != null) {
            return new N1vNRFSd.RFQ3AA8(macIvfTYNl);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredentialAXYSYCVY = RFQ3AA8.aXYSYCVY(cryptoObject)) == null) {
            return null;
        }
        return new N1vNRFSd.RFQ3AA8(identityCredentialAXYSYCVY);
    }

    public static N1vNRFSd.RFQ3AA8 eLbhX59K(l5dlw2mg.MY3jR.N1vNRFSd n1vNRFSd) {
        if (n1vNRFSd == null) {
            return null;
        }
        Cipher cipherEszJ2B0a = n1vNRFSd.eszJ2B0a();
        if (cipherEszJ2B0a != null) {
            return new N1vNRFSd.RFQ3AA8(cipherEszJ2B0a);
        }
        Signature signatureELbhX59K = n1vNRFSd.eLbhX59K();
        if (signatureELbhX59K != null) {
            return new N1vNRFSd.RFQ3AA8(signatureELbhX59K);
        }
        Mac macAXYSYCVY = n1vNRFSd.aXYSYCVY();
        if (macAXYSYCVY != null) {
            return new N1vNRFSd.RFQ3AA8(macAXYSYCVY);
        }
        return null;
    }

    public static N1vNRFSd.RFQ3AA8 eszJ2B0a() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builderAXYSYCVY = MY3jR.aXYSYCVY("androidxBiometric", 3);
            MY3jR.zDWsfFRp(builderAXYSYCVY);
            MY3jR.ivfTYNl(builderAXYSYCVY);
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES, "AndroidKeyStore");
            MY3jR.eLbhX59K(keyGenerator, MY3jR.eszJ2B0a(builderAXYSYCVY));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new N1vNRFSd.RFQ3AA8(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException unused) {
            return null;
        }
    }

    public static l5dlw2mg.MY3jR.N1vNRFSd ivfTYNl(N1vNRFSd.RFQ3AA8 rfq3aa8) {
        if (rfq3aa8 == null) {
            return null;
        }
        Cipher cipherEszJ2B0a = rfq3aa8.eszJ2B0a();
        if (cipherEszJ2B0a != null) {
            return new l5dlw2mg.MY3jR.N1vNRFSd(cipherEszJ2B0a);
        }
        Signature signatureZDWsfFRp = rfq3aa8.zDWsfFRp();
        if (signatureZDWsfFRp != null) {
            return new l5dlw2mg.MY3jR.N1vNRFSd(signatureZDWsfFRp);
        }
        Mac macELbhX59K = rfq3aa8.eLbhX59K();
        if (macELbhX59K != null) {
            return new l5dlw2mg.MY3jR.N1vNRFSd(macELbhX59K);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            rfq3aa8.aXYSYCVY();
        }
        return null;
    }

    public static BiometricPrompt.CryptoObject zDWsfFRp(N1vNRFSd.RFQ3AA8 rfq3aa8) {
        IdentityCredential identityCredentialAXYSYCVY;
        if (rfq3aa8 == null) {
            return null;
        }
        Cipher cipherEszJ2B0a = rfq3aa8.eszJ2B0a();
        if (cipherEszJ2B0a != null) {
            return AAnYcst.aXYSYCVY(cipherEszJ2B0a);
        }
        Signature signatureZDWsfFRp = rfq3aa8.zDWsfFRp();
        if (signatureZDWsfFRp != null) {
            return AAnYcst.eszJ2B0a(signatureZDWsfFRp);
        }
        Mac macELbhX59K = rfq3aa8.eLbhX59K();
        if (macELbhX59K != null) {
            return AAnYcst.eLbhX59K(macELbhX59K);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredentialAXYSYCVY = rfq3aa8.aXYSYCVY()) == null) {
            return null;
        }
        return RFQ3AA8.eszJ2B0a(identityCredentialAXYSYCVY);
    }
}
