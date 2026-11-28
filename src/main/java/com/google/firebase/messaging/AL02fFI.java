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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AL02fFI implements Runnable {
    public final FirebaseMessaging gmzPK;
    public final long njNibPNp;
    public final PowerManager.WakeLock vo5p9AUA;
    public ExecutorService zYD7SXW6 = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new bmb3rm89.AAnYcst("firebase-iid-executor"));

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends BroadcastReceiver {
        public AL02fFI eszJ2B0a;

        public MY3jR(AL02fFI aL02fFI) {
            this.eszJ2B0a = aL02fFI;
        }

        public void eszJ2B0a() {
            AL02fFI.eLbhX59K();
            this.eszJ2B0a.aXYSYCVY().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AL02fFI aL02fFI = this.eszJ2B0a;
            if (aL02fFI != null && aL02fFI.zDWsfFRp()) {
                AL02fFI.eLbhX59K();
                this.eszJ2B0a.gmzPK.uTIfLNK0(this.eszJ2B0a, 0L);
                this.eszJ2B0a.aXYSYCVY().unregisterReceiver(this);
                this.eszJ2B0a = null;
            }
        }
    }

    public AL02fFI(FirebaseMessaging firebaseMessaging, long j10) {
        this.gmzPK = firebaseMessaging;
        this.njNibPNp = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) aXYSYCVY().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.vo5p9AUA = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public static boolean eLbhX59K() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    public Context aXYSYCVY() {
        return this.gmzPK.uYRSwDm();
    }

    public boolean ivfTYNl() throws IOException {
        try {
            if (this.gmzPK.q1ORKN() == null) {
                return false;
            }
            Log.isLoggable("FirebaseMessaging", 3);
            return true;
        } catch (IOException e10) {
            if (AliKj1I.oZ7qYn(e10.getMessage())) {
                e10.getMessage();
                return false;
            }
            if (e10.getMessage() == null) {
                return false;
            }
            throw e10;
        } catch (SecurityException unused) {
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (Kuh1mAB7.aXYSYCVY().ivfTYNl(aXYSYCVY())) {
            this.vo5p9AUA.acquire();
        }
        try {
            this.gmzPK.mK94T(true);
            if (!this.gmzPK.eImdmIyv()) {
                this.gmzPK.mK94T(false);
            } else if (!Kuh1mAB7.aXYSYCVY().zDWsfFRp(aXYSYCVY()) || zDWsfFRp()) {
                if (ivfTYNl()) {
                    this.gmzPK.mK94T(false);
                } else {
                    this.gmzPK.jdF33N(this.njNibPNp);
                }
            } else {
                new MY3jR(this).eszJ2B0a();
            }
        } catch (IOException e10) {
            e10.getMessage();
            this.gmzPK.mK94T(false);
        } finally {
            if (Kuh1mAB7.aXYSYCVY().ivfTYNl(aXYSYCVY())) {
                this.vo5p9AUA.release();
            }
        }
    }

    public boolean zDWsfFRp() {
        ConnectivityManager connectivityManager = (ConnectivityManager) aXYSYCVY().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
