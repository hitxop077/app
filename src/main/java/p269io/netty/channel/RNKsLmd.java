package p269io.netty.channel;

import Ia.JmXmcSi;
import Ia.Lx1jI;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RNKsLmd extends Lx1jI implements IMpOqqn {
    public final N1vNRFSd cOkM2;

    public RNKsLmd(N1vNRFSd n1vNRFSd) {
        this.cOkM2 = (N1vNRFSd) VVpVRy.eLbhX59K(n1vNRFSd, "channel");
    }

    @Override // Ia.Lx1jI
    public Ia.VVpVRy d3penA() {
        Ia.VVpVRy vVpVRyD3penA = super.d3penA();
        return vVpVRyD3penA == null ? dUI84().eventLoop() : vVpVRyD3penA;
    }

    @Override // p269io.netty.channel.IMpOqqn
    public N1vNRFSd dUI84() {
        return this.cOkM2;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    /* JADX INFO: renamed from: dhljW, reason: merged with bridge method [inline-methods] */
    public IMpOqqn eImdmIyv(Void r10) {
        super.eImdmIyv(r10);
        return this;
    }

    @Override // Ia.Lx1jI
    /* JADX INFO: renamed from: htsFy, reason: merged with bridge method [inline-methods] */
    public IMpOqqn uTIfLNK0(JmXmcSi jmXmcSi) {
        super.uTIfLNK0(jmXmcSi);
        return this;
    }

    @Override // Ia.Lx1jI
    /* JADX INFO: renamed from: oqgjooY, reason: merged with bridge method [inline-methods] */
    public IMpOqqn c1pvtY() throws InterruptedException {
        super.c1pvtY();
        return this;
    }

    public boolean uYRSwDm() {
        return q1ORKN(null);
    }

    @Override // Ia.Lx1jI
    public void z3luKc() {
        if (dUI84().isRegistered()) {
            super.z3luKc();
        }
    }

    public IMpOqqn zPJpxWz() {
        return eImdmIyv(null);
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    public IMpOqqn oZ7qYn(Throwable th2) {
        super.oZ7qYn(th2);
        return this;
    }

    public RNKsLmd(N1vNRFSd n1vNRFSd, Ia.VVpVRy vVpVRy) {
        super(vVpVRy);
        this.cOkM2 = (N1vNRFSd) VVpVRy.eLbhX59K(n1vNRFSd, "channel");
    }

    @Override // Ia.Lx1jI, Ia.AXWzg4r
    public IMpOqqn eszJ2B0a(JmXmcSi jmXmcSi) {
        super.eszJ2B0a(jmXmcSi);
        return this;
    }
}
