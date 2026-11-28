package p269io.netty.resolver.dns;

import Ea.AliKj1I;
import Ea.Jg4Z0Io9;
import java.net.InetSocketAddress;
import java.util.List;
import p269io.netty.channel.HicDZW;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Qq2TyU2J implements LksRT6 {
    public final RFQ3AA8 aXYSYCVY;
    public final Jg4Z0Io9 eLbhX59K;
    public final LNd998w eszJ2B0a;
    public InetSocketAddress zDWsfFRp;

    public Qq2TyU2J(Jg4Z0Io9 jg4Z0Io9, LNd998w lNd998w, RFQ3AA8 rfq3aa8) {
        this.eLbhX59K = (Jg4Z0Io9) VVpVRy.eLbhX59K(jg4Z0Io9, "question");
        this.eszJ2B0a = (LNd998w) VVpVRy.eLbhX59K(lNd998w, "logger");
        this.aXYSYCVY = (RFQ3AA8) VVpVRy.eLbhX59K(rfq3aa8, "level");
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public void aXYSYCVY(InetSocketAddress inetSocketAddress, HicDZW hicDZW) {
        this.zDWsfFRp = inetSocketAddress;
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public LksRT6 dUI84(AliKj1I aliKj1I) {
        this.eszJ2B0a.log(this.aXYSYCVY, "from {} : {} no answer {}", this.zDWsfFRp, this.eLbhX59K, aliKj1I);
        return this;
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public LksRT6 eLbhX59K(Jg4Z0Io9 jg4Z0Io9) {
        this.eszJ2B0a.log(this.aXYSYCVY, "from {} : {} CNAME question {}", this.zDWsfFRp, this.eLbhX59K, jg4Z0Io9);
        return this;
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public void ivfTYNl(Throwable th2) {
        InetSocketAddress inetSocketAddress = this.zDWsfFRp;
        if (inetSocketAddress != null) {
            this.eszJ2B0a.log(this.aXYSYCVY, "from {} : {} failure", inetSocketAddress, this.eLbhX59K, th2);
        } else {
            this.eszJ2B0a.log(this.aXYSYCVY, "{} query never written and failed", this.eLbhX59K, th2);
        }
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public LksRT6 osx7Pl0E(List list) {
        this.eszJ2B0a.log(this.aXYSYCVY, "from {} : {} redirected", this.zDWsfFRp, this.eLbhX59K);
        return this;
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public void zDWsfFRp(int i10) {
        InetSocketAddress inetSocketAddress = this.zDWsfFRp;
        if (inetSocketAddress != null) {
            this.eszJ2B0a.log(this.aXYSYCVY, "from {} : {} cancelled with {} queries remaining", inetSocketAddress, this.eLbhX59K, Integer.valueOf(i10));
        } else {
            this.eszJ2B0a.log(this.aXYSYCVY, "{} query never written and cancelled with {} queries remaining", this.eLbhX59K, Integer.valueOf(i10));
        }
    }

    @Override // p269io.netty.resolver.dns.LksRT6
    public void eszJ2B0a() {
    }
}
