package p269io.netty.handler.codec.dns;

import Aa.Bv3FS;
import Ba.N1vNRFSd;
import Ea.AXWzg4r;
import Ea.JmXmcSi;
import Ea.RkdvoZ;
import com.paytm.network.utils.RedirectTrail;
import java.net.InetSocketAddress;
import java.util.List;
import p269io.netty.channel.LNd998w;
import p269io.netty.channel.Lx1jI;
import p269io.netty.channel.VVpVRy;
import p269io.netty.handler.codec.MessageToMessageEncoder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Lx1jI.MY3jR
public class DatagramDnsQueryEncoder extends MessageToMessageEncoder<LNd998w> {
    public final JmXmcSi gmzPK;

    public DatagramDnsQueryEncoder() {
        this(RkdvoZ.eszJ2B0a);
    }

    @Override // p269io.netty.handler.codec.MessageToMessageEncoder
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public void bsO5Vo(VVpVRy vVpVRy, LNd998w lNd998w, List list) {
        InetSocketAddress inetSocketAddress = (InetSocketAddress) lNd998w.yiLiUsMh();
        AXWzg4r aXWzg4r = (AXWzg4r) lNd998w.q1ORKN();
        Bv3FS bv3FSMK94T = mK94T(vVpVRy, lNd998w);
        try {
            this.gmzPK.eszJ2B0a(aXWzg4r, bv3FSMK94T);
            list.add(new N1vNRFSd(bv3FSMK94T, inetSocketAddress, null));
        } catch (Throwable th2) {
            bv3FSMK94T.release();
            throw th2;
        }
    }

    public Bv3FS mK94T(VVpVRy vVpVRy, LNd998w lNd998w) {
        return vVpVRy.alloc().ioBuffer(RedirectTrail.MAX_SERIALIZED_LEN);
    }

    public DatagramDnsQueryEncoder(RkdvoZ rkdvoZ) {
        this.gmzPK = new JmXmcSi(rkdvoZ);
    }
}
