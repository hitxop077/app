package p269io.netty.channel;

import p269io.netty.util.Lx1jI;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class O5Z56VT6 extends p269io.netty.util.MY3jR {
    public static final Lx1jI xINpNt2d = new MY3jR();
    public static final O5Z56VT6 fdmP9GD = zPJpxWz("ALLOCATOR");
    public static final O5Z56VT6 vskcqLTQ = zPJpxWz("RCVBUF_ALLOCATOR");
    public static final O5Z56VT6 pz7TsV = zPJpxWz("MESSAGE_SIZE_ESTIMATOR");
    public static final O5Z56VT6 dNE3s = zPJpxWz("CONNECT_TIMEOUT_MILLIS");
    public static final O5Z56VT6 i2VlO = zPJpxWz("MAX_MESSAGES_PER_READ");
    public static final O5Z56VT6 zigsCJW = zPJpxWz("MAX_MESSAGES_PER_WRITE");
    public static final O5Z56VT6 ca3iT = zPJpxWz("WRITE_SPIN_COUNT");
    public static final O5Z56VT6 bBHqyf = zPJpxWz("WRITE_BUFFER_HIGH_WATER_MARK");
    public static final O5Z56VT6 xnFvJEz = zPJpxWz("WRITE_BUFFER_LOW_WATER_MARK");
    public static final O5Z56VT6 cOkM2 = zPJpxWz("WRITE_BUFFER_WATER_MARK");
    public static final O5Z56VT6 sRtu3PUY = zPJpxWz("ALLOW_HALF_CLOSURE");
    public static final O5Z56VT6 ytgMq = zPJpxWz("AUTO_READ");
    public static final O5Z56VT6 lw3QOa = zPJpxWz("AUTO_CLOSE");
    public static final O5Z56VT6 qLTwSRg = zPJpxWz("SO_BROADCAST");
    public static final O5Z56VT6 kEFka3 = zPJpxWz("SO_KEEPALIVE");
    public static final O5Z56VT6 nhkrxQ = zPJpxWz("SO_SNDBUF");
    public static final O5Z56VT6 gzG2nSGx = zPJpxWz("SO_RCVBUF");
    public static final O5Z56VT6 aunfN = zPJpxWz("SO_REUSEADDR");
    public static final O5Z56VT6 lxTJQA = zPJpxWz("SO_LINGER");
    public static final O5Z56VT6 c7YX1WU9 = zPJpxWz("SO_BACKLOG");
    public static final O5Z56VT6 unpHX = zPJpxWz("SO_TIMEOUT");
    public static final O5Z56VT6 jac3rpKK = zPJpxWz("IP_TOS");
    public static final O5Z56VT6 egwiL = zPJpxWz("IP_MULTICAST_ADDR");
    public static final O5Z56VT6 hPPIn = zPJpxWz("IP_MULTICAST_IF");
    public static final O5Z56VT6 tEbMphw = zPJpxWz("IP_MULTICAST_TTL");
    public static final O5Z56VT6 vzUOf = zPJpxWz("IP_MULTICAST_LOOP_DISABLED");
    public static final O5Z56VT6 tsE7SX = zPJpxWz("TCP_NODELAY");
    public static final O5Z56VT6 rNBr2J6 = zPJpxWz("TCP_FASTOPEN_CONNECT");
    public static final O5Z56VT6 gWHlGdCk = rjljd6i(O5Z56VT6.class, "TCP_FASTOPEN");
    public static final O5Z56VT6 mmRtg = zPJpxWz("DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION");
    public static final O5Z56VT6 iAc5tE = zPJpxWz("SINGLE_EVENTEXECUTOR_PER_GROUP");

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Lx1jI {
        @Override // p269io.netty.util.Lx1jI
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public O5Z56VT6 eLbhX59K(int i10, String str) {
            return new O5Z56VT6(i10, str, null);
        }
    }

    public /* synthetic */ O5Z56VT6(int i10, String str, MY3jR mY3jR) {
        this(i10, str);
    }

    public static O5Z56VT6 rjljd6i(Class cls, String str) {
        return (O5Z56VT6) xINpNt2d.osx7Pl0E(cls, str);
    }

    public static O5Z56VT6 zPJpxWz(String str) {
        return (O5Z56VT6) xINpNt2d.dUI84(str);
    }

    public void oZ7qYn(Object obj) {
        VVpVRy.eLbhX59K(obj, "value");
    }

    public O5Z56VT6(int i10, String str) {
        super(i10, str);
    }
}
