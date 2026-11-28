package p335ks;

import java.io.OutputStream;
import java.security.KeyStore;

/* JADX INFO: loaded from: classes5.dex */
public class Lx1jI implements KeyStore.LoadStoreParameter {
    private final boolean forDEREncoding;
    private final OutputStream out;
    private final KeyStore.ProtectionParameter protectionParameter;

    public Lx1jI(OutputStream outputStream, KeyStore.ProtectionParameter protectionParameter, boolean z10) {
        this.out = outputStream;
        this.protectionParameter = protectionParameter;
        this.forDEREncoding = z10;
    }

    public OutputStream getOutputStream() {
        return this.out;
    }

    @Override // java.security.KeyStore.LoadStoreParameter
    public KeyStore.ProtectionParameter getProtectionParameter() {
        return this.protectionParameter;
    }

    public boolean isForDEREncoding() {
        return this.forDEREncoding;
    }

    public Lx1jI(OutputStream outputStream, char[] cArr, boolean z10) {
        this(outputStream, new KeyStore.PasswordProtection(cArr), z10);
    }
}
