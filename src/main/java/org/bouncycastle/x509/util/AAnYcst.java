package org.bouncycastle.x509.util;

/* JADX INFO: loaded from: classes5.dex */
public class AAnYcst extends Exception {
    Throwable _e;

    public AAnYcst(String str, Throwable th2) {
        super(str);
        this._e = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._e;
    }
}
