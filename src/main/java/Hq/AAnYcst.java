package Hq;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import p090cr.ECK8f;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends ResponseBody implements Kuh1mAB7 {
    public final MediaType njNibPNp;
    public final long vo5p9AUA;

    public AAnYcst(MediaType mediaType, long j10) {
        this.njNibPNp = mediaType;
        this.vo5p9AUA = j10;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentLength */
    public long get$contentLength() {
        return this.vo5p9AUA;
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: contentType */
    public MediaType get$contentType() {
        return this.njNibPNp;
    }

    @Override // p090cr.Kuh1mAB7
    public long read(p090cr.N1vNRFSd sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // okhttp3.ResponseBody
    /* JADX INFO: renamed from: source */
    public p090cr.W7Cnq5 get$this_asResponseBody() {
        return ZKBAd.eLbhX59K(this);
    }

    @Override // p090cr.Kuh1mAB7
    public ECK8f timeout() {
        return ECK8f.osx7Pl0E;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable, p090cr.Kuh1mAB7
    public void close() {
    }
}
