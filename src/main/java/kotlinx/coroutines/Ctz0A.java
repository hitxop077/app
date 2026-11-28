package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Ctz0A {
    public static final UjGBKKw aXYSYCVY(Executor executor) {
        UjGBKKw ujGBKKw;
        TPlO3 tPlO3 = executor instanceof TPlO3 ? (TPlO3) executor : null;
        return (tPlO3 == null || (ujGBKKw = tPlO3.njNibPNp) == null) ? new FjjWA4N(executor) : ujGBKKw;
    }

    public static final ZIAa4n eLbhX59K(ExecutorService executorService) {
        return new FjjWA4N(executorService);
    }

    public static final Executor eszJ2B0a(UjGBKKw ujGBKKw) {
        Executor executorCn2fu;
        ZIAa4n zIAa4n = ujGBKKw instanceof ZIAa4n ? (ZIAa4n) ujGBKKw : null;
        return (zIAa4n == null || (executorCn2fu = zIAa4n.cn2fu()) == null) ? new TPlO3(ujGBKKw) : executorCn2fu;
    }
}
