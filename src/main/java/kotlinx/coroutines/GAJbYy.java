package kotlinx.coroutines;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GAJbYy extends p257ib.AliKj1I implements Runnable {
    public final long xINpNt2d;

    public GAJbYy(long j10, Continuation continuation) {
        super(continuation.get$context(), continuation);
        this.xINpNt2d = j10;
    }

    @Override // kotlinx.coroutines.MY3jR, kotlinx.coroutines.GJpNs6
    public String pv6OM() {
        return super.pv6OM() + "(timeMillis=" + this.xINpNt2d + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        hOK23P5(PxxW8Q1.eszJ2B0a(this.xINpNt2d, VX4rr.eLbhX59K(get$context()), this));
    }
}
