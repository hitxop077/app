package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZnYtB8l {
    public static WeakReference zDWsfFRp;
    public ZTkvew3 aXYSYCVY;
    public final Executor eLbhX59K;
    public final SharedPreferences eszJ2B0a;

    public ZnYtB8l(SharedPreferences sharedPreferences, Executor executor) {
        this.eLbhX59K = executor;
        this.eszJ2B0a = sharedPreferences;
    }

    public static synchronized ZnYtB8l eszJ2B0a(Context context, Executor executor) {
        ZnYtB8l znYtB8l;
        try {
            WeakReference weakReference = zDWsfFRp;
            znYtB8l = weakReference != null ? (ZnYtB8l) weakReference.get() : null;
            if (znYtB8l == null) {
                znYtB8l = new ZnYtB8l(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                znYtB8l.eLbhX59K();
                zDWsfFRp = new WeakReference(znYtB8l);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return znYtB8l;
    }

    public synchronized VX4rr aXYSYCVY() {
        return VX4rr.eszJ2B0a(this.aXYSYCVY.ivfTYNl());
    }

    public final synchronized void eLbhX59K() {
        this.aXYSYCVY = ZTkvew3.eLbhX59K(this.eszJ2B0a, "topic_operation_queue", ",", this.eLbhX59K);
    }

    public synchronized boolean zDWsfFRp(VX4rr vX4rr) {
        return this.aXYSYCVY.osx7Pl0E(vX4rr.ivfTYNl());
    }
}
