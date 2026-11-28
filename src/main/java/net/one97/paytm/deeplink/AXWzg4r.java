package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AXWzg4r {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String value, String source) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = value;
            this.aXYSYCVY = source;
        }

        public final String aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "ResolvedReferrer(value=" + this.eszJ2B0a + ", source=" + this.aXYSYCVY + ")";
        }
    }

    public static final String aXYSYCVY(String str) {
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

    public static final MY3jR eLbhX59K(Intent intent) {
        if (intent == null) {
            return new MY3jR("", p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        }
        if (intent.hasExtra("android.intent.extra.REFERRER")) {
            return rjljd6i(intent, null, false);
        }
        intent.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://unknown_new_intent"));
        return new MY3jR("android-app://unknown_new_intent", "unknown_new_intent");
    }

    public static final void ivfTYNl(Context context, String str, MY3jR resolved, String entryActivity, String launchMode) {
        String str2 = "";
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        Intrinsics.checkNotNullParameter(entryActivity, "entryActivity");
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        try {
            String host = Uri.parse(str).getHost();
            if (host != null) {
                str2 = host;
            }
        } catch (Exception unused) {
        }
        try {
            p066c2.MY3jR.qLLw0g(new p466p6.Lx1jI(GAUtil.KEY_CUSTOM_EVENT, MapsKt.hashMapOf(TuplesKt.to("event_action", "deeplink_origin"), TuplesKt.to("event_label", resolved.aXYSYCVY()), TuplesKt.to("event_label2", str2), TuplesKt.to("event_label3", entryActivity), TuplesKt.to("event_label4", resolved.eszJ2B0a()), TuplesKt.to("event_label5", launchMode), TuplesKt.to("event_label6", str), TuplesKt.to("event_label7", zPJpxWz(context, resolved.aXYSYCVY()))), 0));
            resolved.eszJ2B0a();
            resolved.aXYSYCVY();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final CharSequence oZ7qYn(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final void q1ORKN(Context context, Intent intent, String str) {
        if (intent == null) {
            return;
        }
        String strAXYSYCVY = aXYSYCVY(str);
        if (strAXYSYCVY.length() == 0) {
            return;
        }
        intent.putExtra("android.intent.extra.REFERRER", Uri.parse(strAXYSYCVY));
        intent.putExtra("android.intent.extra.REFERRER_NAME", qLLw0g(context, strAXYSYCVY));
    }

    public static final String qLLw0g(Context context, String str) {
        String strZDWsfFRp = zDWsfFRp(str);
        if (strZDWsfFRp != null && context != null) {
            try {
                AXWzg4r aXWzg4r = eszJ2B0a;
                PackageManager packageManager = context.getPackageManager();
                Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
                String strOsx7Pl0E = aXWzg4r.osx7Pl0E(packageManager, strZDWsfFRp);
                return strOsx7Pl0E == null ? "" : strOsx7Pl0E;
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    public static final MY3jR rjljd6i(Intent intent, Uri uri, boolean z10) {
        String strAXYSYCVY;
        if (intent == null || !intent.hasExtra("android.intent.extra.REFERRER")) {
            strAXYSYCVY = "";
        } else {
            Bundle extras = intent.getExtras();
            Object obj = extras != null ? extras.get("android.intent.extra.REFERRER") : null;
            if (obj != null) {
                strAXYSYCVY = aXYSYCVY(obj.toString());
            } else {
                strAXYSYCVY = "";
            }
        }
        if (!TextUtils.isEmpty(strAXYSYCVY)) {
            return new MY3jR(strAXYSYCVY, Intrinsics.areEqual("android-app://unknown_new_intent", strAXYSYCVY) ? "unknown_new_intent" : "extra");
        }
        if (!z10 || uri == null) {
            return new MY3jR("", p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new MY3jR(string, "system");
    }

    public static final String zDWsfFRp(String str) {
        String strAXYSYCVY = aXYSYCVY(str);
        if (StringsKt.isBlank(strAXYSYCVY)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(strAXYSYCVY);
            if (!StringsKt.equals("android-app", uri.getScheme(), true)) {
                return null;
            }
            String authority = uri.getAuthority();
            if (authority == null) {
                authority = uri.getHost();
            }
            if (authority != null && !StringsKt.isBlank(authority) && !Intrinsics.areEqual(authority, "unknown_new_intent")) {
                return authority;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static final String zPJpxWz(Context context, String str) {
        String strZDWsfFRp = zDWsfFRp(str);
        if (strZDWsfFRp != null && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                AXWzg4r aXWzg4r = eszJ2B0a;
                Intrinsics.checkNotNull(packageManager);
                String strOsx7Pl0E = aXWzg4r.osx7Pl0E(packageManager, strZDWsfFRp);
                String str2 = "";
                if (strOsx7Pl0E == null) {
                    strOsx7Pl0E = "";
                }
                String strDUI84 = aXWzg4r.dUI84(packageManager, strZDWsfFRp);
                if (strDUI84 != null) {
                    str2 = strDUI84;
                }
                return strOsx7Pl0E + "|" + str2;
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return "|";
    }

    public final String dUI84(PackageManager packageManager, String str) {
        Signature[] apkContentsSigners;
        Signature signature;
        byte[] byteArray;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageManager.getPackageInfo(str, 134217728).signingInfo;
            apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
        } else {
            apkContentsSigners = packageManager.getPackageInfo(str, 64).signatures;
        }
        if (apkContentsSigners == null || (signature = (Signature) ArraysKt.firstOrNull(apkContentsSigners)) == null || (byteArray = signature.toByteArray()) == null) {
            return null;
        }
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(byteArray);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: net.one97.paytm.deeplink.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AXWzg4r.oZ7qYn(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final String osx7Pl0E(PackageManager packageManager, String str) {
        return Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(str).getInstallingPackageName() : packageManager.getInstallerPackageName(str);
    }
}
