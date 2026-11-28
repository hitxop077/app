package p090cr;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SFMiYa implements FsJiNjAN {
    private final FsJiNjAN delegate;

    public SFMiYa(FsJiNjAN delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}))
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final FsJiNjAN m421deprecated_delegate() {
        return this.delegate;
    }

    @Override // p090cr.FsJiNjAN, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final FsJiNjAN delegate() {
        return this.delegate;
    }

    @Override // p090cr.FsJiNjAN, java.io.Flushable
    public void flush() throws IOException {
        this.delegate.flush();
    }

    @Override // p090cr.FsJiNjAN
    public ECK8f timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // p090cr.FsJiNjAN
    public void write(N1vNRFSd source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        this.delegate.write(source, j10);
    }
}
