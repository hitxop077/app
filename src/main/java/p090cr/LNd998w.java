package p090cr;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w implements FsJiNjAN {
    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return ECK8f.osx7Pl0E;
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j10);
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() {
    }
}
