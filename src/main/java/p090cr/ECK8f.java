package p090cr;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ECK8f {
    public static final AAnYcst ivfTYNl = new AAnYcst(null);
    public static final ECK8f osx7Pl0E = new MY3jR();
    public long aXYSYCVY;
    public long eLbhX59K;
    public boolean eszJ2B0a;
    public volatile Object zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long eszJ2B0a(long j10, long j11) {
            return (j10 != 0 && (j11 == 0 || j10 < j11)) ? j10 : j11;
        }

        public AAnYcst() {
        }
    }

    public ECK8f aXYSYCVY() {
        this.eszJ2B0a = false;
        return this;
    }

    public void dUI84() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.eszJ2B0a && this.aXYSYCVY - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public ECK8f eLbhX59K() {
        this.eLbhX59K = 0L;
        return this;
    }

    public void eszJ2B0a() {
        this.zDWsfFRp = new Object();
    }

    public ECK8f ivfTYNl(long j10) {
        this.eszJ2B0a = true;
        this.aXYSYCVY = j10;
        return this;
    }

    public ECK8f oZ7qYn(long j10, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j10 >= 0) {
            this.eLbhX59K = unit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public long rjljd6i() {
        return this.eLbhX59K;
    }

    public long zDWsfFRp() {
        if (this.eszJ2B0a) {
            return this.aXYSYCVY;
        }
        throw new IllegalStateException("No deadline");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ECK8f {
        @Override // p090cr.ECK8f
        public ECK8f oZ7qYn(long j10, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            return this;
        }

        @Override // p090cr.ECK8f
        public void dUI84() {
        }

        @Override // p090cr.ECK8f
        public ECK8f ivfTYNl(long j10) {
            return this;
        }
    }
}
