package irvr1b;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LksRT6 {
    public static void aXYSYCVY() {
        wodoxfe.HicDZW.zPJpxWz(zDWsfFRp(), "Not in application's main thread");
    }

    public static Handler eLbhX59K() {
        return new Handler(Looper.getMainLooper());
    }

    public static /* synthetic */ void eszJ2B0a(Runnable runnable, CountDownLatch countDownLatch) {
        try {
            runnable.run();
        } finally {
            countDownLatch.countDown();
        }
    }

    public static void ivfTYNl(Runnable runnable) {
        if (zDWsfFRp()) {
            runnable.run();
        } else {
            wodoxfe.HicDZW.zPJpxWz(eLbhX59K().post(runnable), "Unable to post to main thread");
        }
    }

    public static void osx7Pl0E(final Runnable runnable) {
        if (zDWsfFRp()) {
            runnable.run();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        wodoxfe.HicDZW.zPJpxWz(eLbhX59K().post(new Runnable() { // from class: irvr1b.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                LksRT6.eszJ2B0a(runnable, countDownLatch);
            }
        }), "Unable to post to main thread");
        try {
            if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
            } else {
                throw new IllegalStateException("Timeout to wait main thread execution");
            }
        } catch (InterruptedException e10) {
            throw new Lx1jI(e10);
        }
    }

    public static boolean zDWsfFRp() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
