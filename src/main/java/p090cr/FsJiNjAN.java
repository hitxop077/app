package p090cr;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface FsJiNjAN extends Closeable, Flushable, AutoCloseable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    ECK8f timeout();

    void write(N1vNRFSd n1vNRFSd, long j10);
}
