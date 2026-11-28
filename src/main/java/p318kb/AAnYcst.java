package p318kb;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.ZIAa4n;
import p257ib.Qq2TyU2J;
import p257ib.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends ZIAa4n implements Executor {
    public static final AAnYcst gmzPK = new AAnYcst();
    public static final UjGBKKw zYD7SXW6 = UjGBKKw.gbFHS2(Lx1jI.vo5p9AUA, RNKsLmd.ivfTYNl("kotlinx.coroutines.io.parallelism", RangesKt.coerceAtLeast(64, Qq2TyU2J.eszJ2B0a()), 0, 0, 12, null), null, 2, null);

    @Override // kotlinx.coroutines.ZIAa4n, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        jAM6dcNA(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        zYD7SXW6.jAM6dcNA(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void oyaOvpOs(CoroutineContext coroutineContext, Runnable runnable) {
        zYD7SXW6.oyaOvpOs(coroutineContext, runnable);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        return Lx1jI.vo5p9AUA.zlPyDfl(i10, str);
    }

    @Override // kotlinx.coroutines.ZIAa4n
    public Executor cn2fu() {
        return this;
    }
}
