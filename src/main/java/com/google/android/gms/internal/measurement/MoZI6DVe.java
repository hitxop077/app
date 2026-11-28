package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class MoZI6DVe {
    public static Object eszJ2B0a(U8IuGi0 u8IuGi0) {
        try {
            return u8IuGi0.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return u8IuGi0.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
