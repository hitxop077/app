package hby71;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import besgcl9a.Qq2TyU2J;
import dwu4u.Gyx10a;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import ui8rywy.ItX6BnZf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F {
    public static final U080F eszJ2B0a = new U080F();
    public static final String aXYSYCVY = U080F.class.getCanonicalName();
    public static final long[] eLbhX59K = {300000, 900000, 1800000, BonusExtensionDefaults.MILLIS_PER_HOUR, p497q7.SFMiYa.QR_KEY_EXPIRE, 43200000, BonusExtensionDefaults.MILLIS_PER_DAY, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static final int aXYSYCVY(long j10) {
        if (btgy23u.MY3jR.zDWsfFRp(U080F.class)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            try {
                long[] jArr = eLbhX59K;
                if (i10 >= jArr.length || jArr[i10] >= j10) {
                    break;
                }
                i10++;
            } catch (Throwable th2) {
                btgy23u.MY3jR.aXYSYCVY(th2, U080F.class);
                return 0;
            }
        }
        return i10;
    }

    public static final void eLbhX59K(String activityName, VI3TfJlk vI3TfJlk, String str, Context context) {
        String string;
        if (btgy23u.MY3jR.zDWsfFRp(U080F.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            Intrinsics.checkNotNullParameter(context, "context");
            String str2 = "Unclassified";
            if (vI3TfJlk != null && (string = vI3TfJlk.toString()) != null) {
                str2 = string;
            }
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", str2);
            bundle.putString("fb_mobile_pckg_fp", eszJ2B0a.eszJ2B0a(context));
            bundle.putString("fb_mobile_app_cert_hash", tpm7hv.MY3jR.eszJ2B0a(context));
            Qq2TyU2J.MY3jR mY3jR = Qq2TyU2J.aXYSYCVY;
            Qq2TyU2J qq2TyU2JEszJ2B0a = mY3jR.eszJ2B0a(activityName, str, null);
            qq2TyU2JEszJ2B0a.zDWsfFRp("fb_mobile_activate_app", bundle);
            if (mY3jR.eLbhX59K() != besgcl9a.U080F.AAnYcst.EXPLICIT_ONLY) {
                qq2TyU2JEszJ2B0a.eszJ2B0a();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, U080F.class);
        }
    }

    public static final void ivfTYNl(String activityName, SFMiYa sFMiYa, String str) {
        long jLongValue;
        String string;
        if (btgy23u.MY3jR.zDWsfFRp(U080F.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activityName, "activityName");
            if (sFMiYa == null) {
                return;
            }
            Long lAXYSYCVY = sFMiYa.aXYSYCVY();
            long jLongValue2 = 0;
            if (lAXYSYCVY == null) {
                Long lIvfTYNl = sFMiYa.ivfTYNl();
                jLongValue = 0 - (lIvfTYNl == null ? 0L : lIvfTYNl.longValue());
            } else {
                jLongValue = lAXYSYCVY.longValue();
            }
            if (jLongValue < 0) {
                eszJ2B0a.zDWsfFRp();
                jLongValue = 0;
            }
            long jOsx7Pl0E = sFMiYa.osx7Pl0E();
            if (jOsx7Pl0E < 0) {
                eszJ2B0a.zDWsfFRp();
                jOsx7Pl0E = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", sFMiYa.eLbhX59K());
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format(Locale.ROOT, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(aXYSYCVY(jLongValue))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(locale, format, *args)");
            bundle.putString("fb_mobile_time_between_sessions", str2);
            VI3TfJlk vI3TfJlkDUI84 = sFMiYa.dUI84();
            String str3 = "Unclassified";
            if (vI3TfJlkDUI84 != null && (string = vI3TfJlkDUI84.toString()) != null) {
                str3 = string;
            }
            bundle.putString("fb_mobile_launch_source", str3);
            Long lIvfTYNl2 = sFMiYa.ivfTYNl();
            if (lIvfTYNl2 != null) {
                jLongValue2 = lIvfTYNl2.longValue();
            }
            bundle.putLong("_logTime", jLongValue2 / ((long) 1000));
            Qq2TyU2J.aXYSYCVY.eszJ2B0a(activityName, str, null).eLbhX59K("fb_mobile_deactivate_app", jOsx7Pl0E / 1000, bundle);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, U080F.class);
        }
    }

    public final String eszJ2B0a(Context context) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            String strStringPlus = Intrinsics.stringPlus("PCKGCHKSUM;", packageManager.getPackageInfo(context.getPackageName(), 0).versionName);
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(strStringPlus, null);
            if (string != null && string.length() == 32) {
                return string;
            }
            String strELbhX59K = VVpVRy.eLbhX59K(context, null);
            if (strELbhX59K == null) {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "pm.getApplicationInfo(context.packageName, 0)");
                strELbhX59K = VVpVRy.aXYSYCVY(applicationInfo.sourceDir);
            }
            sharedPreferences.edit().putString(strStringPlus, strELbhX59K).apply();
            return strELbhX59K;
        } catch (Exception unused) {
            return null;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return null;
        }
    }

    public final void zDWsfFRp() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Gyx10a.MY3jR mY3jR = Gyx10a.ivfTYNl;
            ItX6BnZf itX6BnZf = ItX6BnZf.APP_EVENTS;
            String str = aXYSYCVY;
            Intrinsics.checkNotNull(str);
            mY3jR.aXYSYCVY(itX6BnZf, str, "Clock skew detected");
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }
}
