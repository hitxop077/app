package gr61j;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VVpVRy {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public static long eLbhX59K = -1;
    public final XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(long j10) {
            VVpVRy.eLbhX59K = j10;
        }

        public final long eszJ2B0a() {
            return VVpVRy.eLbhX59K;
        }

        public MY3jR() {
        }
    }

    public VVpVRy(XbU7b jankStats) {
        Intrinsics.checkNotNullParameter(jankStats, "jankStats");
        this.eszJ2B0a = jankStats;
    }

    public abstract void eLbhX59K(boolean z10);
}
