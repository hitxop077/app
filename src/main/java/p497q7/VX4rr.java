package p497q7;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import fc6oya3h.RFQ3AA8;
import ypmo8tp.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class VX4rr {
    public static boolean aXYSYCVY(Activity activity) {
        return RFQ3AA8.eszJ2B0a(activity, "android.permission.CAMERA") == 0;
    }

    public static boolean dUI84() {
        return true;
    }

    public static boolean eLbhX59K(Context context) {
        return RFQ3AA8.eszJ2B0a(context, "android.permission.READ_CONTACTS") == 0;
    }

    public static boolean eszJ2B0a(Context context) {
        return RFQ3AA8.eszJ2B0a(context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public static boolean ivfTYNl(Activity activity) {
        return RFQ3AA8.eszJ2B0a(activity, "android.permission.WRITE_CONTACTS") == 0;
    }

    public static boolean oZ7qYn() {
        return true;
    }

    public static boolean osx7Pl0E(Activity activity) {
        return Build.VERSION.SDK_INT >= 29 || RFQ3AA8.eszJ2B0a(activity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    public static boolean q1ORKN(int[] iArr) {
        if (iArr.length < 1) {
            return false;
        }
        for (int i10 : iArr) {
            if (i10 != 0) {
                return false;
            }
        }
        return true;
    }

    public static int qLLw0g(String[] strArr, int[] iArr, String str, Activity activity) {
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            if (iArr[i10] == -1) {
                if (AAnYcst.eTQUrp(activity, str2)) {
                    return str.equals(str2) ? 1 : -1;
                }
                return 0;
            }
        }
        return -1;
    }

    public static void rjljd6i(Context context) {
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts(SFMiYa.KEY_PACKAGE, context.getPackageName(), null));
        context.startActivity(intent);
    }

    public static boolean zDWsfFRp(Context context) {
        return RFQ3AA8.eszJ2B0a(context, "android.permission.READ_SMS") == 0;
    }

    public static void zPJpxWz(Activity activity) {
        AAnYcst.c1pvtY(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 56);
    }
}
