package p269io.netty.resolver.dns;

import Ea.AXWzg4r;
import Ea.H8UuVVi;
import Ea.Jg4Z0Io9;
import Ea.W7Cnq5;
import Ia.PGzD6265;
import java.net.InetSocketAddress;
import p269io.netty.channel.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class FsJiNjAN extends DnsQueryContext {
    public FsJiNjAN(N1vNRFSd n1vNRFSd, InetSocketAddress inetSocketAddress, XR9Xco xR9Xco, int i10, boolean z10, long j10, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265) {
        super(n1vNRFSd, inetSocketAddress, xR9Xco, i10, z10, j10, jg4Z0Io9, h8UuVViArr, pGzD6265, null, false);
    }

    @Override // p269io.netty.resolver.dns.DnsQueryContext
    public AXWzg4r bsO5Vo(int i10, InetSocketAddress inetSocketAddress) {
        return new W7Cnq5(i10);
    }

    @Override // p269io.netty.resolver.dns.DnsQueryContext
    public String c1pvtY() {
        return "TCP";
    }
}
