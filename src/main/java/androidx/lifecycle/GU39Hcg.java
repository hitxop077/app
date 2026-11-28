package androidx.lifecycle;

import java.util.ArrayDeque;
import java.util.Queue;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.MNBnd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public boolean eszJ2B0a = true;
    public final Queue zDWsfFRp = new ArrayDeque();

    public static final void zDWsfFRp(GU39Hcg gU39Hcg, Runnable runnable) {
        gU39Hcg.osx7Pl0E(runnable);
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY || !this.eszJ2B0a;
    }

    public final void dUI84() {
        this.aXYSYCVY = true;
        ivfTYNl();
    }

    public final void eLbhX59K(CoroutineContext context, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
        if (mNBndCn2fu.n84TFkA9(context) || aXYSYCVY()) {
            mNBndCn2fu.jAM6dcNA(context, new Runnable() { // from class: androidx.lifecycle.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    GU39Hcg.zDWsfFRp(this.njNibPNp, runnable);
                }
            });
        } else {
            osx7Pl0E(runnable);
        }
    }

    public final void ivfTYNl() {
        if (this.eLbhX59K) {
            return;
        }
        try {
            this.eLbhX59K = true;
            while (!this.zDWsfFRp.isEmpty() && aXYSYCVY()) {
                Runnable runnable = (Runnable) this.zDWsfFRp.poll();
                if (runnable != null) {
                    runnable.run();
                }
            }
            this.eLbhX59K = false;
        } catch (Throwable th2) {
            this.eLbhX59K = false;
            throw th2;
        }
    }

    public final void oZ7qYn() {
        this.eszJ2B0a = true;
    }

    public final void osx7Pl0E(Runnable runnable) {
        if (!this.zDWsfFRp.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        ivfTYNl();
    }

    public final void rjljd6i() {
        if (this.eszJ2B0a) {
            if (this.aXYSYCVY) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.eszJ2B0a = false;
            ivfTYNl();
        }
    }
}
