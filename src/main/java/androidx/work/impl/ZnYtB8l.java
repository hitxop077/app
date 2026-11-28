package androidx.work.impl;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZnYtB8l extends CancellationException {
    private final int reason;

    public ZnYtB8l(int i10) {
        this.reason = i10;
    }

    public final int getReason() {
        return this.reason;
    }
}
