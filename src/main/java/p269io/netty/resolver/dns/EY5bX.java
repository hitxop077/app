package p269io.netty.resolver.dns;

import Ea.Jg4Z0Io9;
import Fa.MY3jR;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;
import p269io.netty.util.internal.logging.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX implements RkdvoZ {
    public static final LNd998w eLbhX59K = N1vNRFSd.aXYSYCVY(EY5bX.class);
    public final RFQ3AA8 aXYSYCVY;
    public final LNd998w eszJ2B0a;

    public EY5bX() {
        this(MY3jR.DEBUG);
    }

    public static RFQ3AA8 aXYSYCVY(MY3jR mY3jR) {
        return ((MY3jR) VVpVRy.eLbhX59K(mY3jR, "level")).toInternalLevel();
    }

    @Override // p269io.netty.resolver.dns.RkdvoZ
    public LksRT6 eszJ2B0a(Jg4Z0Io9 jg4Z0Io9) {
        return new Qq2TyU2J(jg4Z0Io9, this.eszJ2B0a, this.aXYSYCVY);
    }

    public EY5bX(MY3jR mY3jR) {
        this.aXYSYCVY = aXYSYCVY(mY3jR);
        this.eszJ2B0a = eLbhX59K;
    }
}
