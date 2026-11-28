package p269io.netty.channel.socket.nio;

import Aa.Bv3FS;
import Ba.LNd998w;
import Ba.N1vNRFSd;
import Ba.RFQ3AA8;
import Ca.MY3jR;
import Ca.XbU7b;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;
import java.nio.channels.MembershipKey;
import java.nio.channels.UnresolvedAddressException;
import java.nio.channels.spi.SelectorProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import p269io.netty.channel.AXWzg4r;
import p269io.netty.channel.HicDZW;
import p269io.netty.channel.ItX6BnZf;
import p269io.netty.channel.NUIvmoc;
import p269io.netty.channel.O5Z56VT6;
import p269io.netty.channel.W7Cnq5;
import p269io.netty.channel.ZQB7k;
import p269io.netty.channel.nio.AAnYcst;
import p269io.netty.util.IMpOqqn;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NioDatagramChannel extends AAnYcst implements RFQ3AA8 {
    private final LNd998w config;
    private Map<InetAddress, List<MembershipKey>> memberships;
    private static final NUIvmoc METADATA = new NUIvmoc(true, 16);
    private static final SelectorProvider DEFAULT_SELECTOR_PROVIDER = SelectorProvider.provider();
    private static final String EXPECTED_TYPES = " (expected: " + H8UuVVi.oZ7qYn(N1vNRFSd.class) + ", " + H8UuVVi.oZ7qYn(p269io.netty.channel.LNd998w.class) + Typography.less + H8UuVVi.oZ7qYn(Bv3FS.class) + ", " + H8UuVVi.oZ7qYn(SocketAddress.class) + ">, " + H8UuVVi.oZ7qYn(Bv3FS.class) + ')';

    public NioDatagramChannel() {
        this(newSocket(DEFAULT_SELECTOR_PROVIDER));
    }

    private static void checkJavaVersion() {
        if (U080F.gbFHS2() < 7) {
            throw new UnsupportedOperationException("Only supported on java 7+.");
        }
    }

    private static void checkUnresolved(p269io.netty.channel.LNd998w lNd998w) {
        if ((lNd998w.yiLiUsMh() instanceof InetSocketAddress) && ((InetSocketAddress) lNd998w.yiLiUsMh()).isUnresolved()) {
            throw new UnresolvedAddressException();
        }
    }

    private void doBind0(SocketAddress socketAddress) throws Exception {
        if (U080F.gbFHS2() >= 7) {
            XR9Xco.zDWsfFRp(javaChannel(), socketAddress);
        } else {
            javaChannel().socket().bind(socketAddress);
        }
    }

    private static boolean isSingleDirectBuffer(Bv3FS bv3FS) {
        return bv3FS.isDirect() && bv3FS.nioBufferCount() == 1;
    }

    private static DatagramChannel newSocket(SelectorProvider selectorProvider) {
        try {
            return selectorProvider.openDatagramChannel();
        } catch (IOException e10) {
            throw new W7Cnq5("Failed to open a socket.", e10);
        }
    }

    public HicDZW block(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return block(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public void clearReadPending0() {
        clearReadPending();
    }

    @Override // p269io.netty.channel.nio.AAnYcst
    public boolean closeOnReadError(Throwable th2) {
        if (th2 instanceof SocketException) {
            return false;
        }
        return super.closeOnReadError(th2);
    }

    @Override // p269io.netty.channel.nio.AAnYcst
    public boolean continueOnWriteError() {
        return true;
    }

    @Override // p269io.netty.channel.nio.AAnYcst
    public boolean continueReading(ZQB7k.AAnYcst aAnYcst) {
        return aAnYcst instanceof ZQB7k.MY3jR ? ((ZQB7k.MY3jR) aAnYcst).eszJ2B0a(IMpOqqn.aXYSYCVY) : aAnYcst.zPJpxWz();
    }

    @Override // p269io.netty.channel.MY3jR
    public void doBind(SocketAddress socketAddress) throws Exception {
        doBind0(socketAddress);
    }

    @Override // p269io.netty.channel.MY3jR
    public void doClose() throws Exception {
        javaChannel().close();
    }

    @Override // p269io.netty.channel.nio.MY3jR
    public boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception {
        if (socketAddress2 != null) {
            doBind0(socketAddress2);
        }
        try {
            javaChannel().connect(socketAddress);
            return true;
        } catch (Throwable th2) {
            doClose();
            throw th2;
        }
    }

    @Override // p269io.netty.channel.MY3jR
    public void doDisconnect() throws Exception {
        javaChannel().disconnect();
    }

    @Override // p269io.netty.channel.nio.MY3jR
    public void doFinishConnect() throws Exception {
        throw new Error();
    }

    @Override // p269io.netty.channel.nio.AAnYcst
    public int doReadMessages(List<Object> list) throws Exception {
        DatagramChannel datagramChannelJavaChannel = javaChannel();
        LNd998w lNd998wConfig = config();
        ZQB7k.AAnYcst aAnYcstEszJ2B0a = unsafe().eszJ2B0a();
        Bv3FS bv3FSRjljd6i = aAnYcstEszJ2B0a.rjljd6i(lNd998wConfig.eszJ2B0a());
        aAnYcstEszJ2B0a.aXYSYCVY(bv3FSRjljd6i.writableBytes());
        try {
            ByteBuffer byteBufferInternalNioBuffer = bv3FSRjljd6i.internalNioBuffer(bv3FSRjljd6i.writerIndex(), bv3FSRjljd6i.writableBytes());
            int iPosition = byteBufferInternalNioBuffer.position();
            InetSocketAddress inetSocketAddress = (InetSocketAddress) datagramChannelJavaChannel.receive(byteBufferInternalNioBuffer);
            if (inetSocketAddress == null) {
                bv3FSRjljd6i.release();
                return 0;
            }
            aAnYcstEszJ2B0a.osx7Pl0E(byteBufferInternalNioBuffer.position() - iPosition);
            list.add(new N1vNRFSd(bv3FSRjljd6i.writerIndex(bv3FSRjljd6i.writerIndex() + aAnYcstEszJ2B0a.oZ7qYn()), localAddress(), inetSocketAddress));
            return 1;
        } catch (Throwable th2) {
            try {
                U080F.o2Yc6s8(th2);
                return -1;
            } finally {
                bv3FSRjljd6i.release();
            }
        }
    }

    @Override // p269io.netty.channel.nio.AAnYcst
    public boolean doWriteMessage(Object obj, AXWzg4r aXWzg4r) throws Exception {
        Bv3FS bv3FS;
        SocketAddress socketAddressYiLiUsMh;
        if (obj instanceof p269io.netty.channel.LNd998w) {
            p269io.netty.channel.LNd998w lNd998w = (p269io.netty.channel.LNd998w) obj;
            socketAddressYiLiUsMh = lNd998w.yiLiUsMh();
            bv3FS = (Bv3FS) lNd998w.q1ORKN();
        } else {
            bv3FS = (Bv3FS) obj;
            socketAddressYiLiUsMh = null;
        }
        int i10 = bv3FS.readableBytes();
        if (i10 == 0) {
            return true;
        }
        ByteBuffer byteBufferInternalNioBuffer = bv3FS.nioBufferCount() == 1 ? bv3FS.internalNioBuffer(bv3FS.readerIndex(), i10) : bv3FS.nioBuffer(bv3FS.readerIndex(), i10);
        return (socketAddressYiLiUsMh != null ? javaChannel().send(byteBufferInternalNioBuffer, socketAddressYiLiUsMh) : javaChannel().write(byteBufferInternalNioBuffer)) > 0;
    }

    @Override // p269io.netty.channel.MY3jR
    public Object filterOutboundMessage(Object obj) {
        if (obj instanceof N1vNRFSd) {
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            checkUnresolved(n1vNRFSd);
            Bv3FS bv3FS = (Bv3FS) n1vNRFSd.q1ORKN();
            return isSingleDirectBuffer(bv3FS) ? n1vNRFSd : new N1vNRFSd(newDirectBuffer(n1vNRFSd, bv3FS), (InetSocketAddress) n1vNRFSd.yiLiUsMh());
        }
        if (obj instanceof Bv3FS) {
            Bv3FS bv3FS2 = (Bv3FS) obj;
            return isSingleDirectBuffer(bv3FS2) ? bv3FS2 : newDirectBuffer(bv3FS2);
        }
        if (obj instanceof p269io.netty.channel.LNd998w) {
            p269io.netty.channel.LNd998w lNd998w = (p269io.netty.channel.LNd998w) obj;
            checkUnresolved(lNd998w);
            if (lNd998w.q1ORKN() instanceof Bv3FS) {
                Bv3FS bv3FS3 = (Bv3FS) lNd998w.q1ORKN();
                return isSingleDirectBuffer(bv3FS3) ? lNd998w : new ItX6BnZf(newDirectBuffer(lNd998w, bv3FS3), lNd998w.yiLiUsMh());
            }
        }
        throw new UnsupportedOperationException("unsupported message type: " + H8UuVVi.rjljd6i(obj) + EXPECTED_TYPES);
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public boolean isActive() {
        DatagramChannel datagramChannelJavaChannel = javaChannel();
        if (datagramChannelJavaChannel.isOpen()) {
            return (((Boolean) this.config.zDWsfFRp(O5Z56VT6.mmRtg)).booleanValue() && isRegistered()) || datagramChannelJavaChannel.socket().isBound();
        }
        return false;
    }

    public boolean isConnected() {
        return javaChannel().isConnected();
    }

    public HicDZW joinGroup(InetAddress inetAddress) {
        return joinGroup(inetAddress, newPromise());
    }

    public HicDZW leaveGroup(InetAddress inetAddress) {
        return leaveGroup(inetAddress, newPromise());
    }

    @Override // p269io.netty.channel.MY3jR
    public SocketAddress localAddress0() {
        return javaChannel().socket().getLocalSocketAddress();
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public NUIvmoc metadata() {
        return METADATA;
    }

    @Override // p269io.netty.channel.MY3jR
    public SocketAddress remoteAddress0() {
        return javaChannel().socket().getRemoteSocketAddress();
    }

    @Override // p269io.netty.channel.nio.MY3jR
    @Deprecated
    public void setReadPending(boolean z10) {
        super.setReadPending(z10);
    }

    public NioDatagramChannel(SelectorProvider selectorProvider) {
        this(newSocket(selectorProvider));
    }

    public HicDZW block(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, p269io.netty.channel.IMpOqqn iMpOqqn) {
        checkJavaVersion();
        VVpVRy.eLbhX59K(inetAddress, "multicastAddress");
        VVpVRy.eLbhX59K(inetAddress2, "sourceToBlock");
        VVpVRy.eLbhX59K(networkInterface, "networkInterface");
        synchronized (this) {
            try {
                Map<InetAddress, List<MembershipKey>> map = this.memberships;
                if (map != null) {
                    Iterator<MembershipKey> it2 = map.get(inetAddress).iterator();
                    while (it2.hasNext()) {
                        MembershipKey membershipKeyEszJ2B0a = MY3jR.eszJ2B0a(it2.next());
                        if (networkInterface.equals(membershipKeyEszJ2B0a.networkInterface())) {
                            try {
                                membershipKeyEszJ2B0a.block(inetAddress2);
                            } catch (IOException e10) {
                                return iMpOqqn.oZ7qYn((Throwable) e10);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        iMpOqqn.zPJpxWz();
        return iMpOqqn;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public LNd998w config() {
        return this.config;
    }

    @Override // p269io.netty.channel.nio.MY3jR
    public DatagramChannel javaChannel() {
        return (DatagramChannel) super.javaChannel();
    }

    public HicDZW joinGroup(InetAddress inetAddress, p269io.netty.channel.IMpOqqn iMpOqqn) {
        try {
            NetworkInterface networkInterfaceQLLw0g = this.config.qLLw0g();
            if (networkInterfaceQLLw0g == null) {
                networkInterfaceQLLw0g = NetworkInterface.getByInetAddress(localAddress().getAddress());
            }
            return joinGroup(inetAddress, networkInterfaceQLLw0g, null, iMpOqqn);
        } catch (SocketException e10) {
            iMpOqqn.oZ7qYn((Throwable) e10);
            return iMpOqqn;
        }
    }

    public HicDZW leaveGroup(InetAddress inetAddress, p269io.netty.channel.IMpOqqn iMpOqqn) {
        try {
            return leaveGroup(inetAddress, NetworkInterface.getByInetAddress(localAddress().getAddress()), null, iMpOqqn);
        } catch (SocketException e10) {
            iMpOqqn.oZ7qYn((Throwable) e10);
            return iMpOqqn;
        }
    }

    @Override // p269io.netty.channel.MY3jR, p269io.netty.channel.N1vNRFSd
    public InetSocketAddress localAddress() {
        return (InetSocketAddress) super.localAddress();
    }

    @Override // p269io.netty.channel.MY3jR, p269io.netty.channel.N1vNRFSd
    public InetSocketAddress remoteAddress() {
        return (InetSocketAddress) super.remoteAddress();
    }

    public NioDatagramChannel(Ba.W7Cnq5 w7Cnq5) {
        this(newSocket(DEFAULT_SELECTOR_PROVIDER, w7Cnq5));
    }

    private static DatagramChannel newSocket(SelectorProvider selectorProvider, Ba.W7Cnq5 w7Cnq5) {
        if (w7Cnq5 == null) {
            return newSocket(selectorProvider);
        }
        checkJavaVersion();
        try {
            return selectorProvider.openDatagramChannel(Ca.W7Cnq5.eszJ2B0a(w7Cnq5));
        } catch (IOException e10) {
            throw new W7Cnq5("Failed to open a socket.", e10);
        }
    }

    public NioDatagramChannel(SelectorProvider selectorProvider, Ba.W7Cnq5 w7Cnq5) {
        this(newSocket(selectorProvider, w7Cnq5));
    }

    public NioDatagramChannel(DatagramChannel datagramChannel) {
        super(null, datagramChannel, 1);
        this.config = new XbU7b(this, datagramChannel);
    }

    public HicDZW leaveGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface) {
        return leaveGroup(inetSocketAddress, networkInterface, newPromise());
    }

    public HicDZW joinGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface) {
        return joinGroup(inetSocketAddress, networkInterface, newPromise());
    }

    public HicDZW leaveGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface, p269io.netty.channel.IMpOqqn iMpOqqn) {
        return leaveGroup(inetSocketAddress.getAddress(), networkInterface, null, iMpOqqn);
    }

    public HicDZW joinGroup(InetSocketAddress inetSocketAddress, NetworkInterface networkInterface, p269io.netty.channel.IMpOqqn iMpOqqn) {
        return joinGroup(inetSocketAddress.getAddress(), networkInterface, null, iMpOqqn);
    }

    public HicDZW leaveGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return leaveGroup(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public HicDZW joinGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2) {
        return joinGroup(inetAddress, networkInterface, inetAddress2, newPromise());
    }

    public HicDZW leaveGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, p269io.netty.channel.IMpOqqn iMpOqqn) {
        List<MembershipKey> list;
        checkJavaVersion();
        VVpVRy.eLbhX59K(inetAddress, "multicastAddress");
        VVpVRy.eLbhX59K(networkInterface, "networkInterface");
        synchronized (this) {
            try {
                Map<InetAddress, List<MembershipKey>> map = this.memberships;
                if (map != null && (list = map.get(inetAddress)) != null) {
                    Iterator<MembershipKey> it2 = list.iterator();
                    while (it2.hasNext()) {
                        MembershipKey membershipKeyEszJ2B0a = MY3jR.eszJ2B0a(it2.next());
                        if (networkInterface.equals(membershipKeyEszJ2B0a.networkInterface())) {
                            if (inetAddress2 != null || membershipKeyEszJ2B0a.sourceAddress() != null) {
                                if (inetAddress2 == null || !inetAddress2.equals(membershipKeyEszJ2B0a.sourceAddress())) {
                                }
                            }
                            membershipKeyEszJ2B0a.drop();
                            it2.remove();
                        }
                    }
                    if (list.isEmpty()) {
                        this.memberships.remove(inetAddress);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        iMpOqqn.zPJpxWz();
        return iMpOqqn;
    }

    public HicDZW joinGroup(InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, p269io.netty.channel.IMpOqqn iMpOqqn) {
        MembershipKey membershipKeyJoin;
        List<MembershipKey> arrayList;
        checkJavaVersion();
        VVpVRy.eLbhX59K(inetAddress, "multicastAddress");
        VVpVRy.eLbhX59K(networkInterface, "networkInterface");
        try {
            if (inetAddress2 == null) {
                membershipKeyJoin = javaChannel().join(inetAddress, networkInterface);
            } else {
                membershipKeyJoin = javaChannel().join(inetAddress, networkInterface, inetAddress2);
            }
            synchronized (this) {
                try {
                    Map<InetAddress, List<MembershipKey>> map = this.memberships;
                    if (map == null) {
                        this.memberships = new HashMap();
                        arrayList = null;
                    } else {
                        arrayList = map.get(inetAddress);
                    }
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        this.memberships.put(inetAddress, arrayList);
                    }
                    arrayList.add(membershipKeyJoin);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            iMpOqqn.zPJpxWz();
            return iMpOqqn;
        } catch (Throwable th3) {
            iMpOqqn.oZ7qYn(th3);
            return iMpOqqn;
        }
    }

    public HicDZW block(InetAddress inetAddress, InetAddress inetAddress2) {
        return block(inetAddress, inetAddress2, newPromise());
    }

    public HicDZW block(InetAddress inetAddress, InetAddress inetAddress2, p269io.netty.channel.IMpOqqn iMpOqqn) {
        try {
            return block(inetAddress, NetworkInterface.getByInetAddress(localAddress().getAddress()), inetAddress2, iMpOqqn);
        } catch (SocketException e10) {
            iMpOqqn.oZ7qYn((Throwable) e10);
            return iMpOqqn;
        }
    }
}
