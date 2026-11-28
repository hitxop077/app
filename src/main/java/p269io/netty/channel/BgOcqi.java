package p269io.netty.channel;

import Ia.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi extends PGzD6265 {
    public final Throwable gmzPK;

    public BgOcqi(N1vNRFSd n1vNRFSd, VVpVRy vVpVRy, Throwable th2) {
        super(n1vNRFSd, vVpVRy);
        this.gmzPK = (Throwable) p269io.netty.util.internal.VVpVRy.eLbhX59K(th2, "cause");
    }

    @Override // Ia.AXWzg4r
    public boolean jAM6dcNA() {
        return false;
    }

    @Override // Ia.AXWzg4r
    public Throwable osx7Pl0E() {
        return this.gmzPK;
    }
}
