package La;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class W7Cnq5 extends RFQ3AA8 {
    public static final AtomicLongFieldUpdater zYD7SXW6 = AtomicLongFieldUpdater.newUpdater(W7Cnq5.class, "gmzPK");
    public volatile long gmzPK;

    public W7Cnq5(int i10) {
        super(i10);
    }

    @Override // Ja.Lx1jI.MY3jR
    public final long eLbhX59K() {
        return this.gmzPK;
    }

    public final boolean q1ORKN(long j10, long j11) {
        return zYD7SXW6.compareAndSet(this, j10, j11);
    }
}
