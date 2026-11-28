package p269io.netty.channel;

import Ia.JQAVH;
import Ia.JmXmcSi;
import Ia.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AfGFIA extends JQAVH implements RkdvoZ {
    public final N1vNRFSd cOkM2;

    public AfGFIA(N1vNRFSd n1vNRFSd) {
        this.cOkM2 = n1vNRFSd;
    }

    @Override // p269io.netty.channel.IMpOqqn
    /* JADX INFO: renamed from: cn2fu, reason: merged with bridge method [inline-methods] */
    public RkdvoZ zPJpxWz() {
        return eImdmIyv(null);
    }

    @Override // Ia.Lx1jI
    public VVpVRy d3penA() {
        VVpVRy vVpVRyD3penA = super.d3penA();
        return vVpVRyD3penA == null ? dUI84().eventLoop() : vVpVRyD3penA;
    }

    @Override // p269io.netty.channel.HicDZW, p269io.netty.channel.IMpOqqn
    public N1vNRFSd dUI84() {
        return this.cOkM2;
    }

    @Override // Ia.Lx1jI
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public RkdvoZ uTIfLNK0(JmXmcSi jmXmcSi) {
        super.dhljW(jmXmcSi);
        return this;
    }

    @Override // Ia.Lx1jI
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public RkdvoZ c1pvtY() throws InterruptedException {
        super.htsFy();
        return this;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    /* JADX INFO: renamed from: qCP0O, reason: merged with bridge method [inline-methods] */
    public RkdvoZ eImdmIyv(Void r10) {
        super.baBvqf(r10);
        return this;
    }

    @Override // Ia.Lx1jI, Ia.PGzD6265
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public RkdvoZ oZ7qYn(Throwable th2) {
        super.pXVfQS(th2);
        return this;
    }

    @Override // p269io.netty.channel.IMpOqqn
    public boolean uYRSwDm() {
        return q1ORKN(null);
    }

    @Override // Ia.Lx1jI
    public void z3luKc() {
        if (dUI84().isRegistered()) {
            super.z3luKc();
        }
    }

    @Override // Ia.Lx1jI, Ia.AXWzg4r
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public RkdvoZ eszJ2B0a(JmXmcSi jmXmcSi) {
        super.oqgjooY(jmXmcSi);
        return this;
    }
}
