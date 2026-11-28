package com.google.firebase.messaging;

import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class UvR31Td {
    public static boolean aXYSYCVY(Context context) {
        return Binder.getCallingUid() == context.getApplicationInfo().uid;
    }

    public static void eLbhX59K(Context context) {
        if (QLaNltKD.eLbhX59K(context)) {
            return;
        }
        ivfTYNl(new x5f8mmu.VVpVRy(), context, osx7Pl0E(context));
    }

    public static /* synthetic */ void eszJ2B0a(Context context, boolean z10, a4dh7ol.HicDZW hicDZW) {
        try {
            if (!aXYSYCVY(context)) {
                context.getPackageName();
                return;
            }
            QLaNltKD.ivfTYNl(context, true);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (z10) {
                notificationManager.setNotificationDelegate("com.google.android.gms");
            } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                notificationManager.setNotificationDelegate(null);
            }
        } finally {
            hicDZW.ivfTYNl(null);
        }
    }

    public static Task ivfTYNl(Executor executor, final Context context, final boolean z10) {
        if (!an89d.U080F.q1ORKN()) {
            return a4dh7ol.Lx1jI.osx7Pl0E(null);
        }
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        executor.execute(new Runnable() { // from class: com.google.firebase.messaging.QChIE25g
            @Override // java.lang.Runnable
            public final void run() {
                UvR31Td.eszJ2B0a(context, z10, hicDZW);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public static boolean osx7Pl0E(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            Context applicationContext = context.getApplicationContext();
            PackageManager packageManager = applicationContext.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(applicationContext.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_notification_delegation_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_notification_delegation_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public static boolean zDWsfFRp(Context context) {
        if (!an89d.U080F.q1ORKN()) {
            Log.isLoggable("FirebaseMessaging", 3);
            return false;
        }
        if (!aXYSYCVY(context)) {
            context.getPackageName();
            return false;
        }
        if (!"com.google.android.gms".equals(((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate())) {
            return false;
        }
        Log.isLoggable("FirebaseMessaging", 3);
        return true;
    }
}
