package com.google.android.gms.internal.time;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AM305 {
    public static final Mxizm49z eszJ2B0a = aXYSYCVY(Mxizm49z.eszJ2B0a);

    public static Mxizm49z aXYSYCVY(String[] strArr) {
        WK4bFH wK4bFH;
        try {
            wK4bFH = XyHtCm.eszJ2B0a;
        } catch (NoClassDefFoundError unused) {
            wK4bFH = null;
        }
        if (wK4bFH != null) {
            return wK4bFH;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            try {
                return (Mxizm49z) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th2) {
                th = th2;
                sb2.append('\n');
                sb2.append(str);
                sb2.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb2.append(th);
            }
        }
        throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
    }
}
