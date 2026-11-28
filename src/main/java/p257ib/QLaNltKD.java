package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD implements CoroutineContext.Key {
    public final ThreadLocal njNibPNp;

    public QLaNltKD(ThreadLocal threadLocal) {
        this.njNibPNp = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QLaNltKD) && Intrinsics.areEqual(this.njNibPNp, ((QLaNltKD) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.njNibPNp + ')';
    }
}
