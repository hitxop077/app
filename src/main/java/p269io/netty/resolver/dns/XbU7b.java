package p269io.netty.resolver.dns;

import Ea.AXWzg4r;
import Ea.H8UuVVi;
import Ea.Jg4Z0Io9;
import Ea.LNd998w;
import Ia.PGzD6265;
import java.net.InetSocketAddress;
import p269io.netty.channel.N1vNRFSd;
import p767za.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b extends DnsQueryContext {
    public XbU7b(N1vNRFSd n1vNRFSd, InetSocketAddress inetSocketAddress, XR9Xco xR9Xco, int i10, boolean z10, long j10, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, RFQ3AA8 rfq3aa8, boolean z11) {
        super(n1vNRFSd, inetSocketAddress, xR9Xco, i10, z10, j10, jg4Z0Io9, h8UuVViArr, pGzD6265, rfq3aa8, z11);
    }

    @Override // p269io.netty.resolver.dns.DnsQueryContext
    public AXWzg4r bsO5Vo(int i10, InetSocketAddress inetSocketAddress) {
        return new LNd998w(null, inetSocketAddress, i10);
    }

    @Override // p269io.netty.resolver.dns.DnsQueryContext
    public String c1pvtY() {
        return "UDP";
    }
}
