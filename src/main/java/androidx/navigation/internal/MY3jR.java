package androidx.navigation.internal;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final AtomicInteger eszJ2B0a;

    public MY3jR(int i10) {
        this.eszJ2B0a = new AtomicInteger(i10);
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a.get();
    }

    public final int eLbhX59K() {
        return this.eszJ2B0a.incrementAndGet();
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a.decrementAndGet();
    }
}
