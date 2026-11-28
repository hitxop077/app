package Ba;

import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p269io.netty.channel.ECK8f;
import p269io.netty.channel.FsJiNjAN;
import p269io.netty.channel.GMtmhHQ;
import p269io.netty.channel.O5Z56VT6;
import p269io.netty.channel.Q5YIo;
import p269io.netty.channel.ZQB7k;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b extends GMtmhHQ implements LNd998w {
    public static final p269io.netty.util.internal.logging.LNd998w rJCQt16 = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(XbU7b.class);
    public volatile boolean mTWLV;
    public final DatagramSocket yxejkub;

    public XbU7b(RFQ3AA8 rfq3aa8, DatagramSocket datagramSocket) {
        super(rfq3aa8, new FsJiNjAN(EmiUtil.EMI_PLAN_REQUEST_CODE));
        this.yxejkub = (DatagramSocket) VVpVRy.eLbhX59K(datagramSocket, "javaSocket");
    }

    public boolean aNB31q() {
        try {
            return this.yxejkub.getReuseAddress();
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    public abstract LNd998w akPTh9t(NetworkInterface networkInterface);

    public LNd998w baBvqf(int i10) {
        try {
            this.yxejkub.setTrafficClass(i10);
            return this;
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    public abstract LNd998w bzHsCEa(boolean z10);

    public int ceTXybVl() {
        try {
            return this.yxejkub.getReceiveBufferSize();
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    public int d3penA() {
        try {
            return this.yxejkub.getSendBufferSize();
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    public LNd998w dhljW(int i10) {
        try {
            this.yxejkub.setSendBufferSize(i10);
            return this;
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // p269io.netty.channel.GMtmhHQ, p269io.netty.channel.XbU7b
    public boolean eLbhX59K(O5Z56VT6 o5z56vt6, Object obj) {
        z3luKc(o5z56vt6, obj);
        if (o5z56vt6 == O5Z56VT6.qLTwSRg) {
            hOK23P5(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.gzG2nSGx) {
            oqgjooY(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.nhkrxQ) {
            dhljW(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.aunfN) {
            htsFy(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.vzUOf) {
            bzHsCEa(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.egwiL) {
            gOqrBax((InetAddress) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.hPPIn) {
            akPTh9t((NetworkInterface) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.tEbMphw) {
            pXVfQS(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.jac3rpKK) {
            baBvqf(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 != O5Z56VT6.mmRtg) {
            return super.eLbhX59K(o5z56vt6, obj);
        }
        fIz14cTt(((Boolean) obj).booleanValue());
        return true;
    }

    public abstract InetAddress egsKh();

    public abstract int f4bPf();

    public final void fIz14cTt(boolean z10) {
        if (this.eszJ2B0a.isRegistered()) {
            throw new IllegalStateException("Can only changed before channel was registered");
        }
        this.mTWLV = z10;
    }

    public abstract LNd998w gOqrBax(InetAddress inetAddress);

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public LNd998w gA0EO(Q5YIo q5YIo) {
        super.gA0EO(q5YIo);
        return this;
    }

    public LNd998w hOK23P5(boolean z10) {
        if (z10) {
            try {
                if (!this.yxejkub.getLocalAddress().isAnyLocalAddress() && !U080F.pXVfQS() && !U080F.cn2fu()) {
                    rJCQt16.warn("A non-root user can't receive a broadcast packet if the socket is not bound to a wildcard address; setting the SO_BROADCAST flag anyway as requested on the socket which is bound to " + this.yxejkub.getLocalSocketAddress() + '.');
                }
            } catch (SocketException e10) {
                throw new p269io.netty.channel.W7Cnq5(e10);
            }
        }
        this.yxejkub.setBroadcast(z10);
        return this;
    }

    public LNd998w htsFy(boolean z10) {
        try {
            this.yxejkub.setReuseAddress(z10);
            return this;
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: jNLC3lHE, reason: merged with bridge method [inline-methods] */
    public LNd998w sMxPLer(int i10) {
        super.sMxPLer(i10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: kOOHmYh, reason: merged with bridge method [inline-methods] */
    public LNd998w c1pvtY(int i10) {
        super.c1pvtY(i10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: m7KrVcu, reason: merged with bridge method [inline-methods] */
    public LNd998w oyaOvpOs(boolean z10) {
        super.oyaOvpOs(z10);
        return this;
    }

    public int myMyVU() {
        try {
            return this.yxejkub.getTrafficClass();
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public LNd998w jdF33N(int i10) {
        super.jdF33N(i10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public LNd998w eTQUrp(ZQB7k zQB7k) {
        super.eTQUrp(zQB7k);
        return this;
    }

    public LNd998w oqgjooY(int i10) {
        try {
            this.yxejkub.setReceiveBufferSize(i10);
            return this;
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    public abstract LNd998w pXVfQS(int i10);

    @Override // Ba.LNd998w
    public abstract NetworkInterface qLLw0g();

    public LNd998w rrOpSI(boolean z10) {
        super.n84TFkA9(z10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: sVizei, reason: merged with bridge method [inline-methods] */
    public LNd998w rtsRj(Aa.VVpVRy vVpVRy) {
        super.rtsRj(vVpVRy);
        return this;
    }

    public boolean sgXstV() {
        try {
            return this.yxejkub.getBroadcast();
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public LNd998w fk0tr(int i10) {
        super.fk0tr(i10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: wZvYQ, reason: merged with bridge method [inline-methods] */
    public LNd998w eImdmIyv(ECK8f eCK8f) {
        super.eImdmIyv(eCK8f);
        return this;
    }

    public abstract boolean ydGaB1bU();

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: yiLiUsMh, reason: merged with bridge method [inline-methods] */
    public LNd998w bsO5Vo(int i10) {
        super.bsO5Vo(i10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ, p269io.netty.channel.XbU7b
    public Object zDWsfFRp(O5Z56VT6 o5z56vt6) {
        if (o5z56vt6 == O5Z56VT6.qLTwSRg) {
            return Boolean.valueOf(sgXstV());
        }
        if (o5z56vt6 == O5Z56VT6.gzG2nSGx) {
            return Integer.valueOf(ceTXybVl());
        }
        if (o5z56vt6 == O5Z56VT6.nhkrxQ) {
            return Integer.valueOf(d3penA());
        }
        if (o5z56vt6 == O5Z56VT6.aunfN) {
            return Boolean.valueOf(aNB31q());
        }
        if (o5z56vt6 == O5Z56VT6.vzUOf) {
            return Boolean.valueOf(ydGaB1bU());
        }
        if (o5z56vt6 == O5Z56VT6.egwiL) {
            return egsKh();
        }
        if (o5z56vt6 == O5Z56VT6.hPPIn) {
            return qLLw0g();
        }
        if (o5z56vt6 == O5Z56VT6.tEbMphw) {
            return Integer.valueOf(f4bPf());
        }
        if (o5z56vt6 == O5Z56VT6.jac3rpKK) {
            return Integer.valueOf(myMyVU());
        }
        return o5z56vt6 == O5Z56VT6.mmRtg ? Boolean.valueOf(this.mTWLV) : super.zDWsfFRp(o5z56vt6);
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public LNd998w wtGiK9b(int i10) {
        super.wtGiK9b(i10);
        return this;
    }
}
