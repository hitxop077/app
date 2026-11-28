package p211gr;

import java.io.IOException;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class CadWAic implements Enumeration {
    public Object aXYSYCVY = eszJ2B0a();
    public U080F eszJ2B0a;

    public CadWAic(byte[] bArr) {
        this.eszJ2B0a = new U080F(bArr, true);
    }

    public final Object eszJ2B0a() {
        try {
            return this.eszJ2B0a.uTIfLNK0();
        } catch (IOException e10) {
            throw new LksRT6("malformed ASN.1: " + e10, e10);
        }
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.aXYSYCVY != null;
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        Object obj = this.aXYSYCVY;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.aXYSYCVY = eszJ2B0a();
        return obj;
    }
}
