package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b {
    public final Context aXYSYCVY;
    public final AfGFIA eLbhX59K;
    public final ExecutorService eszJ2B0a;

    public XbU7b(Context context, AfGFIA afGFIA, ExecutorService executorService) {
        this.eszJ2B0a = executorService;
        this.aXYSYCVY = context;
        this.eLbhX59K = afGFIA;
    }

    public final boolean aXYSYCVY() {
        if (((KeyguardManager) this.aXYSYCVY.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!an89d.U080F.dUI84()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.aXYSYCVY.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    if (runningAppProcessInfo.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void eLbhX59K(LNd998w.MY3jR mY3jR) {
        Log.isLoggable("FirebaseMessaging", 3);
        ((NotificationManager) this.aXYSYCVY.getSystemService("notification")).notify(mY3jR.aXYSYCVY, mY3jR.eLbhX59K, mY3jR.eszJ2B0a.eLbhX59K());
    }

    public boolean eszJ2B0a() {
        if (this.eLbhX59K.eszJ2B0a("gcm.n.noui")) {
            return true;
        }
        if (aXYSYCVY()) {
            return false;
        }
        GMtmhHQ gMtmhHQZDWsfFRp = zDWsfFRp();
        LNd998w.MY3jR mY3jRIvfTYNl = LNd998w.ivfTYNl(this.aXYSYCVY, this.eLbhX59K);
        ivfTYNl(mY3jRIvfTYNl.eszJ2B0a, gMtmhHQZDWsfFRp);
        eLbhX59K(mY3jRIvfTYNl);
        return true;
    }

    public final void ivfTYNl(ypmo8tp.O5Z56VT6.N1vNRFSd n1vNRFSd, GMtmhHQ gMtmhHQ) {
        if (gMtmhHQ == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) a4dh7ol.Lx1jI.aXYSYCVY(gMtmhHQ.oZ7qYn(), 5L, TimeUnit.SECONDS);
            n1vNRFSd.c1pvtY(bitmap);
            n1vNRFSd.ceTXybVl(new ypmo8tp.O5Z56VT6.AAnYcst().zPJpxWz(bitmap).oZ7qYn(null));
        } catch (InterruptedException unused) {
            gMtmhHQ.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Objects.toString(e10.getCause());
        } catch (TimeoutException unused2) {
            gMtmhHQ.close();
        }
    }

    public final GMtmhHQ zDWsfFRp() {
        GMtmhHQ gMtmhHQDUI84 = GMtmhHQ.dUI84(this.eLbhX59K.mTWLV("gcm.n.image"));
        if (gMtmhHQDUI84 != null) {
            gMtmhHQDUI84.rjljd6i(this.eszJ2B0a);
        }
        return gMtmhHQDUI84;
    }
}
