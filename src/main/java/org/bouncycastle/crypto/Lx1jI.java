package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI extends Exception {
    private Throwable cause;

    public Lx1jI() {
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public Lx1jI(String str) {
        super(str);
    }

    public Lx1jI(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
