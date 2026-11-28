package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.ECGenParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.security.auth.x500.X500Principal;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class OooOOO0 {
    public KeyPair OooO00o(Context context, String str) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder(str, 12);
            if (Build.VERSION.SDK_INT >= 28 && OooO00o(context)) {
                o000Oo0.OooO00o("getKeyPair-hasStrongBoxSupport");
                builder.setIsStrongBoxBacked(true);
            }
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            builder.setAttestationChallenge(simpleDateFormat.format(date).getBytes());
            keyPairGenerator.initialize(builder.setKeySize(256).setDigests("SHA-256").setAlgorithmParameterSpec(new ECGenParameterSpec(OooOOO.OooO0O0)).setInvalidatedByBiometricEnrollment(true).setUserAuthenticationRequired(true).setCertificateSubject(new X500Principal("CN=NPCI_CERT")).setCertificateSerialNumber(BigInteger.ONE).build());
            return keyPairGenerator.genKeyPair();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public Signature OooO00o(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            PrivateKey privateKey = (PrivateKey) keyStore.getKey(str, null);
            Signature signature = Signature.getInstance(OooOOO.OooO00o);
            signature.initSign(privateKey);
            return signature;
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static boolean OooO00o(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore");
    }
}
