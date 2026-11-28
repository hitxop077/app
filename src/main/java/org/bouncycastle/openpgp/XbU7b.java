package org.bouncycastle.openpgp;

/* JADX INFO: loaded from: classes5.dex */
public class XbU7b extends Exception {
    Exception underlying;

    public XbU7b(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.underlying;
    }

    public Exception getUnderlyingException() {
        return this.underlying;
    }

    public XbU7b(String str, Exception exc) {
        super(str);
        this.underlying = exc;
    }
}
