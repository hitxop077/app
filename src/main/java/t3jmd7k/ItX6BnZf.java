package t3jmd7k;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ItX6BnZf {
    public static void eszJ2B0a(Context context, String str, int i10, int i11, int i12) {
        if (YcaGN.eszJ2B0a >= 26) {
            NotificationManager notificationManager = (NotificationManager) MY3jR.ivfTYNl((NotificationManager) context.getSystemService("notification"));
            AliKj1I.eszJ2B0a();
            NotificationChannel notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a(str, context.getString(i10), i12);
            if (i11 != 0) {
                notificationChannelEszJ2B0a.setDescription(context.getString(i11));
            }
            notificationManager.createNotificationChannel(notificationChannelEszJ2B0a);
        }
    }
}
