package p100d6;

import Oa.zP.COsHXoE;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.paytm.notification.models.PaytmNotificationConfig;
import com.paytm.notification.models.request.DeviceDetails;
import kotlin.jvm.internal.Intrinsics;
import p282j6.Bv3FS;
import p466p6.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class MY3jR {
    public static String aXYSYCVY;
    public static DeviceDetails eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final DeviceDetails aXYSYCVY(Context context, PaytmNotificationConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        DeviceDetails deviceDetails = new DeviceDetails();
        eLbhX59K = deviceDetails;
        deviceDetails.setImei(zDWsfFRp(context));
        DeviceDetails deviceDetails2 = eLbhX59K;
        if (deviceDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails2 = null;
        }
        String str = Build.MODEL;
        deviceDetails2.setName(str);
        DeviceDetails deviceDetails3 = eLbhX59K;
        if (deviceDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails3 = null;
        }
        deviceDetails3.setModel(str);
        DeviceDetails deviceDetails4 = eLbhX59K;
        if (deviceDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails4 = null;
        }
        deviceDetails4.setOsVersion(Build.VERSION.RELEASE);
        DeviceDetails deviceDetails5 = eLbhX59K;
        if (deviceDetails5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails5 = null;
        }
        deviceDetails5.setManufacturer(Build.MANUFACTURER);
        DeviceDetails deviceDetails6 = eLbhX59K;
        if (deviceDetails6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails6 = null;
        }
        deviceDetails6.setCategory(eszJ2B0a(context));
        DeviceDetails deviceDetails7 = eLbhX59K;
        if (deviceDetails7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails7 = null;
        }
        deviceDetails7.setScreenResolution(osx7Pl0E(context));
        DeviceDetails deviceDetails8 = eLbhX59K;
        if (deviceDetails8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails8 = null;
        }
        deviceDetails8.setPlatform("android");
        DeviceDetails deviceDetails9 = eLbhX59K;
        if (deviceDetails9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails9 = null;
        }
        deviceDetails9.setBrand(Build.BRAND);
        DeviceDetails deviceDetails10 = eLbhX59K;
        if (deviceDetails10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails10 = null;
        }
        deviceDetails10.setIdentifier(ivfTYNl(context));
        DeviceDetails deviceDetails11 = eLbhX59K;
        if (deviceDetails11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails11 = null;
        }
        deviceDetails11.setLanguage(config.getAppLanguage());
        DeviceDetails deviceDetails12 = eLbhX59K;
        if (deviceDetails12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails12 = null;
        }
        deviceDetails12.setVersion(config.getAppVersion());
        DeviceDetails deviceDetails13 = eLbhX59K;
        if (deviceDetails13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
            deviceDetails13 = null;
        }
        deviceDetails13.setClient(config.getClientName());
        DeviceDetails deviceDetails14 = eLbhX59K;
        if (deviceDetails14 != null) {
            return deviceDetails14;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceDetails");
        return null;
    }

    public final DisplayMetrics eLbhX59K(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "Device display calculation failed", new Object[0]);
            return null;
        }
    }

    public final String eszJ2B0a(Context context) {
        try {
            DisplayMetrics displayMetricsELbhX59K = eLbhX59K(context);
            if (displayMetricsELbhX59K != null) {
                double d10 = displayMetricsELbhX59K.widthPixels;
                int i10 = displayMetricsELbhX59K.densityDpi;
                return Math.sqrt(Math.pow(d10 / ((double) i10), 2.0d) + Math.pow(((double) displayMetricsELbhX59K.heightPixels) / ((double) i10), 2.0d)) >= 7.0d ? "tablet" : "mobile";
            }
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "Device category calculation failed", new Object[0]);
        }
        return "mobile";
    }

    public final String osx7Pl0E(Context context) {
        DisplayMetrics displayMetricsELbhX59K = eLbhX59K(context);
        if (displayMetricsELbhX59K == null) {
            return null;
        }
        return displayMetricsELbhX59K.widthPixels + "x" + displayMetricsELbhX59K.heightPixels;
    }

    public final String zDWsfFRp(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            aXYSYCVY = string;
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return aXYSYCVY;
        } catch (Exception e10) {
            Bv3FS.eszJ2B0a.zDWsfFRp(LNd998w.MY3jR.PUSH_SIGNAL).zDWsfFRp(e10, "Device id not found  ", new Object[0]);
            return null;
        }
    }

    public final String ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, COsHXoE.DcyE);
        return zDWsfFRp(context);
    }
}
