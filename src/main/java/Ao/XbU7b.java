package Ao;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static final void aXYSYCVY(IntentPaymentModelClass model, W7Cnq5 result) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!StringsKt.isBlank(result.eszJ2B0a())) {
            model.iQJlO(result.eszJ2B0a());
        }
        if (StringsKt.isBlank(result.aXYSYCVY())) {
            return;
        }
        model.pe41HzYS(result.aXYSYCVY());
    }

    public static final String eLbhX59K(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "|", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return str;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x003e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068 A[PHI: r5
  0x0068: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v6 java.lang.String) binds: [B:34:0x005c, B:36:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void eszJ2B0a(IntentPaymentModelClass model, Bundle bundle, Context context) {
        String str;
        Object obj;
        Intrinsics.checkNotNullParameter(model, "model");
        if (bundle == null) {
            return;
        }
        String string = bundle.getString(SFMiYa.EXTRA_REFERRER);
        String string2 = (!bundle.containsKey("android.intent.extra.REFERRER") || (obj = bundle.get("android.intent.extra.REFERRER")) == null) ? null : obj.toString();
        if (string == null) {
            if (string2 != null || StringsKt.isBlank(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string = "";
            } else {
                string = string2;
            }
        } else {
            if (StringsKt.isBlank(string)) {
                string = null;
            }
            if (string == null) {
                if (string2 != null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                if (string2 == null) {
                    string = "";
                } else {
                    string = string2;
                }
            }
        }
        String strELbhX59K = eLbhX59K(string);
        if (!StringsKt.isBlank(strELbhX59K)) {
            model.iQJlO(strELbhX59K);
        }
        String string3 = bundle.getString("android.intent.extra.REFERRER_NAME");
        if (string3 == null || StringsKt.isBlank(string3)) {
            string3 = null;
        }
        if (string3 == null) {
            string3 = osx7Pl0E(context, strELbhX59K);
            str = StringsKt.isBlank(string3) ? null : string3;
        }
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        model.pe41HzYS(str);
    }

    public static final String osx7Pl0E(Context context, String str) {
        String strZDWsfFRp = zDWsfFRp(str);
        if (strZDWsfFRp == null || context == null) {
            return "";
        }
        try {
            XbU7b xbU7b = eszJ2B0a;
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String strIvfTYNl = xbU7b.ivfTYNl(packageManager, strZDWsfFRp);
            return strIvfTYNl == null ? "" : strIvfTYNl;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static final String zDWsfFRp(String str) {
        String strELbhX59K = eLbhX59K(str);
        if (StringsKt.isBlank(strELbhX59K)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(strELbhX59K);
            if (!StringsKt.equals("android-app", uri.getScheme(), true)) {
                return null;
            }
            String authority = uri.getAuthority();
            if (authority == null) {
                authority = uri.getHost();
            }
            if (authority != null && !StringsKt.isBlank(authority) && !Intrinsics.areEqual(authority, "unknown_new_intent") && !Intrinsics.areEqual(strELbhX59K, "android-app://unknown_new_intent")) {
                return authority;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String ivfTYNl(PackageManager packageManager, String str) {
        return Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(str).getInstallingPackageName() : packageManager.getInstallerPackageName(str);
    }
}
