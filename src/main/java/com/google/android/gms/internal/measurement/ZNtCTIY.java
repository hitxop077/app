package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ZNtCTIY {
    public static volatile ZNtCTIY aXYSYCVY;
    public static final ZNtCTIY eLbhX59K = new ZNtCTIY(true);
    public final Map eszJ2B0a = Collections.EMPTY_MAP;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, int i10) {
            this.eszJ2B0a = obj;
            this.aXYSYCVY = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.eszJ2B0a) * 65535) + this.aXYSYCVY;
        }
    }

    public ZNtCTIY(boolean z10) {
    }

    public static ZNtCTIY eszJ2B0a() {
        ZNtCTIY zNtCTIY = aXYSYCVY;
        if (zNtCTIY != null) {
            return zNtCTIY;
        }
        synchronized (ZNtCTIY.class) {
            try {
                ZNtCTIY zNtCTIY2 = aXYSYCVY;
                if (zNtCTIY2 != null) {
                    return zNtCTIY2;
                }
                ZNtCTIY zNtCTIYEszJ2B0a = WLWkA.eszJ2B0a(ZNtCTIY.class);
                aXYSYCVY = zNtCTIYEszJ2B0a;
                return zNtCTIYEszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final XxnYoM8.LNd998w aXYSYCVY(Si68Zh si68Zh, int i10) {
        android.support.v4.media.MY3jR.eszJ2B0a(this.eszJ2B0a.get(new MY3jR(si68Zh, i10)));
        return null;
    }
}
