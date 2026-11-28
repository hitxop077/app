package dwu4u;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk {
    public CountDownLatch aXYSYCVY;
    public Object eszJ2B0a;

    public VI3TfJlk(final Callable callable) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        this.aXYSYCVY = new CountDownLatch(1);
        ui8rywy.O5Z56VT6.rtsRj().execute(new FutureTask(new Callable() { // from class: dwu4u.U080F
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return VI3TfJlk.aXYSYCVY(this.njNibPNp, callable);
            }
        }));
    }

    public static final Void aXYSYCVY(VI3TfJlk this$0, Callable callable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callable, "$callable");
        try {
            this$0.eszJ2B0a = callable.call();
        } finally {
            CountDownLatch countDownLatch = this$0.aXYSYCVY;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
