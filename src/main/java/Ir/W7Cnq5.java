package Ir;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.ZKBAd;

/* JADX INFO: loaded from: classes5.dex */
public class W7Cnq5 extends FilterInputStream {
    public ZKBAd njNibPNp;

    public W7Cnq5(InputStream inputStream, ZKBAd zKBAd) {
        super(inputStream);
        this.njNibPNp = zKBAd;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        if (i10 >= 0) {
            this.njNibPNp.update((byte) i10);
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = ((FilterInputStream) this).in.read(bArr, i10, i11);
        if (i12 >= 0) {
            this.njNibPNp.update(bArr, i10, i12);
        }
        return i12;
    }
}
