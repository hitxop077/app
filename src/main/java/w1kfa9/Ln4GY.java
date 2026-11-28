package w1kfa9;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Ln4GY {
    public final AtomicInteger aXYSYCVY;
    public final Executor eszJ2B0a;

    public Ln4GY(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.eszJ2B0a = executor;
        this.aXYSYCVY = new AtomicInteger(0);
    }

    public static final void dUI84(Ln4GY ln4GY) {
        nuw20tz.BcXKTU.eszJ2B0a("VideoUsageControl", "incrementUsage: mVideoUsage = " + ln4GY.aXYSYCVY.incrementAndGet());
    }

    public static final void zDWsfFRp(Ln4GY ln4GY) {
        int iDecrementAndGet = ln4GY.aXYSYCVY.decrementAndGet();
        if (iDecrementAndGet >= 0) {
            nuw20tz.BcXKTU.eszJ2B0a("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet);
            return;
        }
        nuw20tz.BcXKTU.q1ORKN("VideoUsageControl", "decrementUsage: mVideoUsage = " + iDecrementAndGet + ", which is less than 0!");
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.execute(new Runnable() { // from class: w1kfa9.Y1YjOjK6
            @Override // java.lang.Runnable
            public final void run() {
                Ln4GY.zDWsfFRp(this.njNibPNp);
            }
        });
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY.get();
    }

    public final void oZ7qYn() {
        this.aXYSYCVY.set(0);
        nuw20tz.BcXKTU.eszJ2B0a("VideoUsageControl", "resetDirectly: mVideoUsage reset!");
    }

    public final void osx7Pl0E() {
        this.eszJ2B0a.execute(new Runnable() { // from class: w1kfa9.EqoNERY
            @Override // java.lang.Runnable
            public final void run() {
                Ln4GY.dUI84(this.njNibPNp);
            }
        });
    }
}
