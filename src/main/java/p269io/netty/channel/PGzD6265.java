package p269io.netty.channel;

import Ia.JmXmcSi;
import Ia.VVpVRy;
import Ia.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PGzD6265 extends XbU7b implements HicDZW {
    public final N1vNRFSd vo5p9AUA;

    public PGzD6265(N1vNRFSd n1vNRFSd, VVpVRy vVpVRy) {
        super(vVpVRy);
        this.vo5p9AUA = (N1vNRFSd) p269io.netty.util.internal.VVpVRy.eLbhX59K(n1vNRFSd, "channel");
    }

    @Override // p269io.netty.channel.HicDZW, p269io.netty.channel.IMpOqqn
    public N1vNRFSd dUI84() {
        return this.vo5p9AUA;
    }

    @Override // Ia.XbU7b
    public VVpVRy mK94T() {
        VVpVRy vVpVRyMK94T = super.mK94T();
        return vVpVRyMK94T == null ? dUI84().eventLoop() : vVpVRyMK94T;
    }

    @Override // Ia.AXWzg4r
    /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
    public Void bsO5Vo() {
        return null;
    }

    @Override // Ia.XbU7b, Ia.AXWzg4r
    /* JADX INFO: renamed from: wtGiK9b, reason: merged with bridge method [inline-methods] */
    public HicDZW uTIfLNK0(JmXmcSi jmXmcSi) {
        super.uTIfLNK0(jmXmcSi);
        return this;
    }

    @Override // Ia.XbU7b, Ia.AXWzg4r
    public HicDZW eszJ2B0a(JmXmcSi jmXmcSi) {
        super.eszJ2B0a(jmXmcSi);
        return this;
    }

    @Override // Ia.XbU7b, Ia.AXWzg4r
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public HicDZW c1pvtY() {
        return this;
    }
}
