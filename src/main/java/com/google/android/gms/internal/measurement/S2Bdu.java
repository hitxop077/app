package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class S2Bdu {
    public Map eszJ2B0a = new HashMap();

    public final void aXYSYCVY(String str, Callable callable) {
        this.eszJ2B0a.put(str, callable);
    }

    public final O5Z56VT6 eszJ2B0a(String str) {
        if (!this.eszJ2B0a.containsKey(str)) {
            return O5Z56VT6.mTWLV;
        }
        try {
            return (O5Z56VT6) ((Callable) this.eszJ2B0a.get(str)).call();
        } catch (Exception unused) {
            throw new IllegalStateException("Failed to create API implementation: " + str);
        }
    }
}
