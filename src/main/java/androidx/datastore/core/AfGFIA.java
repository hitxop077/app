package androidx.datastore.core;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AfGFIA extends OutputStream implements AutoCloseable {
    public final FileOutputStream njNibPNp;

    public AfGFIA(FileOutputStream fileOutputStream) {
        Intrinsics.checkNotNullParameter(fileOutputStream, "fileOutputStream");
        this.njNibPNp = fileOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.njNibPNp.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        this.njNibPNp.write(i10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] b10) throws IOException {
        Intrinsics.checkNotNullParameter(b10, "b");
        this.njNibPNp.write(b10);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bytes, int i10, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.njNibPNp.write(bytes, i10, i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
