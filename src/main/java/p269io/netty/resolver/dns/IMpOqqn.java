package p269io.netty.resolver.dns;

import Ea.H8UuVVi;
import Ea.Jg4Z0Io9;
import Ia.PGzD6265;
import java.net.UnknownHostException;
import java.util.List;
import p269io.netty.channel.N1vNRFSd;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.ReferenceCountUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class IMpOqqn extends PGzD6265 {
    public IMpOqqn(DnsNameResolver dnsNameResolver, N1vNRFSd n1vNRFSd, PGzD6265 pGzD6265, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i10) {
        this(dnsNameResolver, n1vNRFSd, pGzD6265, jg4Z0Io9.name(), jg4Z0Io9.zDWsfFRp(), new Ea.IMpOqqn[]{jg4Z0Io9.eszJ2B0a()}, h8UuVViArr, aliKj1I, i10);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public boolean z3luKc(H8UuVVi h8UuVVi) {
        return false;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public PGzD6265 d3penA(DnsNameResolver dnsNameResolver, N1vNRFSd n1vNRFSd, PGzD6265 pGzD6265, String str, int i10, Ea.IMpOqqn[] iMpOqqnArr, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i11) {
        return new IMpOqqn(dnsNameResolver, n1vNRFSd, pGzD6265, str, i10, iMpOqqnArr, h8UuVViArr, aliKj1I, i11);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public boolean egsKh() {
        return true;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: gOqrBax, reason: merged with bridge method [inline-methods] */
    public H8UuVVi oyaOvpOs(H8UuVVi h8UuVVi, String str, H8UuVVi[] h8UuVViArr, QLaNltKD qLaNltKD) {
        return (H8UuVVi) ReferenceCountUtil.retain(h8UuVVi);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public Gyx10a rJCQt16() {
        return I1KGSb0S.eszJ2B0a;
    }

    public IMpOqqn(DnsNameResolver dnsNameResolver, N1vNRFSd n1vNRFSd, PGzD6265 pGzD6265, String str, int i10, Ea.IMpOqqn[] iMpOqqnArr, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i11) {
        super(dnsNameResolver, n1vNRFSd, pGzD6265, str, i10, iMpOqqnArr, h8UuVViArr, aliKj1I, i11);
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public List c1pvtY(List list) {
        return list;
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    public void uTIfLNK0(String str, H8UuVVi[] h8UuVViArr, UnknownHostException unknownHostException) {
    }

    @Override // p269io.netty.resolver.dns.PGzD6265
    /* JADX INFO: renamed from: yiLiUsMh, reason: merged with bridge method [inline-methods] */
    public void q1ORKN(String str, H8UuVVi[] h8UuVViArr, H8UuVVi h8UuVVi, H8UuVVi h8UuVVi2) {
    }
}
