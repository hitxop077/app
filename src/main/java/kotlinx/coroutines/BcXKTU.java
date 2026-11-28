package kotlinx.coroutines;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class BcXKTU {
    public static final p257ib.EY5bX eszJ2B0a = new p257ib.EY5bX("REMOVED_TASK");
    public static final p257ib.EY5bX aXYSYCVY = new p257ib.EY5bX("CLOSED_EMPTY");

    public static final long eLbhX59K(long j10) {
        if (j10 <= 0) {
            return 0L;
        }
        return j10 >= 9223372036854L ? LongCompanionObject.MAX_VALUE : j10 * 1000000;
    }
}
