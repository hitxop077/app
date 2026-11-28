package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Kuh1mAB7 {
    public static Kuh1mAB7 ivfTYNl;
    public String eszJ2B0a = null;
    public Boolean aXYSYCVY = null;
    public Boolean eLbhX59K = null;
    public final Queue zDWsfFRp = new ArrayDeque();

    public static synchronized Kuh1mAB7 aXYSYCVY() {
        try {
            if (ivfTYNl == null) {
                ivfTYNl = new Kuh1mAB7();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return ivfTYNl;
    }

    public int dUI84(Context context, Intent intent) {
        Log.isLoggable("FirebaseMessaging", 3);
        this.zDWsfFRp.offer(intent);
        Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
        intent2.setPackage(context.getPackageName());
        return eszJ2B0a(context, intent2);
    }

    public Intent eLbhX59K() {
        return (Intent) this.zDWsfFRp.poll();
    }

    public final int eszJ2B0a(Context context, Intent intent) {
        String strOsx7Pl0E = osx7Pl0E(context, intent);
        if (strOsx7Pl0E != null) {
            Log.isLoggable("FirebaseMessaging", 3);
            intent.setClassName(context.getPackageName(), strOsx7Pl0E);
        }
        try {
            return (ivfTYNl(context) ? Q5YIo.dUI84(context, intent) : context.startService(intent)) == null ? 404 : -1;
        } catch (IllegalStateException e10) {
            e10.toString();
            return 402;
        } catch (SecurityException unused) {
            return 401;
        }
    }

    public boolean ivfTYNl(Context context) {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
        }
        if (!this.aXYSYCVY.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.aXYSYCVY.booleanValue();
    }

    public final synchronized String osx7Pl0E(Context context, Intent intent) {
        ServiceInfo serviceInfo;
        String str;
        try {
            String str2 = this.eszJ2B0a;
            if (str2 != null) {
                return str2;
            }
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null && (serviceInfo = resolveInfoResolveService.serviceInfo) != null) {
                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                    if (str.startsWith(".")) {
                        this.eszJ2B0a = context.getPackageName() + serviceInfo.name;
                    } else {
                        this.eszJ2B0a = serviceInfo.name;
                    }
                    return this.eszJ2B0a;
                }
                return null;
            }
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public boolean zDWsfFRp(Context context) {
        if (this.eLbhX59K == null) {
            this.eLbhX59K = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!this.aXYSYCVY.booleanValue()) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
        return this.eLbhX59K.booleanValue();
    }
}
