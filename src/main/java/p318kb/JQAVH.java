package p318kb;

import java.util.concurrent.TimeUnit;
import kotlin.ranges.RangesKt;
import p257ib.Qq2TyU2J;
import p257ib.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class JQAVH {
    public static final String eszJ2B0a = Qq2TyU2J.ivfTYNl("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
    public static final long aXYSYCVY = RNKsLmd.osx7Pl0E("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);
    public static final int eLbhX59K = RNKsLmd.ivfTYNl("kotlinx.coroutines.scheduler.core.pool.size", RangesKt.coerceAtLeast(Qq2TyU2J.eszJ2B0a(), 2), 1, 0, 8, null);
    public static final int zDWsfFRp = RNKsLmd.ivfTYNl("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
    public static final long ivfTYNl = TimeUnit.SECONDS.toNanos(RNKsLmd.osx7Pl0E("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
    public static W7Cnq5 osx7Pl0E = N1vNRFSd.eszJ2B0a;

    public static final GU39Hcg aXYSYCVY(Runnable runnable, long j10, boolean z10) {
        return new HicDZW(runnable, j10, z10);
    }

    public static final String eLbhX59K(boolean z10) {
        return z10 ? "Blocking" : "Non-blocking";
    }
}
