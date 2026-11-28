package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class FtRxP0tp implements ServiceConnection {
    public boolean fdmP9GD;
    public final ScheduledExecutorService gmzPK;
    public final Context njNibPNp;
    public final Intent vo5p9AUA;
    public IJQvNt xINpNt2d;
    public final Queue zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final a4dh7ol.HicDZW aXYSYCVY = new a4dh7ol.HicDZW();
        public final Intent eszJ2B0a;

        public MY3jR(Intent intent) {
            this.eszJ2B0a = intent;
        }

        public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR) {
            mY3jR.eszJ2B0a.getAction();
            mY3jR.zDWsfFRp();
        }

        public void eLbhX59K(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.firebase.messaging.D4KLUvX
                @Override // java.lang.Runnable
                public final void run() {
                    FtRxP0tp.MY3jR.aXYSYCVY(this.njNibPNp);
                }
            }, 20L, TimeUnit.SECONDS);
            ivfTYNl().eLbhX59K(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.KpPYc30
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        public Task ivfTYNl() {
            return this.aXYSYCVY.eszJ2B0a();
        }

        public void zDWsfFRp() {
            this.aXYSYCVY.ivfTYNl(null);
        }
    }

    public FtRxP0tp(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new bmb3rm89.AAnYcst("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    public final synchronized void aXYSYCVY() {
        try {
            Log.isLoggable("FirebaseMessaging", 3);
            while (!this.zYD7SXW6.isEmpty()) {
                Log.isLoggable("FirebaseMessaging", 3);
                IJQvNt iJQvNt = this.xINpNt2d;
                if (iJQvNt == null || !iJQvNt.isBinderAlive()) {
                    zDWsfFRp();
                    return;
                } else {
                    Log.isLoggable("FirebaseMessaging", 3);
                    this.xINpNt2d.aXYSYCVY((MY3jR) this.zYD7SXW6.poll());
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized Task eLbhX59K(Intent intent) {
        MY3jR mY3jR;
        Log.isLoggable("FirebaseMessaging", 3);
        mY3jR = new MY3jR(intent);
        mY3jR.eLbhX59K(this.gmzPK);
        this.zYD7SXW6.add(mY3jR);
        aXYSYCVY();
        return mY3jR.ivfTYNl();
    }

    public final void eszJ2B0a() {
        while (!this.zYD7SXW6.isEmpty()) {
            ((MY3jR) this.zYD7SXW6.poll()).zDWsfFRp();
        }
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Objects.toString(componentName);
            }
            this.fdmP9GD = false;
            if (iBinder instanceof IJQvNt) {
                this.xINpNt2d = (IJQvNt) iBinder;
                aXYSYCVY();
            } else {
                Objects.toString(iBinder);
                eszJ2B0a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Objects.toString(componentName);
        }
        aXYSYCVY();
    }

    public final void zDWsfFRp() {
        Log.isLoggable("FirebaseMessaging", 3);
        if (this.fdmP9GD) {
            return;
        }
        this.fdmP9GD = true;
        try {
            if (e6fh2.AAnYcst.aXYSYCVY().eszJ2B0a(this.njNibPNp, this.vo5p9AUA, this, 65)) {
                return;
            }
        } catch (SecurityException unused) {
        }
        this.fdmP9GD = false;
        eszJ2B0a();
    }

    public FtRxP0tp(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.zYD7SXW6 = new ArrayDeque();
        this.fdmP9GD = false;
        Context applicationContext = context.getApplicationContext();
        this.njNibPNp = applicationContext;
        this.vo5p9AUA = new Intent(str).setPackage(applicationContext.getPackageName());
        this.gmzPK = scheduledExecutorService;
    }
}
