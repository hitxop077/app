package Ia;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b extends RFQ3AA8 {
    public final VVpVRy njNibPNp;

    public XbU7b(VVpVRy vVpVRy) {
        this.njNibPNp = vVpVRy;
    }

    @Override // Ia.AXWzg4r
    public AXWzg4r c1pvtY() throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        return this;
    }

    @Override // Ia.AXWzg4r, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // Ia.AXWzg4r
    public AXWzg4r eszJ2B0a(JmXmcSi jmXmcSi) {
        Lx1jI.ydGaB1bU(mK94T(), this, (JmXmcSi) p269io.netty.util.internal.VVpVRy.eLbhX59K(jmXmcSi, "listener"));
        return this;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    public VVpVRy mK94T() {
        return this.njNibPNp;
    }

    @Override // Ia.AXWzg4r
    public boolean rjljd6i(long j10, TimeUnit timeUnit) throws InterruptedException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        return true;
    }

    @Override // Ia.AXWzg4r
    public AXWzg4r uTIfLNK0(JmXmcSi jmXmcSi) {
        return this;
    }
}
