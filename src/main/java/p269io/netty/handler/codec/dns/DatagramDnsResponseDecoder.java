package p269io.netty.handler.codec.dns;

import Aa.Bv3FS;
import Ba.N1vNRFSd;
import Da.RFQ3AA8;
import Ea.AliKj1I;
import Ea.ItX6BnZf;
import Ea.LksRT6;
import Ea.PGzD6265;
import Ea.VI3TfJlk;
import java.net.InetSocketAddress;
import java.util.List;
import p269io.netty.channel.Lx1jI;
import p269io.netty.channel.VVpVRy;
import p269io.netty.handler.codec.MessageToMessageDecoder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Lx1jI.MY3jR
public abstract class DatagramDnsResponseDecoder extends MessageToMessageDecoder<N1vNRFSd> {
    public final ItX6BnZf xINpNt2d;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ItX6BnZf {
        public MY3jR(LksRT6 lksRT6) {
            super(lksRT6);
        }

        @Override // Ea.ItX6BnZf
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public PGzD6265 zDWsfFRp(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i10, VI3TfJlk vI3TfJlk, AliKj1I aliKj1I) {
            return new Ea.N1vNRFSd(inetSocketAddress, inetSocketAddress2, i10, vI3TfJlk, aliKj1I);
        }
    }

    public DatagramDnsResponseDecoder() {
        this(LksRT6.eszJ2B0a);
    }

    @Override // p269io.netty.handler.codec.MessageToMessageDecoder
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(VVpVRy vVpVRy, N1vNRFSd n1vNRFSd, List list) {
        try {
            list.add(eImdmIyv(vVpVRy, n1vNRFSd));
        } catch (IndexOutOfBoundsException e10) {
            throw new RFQ3AA8("Unable to decode response", e10);
        }
    }

    public PGzD6265 eImdmIyv(VVpVRy vVpVRy, N1vNRFSd n1vNRFSd) {
        return this.xINpNt2d.eszJ2B0a(n1vNRFSd.eImdmIyv(), n1vNRFSd.yiLiUsMh(), (Bv3FS) n1vNRFSd.q1ORKN());
    }

    public DatagramDnsResponseDecoder(LksRT6 lksRT6) {
        this.xINpNt2d = new MY3jR(lksRT6);
    }
}
