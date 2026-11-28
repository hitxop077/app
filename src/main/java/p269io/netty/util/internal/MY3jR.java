package p269io.netty.util.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends FilterInputStream {
    public final int njNibPNp;
    public int vo5p9AUA;

    public MY3jR(InputStream inputStream, int i10) {
        super(inputStream);
        this.njNibPNp = VVpVRy.osx7Pl0E(i10, "maxRead");
    }

    public final void eszJ2B0a() throws IOException {
        if (this.vo5p9AUA <= this.njNibPNp) {
            return;
        }
        throw new IOException("Maximum number of bytes read: " + this.vo5p9AUA);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        eszJ2B0a();
        int i10 = super.read();
        if (i10 != -1) {
            this.vo5p9AUA++;
        }
        return i10;
    }

    public MY3jR(InputStream inputStream) {
        this(inputStream, 8192);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        eszJ2B0a();
        int i12 = super.read(bArr, i10, Math.min(i11, (this.njNibPNp - this.vo5p9AUA) + 1));
        if (i12 != -1) {
            this.vo5p9AUA += i12;
        }
        return i12;
    }
}
