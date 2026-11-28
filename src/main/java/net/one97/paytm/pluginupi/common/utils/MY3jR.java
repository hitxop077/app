package net.one97.paytm.pluginupi.common.utils;

import Mj.UpiCredsAllowed;
import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import easypay.manager.Constants;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Iterator;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.utils.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1878MY3jR {
        void aXYSYCVY();

        void eLbhX59K(String str);

        void eszJ2B0a();
    }

    public final boolean aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            O0DWnU.eszJ2B0a("BiometricManager", "Creating biometric invalidation key");
            if (!zPJpxWz(context)) {
                O0DWnU.aXYSYCVY("BiometricManager", "Cannot create key - biometrics not available");
                return false;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES, "AndroidKeyStore");
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder("biometric_change_detection_key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setUserAuthenticationRequired(true).setInvalidatedByBiometricEnrollment(true).build();
            Intrinsics.checkNotNullExpressionValue(keyGenParameterSpecBuild, "build(...)");
            keyGenerator.init(keyGenParameterSpecBuild);
            keyGenerator.generateKey();
            O0DWnU.eszJ2B0a("BiometricManager", "Biometric invalidation key created successfully");
            return true;
        } catch (Exception e10) {
            O0DWnU.eLbhX59K("BiometricManager", "Error creating biometric invalidation key", e10);
            return false;
        }
    }

    public final boolean dUI84() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias("biometric_change_detection_key");
        } catch (Exception e10) {
            O0DWnU.eLbhX59K("BiometricManager", "Error checking for biometric invalidation key", e10);
            return false;
        }
    }

    public final boolean eLbhX59K() {
        try {
            O0DWnU.eszJ2B0a("BiometricManager", "Deleting biometric invalidation key");
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias("biometric_change_detection_key")) {
                O0DWnU.eszJ2B0a("BiometricManager", "No biometric invalidation key found to delete");
                return true;
            }
            keyStore.deleteEntry("biometric_change_detection_key");
            O0DWnU.eszJ2B0a("BiometricManager", "Biometric invalidation key deleted successfully");
            return true;
        } catch (Exception e10) {
            O0DWnU.eLbhX59K("BiometricManager", "Error deleting biometric invalidation key", e10);
            return false;
        }
    }

    public final void eszJ2B0a(Context context, String bioAuthRef) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bioAuthRef, "bioAuthRef");
        if (!dUI84()) {
            mTWLV(context);
        }
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.eszJ2B0a.aXYSYCVY(context);
        try {
            JSONObject jSONObjectIvfTYNl = ivfTYNl(context);
            jSONObjectIvfTYNl.put(bioAuthRef, System.currentTimeMillis());
            aAnYcstAXYSYCVY.wtGiK9b("upi_bio_auth_ref_map", jSONObjectIvfTYNl.toString(), true);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final JSONObject ivfTYNl(Context context) {
        String strBsO5Vo = QLaNltKD.eszJ2B0a.aXYSYCVY(context).bsO5Vo("upi_bio_auth_ref_map", "", true);
        if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
            return new JSONObject();
        }
        try {
            return new JSONObject(strBsO5Vo);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return new JSONObject();
        }
    }

    public final boolean jAM6dcNA(SecretKey secretKey) {
        try {
            Cipher.getInstance("AES/CBC/PKCS7Padding").init(1, secretKey);
            O0DWnU.eszJ2B0a("BiometricManager", "Key test successful - biometrics unchanged");
            return false;
        } catch (KeyPermanentlyInvalidatedException unused) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - biometrics changed: KeyPermanentlyInvalidatedException");
            return true;
        } catch (InvalidAlgorithmParameterException unused2) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - biometrics changed: InvalidAlgorithmParameterException");
            return true;
        } catch (InvalidKeyException unused3) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - biometrics changed: InvalidKeyException");
            return true;
        } catch (BadPaddingException unused4) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - biometrics changed: BadPaddingException");
            return true;
        } catch (IllegalBlockSizeException unused5) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - requires authentication (biometrics unchanged): IllegalBlockSizeException");
            return false;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("BiometricManager", "Key test failed - biometrics likely changed: " + e10.getClass().getSimpleName() + " - " + e10.getMessage());
            return true;
        }
    }

    public final boolean mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        O0DWnU.eszJ2B0a("BiometricManager", "Setting up biometric change detection");
        eLbhX59K();
        return aXYSYCVY(context);
    }

    public final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            C6.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K(context, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH);
            aAnYcstELbhX59K.eTQUrp("bio_error_count", C6.AAnYcst.jAM6dcNA(aAnYcstELbhX59K, "bio_error_count", 0, false, 4, null) + 1, false);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final int osx7Pl0E(Context context) {
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            return mY3jR.eLbhX59K(context, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).rJCQt16("bio_error_count", 0, false);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return 0;
        }
    }

    public final boolean q1ORKN(Context context, String amount, Double d10, ArrayList arrayList, String str, NUIvmoc credType, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(credType, "credType");
        if (str == null || StringsKt.isBlank(str) || UpiGTMLoader.pv6OM().rjljd6i()) {
            return false;
        }
        boolean z10 = credType == NUIvmoc.BioAuth;
        boolean z11 = credType == NUIvmoc.ReqBalEnq;
        boolean z12 = credType == NUIvmoc.Collect;
        if (!z10 && !z11) {
            if (d10 == null) {
                return false;
            }
            Double doubleOrNull = StringsKt.toDoubleOrNull(amount);
            if (doubleOrNull != null && doubleOrNull.doubleValue() > d10.doubleValue()) {
                return false;
            }
        }
        if ((!z12 || (str2 != null && str2.length() != 0)) && arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(((UpiCredsAllowed) it2.next()).getCredsAllowedType(), net.one97.paytm.pluginupi.common.network.W7Cnq5.eszJ2B0a.eLbhX59K(), true)) {
                    return eszJ2B0a.zPJpxWz(context);
                }
            }
        }
        return false;
    }

    public final boolean qLLw0g(Context context, double d10) {
        Intrinsics.checkNotNullParameter(context, "context");
        double dEszJ2B0a = UpiGTMLoader.pv6OM().eszJ2B0a();
        if (dEszJ2B0a <= 0.0d || d10 <= dEszJ2B0a) {
            return zPJpxWz(context);
        }
        return false;
    }

    public final boolean rJCQt16(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return osx7Pl0E(context) >= UpiGTMLoader.pv6OM().eLbhX59K();
    }

    public final boolean rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ivfTYNl(context).length() > 0;
    }

    public final boolean uTIfLNK0() {
        return UpiGTMLoader.pv6OM().iQPti().contains(Build.MODEL);
    }

    public final boolean uYRSwDm(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        androidx.biometric.LNd998w lNd998wOZ7qYn = androidx.biometric.LNd998w.oZ7qYn(context);
        Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
        int iAXYSYCVY = lNd998wOZ7qYn.aXYSYCVY(15);
        return (iAXYSYCVY == 12 || iAXYSYCVY == 1 || iAXYSYCVY == 15) ? false : true;
    }

    public final void yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
            mY3jR.eLbhX59K(context, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).oZ7qYn("bio_error_count", false);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final Boolean zDWsfFRp(Context context, InterfaceC1878MY3jR interfaceC1878MY3jR) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            O0DWnU.eszJ2B0a("BiometricManager", "Starting silent biometric change detection");
            if (!zPJpxWz(context)) {
                O0DWnU.eszJ2B0a("BiometricManager", "Biometrics not available on device");
                if (interfaceC1878MY3jR != null) {
                    interfaceC1878MY3jR.eLbhX59K("Biometrics not available");
                }
                return null;
            }
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            Key key = keyStore.getKey("biometric_change_detection_key", null);
            SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
            if (secretKey == null) {
                O0DWnU.eszJ2B0a("BiometricManager", "No biometric detection key found - first time or biometrics were removed");
                if (interfaceC1878MY3jR != null) {
                    interfaceC1878MY3jR.aXYSYCVY();
                }
                return Boolean.TRUE;
            }
            if (jAM6dcNA(secretKey)) {
                O0DWnU.eszJ2B0a("BiometricManager", "Biometric enrollment has changed - key is invalid");
                if (interfaceC1878MY3jR != null) {
                    interfaceC1878MY3jR.aXYSYCVY();
                }
                z10 = true;
            } else {
                O0DWnU.eszJ2B0a("BiometricManager", "Biometric enrollment unchanged - key is valid");
                if (interfaceC1878MY3jR != null) {
                    interfaceC1878MY3jR.eszJ2B0a();
                }
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } catch (Exception e10) {
            O0DWnU.eLbhX59K("BiometricManager", "Error detecting biometric changes", e10);
            if (interfaceC1878MY3jR != null) {
                interfaceC1878MY3jR.eLbhX59K("Error: " + e10.getMessage());
            }
            return null;
        }
    }

    public final boolean zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (UpiGTMLoader.pv6OM().uTIfLNK0()) {
            return true;
        }
        androidx.biometric.LNd998w lNd998wOZ7qYn = androidx.biometric.LNd998w.oZ7qYn(context);
        Intrinsics.checkNotNullExpressionValue(lNd998wOZ7qYn, "from(...)");
        return lNd998wOZ7qYn.aXYSYCVY(15) == 0;
    }
}
