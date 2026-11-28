package B0;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI {
    public final AtomicInteger aXYSYCVY;
    public final AtomicBoolean eLbhX59K;
    public final SFMiYa eszJ2B0a;

    public Lx1jI() {
        this.aXYSYCVY = new AtomicInteger(0);
        this.eLbhX59K = new AtomicBoolean(false);
        this.eszJ2B0a = new SFMiYa();
    }

    public abstract void aXYSYCVY();

    public final /* synthetic */ void dUI84(a4dh7ol.MY3jR mY3jR, a4dh7ol.AAnYcst aAnYcst, Callable callable, a4dh7ol.HicDZW hicDZW) {
        try {
            if (mY3jR.eszJ2B0a()) {
                aAnYcst.eszJ2B0a();
                return;
            }
            try {
                if (!this.eLbhX59K.get()) {
                    aXYSYCVY();
                    this.eLbhX59K.set(true);
                }
                if (mY3jR.eszJ2B0a()) {
                    aAnYcst.eszJ2B0a();
                    return;
                }
                Object objCall = callable.call();
                if (mY3jR.eszJ2B0a()) {
                    aAnYcst.eszJ2B0a();
                } else {
                    hicDZW.eLbhX59K(objCall);
                }
            } catch (RuntimeException e10) {
                throw new p699x0.MY3jR("Internal error has occurred when executing ML Kit tasks", 13, e10);
            }
        } catch (Exception e11) {
            if (mY3jR.eszJ2B0a()) {
                aAnYcst.eszJ2B0a();
            } else {
                hicDZW.aXYSYCVY(e11);
            }
        }
    }

    public void eLbhX59K() {
        this.aXYSYCVY.incrementAndGet();
    }

    public Task eszJ2B0a(final Executor executor, final Callable callable, final a4dh7ol.MY3jR mY3jR) {
        f5zilcb.VVpVRy.rJCQt16(this.aXYSYCVY.get() > 0);
        if (mY3jR.eszJ2B0a()) {
            return a4dh7ol.Lx1jI.zDWsfFRp();
        }
        final a4dh7ol.AAnYcst aAnYcst = new a4dh7ol.AAnYcst();
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW(aAnYcst.aXYSYCVY());
        this.eszJ2B0a.eszJ2B0a(new Executor() { // from class: B0.LksRT6
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e10) {
                    if (mY3jR.eszJ2B0a()) {
                        aAnYcst.eszJ2B0a();
                    } else {
                        hicDZW.aXYSYCVY(e10);
                    }
                    throw e10;
                }
            }
        }, new Runnable() { // from class: B0.RkdvoZ
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.dUI84(mY3jR, aAnYcst, callable, hicDZW);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public void ivfTYNl(Executor executor) {
        osx7Pl0E(executor);
    }

    public final /* synthetic */ void oZ7qYn(a4dh7ol.HicDZW hicDZW) {
        int iDecrementAndGet = this.aXYSYCVY.decrementAndGet();
        f5zilcb.VVpVRy.rJCQt16(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            zDWsfFRp();
            this.eLbhX59K.set(false);
        }
        com.google.android.gms.internal.mlkit_common.H8UuVVi.eszJ2B0a();
        hicDZW.eLbhX59K(null);
    }

    public Task osx7Pl0E(Executor executor) {
        f5zilcb.VVpVRy.rJCQt16(this.aXYSYCVY.get() > 0);
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        this.eszJ2B0a.eszJ2B0a(executor, new Runnable() { // from class: B0.H8UuVVi
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.oZ7qYn(hicDZW);
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public abstract void zDWsfFRp();

    public Lx1jI(SFMiYa sFMiYa) {
        this.aXYSYCVY = new AtomicInteger(0);
        this.eLbhX59K = new AtomicBoolean(false);
        this.eszJ2B0a = sFMiYa;
    }
}
