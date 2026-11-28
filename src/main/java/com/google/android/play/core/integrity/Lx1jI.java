package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public static MCUSO eszJ2B0a;

    public static synchronized MCUSO eszJ2B0a(Context context) {
        try {
            if (eszJ2B0a == null) {
                OhhnIqrf ohhnIqrf = new OhhnIqrf(null);
                ohhnIqrf.eszJ2B0a(com.google.android.play.integrity.internal.GU39Hcg.eszJ2B0a(context));
                eszJ2B0a = ohhnIqrf.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return eszJ2B0a;
    }
}
