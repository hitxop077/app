package p269io.ktor.utils.io;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import p591tb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JmXmcSi implements LNd998w {
    public final LNd998w aXYSYCVY;
    public final MY3jR eLbhX59K;
    public long ivfTYNl;
    public long zDWsfFRp;

    public JmXmcSi(LNd998w delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.aXYSYCVY = delegate;
        this.eLbhX59K = new MY3jR();
    }

    public final long aXYSYCVY() {
        eLbhX59K();
        return this.ivfTYNl;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Throwable dUI84() {
        return this.aXYSYCVY.dUI84();
    }

    public final void eLbhX59K() {
        this.ivfTYNl += this.zDWsfFRp - this.eLbhX59K.rjljd6i();
        this.zDWsfFRp = this.eLbhX59K.rjljd6i();
    }

    @Override // p269io.ktor.utils.io.LNd998w
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public MY3jR rjljd6i() {
        eLbhX59K();
        this.zDWsfFRp += this.eLbhX59K.nMgzJAb(this.aXYSYCVY.rjljd6i());
        return this.eLbhX59K;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Object oZ7qYn(int i10, Continuation continuation) {
        return rjljd6i().rjljd6i() < ((long) i10) ? this.aXYSYCVY.oZ7qYn(i10, continuation) : Boxing.boxBoolean(true);
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public void osx7Pl0E(Throwable th2) {
        this.aXYSYCVY.osx7Pl0E(th2);
        this.eLbhX59K.close();
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public boolean zPJpxWz() {
        return this.eLbhX59K.d3penA() && this.aXYSYCVY.zPJpxWz();
    }
}
