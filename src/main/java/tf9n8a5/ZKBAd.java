package tf9n8a5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import klo.yui.bnm.NativeInteractor;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.common.helper.LogUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZKBAd {
    public static Intent aXYSYCVY(Context context) {
        if (eLbhX59K(context, SFConstants.COM_ANDROID_VENDING)) {
            return new Intent("android.intent.action.VIEW", Uri.parse(NativeInteractor.INSTANCE.getNavigationPlayStoreUrl() + context.getPackageName())).setPackage(SFConstants.COM_ANDROID_VENDING);
        }
        if (!eLbhX59K(context, "com.huawei.appmarket")) {
            return null;
        }
        return new Intent("android.intent.action.VIEW", Uri.parse("appmarket://details?id=" + context.getPackageName())).setPackage("com.huawei.appmarket");
    }

    public static boolean eLbhX59K(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L));
                return true;
            }
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SettingsIntentProvider", e10.toString(), null, 4, null);
            return false;
        }
    }

    public static Intent eszJ2B0a(int i10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 != 5) {
            if (i10 == 11) {
                return zDWsfFRp(context);
            }
            if (i10 == 35) {
                return new Intent().setComponent(new ComponentName("com.android.settings", "com.android.settings.DeviceAdminSettings"));
            }
            if (i10 == 41) {
                return new Intent("android.settings.DATE_SETTINGS");
            }
            if (i10 == 44) {
                return new Intent("android.settings.ACCESSIBILITY_SETTINGS");
            }
            if (i10 != 46) {
                if (i10 != 217) {
                    if (i10 == 24) {
                        return new Intent("android.settings.VPN_SETTINGS");
                    }
                    if (i10 != 25 && i10 != 30) {
                        if (i10 != 31) {
                            return null;
                        }
                        return new Intent("android.app.action.SET_NEW_PASSWORD");
                    }
                }
            }
            return new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS");
        }
        return aXYSYCVY(context);
    }

    public static Intent zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("com.android.settings.TRUSTED_CREDENTIALS_USER");
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            intent.setAction("android.settings.SECURITY_SETTINGS");
        }
        if (intent.resolveActivity(context.getPackageManager()) == null) {
            intent.setAction("android.settings.SETTINGS");
        }
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            intent.getAction();
            logUtil.getClass();
            return intent;
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "SettingsIntentProvider", e10.toString(), null, 4, null);
            try {
                return new Intent("android.settings.SETTINGS");
            } catch (Exception e11) {
                LogUtil.error$default(LogUtil.INSTANCE, "SettingsIntentProvider", e11.toString(), null, 4, null);
                return intent;
            }
        }
    }
}
