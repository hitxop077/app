package Aa;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class N1vNRFSd extends Aa.MY3jR {
    public volatile int i2VlO;
    public static final long zigsCJW = p269io.netty.util.internal.JmXmcSi.eszJ2B0a(N1vNRFSd.class, "refCnt");
    public static final AtomicIntegerFieldUpdater ca3iT = AtomicIntegerFieldUpdater.newUpdater(N1vNRFSd.class, "i2VlO");
    public static final p269io.netty.util.internal.JmXmcSi bBHqyf = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends p269io.netty.util.internal.JmXmcSi {
        @Override // p269io.netty.util.internal.JmXmcSi
        public long jAM6dcNA() {
            return N1vNRFSd.zigsCJW;
        }

        @Override // p269io.netty.util.internal.JmXmcSi
        public AtomicIntegerFieldUpdater rtsRj() {
            return N1vNRFSd.ca3iT;
        }
    }

    public N1vNRFSd(int i10) {
        super(i10);
        bBHqyf.yxejkub(this);
    }

    public final boolean elpzZmY(boolean z10) {
        if (z10) {
            tV9jQB5();
        }
        return z10;
    }

    @Override // Aa.Bv3FS
    public boolean isAccessible() {
        return bBHqyf.eLbhX59K(this);
    }

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        return bBHqyf.dUI84(this);
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return elpzZmY(bBHqyf.oZ7qYn(this));
    }

    public final void rxiMtKDl() {
        bBHqyf.zPJpxWz(this);
    }

    public abstract void tV9jQB5();

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return elpzZmY(bBHqyf.rjljd6i(this, i10));
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain() {
        return (Bv3FS) bBHqyf.qLLw0g(this);
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch() {
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS retain(int i10) {
        return (Bv3FS) bBHqyf.q1ORKN(this, i10);
    }

    @Override // p269io.netty.util.JmXmcSi
    public Bv3FS touch(Object obj) {
        return this;
    }
}
