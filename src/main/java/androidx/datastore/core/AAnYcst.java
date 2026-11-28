package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final AtomicInteger eszJ2B0a;

    public AAnYcst(int i10) {
        this.eszJ2B0a = new AtomicInteger(i10);
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a.get();
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a.getAndIncrement();
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a.decrementAndGet();
    }

    public final int zDWsfFRp() {
        return this.eszJ2B0a.incrementAndGet();
    }
}
