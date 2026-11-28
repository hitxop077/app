package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IvVqPzQ extends HTDmd {
    public final Function1 xINpNt2d;

    public IvVqPzQ(Function1 function1) {
        this.xINpNt2d = function1;
    }

    @Override // kotlinx.coroutines.HTDmd
    public void bsO5Vo(Throwable th2) {
        this.xINpNt2d.invoke(th2);
    }

    @Override // kotlinx.coroutines.HTDmd
    public boolean n84TFkA9() {
        return false;
    }
}
