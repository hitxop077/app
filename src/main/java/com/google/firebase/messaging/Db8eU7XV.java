package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Db8eU7XV implements Runnable {
    public static final Object fdmP9GD = new Object();
    public static Boolean pz7TsV;
    public static Boolean vskcqLTQ;
    public final PowerManager.WakeLock gmzPK;
    public final Context njNibPNp;
    public final Qq2TyU2J vo5p9AUA;
    public final long xINpNt2d;
    public final B7egvu zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends BroadcastReceiver {
        public Db8eU7XV eszJ2B0a;

        public MY3jR(Db8eU7XV db8eU7XV) {
            this.eszJ2B0a = db8eU7XV;
        }

        public void eszJ2B0a() {
            Db8eU7XV.zPJpxWz();
            Db8eU7XV.this.njNibPNp.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            Db8eU7XV db8eU7XV = this.eszJ2B0a;
            if (db8eU7XV == null) {
                return;
            }
            if (db8eU7XV.rjljd6i()) {
                Db8eU7XV.zPJpxWz();
                this.eszJ2B0a.zYD7SXW6.qLLw0g(this.eszJ2B0a, 0L);
                context.unregisterReceiver(this);
                this.eszJ2B0a = null;
            }
        }
    }

    public Db8eU7XV(B7egvu b7egvu, Context context, Qq2TyU2J qq2TyU2J, long j10) {
        this.zYD7SXW6 = b7egvu;
        this.njNibPNp = context;
        this.xINpNt2d = j10;
        this.vo5p9AUA = qq2TyU2J;
        this.gmzPK = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean dUI84(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z10 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z10 && Log.isLoggable("FirebaseMessaging", 3)) {
            ivfTYNl(str);
        }
        return z10;
    }

    public static String ivfTYNl(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    public static boolean oZ7qYn(Context context) {
        boolean zBooleanValue;
        synchronized (fdmP9GD) {
            try {
                Boolean bool = vskcqLTQ;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? dUI84(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                vskcqLTQ = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    public static boolean osx7Pl0E(Context context) {
        boolean zBooleanValue;
        synchronized (fdmP9GD) {
            try {
                Boolean bool = pz7TsV;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? dUI84(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                pz7TsV = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zBooleanValue;
    }

    public static boolean zPJpxWz() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    public final synchronized boolean rjljd6i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.njNibPNp.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th2) {
            throw th2;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (oZ7qYn(this.njNibPNp)) {
            this.gmzPK.acquire(N1vNRFSd.eszJ2B0a);
        }
        try {
            try {
                try {
                    this.zYD7SXW6.q1ORKN(true);
                    if (!this.vo5p9AUA.dUI84()) {
                        this.zYD7SXW6.q1ORKN(false);
                        if (!oZ7qYn(this.njNibPNp)) {
                            return;
                        }
                    } else if (!osx7Pl0E(this.njNibPNp) || rjljd6i()) {
                        if (this.zYD7SXW6.yxejkub()) {
                            this.zYD7SXW6.q1ORKN(false);
                        } else {
                            this.zYD7SXW6.mTWLV(this.xINpNt2d);
                        }
                        if (!oZ7qYn(this.njNibPNp)) {
                            return;
                        }
                    } else {
                        new MY3jR(this).eszJ2B0a();
                        if (!oZ7qYn(this.njNibPNp)) {
                            return;
                        }
                    }
                    this.gmzPK.release();
                } catch (IOException e10) {
                    e10.getMessage();
                    this.zYD7SXW6.q1ORKN(false);
                    if (oZ7qYn(this.njNibPNp)) {
                        this.gmzPK.release();
                    }
                }
            } catch (Throwable th2) {
                if (oZ7qYn(this.njNibPNp)) {
                    try {
                        this.gmzPK.release();
                    } catch (RuntimeException unused) {
                    }
                }
                throw th2;
            }
        } catch (RuntimeException unused2) {
        }
    }
}
