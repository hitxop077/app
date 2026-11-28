package Ia;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GMtmhHQ extends Lx1jI implements RunnableFuture {
    public Object cOkM2;
    public static final Runnable sRtu3PUY = new AAnYcst("COMPLETED");
    public static final Runnable ytgMq = new AAnYcst("CANCELLED");
    public static final Runnable lw3QOa = new AAnYcst("FAILED");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Callable {
        public final Runnable njNibPNp;
        public final Object vo5p9AUA;

        public MY3jR(Runnable runnable, Object obj) {
            this.njNibPNp = runnable;
            this.vo5p9AUA = obj;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            this.njNibPNp.run();
            return this.vo5p9AUA;
        }

        public String toString() {
            return "Callable(task: " + this.njNibPNp + ", result: " + this.vo5p9AUA + ')';
        }
    }

    public GMtmhHQ(VVpVRy vVpVRy, Runnable runnable, Object obj) {
        super(vVpVRy);
        this.cOkM2 = obj != null ? new MY3jR(runnable, obj) : runnable;
    }

    @Override // Ia.Lx1jI
    public StringBuilder akPTh9t() {
        StringBuilder sbAkPTh9t = super.akPTh9t();
        sbAkPTh9t.setCharAt(sbAkPTh9t.length() - 1, ',');
        sbAkPTh9t.append(" task: ");
        sbAkPTh9t.append(this.cOkM2);
        sbAkPTh9t.append(')');
        return sbAkPTh9t;
    }

    public final boolean baBvqf() {
        return super.rtsRj();
    }

    @Override // Ia.Lx1jI, Ia.AXWzg4r, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return oqgjooY(super.cancel(z10), ytgMq);
    }

    public final PGzD6265 dhljW(Throwable th2) {
        super.oZ7qYn(th2);
        oqgjooY(true, lw3QOa);
        return this;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    public final PGzD6265 eImdmIyv(Object obj) {
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public Object htsFy() {
        Object obj = this.cOkM2;
        if (obj instanceof Callable) {
            return ((Callable) obj).call();
        }
        ((Runnable) obj).run();
        return null;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    public final PGzD6265 oZ7qYn(Throwable th2) {
        throw new IllegalStateException();
    }

    public final boolean oqgjooY(boolean z10, Runnable runnable) {
        if (z10) {
            this.cOkM2 = runnable;
        }
        return z10;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    public final boolean oyaOvpOs(Throwable th2) {
        return false;
    }

    public final PGzD6265 pXVfQS(Object obj) {
        super.eImdmIyv(obj);
        oqgjooY(true, sRtu3PUY);
        return this;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    public final boolean q1ORKN(Object obj) {
        return false;
    }

    public void run() {
        try {
            if (baBvqf()) {
                pXVfQS(htsFy());
            }
        } catch (Throwable th2) {
            dhljW(th2);
        }
    }

    public GMtmhHQ(VVpVRy vVpVRy, Runnable runnable) {
        super(vVpVRy);
        this.cOkM2 = runnable;
    }

    public GMtmhHQ(VVpVRy vVpVRy, Callable callable) {
        super(vVpVRy);
        this.cOkM2 = callable;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        public String toString() {
            return this.njNibPNp;
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }
}
