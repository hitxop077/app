package com.google.firebase.perf.util;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final p094d0.MY3jR aXYSYCVY = p094d0.MY3jR.ivfTYNl();
    public final Bundle eszJ2B0a;

    public XbU7b() {
        this(new Bundle());
    }

    public W7Cnq5 aXYSYCVY(String str) {
        if (!eszJ2B0a(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            return W7Cnq5.aXYSYCVY((Boolean) this.eszJ2B0a.get(str));
        } catch (ClassCastException e10) {
            aXYSYCVY.aXYSYCVY("Metadata key %s contains type other than boolean: %s", str, e10.getMessage());
            return W7Cnq5.eszJ2B0a();
        }
    }

    public W7Cnq5 eLbhX59K(String str) {
        if (!eszJ2B0a(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        Object obj = this.eszJ2B0a.get(str);
        if (obj == null) {
            return W7Cnq5.eszJ2B0a();
        }
        if (obj instanceof Float) {
            return W7Cnq5.ivfTYNl(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return W7Cnq5.ivfTYNl((Double) obj);
        }
        aXYSYCVY.aXYSYCVY("Metadata key %s contains type other than double: %s", str);
        return W7Cnq5.eszJ2B0a();
    }

    public boolean eszJ2B0a(String str) {
        return str != null && this.eszJ2B0a.containsKey(str);
    }

    public W7Cnq5 ivfTYNl(String str) {
        W7Cnq5 w7Cnq5ZDWsfFRp = zDWsfFRp(str);
        return w7Cnq5ZDWsfFRp.zDWsfFRp() ? W7Cnq5.ivfTYNl(Long.valueOf(((Integer) w7Cnq5ZDWsfFRp.eLbhX59K()).intValue())) : W7Cnq5.eszJ2B0a();
    }

    public final W7Cnq5 zDWsfFRp(String str) {
        if (!eszJ2B0a(str)) {
            return W7Cnq5.eszJ2B0a();
        }
        try {
            return W7Cnq5.aXYSYCVY((Integer) this.eszJ2B0a.get(str));
        } catch (ClassCastException e10) {
            aXYSYCVY.aXYSYCVY("Metadata key %s contains type other than int: %s", str, e10.getMessage());
            return W7Cnq5.eszJ2B0a();
        }
    }

    public XbU7b(Bundle bundle) {
        this.eszJ2B0a = (Bundle) bundle.clone();
    }
}
