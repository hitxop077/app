package p269io.netty.handler.codec.dns;

import Ea.AliKj1I;
import Ea.Bv3FS;
import Ea.ItX6BnZf;
import Ea.LksRT6;
import Ea.PGzD6265;
import Ea.VI3TfJlk;
import java.net.SocketAddress;
import p269io.netty.channel.VVpVRy;
import p269io.netty.handler.codec.LengthFieldBasedFrameDecoder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class TcpDnsResponseDecoder extends LengthFieldBasedFrameDecoder {
    public final ItX6BnZf unpHX;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ItX6BnZf {
        public MY3jR(LksRT6 lksRT6) {
            super(lksRT6);
        }

        @Override // Ea.ItX6BnZf
        public PGzD6265 zDWsfFRp(SocketAddress socketAddress, SocketAddress socketAddress2, int i10, VI3TfJlk vI3TfJlk, AliKj1I aliKj1I) {
            return new Bv3FS(i10, vI3TfJlk, aliKj1I);
        }
    }

    public TcpDnsResponseDecoder() {
        this(LksRT6.eszJ2B0a, 65536);
    }

    @Override // p269io.netty.handler.codec.LengthFieldBasedFrameDecoder
    public Object egsKh(VVpVRy vVpVRy, Aa.Bv3FS bv3FS) {
        Aa.Bv3FS bv3FS2 = (Aa.Bv3FS) super.egsKh(vVpVRy, bv3FS);
        if (bv3FS2 == null) {
            return null;
        }
        try {
            return this.unpHX.eszJ2B0a(vVpVRy.dUI84().remoteAddress(), vVpVRy.dUI84().localAddress(), bv3FS2.slice());
        } finally {
            bv3FS2.release();
        }
    }

    @Override // p269io.netty.handler.codec.LengthFieldBasedFrameDecoder
    public Aa.Bv3FS f4bPf(VVpVRy vVpVRy, Aa.Bv3FS bv3FS, int i10, int i11) {
        return bv3FS.copy(i10, i11);
    }

    public TcpDnsResponseDecoder(LksRT6 lksRT6, int i10) {
        super(i10, 0, 2, 0, 2);
        this.unpHX = new MY3jR(lksRT6);
    }
}
