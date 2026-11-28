package com.google.android.gms.internal.time;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BgOcqi implements YcaGN {
    public static final AtomicInteger ivfTYNl = new AtomicInteger(0);
    public final zzk aXYSYCVY;
    public final Object eLbhX59K = new Object();
    public final Context eszJ2B0a;
    public BroadcastReceiver zDWsfFRp;

    public BgOcqi(Context context, zzk zzkVar) {
        Objects.requireNonNull(context);
        this.eszJ2B0a = context;
        Objects.requireNonNull(zzkVar);
        this.aXYSYCVY = zzkVar;
    }

    @Override // com.google.android.gms.internal.time.YcaGN
    public final void eszJ2B0a(Handler handler, wodoxfe.MY3jR mY3jR) {
        synchronized (this.eLbhX59K) {
            try {
                BroadcastReceiver broadcastReceiver = this.zDWsfFRp;
                if (broadcastReceiver != null) {
                    throw new IllegalStateException("timeSignalReceiver != null, timeSignalReceiver=" + broadcastReceiver.toString());
                }
                CWlPQz9u cWlPQz9u = new CWlPQz9u(this, mY3jR);
                this.zDWsfFRp = cWlPQz9u;
                ivfTYNl.incrementAndGet();
                IntentFilter intentFilter = new IntentFilter(this.aXYSYCVY.yxejkub());
                ((ANdw3bYe) Lx1jI.eszJ2B0a.osx7Pl0E()).aXYSYCVY("Registering broadcast receiver=%s with filter=%s", cWlPQz9u, intentFilter);
                fc6oya3h.RFQ3AA8.yxejkub(this.eszJ2B0a, cWlPQz9u, intentFilter, "com.google.android.gms.time.permission.SEND_TRUSTED_TIME_SIGNAL", null, 2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final String toString() {
        String str;
        synchronized (this.eLbhX59K) {
            str = "TimeSignalResultReceiverImpl{globalState=" + String.valueOf(this.aXYSYCVY) + ", timeSignalReceiver=" + String.valueOf(this.zDWsfFRp) + "}";
        }
        return str;
    }

    @Override // com.google.android.gms.internal.time.YcaGN
    public final void zza() {
        synchronized (this.eLbhX59K) {
            try {
                BroadcastReceiver broadcastReceiver = this.zDWsfFRp;
                if (broadcastReceiver != null) {
                    this.zDWsfFRp = null;
                    this.eszJ2B0a.unregisterReceiver(broadcastReceiver);
                    ivfTYNl.decrementAndGet();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
