package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CpUzy extends HTDmd {
    public static final /* synthetic */ AtomicIntegerFieldUpdater fdmP9GD = AtomicIntegerFieldUpdater.newUpdater(CpUzy.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final Function1 xINpNt2d;

    public CpUzy(Function1 function1) {
        this.xINpNt2d = function1;
    }

    @Override // kotlinx.coroutines.HTDmd
    public void bsO5Vo(Throwable th2) {
        if (fdmP9GD.compareAndSet(this, 0, 1)) {
            this.xINpNt2d.invoke(th2);
        }
    }

    @Override // kotlinx.coroutines.HTDmd
    public boolean n84TFkA9() {
        return true;
    }
}
