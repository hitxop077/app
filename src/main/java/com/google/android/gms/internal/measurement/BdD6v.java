package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Process;
import android.os.UserManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BdD6v {
    public static volatile boolean aXYSYCVY = !eszJ2B0a();
    public static UserManager eszJ2B0a;

    public static boolean aXYSYCVY(Context context) {
        return eszJ2B0a() && !zDWsfFRp(context);
    }

    public static boolean eLbhX59K(Context context) {
        return !eszJ2B0a() || zDWsfFRp(context);
    }

    public static boolean eszJ2B0a() {
        return true;
    }

    public static boolean ivfTYNl(Context context) {
        boolean z10;
        boolean z11 = true;
        int i10 = 1;
        while (true) {
            z10 = false;
            if (i10 > 2) {
                break;
            }
            if (eszJ2B0a == null) {
                eszJ2B0a = (UserManager) context.getSystemService(UserManager.class);
            }
            UserManager userManager = eszJ2B0a;
            if (userManager == null) {
                return true;
            }
            try {
                if (!userManager.isUserUnlocked() && userManager.isUserRunning(Process.myUserHandle())) {
                    z11 = false;
                }
                z10 = z11;
                break;
            } catch (NullPointerException unused) {
                eszJ2B0a = null;
                i10++;
            }
        }
        if (z10) {
            eszJ2B0a = null;
        }
        return z10;
    }

    public static boolean zDWsfFRp(Context context) {
        if (aXYSYCVY) {
            return true;
        }
        synchronized (BdD6v.class) {
            try {
                if (aXYSYCVY) {
                    return true;
                }
                boolean zIvfTYNl = ivfTYNl(context);
                if (zIvfTYNl) {
                    aXYSYCVY = zIvfTYNl;
                }
                return zIvfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
