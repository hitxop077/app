package net.one97.paytm.scanner.utils;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class IMpOqqn {
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public Long aXYSYCVY;
    public Long eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public IMpOqqn(String str) {
        this.eszJ2B0a = str;
    }

    public final synchronized void aXYSYCVY() {
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
    }

    public final synchronized boolean eLbhX59K() {
        if (this.aXYSYCVY != null) {
            return false;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        this.aXYSYCVY = lValueOf;
        if (this.eszJ2B0a != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("start: Started -> ");
            sb2.append(lValueOf);
        }
        return true;
    }

    public final Long eszJ2B0a() {
        return this.eLbhX59K;
    }

    public final long ivfTYNl() {
        long jZDWsfFRp = zDWsfFRp();
        aXYSYCVY();
        return jZDWsfFRp;
    }

    public final synchronized long zDWsfFRp() {
        try {
            Long l10 = this.eLbhX59K;
            if (l10 != null) {
                if (this.eszJ2B0a != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("stop: Already stopped; returning existing value -> ");
                    sb2.append(l10);
                    sb2.append("ms");
                }
                Long l11 = this.eLbhX59K;
                return l11 != null ? l11.longValue() : -1L;
            }
            Long l12 = this.aXYSYCVY;
            if (l12 == null) {
                return -1L;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - l12.longValue();
            this.eLbhX59K = Long.valueOf(jCurrentTimeMillis);
            if (this.eszJ2B0a != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("stop: Finished -> ");
                sb3.append(jCurrentTimeMillis);
                sb3.append("ms");
            }
            return jCurrentTimeMillis;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
