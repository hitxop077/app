package rw06e;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final AtomicInteger aXYSYCVY;
    public final AtomicBoolean eLbhX59K;
    public final Function0 eszJ2B0a;

    public MY3jR(Function0 closeAction) {
        Intrinsics.checkNotNullParameter(closeAction, "closeAction");
        this.eszJ2B0a = closeAction;
        this.aXYSYCVY = new AtomicInteger(0);
        this.eLbhX59K = new AtomicBoolean(false);
    }

    public final void aXYSYCVY() {
        synchronized (this) {
            if (this.eLbhX59K.compareAndSet(false, true)) {
                Unit unit = Unit.INSTANCE;
                while (this.aXYSYCVY.get() != 0) {
                }
                this.eszJ2B0a.invoke();
            }
        }
    }

    public final boolean eLbhX59K() {
        return this.eLbhX59K.get();
    }

    public final boolean eszJ2B0a() {
        synchronized (this) {
            if (eLbhX59K()) {
                return false;
            }
            this.aXYSYCVY.incrementAndGet();
            return true;
        }
    }

    public final void zDWsfFRp() {
        synchronized (this) {
            this.aXYSYCVY.decrementAndGet();
            if (this.aXYSYCVY.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
            Unit unit = Unit.INSTANCE;
        }
    }
}
