package p269io.netty.handler.codec.dns;

import Aa.Bv3FS;
import Ea.AXWzg4r;
import Ea.JmXmcSi;
import Ea.RkdvoZ;
import com.paytm.network.utils.RedirectTrail;
import p269io.netty.channel.Lx1jI;
import p269io.netty.channel.VVpVRy;
import p269io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Lx1jI.MY3jR
public final class TcpDnsQueryEncoder extends MessageToByteEncoder<AXWzg4r> {
    public final JmXmcSi zYD7SXW6;

    public TcpDnsQueryEncoder() {
        this(RkdvoZ.eszJ2B0a);
    }

    @Override // p269io.netty.handler.codec.MessageToByteEncoder
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public Bv3FS bsO5Vo(VVpVRy vVpVRy, AXWzg4r aXWzg4r, boolean z10) {
        return z10 ? vVpVRy.alloc().ioBuffer(RedirectTrail.MAX_SERIALIZED_LEN) : vVpVRy.alloc().heapBuffer(RedirectTrail.MAX_SERIALIZED_LEN);
    }

    @Override // p269io.netty.handler.codec.MessageToByteEncoder
    /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
    public void c1pvtY(VVpVRy vVpVRy, AXWzg4r aXWzg4r, Bv3FS bv3FS) {
        bv3FS.writerIndex(bv3FS.writerIndex() + 2);
        this.zYD7SXW6.eszJ2B0a(aXWzg4r, bv3FS);
        bv3FS.setShort(0, bv3FS.readableBytes() - 2);
    }

    public TcpDnsQueryEncoder(RkdvoZ rkdvoZ) {
        this.zYD7SXW6 = new JmXmcSi(rkdvoZ);
    }
}
