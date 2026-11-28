package p269io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W7Cnq5 implements p269io.netty.resolver.dns.MY3jR {
    public final int aXYSYCVY;
    public final Comparator eLbhX59K;
    public final int eszJ2B0a;
    public final N1vNRFSd zDWsfFRp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public MY3jR() {
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public boolean oZ7qYn(InetSocketAddress inetSocketAddress) {
            return false;
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
            return U080F.gbFHS2() >= 7 ? inetSocketAddress.getHostString().equalsIgnoreCase(inetSocketAddress2.getHostString()) : inetSocketAddress.getHostName().equalsIgnoreCase(inetSocketAddress2.getHostName());
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        public void zPJpxWz(String str, List list) {
            if (W7Cnq5.this.eLbhX59K != null) {
                Collections.sort(list, W7Cnq5.this.eLbhX59K);
            }
        }
    }

    public W7Cnq5(int i10, int i11, Comparator comparator) {
        int i12 = N1vNRFSd.zDWsfFRp;
        this.eszJ2B0a = Math.min(i12, VVpVRy.oZ7qYn(i10, "minTtl"));
        this.aXYSYCVY = Math.min(i12, VVpVRy.osx7Pl0E(i11, "maxTtl"));
        if (i10 <= i11) {
            this.eLbhX59K = comparator;
            return;
        }
        throw new IllegalArgumentException("minTtl: " + i10 + ", maxTtl: " + i11 + " (expected: 0 <= minTtl <= maxTtl)");
    }

    @Override // p269io.netty.resolver.dns.MY3jR
    public void clear() {
        this.zDWsfFRp.ivfTYNl();
    }

    @Override // p269io.netty.resolver.dns.MY3jR
    public void eszJ2B0a(String str, InetSocketAddress inetSocketAddress, long j10, QLaNltKD qLaNltKD) {
        VVpVRy.eLbhX59K(str, "hostname");
        VVpVRy.eLbhX59K(inetSocketAddress, "address");
        VVpVRy.eLbhX59K(qLaNltKD, SFConstants.LOOP);
        if (U080F.gbFHS2() < 7 || inetSocketAddress.getHostString() != null) {
            this.zDWsfFRp.zDWsfFRp(str, inetSocketAddress, Math.max(this.eszJ2B0a, (int) Math.min(this.aXYSYCVY, j10)), qLaNltKD);
        }
    }

    @Override // p269io.netty.resolver.dns.MY3jR
    public AliKj1I get(String str) {
        VVpVRy.eLbhX59K(str, "hostname");
        List listDUI84 = this.zDWsfFRp.dUI84(str);
        if (listDUI84 == null || listDUI84.isEmpty()) {
            return null;
        }
        return new YcaGN(listDUI84, 0);
    }

    public String toString() {
        return "DefaultAuthoritativeDnsServerCache(minTtl=" + this.eszJ2B0a + ", maxTtl=" + this.aXYSYCVY + ", cached nameservers=" + this.zDWsfFRp.rjljd6i() + ')';
    }
}
