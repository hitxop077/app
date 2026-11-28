package androidx.paging;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final ReentrantLock eszJ2B0a = new ReentrantLock();
    public final kotlinx.coroutines.flow.ItX6BnZf aXYSYCVY = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(LksRT6.zDWsfFRp.eszJ2B0a());
    public final MY3jR eLbhX59K = new MY3jR();

    public final Object aXYSYCVY(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ReentrantLock reentrantLock = this.eszJ2B0a;
        reentrantLock.lock();
        try {
            Object objInvoke = block.invoke(this.eLbhX59K);
            this.aXYSYCVY.setValue(this.eLbhX59K.ivfTYNl());
            return objInvoke;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final kotlinx.coroutines.flow.CWlPQz9u eszJ2B0a() {
        return this.aXYSYCVY;
    }
}
