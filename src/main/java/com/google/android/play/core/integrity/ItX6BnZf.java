package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ItX6BnZf {
    public static W7Cnq5 eszJ2B0a;

    public static synchronized W7Cnq5 eszJ2B0a(Context context, boolean z10) {
        try {
            if (eszJ2B0a == null) {
                XbU7b xbU7b = new XbU7b(null);
                xbU7b.eszJ2B0a(com.google.android.play.integrity.internal.GU39Hcg.eszJ2B0a(context));
                eszJ2B0a = xbU7b.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }
}
