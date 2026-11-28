package p269io.netty.resolver.dns;

import Ea.H8UuVVi;
import Ea.IMpOqqn;
import Ia.PGzD6265;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
import p269io.netty.channel.N1vNRFSd;
import p269io.netty.channel.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SFMiYa extends PGzD6265 {
    public final MY3jR c1pvtY;
    public final boolean eImdmIyv;
    public final U080F sMxPLer;

    public SFMiYa(DnsNameResolver dnsNameResolver, N1vNRFSd n1vNRFSd, PGzD6265 pGzD6265, String str, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i10, U080F u080f, MY3jR mY3jR, boolean z10) {
        super(dnsNameResolver, n1vNRFSd, pGzD6265, str, 1, dnsNameResolver.resolveRecordTypes(), h8UuVViArr, aliKj1I, i10);
        this.sMxPLer = u080f;
        this.c1pvtY = mY3jR;
        this.eImdmIyv = z10;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public void bsO5Vo(String str, PGzD6265 pGzD6265) {
        if (DnsNameResolver.doResolveAllCached(str, this.oZ7qYn, pGzD6265, this.sMxPLer, this.eszJ2B0a.searchDomains(), this.eszJ2B0a.ndots(), this.eszJ2B0a.resolvedInternetProtocolFamiliesUnsafe())) {
            return;
        }
        super.bsO5Vo(str, pGzD6265);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public boolean z3luKc(InetAddress inetAddress) {
        return this.eImdmIyv && this.eszJ2B0a.preferredAddressType().addressType() == inetAddress.getClass();
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public List c1pvtY(List list) {
        Collections.sort(list, UvR31Td.eszJ2B0a(this.eszJ2B0a.preferredAddressType()));
        return list;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public PGzD6265 d3penA(DnsNameResolver dnsNameResolver, N1vNRFSd n1vNRFSd, PGzD6265 pGzD6265, String str, int i10, IMpOqqn[] iMpOqqnArr, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i11) {
        return new SFMiYa(dnsNameResolver, n1vNRFSd, pGzD6265, str, h8UuVViArr, aliKj1I, i11, this.sMxPLer, this.c1pvtY, this.eImdmIyv);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public boolean egsKh() {
        return false;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: gOqrBax, reason: merged with bridge method [inline-methods] */
    public InetAddress oyaOvpOs(H8UuVVi h8UuVVi, String str, H8UuVVi[] h8UuVViArr, QLaNltKD qLaNltKD) {
        return VVpVRy.eszJ2B0a(h8UuVVi, str, this.eszJ2B0a.isDecodeIdn());
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public U080F rrOpSI() {
        return this.sMxPLer;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public void uTIfLNK0(String str, H8UuVVi[] h8UuVViArr, UnknownHostException unknownHostException) {
        this.sMxPLer.eszJ2B0a(str, h8UuVViArr, unknownHostException, yxejkub().eventLoop());
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: yiLiUsMh, reason: merged with bridge method [inline-methods] */
    public void q1ORKN(String str, H8UuVVi[] h8UuVViArr, H8UuVVi h8UuVVi, InetAddress inetAddress) {
        this.sMxPLer.aXYSYCVY(str, h8UuVViArr, inetAddress, h8UuVVi.aXYSYCVY(), yxejkub().eventLoop());
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public MY3jR zPJpxWz() {
        return this.c1pvtY;
    }
}
