package wjvz9nzo;

import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends InputStream implements AutoCloseable {
    public static final Queue gmzPK = Bv3FS.dUI84(0);
    public InputStream njNibPNp;
    public IOException vo5p9AUA;

    public static LNd998w ivfTYNl(InputStream inputStream) {
        LNd998w lNd998w;
        Queue queue = gmzPK;
        synchronized (queue) {
            lNd998w = (LNd998w) queue.poll();
        }
        if (lNd998w == null) {
            lNd998w = new LNd998w();
        }
        lNd998w.dUI84(inputStream);
        return lNd998w;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.njNibPNp.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.njNibPNp.close();
    }

    public void dUI84(InputStream inputStream) {
        this.njNibPNp = inputStream;
    }

    public IOException eszJ2B0a() {
        return this.vo5p9AUA;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.njNibPNp.mark(i10);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.njNibPNp.markSupported();
    }

    public void osx7Pl0E() {
        this.vo5p9AUA = null;
        this.njNibPNp = null;
        Queue queue = gmzPK;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            return this.njNibPNp.read();
        } catch (IOException e10) {
            this.vo5p9AUA = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.njNibPNp.reset();
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        try {
            return this.njNibPNp.skip(j10);
        } catch (IOException e10) {
            this.vo5p9AUA = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        try {
            return this.njNibPNp.read(bArr);
        } catch (IOException e10) {
            this.vo5p9AUA = e10;
            throw e10;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        try {
            return this.njNibPNp.read(bArr, i10, i11);
        } catch (IOException e10) {
            this.vo5p9AUA = e10;
            throw e10;
        }
    }
}
