package hirp4pk;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Lx1jI {
    public static String aXYSYCVY(String str) {
        return str.toLowerCase(Locale.ROOT).replace(' ', '_') + "_channel_id";
    }

    public static void eLbhX59K(Context context, String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        t3jmd7k.AliKj1I.eszJ2B0a();
        ypmo8tp.Jg4Z0Io9.osx7Pl0E(context).zDWsfFRp(y2bg43qq.W7Cnq5.eszJ2B0a(aXYSYCVY(str), str, 3));
    }

    public static boolean eszJ2B0a(Context context, String str) {
        NotificationChannel notificationChannelOZ7qYn;
        if (ypmo8tp.Jg4Z0Io9.osx7Pl0E(context).eszJ2B0a()) {
            return Build.VERSION.SDK_INT < 26 || (notificationChannelOZ7qYn = ypmo8tp.Jg4Z0Io9.osx7Pl0E(context).oZ7qYn(aXYSYCVY(str))) == null || notificationChannelOZ7qYn.getImportance() != 0;
        }
        return false;
    }
}
