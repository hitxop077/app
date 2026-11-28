package p269io.netty.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p269io.netty.util.internal.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst implements JmXmcSi {
    public volatile int njNibPNp = zYD7SXW6.aXYSYCVY();
    public static final long vo5p9AUA = JmXmcSi.eszJ2B0a(AAnYcst.class, "refCnt");
    public static final AtomicIntegerFieldUpdater gmzPK = AtomicIntegerFieldUpdater.newUpdater(AAnYcst.class, "njNibPNp");
    public static final JmXmcSi zYD7SXW6 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends JmXmcSi {
        @Override // p269io.netty.util.internal.JmXmcSi
        public long jAM6dcNA() {
            return AAnYcst.vo5p9AUA;
        }

        @Override // p269io.netty.util.internal.JmXmcSi
        public AtomicIntegerFieldUpdater rtsRj() {
            return AAnYcst.gmzPK;
        }
    }

    private boolean zDWsfFRp(boolean z10) {
        if (z10) {
            eLbhX59K();
        }
        return z10;
    }

    public abstract void eLbhX59K();

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        return zYD7SXW6.dUI84(this);
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return zDWsfFRp(zYD7SXW6.oZ7qYn(this));
    }

    @Override // p269io.netty.util.JmXmcSi
    public JmXmcSi retain() {
        return zYD7SXW6.qLLw0g(this);
    }

    @Override // p269io.netty.util.JmXmcSi
    public JmXmcSi touch() {
        return touch(null);
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return zDWsfFRp(zYD7SXW6.rjljd6i(this, i10));
    }

    @Override // p269io.netty.util.JmXmcSi
    public JmXmcSi retain(int i10) {
        return zYD7SXW6.q1ORKN(this, i10);
    }
}
