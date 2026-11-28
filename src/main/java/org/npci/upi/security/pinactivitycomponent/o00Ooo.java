package org.npci.upi.security.pinactivitycomponent;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import androidx.biometric.N1vNRFSd;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Objects;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class o00Ooo {
    public static Boolean OooO00o(Context context) {
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
        if (!keyguardManager.isKeyguardSecure()) {
            context.startActivity(new Intent(context, (Class<?>) UserAuthInfoActivity.class));
        }
        return Boolean.valueOf(keyguardManager.isKeyguardSecure());
    }

    public static X509Certificate OooO0O0(String str) throws IOException, CertificateException {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        ClassLoader classLoader = o00Ooo.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        InputStream resourceAsStream = classLoader.getResourceAsStream(str);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(resourceAsStream);
            try {
                X509Certificate x509Certificate = (X509Certificate) certificateFactory.generateCertificate(bufferedInputStream);
                bufferedInputStream.close();
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                return x509Certificate;
            } catch (Throwable th2) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (resourceAsStream != null) {
                try {
                    resourceAsStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
            }
            throw th4;
        }
    }

    public static N1vNRFSd.LNd998w OooO00o(String str, String str2, String str3) {
        String str4;
        str3.getClass();
        String str5 = "Pay with Biometrics";
        if (str3.equals("rotate")) {
            str4 = "Re-Verify Biometrics";
        } else {
            str4 = !str3.equals("DS") ? "Register Biometrics" : "Pay with Biometrics";
        }
        if (str.equals("reqBalEnq")) {
            str5 = "Check Balance with Biometrics";
        } else if (!str.equals(SDKConstants.PUSH_FROM_COLLECT)) {
            str5 = str4;
        }
        return new N1vNRFSd.LNd998w.MY3jR().dUI84(str5).ivfTYNl(OooOOO.OooO0oo).eLbhX59K(true).aXYSYCVY(15).eszJ2B0a();
    }

    public static boolean OooO00o(String str) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(str)) {
                keyStore.deleteEntry(str);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String OooO00o(JSONObject jSONObject) {
        String str = jSONObject.optString("mobileNumber", "") + "|" + jSONObject.optString("appId", "") + "|" + jSONObject.optString(SDKConstants.PG_BIO_AUTH_REF, "");
        o000Oo0.OooO00o("BioAuth KeyStoreAlias " + str);
        return str;
    }
}
