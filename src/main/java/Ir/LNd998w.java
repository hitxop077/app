package Ir;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w extends FilterInputStream {
    public LksRT6 njNibPNp;

    public LNd998w(InputStream inputStream, LksRT6 lksRT6) {
        super(inputStream);
        this.njNibPNp = lksRT6;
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
        if (i12 > 0) {
            this.njNibPNp.update(bArr, i10, i12);
        }
        return i12;
    }
}
