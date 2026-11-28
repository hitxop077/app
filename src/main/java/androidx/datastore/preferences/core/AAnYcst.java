package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public final AtomicBoolean eszJ2B0a;

    public AAnYcst(boolean z10) {
        this.eszJ2B0a = new AtomicBoolean(z10);
    }

    public final void aXYSYCVY(boolean z10) {
        this.eszJ2B0a.set(z10);
    }

    public final boolean eszJ2B0a() {
        return this.eszJ2B0a.get();
    }
}
