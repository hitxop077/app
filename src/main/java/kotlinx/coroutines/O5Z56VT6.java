package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 extends AliKj1I {
    public static final /* synthetic */ AtomicIntegerFieldUpdater eLbhX59K = AtomicIntegerFieldUpdater.newUpdater(O5Z56VT6.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public O5Z56VT6(Continuation continuation, Throwable th2, boolean z10) {
        if (th2 == null) {
            th2 = new CancellationException("Continuation " + continuation + " was cancelled normally");
        }
        super(th2, z10);
    }

    public final boolean ivfTYNl() {
        return eLbhX59K.compareAndSet(this, 0, 1);
    }
}
