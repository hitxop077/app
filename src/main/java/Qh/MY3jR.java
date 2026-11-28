package Qh;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a.compareAndSet(false, true);
    }
}
