package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VVpVRy {
    public static final Object eLbhX59K = new Object();
    public static FtRxP0tp zDWsfFRp;
    public final Executor aXYSYCVY = new x5f8mmu.VVpVRy();
    public final Context eszJ2B0a;

    public VVpVRy(Context context) {
        this.eszJ2B0a = context;
    }

    public static /* synthetic */ Integer eLbhX59K(Task task) {
        return -1;
    }

    public static /* synthetic */ Task eszJ2B0a(Context context, Intent intent, boolean z10, Task task) {
        return (an89d.U080F.zPJpxWz() && ((Integer) task.uYRSwDm()).intValue() == 402) ? ivfTYNl(context, intent, z10).qLLw0g(new x5f8mmu.VVpVRy(), new a4dh7ol.RFQ3AA8() { // from class: com.google.firebase.messaging.Lx1jI
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task2) {
                return VVpVRy.zDWsfFRp(task2);
            }
        }) : task;
    }

    public static Task ivfTYNl(Context context, Intent intent, boolean z10) {
        Log.isLoggable("FirebaseMessaging", 3);
        FtRxP0tp ftRxP0tpOsx7Pl0E = osx7Pl0E(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z10) {
            return ftRxP0tpOsx7Pl0E.eLbhX59K(intent).qLLw0g(new x5f8mmu.VVpVRy(), new a4dh7ol.RFQ3AA8() { // from class: com.google.firebase.messaging.Bv3FS
                @Override // a4dh7ol.RFQ3AA8
                public final Object eszJ2B0a(Task task) {
                    return VVpVRy.eLbhX59K(task);
                }
            });
        }
        if (Kuh1mAB7.aXYSYCVY().ivfTYNl(context)) {
            Q5YIo.ivfTYNl(context, ftRxP0tpOsx7Pl0E, intent);
        } else {
            ftRxP0tpOsx7Pl0E.eLbhX59K(intent);
        }
        return a4dh7ol.Lx1jI.osx7Pl0E(-1);
    }

    public static FtRxP0tp osx7Pl0E(Context context, String str) {
        FtRxP0tp ftRxP0tp;
        synchronized (eLbhX59K) {
            try {
                if (zDWsfFRp == null) {
                    zDWsfFRp = new FtRxP0tp(context, str);
                }
                ftRxP0tp = zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return ftRxP0tp;
    }

    public static /* synthetic */ Integer zDWsfFRp(Task task) {
        return 403;
    }

    public Task dUI84(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return oZ7qYn(this.eszJ2B0a, intent);
    }

    public Task oZ7qYn(final Context context, final Intent intent) {
        boolean z10 = an89d.U080F.zPJpxWz() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z11 = (intent.getFlags() & 268435456) != 0;
        return (!z10 || z11) ? a4dh7ol.Lx1jI.eLbhX59K(this.aXYSYCVY, new Callable() { // from class: com.google.firebase.messaging.HicDZW
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(Kuh1mAB7.aXYSYCVY().dUI84(context, intent));
            }
        }).q1ORKN(this.aXYSYCVY, new a4dh7ol.RFQ3AA8() { // from class: com.google.firebase.messaging.JQAVH
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                return VVpVRy.eszJ2B0a(context, intent, z11, task);
            }
        }) : ivfTYNl(context, intent, z11);
    }
}
