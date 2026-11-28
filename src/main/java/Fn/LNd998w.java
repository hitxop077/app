package Fn;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final VVpVRy aXYSYCVY;
    public final boolean eLbhX59K;
    public final boolean eszJ2B0a;
    public final boolean ivfTYNl;
    public final boolean zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final LNd998w dUI84 = new LNd998w(true, JQAVH.eszJ2B0a, true, true, true);
    public static final LNd998w oZ7qYn = new LNd998w(false, Fn.MY3jR.eszJ2B0a, false, false, false);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w aXYSYCVY() {
            return LNd998w.oZ7qYn;
        }

        public final LNd998w eszJ2B0a() {
            return LNd998w.dUI84;
        }

        public MY3jR() {
        }
    }

    public LNd998w(boolean z10, VVpVRy validity, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(validity, "validity");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = validity;
        this.eLbhX59K = z11;
        this.zDWsfFRp = z12;
        this.ivfTYNl = z13;
    }

    public final VVpVRy dUI84() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K;
    }

    public final boolean osx7Pl0E() {
        return this.ivfTYNl;
    }

    public final boolean zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
