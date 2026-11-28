package vu;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import java.io.File;
import java.security.PrivateKey;
import java.security.spec.MGF1ParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import klo.yui.bnm.NativeInteractor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class O5Z56VT6 {
    public static String aXYSYCVY(SharedPreferences sharedPreferences) {
        String string;
        try {
            p164fa.MY3jR mY3jR = new p164fa.MY3jR();
            NativeInteractor nativeInteractor = NativeInteractor.INSTANCE;
            String strELbhX59K = mY3jR.eLbhX59K("KEY_UUID", nativeInteractor.str31());
            String str = "";
            if (strELbhX59K.length() != 0 && (string = sharedPreferences.getString(strELbhX59K, "")) != null) {
                str = string;
            }
            PrivateKey privateKeyZDWsfFRp = p164fa.AAnYcst.zDWsfFRp(nativeInteractor.getRSAPvtKey());
            if (str.length() != 0 && privateKeyZDWsfFRp != null) {
                OAEPParameterSpec oAEPParameterSpec = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT);
                Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
                cipher.init(2, privateKeyZDWsfFRp, oAEPParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 0));
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                return new String(bArrDoFinal, Charsets.UTF_8);
            }
            return null;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "LegacyEncPrefMigration", "recover legacy key failed: " + e10, null, 4, null);
            return null;
        }
    }

    public static String eLbhX59K(SharedPreferences sharedPreferences, String str, String str2) {
        String string;
        p164fa.MY3jR mY3jR = new p164fa.MY3jR();
        String strELbhX59K = mY3jR.eLbhX59K(str2, str);
        String str3 = "";
        if (strELbhX59K.length() != 0 && (string = sharedPreferences.getString(strELbhX59K, "")) != null) {
            str3 = string;
        }
        if (str3.length() == 0) {
            return null;
        }
        return mY3jR.eszJ2B0a(str3, str);
    }

    public static File eszJ2B0a(Context context) {
        return new File("/data/data/" + context.getPackageName() + "/shared_prefs/encryptsecretkey_new.xml");
    }

    public static void ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eszJ2B0a(context).exists()) {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("encryptsecretkey_new", 0);
                Intrinsics.checkNotNull(sharedPreferences);
                String strAXYSYCVY = aXYSYCVY(sharedPreferences);
                if (strAXYSYCVY == null || strAXYSYCVY.length() == 0) {
                    LogUtil.error$default(LogUtil.INSTANCE, "LegacyEncPrefMigration", "legacy AES key unavailable; nothing migrated", null, 4, null);
                } else {
                    zDWsfFRp(sharedPreferences, strAXYSYCVY);
                }
            } catch (Exception e10) {
                LogUtil.error$default(LogUtil.INSTANCE, "LegacyEncPrefMigration", "legacy migration failed: " + e10, null, 4, null);
            } finally {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Result.m429constructorimpl(Boolean.valueOf(context.deleteSharedPreferences("encryptsecretkey_new")));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
    }

    public static void zDWsfFRp(SharedPreferences sharedPreferences, String str) {
        String clientSecret = eLbhX59K(sharedPreferences, str, "client_secret");
        if (clientSecret != null && clientSecret.length() > 0) {
            Intrinsics.checkNotNullParameter(clientSecret, "clientSecret");
            U080F.uTIfLNK0(clientSecret, "client_secret");
        }
        String strELbhX59K = eLbhX59K(sharedPreferences, str, "app_protectt_handshake");
        if (strELbhX59K != null && StringsKt.equals(strELbhX59K, "true", true)) {
            U080F.uTIfLNK0(Boolean.TRUE, "app_protectt_handshake");
        }
        String strELbhX59K2 = eLbhX59K(sharedPreferences, str, "app_protectt_custRefIdAPI");
        if (strELbhX59K2 == null || strELbhX59K2.length() <= 0) {
            return;
        }
        Intrinsics.checkNotNull(strELbhX59K2);
        U080F.uTIfLNK0(strELbhX59K2, "app_protectt_custRefIdAPI");
    }
}
