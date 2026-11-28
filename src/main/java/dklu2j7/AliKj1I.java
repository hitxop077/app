package dklu2j7;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AliKj1I {
    public static final int eszJ2B0a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        eszJ2B0a = 67108864;
        if (i10 < 31 && i10 >= 30) {
            String str = Build.VERSION.CODENAME;
            if (str.length() != 1 || str.charAt(0) < 'S') {
                return;
            }
            str.charAt(0);
        }
    }

    public static PendingIntent aXYSYCVY(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getBroadcast(context, i10, intent, i11);
    }

    public static PendingIntent eszJ2B0a(Context context, int i10, Intent intent, int i11) {
        return PendingIntent.getActivity(context, i10, intent, i11);
    }
}
