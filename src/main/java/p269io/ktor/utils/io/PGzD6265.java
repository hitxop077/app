package p269io.ktor.utils.io;

import java.io.IOException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 implements LNd998w {
    public final Gyx10a aXYSYCVY;
    private volatile U080F closed;

    public PGzD6265(Gyx10a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.aXYSYCVY = source;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Throwable dUI84() {
        U080F u080f = this.closed;
        if (u080f != null) {
            return U080F.eLbhX59K(u080f, null, 1, null);
        }
        return null;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Object oZ7qYn(int i10, Continuation continuation) throws Throwable {
        Throwable thDUI84 = dUI84();
        if (thDUI84 == null) {
            return Boxing.boxBoolean(this.aXYSYCVY.request(i10));
        }
        throw thDUI84;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public void osx7Pl0E(Throwable th2) {
        String message;
        if (this.closed != null) {
            return;
        }
        this.aXYSYCVY.close();
        if (th2 == null || (message = th2.getMessage()) == null) {
            message = "Channel was cancelled";
        }
        this.closed = new U080F(new IOException(message, th2));
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Gyx10a rjljd6i() throws Throwable {
        Throwable thDUI84 = dUI84();
        if (thDUI84 == null) {
            return this.aXYSYCVY.zDWsfFRp();
        }
        throw thDUI84;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public boolean zPJpxWz() {
        return this.aXYSYCVY.d3penA();
    }
}
