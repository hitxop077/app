package p591tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends VVpVRy {
    private volatile int copyCount;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final AtomicIntegerFieldUpdater aXYSYCVY = AtomicIntegerFieldUpdater.newUpdater(Lx1jI.class, "copyCount");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    @Override // p591tb.VVpVRy
    public boolean aXYSYCVY() {
        return this.copyCount > 0;
    }

    @Override // p591tb.VVpVRy
    public boolean eLbhX59K() {
        if (this.copyCount == 0) {
            return false;
        }
        int iDecrementAndGet = aXYSYCVY.decrementAndGet(this);
        if (iDecrementAndGet >= 0) {
            return true;
        }
        if (iDecrementAndGet == -1) {
            this.copyCount = 0;
            return false;
        }
        throw new IllegalStateException(("Shared copies count is negative: " + (iDecrementAndGet + 1)).toString());
    }

    @Override // p591tb.VVpVRy
    public void eszJ2B0a() {
        aXYSYCVY.incrementAndGet(this);
    }
}
