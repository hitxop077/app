package org.bouncycastle.openpgp;

/* JADX INFO: loaded from: classes5.dex */
public class Jg4Z0Io9 extends RuntimeException {
    private final Throwable cause;

    public Jg4Z0Io9(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
