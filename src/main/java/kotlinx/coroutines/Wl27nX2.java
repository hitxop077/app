package kotlinx.coroutines;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Wl27nX2 extends HTDmd {
    public final Continuation xINpNt2d;

    public Wl27nX2(Continuation continuation) {
        this.xINpNt2d = continuation;
    }

    @Override // kotlinx.coroutines.HTDmd
    public void bsO5Vo(Throwable th2) {
        Continuation continuation = this.xINpNt2d;
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
    }

    @Override // kotlinx.coroutines.HTDmd
    public boolean n84TFkA9() {
        return false;
    }
}
