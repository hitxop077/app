package kotlinx.coroutines;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class TPlO3 implements Executor {
    public final UjGBKKw njNibPNp;

    public TPlO3(UjGBKKw ujGBKKw) {
        this.njNibPNp = ujGBKKw;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        UjGBKKw ujGBKKw = this.njNibPNp;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        if (p257ib.JQAVH.zDWsfFRp(ujGBKKw, emptyCoroutineContext)) {
            p257ib.JQAVH.eLbhX59K(this.njNibPNp, emptyCoroutineContext, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.njNibPNp.toString();
    }
}
