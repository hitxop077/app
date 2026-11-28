package com.google.firebase.iid;

import O.Lx1jI;
import O.O5Z56VT6;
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

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements Runnable {
    public final FirebaseInstanceId gmzPK;
    public final long njNibPNp;
    public final PowerManager.WakeLock vo5p9AUA;
    public ExecutorService zYD7SXW6 = O.AAnYcst.aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static class MY3jR extends BroadcastReceiver {
        public RFQ3AA8 eszJ2B0a;

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        public void eszJ2B0a() {
            FirebaseInstanceId.rJCQt16();
            this.eszJ2B0a.aXYSYCVY().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
            if (rfq3aa8 != null && rfq3aa8.eLbhX59K()) {
                FirebaseInstanceId.rJCQt16();
                this.eszJ2B0a.gmzPK.osx7Pl0E(this.eszJ2B0a, 0L);
                this.eszJ2B0a.aXYSYCVY().unregisterReceiver(this);
                this.eszJ2B0a = null;
            }
        }
    }

    public RFQ3AA8(FirebaseInstanceId firebaseInstanceId, long j10) {
        this.gmzPK = firebaseInstanceId;
        this.njNibPNp = j10;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) aXYSYCVY().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.vo5p9AUA = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public Context aXYSYCVY() {
        return this.gmzPK.dUI84().q1ORKN();
    }

    public boolean eLbhX59K() {
        ConnectivityManager connectivityManager = (ConnectivityManager) aXYSYCVY().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
            this.vo5p9AUA.acquire();
        }
        try {
            this.gmzPK.nyeBEo(true);
            if (!this.gmzPK.jAM6dcNA()) {
                this.gmzPK.nyeBEo(false);
                if (!O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
                }
            } else if (!O5Z56VT6.eszJ2B0a().aXYSYCVY(aXYSYCVY()) || eLbhX59K()) {
                if (zDWsfFRp()) {
                    this.gmzPK.nyeBEo(false);
                } else {
                    this.gmzPK.jdF33N(this.njNibPNp);
                }
                if (!O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
                }
            } else {
                new MY3jR(this).eszJ2B0a();
                if (!O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
                }
            }
        } catch (IOException e10) {
            new StringBuilder(String.valueOf(e10.getMessage()).length() + 93);
            this.gmzPK.nyeBEo(false);
            if (!O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
            }
        } finally {
            if (O5Z56VT6.eszJ2B0a().eLbhX59K(aXYSYCVY())) {
                this.vo5p9AUA.release();
            }
        }
    }

    public boolean zDWsfFRp() throws IOException {
        if (!this.gmzPK.gA0EO(this.gmzPK.yxejkub())) {
            return true;
        }
        try {
            if (this.gmzPK.zDWsfFRp() == null) {
                return false;
            }
            Log.isLoggable("FirebaseInstanceId", 3);
            return true;
        } catch (IOException e10) {
            if (Lx1jI.osx7Pl0E(e10.getMessage())) {
                new StringBuilder(String.valueOf(e10.getMessage()).length() + 52);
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
}
