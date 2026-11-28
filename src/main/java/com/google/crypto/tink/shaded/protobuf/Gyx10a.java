package com.google.crypto.tink.shaded.protobuf;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Gyx10a {
    public static boolean aXYSYCVY = true;
    public static volatile Gyx10a eLbhX59K;
    public static final Gyx10a zDWsfFRp = new Gyx10a(true);
    public final Map eszJ2B0a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public int hashCode() {
            return (System.identityHashCode(this.eszJ2B0a) * 65535) + this.aXYSYCVY;
        }
    }

    public Gyx10a(boolean z10) {
    }

    public static Gyx10a aXYSYCVY() {
        Gyx10a gyx10aEszJ2B0a;
        Gyx10a gyx10a = eLbhX59K;
        if (gyx10a != null) {
            return gyx10a;
        }
        synchronized (Gyx10a.class) {
            try {
                gyx10aEszJ2B0a = eLbhX59K;
                if (gyx10aEszJ2B0a == null) {
                    gyx10aEszJ2B0a = aXYSYCVY ? VI3TfJlk.eszJ2B0a() : zDWsfFRp;
                    eLbhX59K = gyx10aEszJ2B0a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return gyx10aEszJ2B0a;
    }

    public LksRT6.RFQ3AA8 eszJ2B0a(QLaNltKD qLaNltKD, int i10) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(new MY3jR(qLaNltKD, i10)));
        return null;
    }
}
