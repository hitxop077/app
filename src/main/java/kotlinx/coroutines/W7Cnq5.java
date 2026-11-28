package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 extends MY3jR {
    public final PNhZ1c xINpNt2d;
    public final Thread zYD7SXW6;

    public W7Cnq5(CoroutineContext coroutineContext, Thread thread, PNhZ1c pNhZ1c) {
        super(coroutineContext, true, true);
        this.zYD7SXW6 = thread;
        this.xINpNt2d = pNhZ1c;
    }

    @Override // kotlinx.coroutines.GJpNs6
    public void fIz14cTt(Object obj) {
        if (Intrinsics.areEqual(Thread.currentThread(), this.zYD7SXW6)) {
            return;
        }
        Thread thread = this.zYD7SXW6;
        RFQ3AA8.eszJ2B0a();
        LockSupport.unpark(thread);
    }

    public final Object g6RGH0() throws Throwable {
        RFQ3AA8.eszJ2B0a();
        try {
            PNhZ1c pNhZ1c = this.xINpNt2d;
            if (pNhZ1c != null) {
                PNhZ1c.aB0u11(pNhZ1c, false, 1, null);
            }
            while (true) {
                try {
                    PNhZ1c pNhZ1c2 = this.xINpNt2d;
                    long jRD35B = pNhZ1c2 != null ? pNhZ1c2.rD35B() : LongCompanionObject.MAX_VALUE;
                    if (yxejkub()) {
                        break;
                    }
                    RFQ3AA8.eszJ2B0a();
                    LockSupport.parkNanos(this, jRD35B);
                    if (Thread.interrupted()) {
                        hOK23P5(new InterruptedException());
                    }
                } catch (Throwable th2) {
                    PNhZ1c pNhZ1c3 = this.xINpNt2d;
                    if (pNhZ1c3 != null) {
                        PNhZ1c.qCP0O(pNhZ1c3, false, 1, null);
                    }
                    throw th2;
                }
            }
            PNhZ1c pNhZ1c4 = this.xINpNt2d;
            if (pNhZ1c4 != null) {
                PNhZ1c.qCP0O(pNhZ1c4, false, 1, null);
            }
            RFQ3AA8.eszJ2B0a();
            Object objOZ7qYn = EfnyevO.oZ7qYn(yRhi0ouT());
            AliKj1I aliKj1I = objOZ7qYn instanceof AliKj1I ? (AliKj1I) objOZ7qYn : null;
            if (aliKj1I == null) {
                return objOZ7qYn;
            }
            throw aliKj1I.eszJ2B0a;
        } catch (Throwable th3) {
            RFQ3AA8.eszJ2B0a();
            throw th3;
        }
    }

    @Override // kotlinx.coroutines.GJpNs6
    public boolean k1RnCK1W() {
        return true;
    }
}
