package org.npci.upi.security.pinactivitycomponent;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.spec.ECGenParameterSpec;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import javax.security.auth.x500.X500Principal;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Oooo0 {
    public static Oooo0 OooO00o;

    public static boolean OooO0O0() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/bin/.ext/.su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i10 = 0; i10 < 11; i10++) {
            if (new File(strArr[i10]).exists()) {
                return true;
            }
        }
        return false;
    }

    public static boolean OooO0OO() {
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", SFMiYa.BINARY_SU});
            try {
                boolean z10 = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
                processExec.destroy();
                return z10;
            } catch (Throwable unused) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return false;
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
    }

    public static Oooo0 OooO0Oo() {
        if (OooO00o == null) {
            OooO00o = new Oooo0();
        }
        return OooO00o;
    }

    public static boolean OooO0o0() {
        return OooO00o() || OooO0O0() || OooO0OO();
    }

    public String OooO00o(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("DataERUPEE", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (sharedPreferences.contains("EC_SUPPORTED")) {
            return OooO00o(sharedPreferences.getBoolean("EC_SUPPORTED", false)).toString();
        }
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC", "AndroidKeyStore");
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("TEE_EC_CHECK", 12);
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.ORDER_SUMMARY_TIME_ZONE_FORMAT));
            builder.setAttestationChallenge(simpleDateFormat.format(date).getBytes());
            keyPairGenerator.initialize(builder.setKeySize(256).setDigests("SHA-256").setAlgorithmParameterSpec(new ECGenParameterSpec(OooOOO.OooO0O0)).setUserAuthenticationRequired(false).setCertificateSubject(new X500Principal("CN=NPCI_CERT")).setCertificateSerialNumber(BigInteger.ONE).build());
            PrivateKey privateKey = keyPairGenerator.genKeyPair().getPrivate();
            boolean zIsInsideSecureHardware = ((KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class)).isInsideSecureHardware();
            editorEdit.putBoolean("EC_SUPPORTED", true);
            editorEdit.commit();
            return OooO00o(zIsInsideSecureHardware).toString();
        } catch (Exception e10) {
            o000Oo0.OooO0O0("Exception in checkDeviceSupport");
            o000Oo0.OooO00o(e10);
            editorEdit.putBoolean("EC_SUPPORTED", false);
            editorEdit.commit();
            return OooO00o(false).toString();
        }
    }

    public final JSONObject OooO00o(boolean z10) {
        try {
            boolean zOooO0o0 = OooO0o0();
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("supportedFeatures", OooO00o(zOooO0o0, z10));
            jSONObject.putOpt("isDeviceRooted", String.valueOf(zOooO0o0));
            return jSONObject;
        } catch (JSONException unused) {
            return new JSONObject();
        }
    }

    public final JSONArray OooO00o(boolean z10, boolean z11) {
        JSONArray jSONArray = new JSONArray();
        if (!z10) {
            if (z11) {
                jSONArray.put("UPI");
                jSONArray.put("UPI-BioMetrics");
                jSONArray.put("UPI-Lite");
                jSONArray.put("UPI-LiteX");
                jSONArray.put("ERUPEE");
                jSONArray.put("ERUPEE-Offline");
                return jSONArray;
            }
            jSONArray.put("UPI");
            jSONArray.put("UPI-Lite");
        }
        return jSONArray;
    }

    public static boolean OooO00o() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }
}
