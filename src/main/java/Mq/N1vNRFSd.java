package Mq;

import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p090cr.Gyx10a;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class N1vNRFSd extends RequestBody {
    public final RequestBody eszJ2B0a;

    public N1vNRFSd(RequestBody delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = delegate;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return -1L;
    }

    @Override // okhttp3.RequestBody
    /* JADX INFO: renamed from: contentType */
    public MediaType getContentType() {
        return this.eszJ2B0a.getContentType();
    }

    @Override // okhttp3.RequestBody
    public boolean isOneShot() {
        return this.eszJ2B0a.isOneShot();
    }

    @Override // okhttp3.RequestBody
    public void writeTo(p090cr.XbU7b sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(new Gyx10a(sink));
        try {
            this.eszJ2B0a.writeTo(xbU7bAXYSYCVY);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(xbU7bAXYSYCVY, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(xbU7bAXYSYCVY, th2);
                throw th3;
            }
        }
    }
}
