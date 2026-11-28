package p090cr;

import java.io.IOException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class U080F implements Kuh1mAB7 {
    private final Kuh1mAB7 delegate;

    public U080F(Kuh1mAB7 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "delegate", imports = {}))
    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final Kuh1mAB7 m422deprecated_delegate() {
        return this.delegate;
    }

    @Override // p090cr.Kuh1mAB7, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final Kuh1mAB7 delegate() {
        return this.delegate;
    }

    @Override // p090cr.Kuh1mAB7
    public long read(N1vNRFSd sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.delegate.read(sink, j10);
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
