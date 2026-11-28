package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN extends Writer implements AutoCloseable {
    public final String njNibPNp;
    public StringBuilder vo5p9AUA = new StringBuilder(128);

    public FsJiNjAN(String str) {
        this.njNibPNp = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        eszJ2B0a();
    }

    public final void eszJ2B0a() {
        if (this.vo5p9AUA.length() > 0) {
            this.vo5p9AUA.toString();
            StringBuilder sb2 = this.vo5p9AUA;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        eszJ2B0a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                eszJ2B0a();
            } else {
                this.vo5p9AUA.append(c10);
            }
        }
    }
}
