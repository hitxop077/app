package com.google.android.gms.internal.time;

import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Kzoay5 {
    public static final Comparator aXYSYCVY = new IY86dI();
    public static final Kzoay5 eLbhX59K = new Kzoay5(new DVb0tc(Collections.EMPTY_LIST));
    public final DVb0tc eszJ2B0a;

    public Kzoay5(DVb0tc dVb0tc) {
        this.eszJ2B0a = dVb0tc;
    }

    public static Kzoay5 eszJ2B0a() {
        return eLbhX59K;
    }

    public final Kzoay5 aXYSYCVY(Kzoay5 kzoay5) {
        if (kzoay5.eszJ2B0a.isEmpty()) {
            return this;
        }
        return this.eszJ2B0a.isEmpty() ? kzoay5 : new Kzoay5(new DVb0tc(this.eszJ2B0a, kzoay5.eszJ2B0a));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Kzoay5) && ((Kzoay5) obj).eszJ2B0a.equals(this.eszJ2B0a);
    }

    public final int hashCode() {
        return ~this.eszJ2B0a.hashCode();
    }

    public final boolean ivfTYNl() {
        return this.eszJ2B0a.isEmpty();
    }

    public final String toString() {
        return this.eszJ2B0a.toString();
    }

    public final Map zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
