package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Q5YIo {
    public static ju9q3.MY3jR eLbhX59K;
    public static final long eszJ2B0a = TimeUnit.MINUTES.toMillis(1);
    public static final Object aXYSYCVY = new Object();

    public static void aXYSYCVY(Context context) {
        if (eLbhX59K == null) {
            ju9q3.MY3jR mY3jR = new ju9q3.MY3jR(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            eLbhX59K = mY3jR;
            mY3jR.zDWsfFRp(true);
        }
    }

    public static ComponentName dUI84(Context context, Intent intent) {
        synchronized (aXYSYCVY) {
            try {
                aXYSYCVY(context);
                boolean zZDWsfFRp = zDWsfFRp(intent);
                osx7Pl0E(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zZDWsfFRp) {
                    eLbhX59K.eszJ2B0a(eszJ2B0a);
                }
                return componentNameStartService;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void eLbhX59K(Intent intent) {
        synchronized (aXYSYCVY) {
            try {
                if (eLbhX59K != null && zDWsfFRp(intent)) {
                    osx7Pl0E(intent, false);
                    eLbhX59K.eLbhX59K();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void ivfTYNl(Context context, FtRxP0tp ftRxP0tp, final Intent intent) {
        synchronized (aXYSYCVY) {
            try {
                aXYSYCVY(context);
                boolean zZDWsfFRp = zDWsfFRp(intent);
                osx7Pl0E(intent, true);
                if (!zZDWsfFRp) {
                    eLbhX59K.eszJ2B0a(eszJ2B0a);
                }
                ftRxP0tp.eLbhX59K(intent).addOnCompleteListener(new OnCompleteListener() { // from class: com.google.firebase.messaging.TPlO3
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        Q5YIo.eLbhX59K(intent);
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void osx7Pl0E(Intent intent, boolean z10) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z10);
    }

    public static boolean zDWsfFRp(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }
}
