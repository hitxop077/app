package Uq;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.platform.RFQ3AA8;
import p090cr.GU39Hcg;
import p090cr.Kuh1mAB7;
import p090cr.W7Cnq5;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst implements okhttp3.internal.publicsuffix.MY3jR {
    public final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public final CountDownLatch eLbhX59K = new CountDownLatch(1);
    public GU39Hcg ivfTYNl;
    public GU39Hcg zDWsfFRp;

    @Override // okhttp3.internal.publicsuffix.MY3jR
    public void aXYSYCVY() {
        if (this.aXYSYCVY.get() || !this.aXYSYCVY.compareAndSet(false, true)) {
            try {
                this.eLbhX59K.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            dUI84();
        }
        if (this.zDWsfFRp != null) {
            return;
        }
        throw new IllegalStateException(("Unable to load " + zDWsfFRp() + " resource.").toString());
    }

    public final void dUI84() {
        boolean z10 = false;
        while (true) {
            try {
                try {
                    osx7Pl0E();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z10 = true;
                } catch (IOException e10) {
                    RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("Failed to read public suffix list", 5, e10);
                    if (!z10) {
                        return;
                    }
                }
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (!z10) {
            return;
        }
        Thread.currentThread().interrupt();
    }

    @Override // okhttp3.internal.publicsuffix.MY3jR
    public GU39Hcg eLbhX59K() {
        GU39Hcg gU39Hcg = this.ivfTYNl;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("exceptionBytes");
        return null;
    }

    @Override // okhttp3.internal.publicsuffix.MY3jR
    public GU39Hcg eszJ2B0a() {
        GU39Hcg gU39Hcg = this.zDWsfFRp;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bytes");
        return null;
    }

    public abstract Kuh1mAB7 ivfTYNl();

    public void oZ7qYn(GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<set-?>");
        this.zDWsfFRp = gU39Hcg;
    }

    public final void osx7Pl0E() {
        try {
            W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(ivfTYNl());
            try {
                GU39Hcg gU39HcgRE2D9ww = w7Cnq5ELbhX59K.rE2D9ww(w7Cnq5ELbhX59K.readInt());
                GU39Hcg gU39HcgRE2D9ww2 = w7Cnq5ELbhX59K.rE2D9ww(w7Cnq5ELbhX59K.readInt());
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(w7Cnq5ELbhX59K, null);
                synchronized (this) {
                    Intrinsics.checkNotNull(gU39HcgRE2D9ww);
                    oZ7qYn(gU39HcgRE2D9ww);
                    Intrinsics.checkNotNull(gU39HcgRE2D9ww2);
                    rjljd6i(gU39HcgRE2D9ww2);
                }
                this.eLbhX59K.countDown();
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(w7Cnq5ELbhX59K, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            this.eLbhX59K.countDown();
            throw th4;
        }
    }

    public void rjljd6i(GU39Hcg gU39Hcg) {
        Intrinsics.checkNotNullParameter(gU39Hcg, "<set-?>");
        this.ivfTYNl = gU39Hcg;
    }

    public abstract Object zDWsfFRp();
}
