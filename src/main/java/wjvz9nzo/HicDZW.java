package wjvz9nzo;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends FilterInputStream {
    public int njNibPNp;

    public HicDZW(InputStream inputStream) {
        super(inputStream);
        this.njNibPNp = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() {
        int i10 = this.njNibPNp;
        return i10 == Integer.MIN_VALUE ? super.available() : Math.min(i10, super.available());
    }

    public final long eszJ2B0a(long j10) {
        int i10 = this.njNibPNp;
        if (i10 == 0) {
            return -1L;
        }
        return (i10 == Integer.MIN_VALUE || j10 <= ((long) i10)) ? j10 : i10;
    }

    public final void ivfTYNl(long j10) {
        int i10 = this.njNibPNp;
        if (i10 == Integer.MIN_VALUE || j10 == -1) {
            return;
        }
        this.njNibPNp = (int) (((long) i10) - j10);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        super.mark(i10);
        this.njNibPNp = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (eszJ2B0a(1L) == -1) {
            return -1;
        }
        int i10 = super.read();
        ivfTYNl(1L);
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        super.reset();
        this.njNibPNp = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jEszJ2B0a = eszJ2B0a(j10);
        if (jEszJ2B0a == -1) {
            return 0L;
        }
        long jSkip = super.skip(jEszJ2B0a);
        ivfTYNl(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int iEszJ2B0a = (int) eszJ2B0a(i11);
        if (iEszJ2B0a == -1) {
            return -1;
        }
        int i12 = super.read(bArr, i10, iEszJ2B0a);
        ivfTYNl(i12);
        return i12;
    }
}
