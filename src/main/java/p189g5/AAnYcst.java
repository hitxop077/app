package p189g5;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import p312k5.MY3jR;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static MY3jR eszJ2B0a;

    public static int aXYSYCVY(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return Math.round(((intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1) / (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1)) * 100.0f);
    }

    public static MY3jR eLbhX59K(Context context) {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        mY3jR.osx7Pl0E(null);
        eszJ2B0a.oZ7qYn(Build.MODEL);
        eszJ2B0a.ivfTYNl(zDWsfFRp(context));
        eszJ2B0a.rjljd6i(String.valueOf(Build.VERSION.SDK_INT));
        eszJ2B0a.dUI84(Build.MANUFACTURER);
        eszJ2B0a.zPJpxWz("android");
        return eszJ2B0a;
    }

    public static float eszJ2B0a() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public static int ivfTYNl() {
        return Math.round((eszJ2B0a() / osx7Pl0E()) * 100.0f);
    }

    public static float osx7Pl0E() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
    }

    public static String zDWsfFRp(Context context) {
        return XR9Xco.eszJ2B0a.aXYSYCVY(context);
    }
}
