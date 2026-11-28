package La;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst extends LNd998w {
    public static final AtomicLongFieldUpdater pz7TsV = AtomicLongFieldUpdater.newUpdater(AAnYcst.class, "vskcqLTQ");
    public volatile long vskcqLTQ;

    public AAnYcst(int i10) {
        super(i10);
    }

    public final void c1pvtY(long j10) {
        pz7TsV.lazySet(this, j10);
    }

    @Override // Ja.Lx1jI.MY3jR
    public final long dUI84() {
        return this.vskcqLTQ;
    }

    public final long sMxPLer() {
        return this.vskcqLTQ;
    }
}
