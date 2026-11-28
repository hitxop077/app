package La;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg extends XbU7b {
    public static final AtomicLongFieldUpdater fdmP9GD = AtomicLongFieldUpdater.newUpdater(GU39Hcg.class, "xINpNt2d");
    public volatile long xINpNt2d;

    public GU39Hcg(int i10) {
        super(i10);
        this.xINpNt2d = i10;
    }

    public final void mTWLV(long j10) {
        fdmP9GD.lazySet(this, j10);
    }

    public final long yxejkub() {
        return this.xINpNt2d;
    }
}
