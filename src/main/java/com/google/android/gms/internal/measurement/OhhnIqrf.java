package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class OhhnIqrf {
    public static final ThreadLocal eszJ2B0a = new LzHtV();

    public static SharedPreferences eszJ2B0a(Context context, String str, int i10, AjKBk ajKBk) {
        Ctz0A ctz0A = KpPYc30.eszJ2B0a().zDWsfFRp(str, ajKBk, ROakya.SHARED_PREFS_TYPE).equals("") ? new Ctz0A() : null;
        if (ctz0A != null) {
            return ctz0A;
        }
        ThreadLocal threadLocal = eszJ2B0a;
        com.google.common.base.O5Z56VT6.zDWsfFRp(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            return context.getSharedPreferences(str, 0);
        } finally {
            eszJ2B0a.set(Boolean.TRUE);
        }
    }
}
