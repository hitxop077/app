package p269io.netty.channel;

import Aa.VVpVRy;
import Ia.JmXmcSi;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.NoRouteToHostException;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NotYetConnectedException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.netty.util.Bv3FS;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends Bv3FS implements p269io.netty.channel.N1vNRFSd {
    private static final p269io.netty.util.internal.logging.LNd998w logger = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(MY3jR.class);
    private boolean closeInitiated;
    private volatile QLaNltKD eventLoop;
    private Throwable initialCloseCause;
    private volatile SocketAddress localAddress;
    private final p269io.netty.channel.N1vNRFSd parent;
    private volatile boolean registered;
    private volatile SocketAddress remoteAddress;
    private String strVal;
    private boolean strValActive;
    private final TPlO3 unsafeVoidPromise = new TPlO3(this, false);
    private final N1vNRFSd closeFuture = new N1vNRFSd(this);

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final U080F f3841id = newId();
    private final io.netty.channel.N1vNRFSd.MY3jR unsafe = newUnsafe();
    private final Qq2TyU2J pipeline = newChannelPipeline();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends RNKsLmd {
        public N1vNRFSd(MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // Ia.Lx1jI, Ia.PGzD6265
        public boolean oyaOvpOs(Throwable th2) {
            throw new IllegalStateException();
        }

        public boolean pXVfQS() {
            return super.uYRSwDm();
        }

        @Override // p269io.netty.channel.RNKsLmd, p269io.netty.channel.IMpOqqn
        public boolean uYRSwDm() {
            throw new IllegalStateException();
        }

        @Override // p269io.netty.channel.RNKsLmd, p269io.netty.channel.IMpOqqn
        public IMpOqqn zPJpxWz() {
            throw new IllegalStateException();
        }

        @Override // p269io.netty.channel.RNKsLmd, Ia.Lx1jI, Ia.PGzD6265
        public IMpOqqn oZ7qYn(Throwable th2) {
            throw new IllegalStateException();
        }
    }

    public MY3jR(p269io.netty.channel.N1vNRFSd n1vNRFSd) {
        this.parent = n1vNRFSd;
    }

    public VVpVRy alloc() {
        return config().eszJ2B0a();
    }

    public HicDZW bind(SocketAddress socketAddress) {
        return this.pipeline.d3penA(socketAddress);
    }

    public long bytesBeforeUnwritable() {
        AXWzg4r aXWzg4rAXYSYCVY = this.unsafe.aXYSYCVY();
        if (aXWzg4rAXYSYCVY != null) {
            return aXWzg4rAXYSYCVY.eLbhX59K();
        }
        return 0L;
    }

    public long bytesBeforeWritable() {
        AXWzg4r aXWzg4rAXYSYCVY = this.unsafe.aXYSYCVY();
        return aXWzg4rAXYSYCVY != null ? aXWzg4rAXYSYCVY.zDWsfFRp() : LongCompanionObject.MAX_VALUE;
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW close() {
        return this.pipeline.close();
    }

    public HicDZW closeFuture() {
        return this.closeFuture;
    }

    public HicDZW connect(SocketAddress socketAddress) {
        return this.pipeline.dhljW(socketAddress);
    }

    public HicDZW deregister() {
        return this.pipeline.supclA();
    }

    public HicDZW disconnect() {
        return this.pipeline.yRhi0ouT();
    }

    public abstract void doBeginRead();

    public abstract void doBind(SocketAddress socketAddress);

    public abstract void doClose();

    public abstract void doDisconnect();

    public void doShutdownOutput() throws Exception {
        doClose();
    }

    public abstract void doWrite(AXWzg4r aXWzg4r);

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public QLaNltKD eventLoop() {
        QLaNltKD qLaNltKD = this.eventLoop;
        if (qLaNltKD != null) {
            return qLaNltKD;
        }
        throw new IllegalStateException("channel not registered to an event loop");
    }

    public final int hashCode() {
        return this.f3841id.hashCode();
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public final U080F id() {
        return this.f3841id;
    }

    @Deprecated
    public void invalidateLocalAddress() {
        this.localAddress = null;
    }

    @Deprecated
    public void invalidateRemoteAddress() {
        this.remoteAddress = null;
    }

    public abstract boolean isCompatible(QLaNltKD qLaNltKD);

    @Override // p269io.netty.channel.N1vNRFSd
    public boolean isRegistered() {
        return this.registered;
    }

    public boolean isWritable() {
        AXWzg4r aXWzg4rAXYSYCVY = this.unsafe.aXYSYCVY();
        return aXWzg4rAXYSYCVY != null && aXWzg4rAXYSYCVY.mTWLV();
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public SocketAddress localAddress() {
        SocketAddress socketAddress = this.localAddress;
        if (socketAddress != null) {
            return socketAddress;
        }
        try {
            SocketAddress socketAddressLocalAddress = unsafe().localAddress();
            this.localAddress = socketAddressLocalAddress;
            return socketAddressLocalAddress;
        } catch (Error e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract SocketAddress localAddress0();

    public final int maxMessagesPerWrite() {
        XbU7b xbU7bConfig = config();
        if (xbU7bConfig instanceof GMtmhHQ) {
            return ((GMtmhHQ) xbU7bConfig).mTWLV();
        }
        Integer num = (Integer) xbU7bConfig.zDWsfFRp(O5Z56VT6.zigsCJW);
        return num == null ? IntCompanionObject.MAX_VALUE : num.intValue();
    }

    public Qq2TyU2J newChannelPipeline() {
        return new Qq2TyU2J(this);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW newFailedFuture(Throwable th2) {
        return this.pipeline.newFailedFuture(th2);
    }

    public U080F newId() {
        return EY5bX.newInstance();
    }

    public RkdvoZ newProgressivePromise() {
        return this.pipeline.gGesuy64();
    }

    @Override // p269io.netty.channel.XR9Xco
    public IMpOqqn newPromise() {
        return this.pipeline.newPromise();
    }

    public HicDZW newSucceededFuture() {
        return this.pipeline.pfHToxF();
    }

    public abstract AbstractC1436MY3jR newUnsafe();

    public p269io.netty.channel.N1vNRFSd parent() {
        return this.parent;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public H8UuVVi pipeline() {
        return this.pipeline;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public SocketAddress remoteAddress() {
        SocketAddress socketAddress = this.remoteAddress;
        if (socketAddress != null) {
            return socketAddress;
        }
        try {
            SocketAddress socketAddressRemoteAddress = unsafe().remoteAddress();
            this.remoteAddress = socketAddressRemoteAddress;
            return socketAddressRemoteAddress;
        } catch (Error e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract SocketAddress remoteAddress0();

    public String toString() {
        String str;
        boolean zIsActive = isActive();
        if (this.strValActive == zIsActive && (str = this.strVal) != null) {
            return str;
        }
        SocketAddress socketAddressRemoteAddress = remoteAddress();
        SocketAddress socketAddressLocalAddress = localAddress();
        if (socketAddressRemoteAddress != null) {
            StringBuilder sb2 = new StringBuilder(96);
            sb2.append("[id: 0x");
            sb2.append(this.f3841id.asShortText());
            sb2.append(", L:");
            sb2.append(socketAddressLocalAddress);
            sb2.append(zIsActive ? " - " : " ! ");
            sb2.append("R:");
            sb2.append(socketAddressRemoteAddress);
            sb2.append(']');
            this.strVal = sb2.toString();
        } else if (socketAddressLocalAddress != null) {
            StringBuilder sb3 = new StringBuilder(64);
            sb3.append("[id: 0x");
            sb3.append(this.f3841id.asShortText());
            sb3.append(", L:");
            sb3.append(socketAddressLocalAddress);
            sb3.append(']');
            this.strVal = sb3.toString();
        } else {
            StringBuilder sb4 = new StringBuilder(16);
            sb4.append("[id: 0x");
            sb4.append(this.f3841id.asShortText());
            sb4.append(']');
            this.strVal = sb4.toString();
        }
        this.strValActive = zIsActive;
        return this.strVal;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public io.netty.channel.N1vNRFSd.MY3jR unsafe() {
        return this.unsafe;
    }

    public void validateFileRegion(I1KGSb0S i1KGSb0S, long j10) throws IOException {
        I1KGSb0S.ivfTYNl(i1KGSb0S, j10);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final IMpOqqn voidPromise() {
        return this.pipeline.voidPromise();
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW write(Object obj) {
        return this.pipeline.write(obj);
    }

    public HicDZW writeAndFlush(Object obj) {
        return this.pipeline.ixFdeR(obj);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW bind(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        return this.pipeline.bind(socketAddress, iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW close(IMpOqqn iMpOqqn) {
        return this.pipeline.close(iMpOqqn);
    }

    @Override // java.lang.Comparable
    public final int compareTo(p269io.netty.channel.N1vNRFSd n1vNRFSd) {
        if (this == n1vNRFSd) {
            return 0;
        }
        return id().compareTo(n1vNRFSd.id());
    }

    public HicDZW connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return this.pipeline.pXVfQS(socketAddress, socketAddress2);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW deregister(IMpOqqn iMpOqqn) {
        return this.pipeline.deregister(iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW disconnect(IMpOqqn iMpOqqn) {
        return this.pipeline.disconnect(iMpOqqn);
    }

    @Override // p269io.netty.channel.N1vNRFSd
    /* JADX INFO: renamed from: flush, reason: merged with bridge method [inline-methods] */
    public p269io.netty.channel.N1vNRFSd m423flush() {
        this.pipeline.asrpyB();
        return this;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    /* JADX INFO: renamed from: read, reason: merged with bridge method [inline-methods] */
    public p269io.netty.channel.N1vNRFSd m424read() {
        this.pipeline.rxiMtKDl();
        return this;
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW write(Object obj, IMpOqqn iMpOqqn) {
        return this.pipeline.write(obj, iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW writeAndFlush(Object obj, IMpOqqn iMpOqqn) {
        return this.pipeline.writeAndFlush(obj, iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW connect(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        return this.pipeline.connect(socketAddress, iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public HicDZW connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        return this.pipeline.connect(socketAddress, socketAddress2, iMpOqqn);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ConnectException {
        private static final long serialVersionUID = 3901958112696433556L;

        public AAnYcst(ConnectException connectException, SocketAddress socketAddress) {
            super(connectException.getMessage() + ": " + socketAddress);
            initCause(connectException);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SocketException {
        private static final long serialVersionUID = 3896743275010454039L;

        public LNd998w(SocketException socketException, SocketAddress socketAddress) {
            super(socketException.getMessage() + ": " + socketAddress);
            initCause(socketException);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public abstract class AbstractC1436MY3jR implements io.netty.channel.N1vNRFSd.MY3jR {
        public ZQB7k.AAnYcst aXYSYCVY;
        public boolean eLbhX59K;
        public volatile AXWzg4r eszJ2B0a;
        public boolean zDWsfFRp = true;

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements Runnable {
            public AAnYcst() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.pipeline.z3luKc();
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$GU39Hcg */
        /* JADX INFO: compiled from: Obfuscated */
        public class GU39Hcg implements Runnable {
            public final /* synthetic */ Exception njNibPNp;

            public GU39Hcg(Exception exc) {
                this.njNibPNp = exc;
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.pipeline.eTQUrp(this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public class LNd998w implements JQAVH {
            public final /* synthetic */ IMpOqqn zDWsfFRp;

            public LNd998w(IMpOqqn iMpOqqn) {
                this.zDWsfFRp = iMpOqqn;
            }

            @Override // Ia.JmXmcSi
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void eszJ2B0a(HicDZW hicDZW) {
                this.zDWsfFRp.zPJpxWz();
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1437MY3jR implements Runnable {
            public final /* synthetic */ IMpOqqn njNibPNp;

            public RunnableC1437MY3jR(IMpOqqn iMpOqqn) {
                this.njNibPNp = iMpOqqn;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC1436MY3jR.this.mK94T(this.njNibPNp);
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public class N1vNRFSd implements Runnable {
            public final /* synthetic */ boolean fdmP9GD;
            public final /* synthetic */ Throwable gmzPK;
            public final /* synthetic */ IMpOqqn njNibPNp;
            public final /* synthetic */ AXWzg4r vo5p9AUA;
            public final /* synthetic */ ClosedChannelException xINpNt2d;
            public final /* synthetic */ boolean zYD7SXW6;

            /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class RunnableC1438MY3jR implements Runnable {
                public RunnableC1438MY3jR() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                    AXWzg4r aXWzg4r = n1vNRFSd.vo5p9AUA;
                    if (aXWzg4r != null) {
                        aXWzg4r.qLLw0g(n1vNRFSd.gmzPK, n1vNRFSd.zYD7SXW6);
                        N1vNRFSd n1vNRFSd2 = N1vNRFSd.this;
                        n1vNRFSd2.vo5p9AUA.dUI84(n1vNRFSd2.xINpNt2d);
                    }
                    N1vNRFSd n1vNRFSd3 = N1vNRFSd.this;
                    AbstractC1436MY3jR.this.oyaOvpOs(n1vNRFSd3.fdmP9GD);
                }
            }

            public N1vNRFSd(IMpOqqn iMpOqqn, AXWzg4r aXWzg4r, Throwable th2, boolean z10, ClosedChannelException closedChannelException, boolean z11) {
                this.njNibPNp = iMpOqqn;
                this.vo5p9AUA = aXWzg4r;
                this.gmzPK = th2;
                this.zYD7SXW6 = z10;
                this.xINpNt2d = closedChannelException;
                this.fdmP9GD = z11;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC1436MY3jR.this.jAM6dcNA(this.njNibPNp);
                } finally {
                    AbstractC1436MY3jR.this.sMxPLer(new RunnableC1438MY3jR());
                }
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements Runnable {
            public RFQ3AA8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                MY3jR.this.pipeline.zgyCN88q();
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$W7Cnq5 */
        /* JADX INFO: compiled from: Obfuscated */
        public class W7Cnq5 implements Runnable {
            public final /* synthetic */ boolean njNibPNp;
            public final /* synthetic */ IMpOqqn vo5p9AUA;

            public W7Cnq5(boolean z10, IMpOqqn iMpOqqn) {
                this.njNibPNp = z10;
                this.vo5p9AUA = iMpOqqn;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    MY3jR.this.doDeregister();
                    if (this.njNibPNp) {
                        MY3jR.this.pipeline.zgyCN88q();
                    }
                    if (MY3jR.this.registered) {
                        MY3jR.this.registered = false;
                        MY3jR.this.pipeline.ax4dV();
                    }
                    AbstractC1436MY3jR.this.nyeBEo(this.vo5p9AUA);
                } catch (Throwable th2) {
                    try {
                        MY3jR.logger.warn("Unexpected exception occurred while deregistering a channel.", th2);
                    } finally {
                        if (this.njNibPNp) {
                            MY3jR.this.pipeline.zgyCN88q();
                        }
                        if (MY3jR.this.registered) {
                            MY3jR.this.registered = false;
                            MY3jR.this.pipeline.ax4dV();
                        }
                        AbstractC1436MY3jR.this.nyeBEo(this.vo5p9AUA);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.MY3jR$MY3jR$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public class XbU7b implements Runnable {
            public final /* synthetic */ boolean njNibPNp;

            public XbU7b(boolean z10) {
                this.njNibPNp = z10;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC1436MY3jR.this.oyaOvpOs(this.njNibPNp);
            }
        }

        public AbstractC1436MY3jR() {
            this.eszJ2B0a = new AXWzg4r(MY3jR.this);
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final AXWzg4r aXYSYCVY() {
            return this.eszJ2B0a;
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void bind(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
            uTIfLNK0();
            if (iMpOqqn.rtsRj() && rtsRj(iMpOqqn)) {
                if (Boolean.TRUE.equals(MY3jR.this.config().zDWsfFRp(O5Z56VT6.qLTwSRg)) && (socketAddress instanceof InetSocketAddress) && !((InetSocketAddress) socketAddress).getAddress().isAnyLocalAddress() && !U080F.pXVfQS() && !U080F.cn2fu()) {
                    MY3jR.logger.warn("A non-root user can't receive a broadcast packet if the socket is not bound to a wildcard address; binding to a non-wildcard address (" + socketAddress + ") anyway as requested.");
                }
                boolean zIsActive = MY3jR.this.isActive();
                try {
                    MY3jR.this.doBind(socketAddress);
                    if (!zIsActive && MY3jR.this.isActive()) {
                        sMxPLer(new AAnYcst());
                    }
                    nyeBEo(iMpOqqn);
                } catch (Throwable th2) {
                    eTQUrp(iMpOqqn, th2);
                    yxejkub();
                }
            }
        }

        public final void bsO5Vo(Throwable th2) {
            if ((th2 instanceof IOException) && MY3jR.this.config().ivfTYNl()) {
                MY3jR.this.initialCloseCause = th2;
                uYRSwDm(voidPromise(), th2, c1pvtY(th2, "flush0()"), false);
                return;
            }
            try {
                wtGiK9b(voidPromise(), th2);
            } catch (Throwable th3) {
                MY3jR.this.initialCloseCause = th2;
                uYRSwDm(voidPromise(), th3, c1pvtY(th2, "flush0()"), false);
            }
        }

        public final ClosedChannelException c1pvtY(Throwable th2, String str) {
            B7egvu b7egvuNewInstance = B7egvu.newInstance(AbstractC1436MY3jR.class, str);
            if (th2 != null) {
                b7egvuNewInstance.initCause(th2);
            }
            return b7egvuNewInstance;
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public void close(IMpOqqn iMpOqqn) {
            uTIfLNK0();
            ClosedChannelException closedChannelExceptionNewInstance = B7egvu.newInstance(MY3jR.class, "close(ChannelPromise)");
            uYRSwDm(iMpOqqn, closedChannelExceptionNewInstance, closedChannelExceptionNewInstance, false);
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void dUI84() {
            uTIfLNK0();
            try {
                MY3jR.this.doClose();
            } catch (Exception e10) {
                MY3jR.logger.warn("Failed to close a channel.", (Throwable) e10);
            }
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void deregister(IMpOqqn iMpOqqn) {
            uTIfLNK0();
            rJCQt16(iMpOqqn, false);
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void disconnect(IMpOqqn iMpOqqn) {
            uTIfLNK0();
            if (iMpOqqn.rtsRj()) {
                boolean zIsActive = MY3jR.this.isActive();
                try {
                    MY3jR.this.doDisconnect();
                    MY3jR.this.remoteAddress = null;
                    MY3jR.this.localAddress = null;
                    if (zIsActive && !MY3jR.this.isActive()) {
                        sMxPLer(new RFQ3AA8());
                    }
                    nyeBEo(iMpOqqn);
                    yxejkub();
                } catch (Throwable th2) {
                    eTQUrp(iMpOqqn, th2);
                    yxejkub();
                }
            }
        }

        public Executor eImdmIyv() {
            return null;
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void eLbhX59K() {
            uTIfLNK0();
            try {
                MY3jR.this.doBeginRead();
            } catch (Exception e10) {
                sMxPLer(new GU39Hcg(e10));
                close(voidPromise());
            }
        }

        public final void eTQUrp(IMpOqqn iMpOqqn, Throwable th2) {
            if ((iMpOqqn instanceof TPlO3) || iMpOqqn.oyaOvpOs(th2)) {
                return;
            }
            MY3jR.logger.warn("Failed to mark a promise as failure because it's done already: {}", iMpOqqn, th2);
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public ZQB7k.AAnYcst eszJ2B0a() {
            if (this.aXYSYCVY == null) {
                this.aXYSYCVY = MY3jR.this.config().uTIfLNK0().eszJ2B0a();
            }
            return this.aXYSYCVY;
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void flush() {
            uTIfLNK0();
            AXWzg4r aXWzg4r = this.eszJ2B0a;
            if (aXWzg4r == null) {
                return;
            }
            aXWzg4r.eszJ2B0a();
            n84TFkA9();
        }

        public final void jAM6dcNA(IMpOqqn iMpOqqn) {
            try {
                MY3jR.this.doClose();
                MY3jR.this.closeFuture.pXVfQS();
                nyeBEo(iMpOqqn);
            } catch (Throwable th2) {
                MY3jR.this.closeFuture.pXVfQS();
                eTQUrp(iMpOqqn, th2);
            }
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final SocketAddress localAddress() {
            return MY3jR.this.localAddress0();
        }

        public final void mK94T(IMpOqqn iMpOqqn) {
            try {
                if (iMpOqqn.rtsRj() && rtsRj(iMpOqqn)) {
                    boolean z10 = this.zDWsfFRp;
                    MY3jR.this.doRegister();
                    this.zDWsfFRp = false;
                    MY3jR.this.registered = true;
                    MY3jR.this.pipeline.rE2D9ww();
                    nyeBEo(iMpOqqn);
                    MY3jR.this.pipeline.oyaOvpOs();
                    if (MY3jR.this.isActive()) {
                        if (z10) {
                            MY3jR.this.pipeline.z3luKc();
                        } else if (MY3jR.this.config().dUI84()) {
                            eLbhX59K();
                        }
                    }
                }
            } catch (Throwable th2) {
                dUI84();
                MY3jR.this.closeFuture.pXVfQS();
                eTQUrp(iMpOqqn, th2);
            }
        }

        public final void mTWLV(H8UuVVi h8UuVVi, AXWzg4r aXWzg4r, Throwable th2) {
            aXWzg4r.qLLw0g(th2, false);
            aXWzg4r.osx7Pl0E(th2, true);
            h8UuVVi.f4bPf(Ba.MY3jR.eszJ2B0a);
        }

        public void n84TFkA9() {
            AXWzg4r aXWzg4r;
            if (this.eLbhX59K || (aXWzg4r = this.eszJ2B0a) == null || aXWzg4r.yxejkub()) {
                return;
            }
            this.eLbhX59K = true;
            if (!MY3jR.this.isActive()) {
                try {
                    if (!aXWzg4r.yxejkub()) {
                        if (MY3jR.this.isOpen()) {
                            aXWzg4r.qLLw0g(new NotYetConnectedException(), true);
                        } else {
                            aXWzg4r.qLLw0g(c1pvtY(MY3jR.this.initialCloseCause, "flush0()"), false);
                        }
                    }
                    return;
                } finally {
                    this.eLbhX59K = false;
                }
            }
            try {
                MY3jR.this.doWrite(aXWzg4r);
                this.eLbhX59K = false;
            } catch (Throwable th2) {
                try {
                    bsO5Vo(th2);
                } finally {
                    this.eLbhX59K = false;
                }
            }
        }

        public final void nyeBEo(IMpOqqn iMpOqqn) {
            if ((iMpOqqn instanceof TPlO3) || iMpOqqn.uYRSwDm()) {
                return;
            }
            MY3jR.logger.warn("Failed to mark a promise as success because it is done already: {}", iMpOqqn);
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void osx7Pl0E(QLaNltKD qLaNltKD, IMpOqqn iMpOqqn) {
            p269io.netty.util.internal.VVpVRy.eLbhX59K(qLaNltKD, "eventLoop");
            if (MY3jR.this.isRegistered()) {
                iMpOqqn.oZ7qYn((Throwable) new IllegalStateException("registered to an event loop already"));
                return;
            }
            if (!MY3jR.this.isCompatible(qLaNltKD)) {
                iMpOqqn.oZ7qYn((Throwable) new IllegalStateException("incompatible event loop type: " + qLaNltKD.getClass().getName()));
                return;
            }
            MY3jR.this.eventLoop = qLaNltKD;
            if (qLaNltKD.jNLC3lHE()) {
                mK94T(iMpOqqn);
                return;
            }
            try {
                qLaNltKD.execute(new RunnableC1437MY3jR(iMpOqqn));
            } catch (Throwable th2) {
                MY3jR.logger.warn("Force-closing a channel whose registration task was not accepted by an event loop: {}", MY3jR.this, th2);
                dUI84();
                MY3jR.this.closeFuture.pXVfQS();
                eTQUrp(iMpOqqn, th2);
            }
        }

        public final void oyaOvpOs(boolean z10) {
            rJCQt16(voidPromise(), z10 && !MY3jR.this.isActive());
        }

        public final Throwable q1ORKN(Throwable th2, SocketAddress socketAddress) {
            if (th2 instanceof ConnectException) {
                return new AAnYcst((ConnectException) th2, socketAddress);
            }
            if (th2 instanceof NoRouteToHostException) {
                return new RFQ3AA8((NoRouteToHostException) th2, socketAddress);
            }
            return th2 instanceof SocketException ? new LNd998w((SocketException) th2, socketAddress) : th2;
        }

        public final void rJCQt16(IMpOqqn iMpOqqn, boolean z10) {
            if (iMpOqqn.rtsRj()) {
                if (MY3jR.this.registered) {
                    sMxPLer(new W7Cnq5(z10, iMpOqqn));
                } else {
                    nyeBEo(iMpOqqn);
                }
            }
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final SocketAddress remoteAddress() {
            return MY3jR.this.remoteAddress0();
        }

        public final boolean rtsRj(IMpOqqn iMpOqqn) {
            if (MY3jR.this.isOpen()) {
                return true;
            }
            eTQUrp(iMpOqqn, c1pvtY(MY3jR.this.initialCloseCause, "ensureOpen(ChannelPromise)"));
            return false;
        }

        public final void sMxPLer(Runnable runnable) {
            try {
                MY3jR.this.eventLoop().execute(runnable);
            } catch (RejectedExecutionException e10) {
                MY3jR.logger.warn("Can't invoke task later as EventLoop rejected it", (Throwable) e10);
            }
        }

        public final void uYRSwDm(IMpOqqn iMpOqqn, Throwable th2, ClosedChannelException closedChannelException, boolean z10) {
            if (iMpOqqn.rtsRj()) {
                if (MY3jR.this.closeInitiated) {
                    if (MY3jR.this.closeFuture.isDone()) {
                        nyeBEo(iMpOqqn);
                        return;
                    } else {
                        if (iMpOqqn instanceof TPlO3) {
                            return;
                        }
                        MY3jR.this.closeFuture.eszJ2B0a((JmXmcSi) new LNd998w(iMpOqqn));
                        return;
                    }
                }
                MY3jR.this.closeInitiated = true;
                boolean zIsActive = MY3jR.this.isActive();
                AXWzg4r aXWzg4r = this.eszJ2B0a;
                this.eszJ2B0a = null;
                Executor executorEImdmIyv = eImdmIyv();
                if (executorEImdmIyv != null) {
                    executorEImdmIyv.execute(new N1vNRFSd(iMpOqqn, aXWzg4r, th2, z10, closedChannelException, zIsActive));
                    return;
                }
                try {
                    jAM6dcNA(iMpOqqn);
                    if (aXWzg4r != null) {
                        aXWzg4r.qLLw0g(th2, z10);
                        aXWzg4r.dUI84(closedChannelException);
                    }
                    if (this.eLbhX59K) {
                        sMxPLer(new XbU7b(zIsActive));
                    } else {
                        oyaOvpOs(zIsActive);
                    }
                } catch (Throwable th3) {
                    if (aXWzg4r == null) {
                        throw th3;
                    }
                    aXWzg4r.qLLw0g(th2, z10);
                    aXWzg4r.dUI84(closedChannelException);
                    throw th3;
                }
            }
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final IMpOqqn voidPromise() {
            uTIfLNK0();
            return MY3jR.this.unsafeVoidPromise;
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void write(Object obj, IMpOqqn iMpOqqn) {
            uTIfLNK0();
            AXWzg4r aXWzg4r = this.eszJ2B0a;
            if (aXWzg4r == null) {
                try {
                    ReferenceCountUtil.release(obj);
                    return;
                } finally {
                    eTQUrp(iMpOqqn, c1pvtY(MY3jR.this.initialCloseCause, "write(Object, ChannelPromise)"));
                }
            }
            try {
                obj = MY3jR.this.filterOutboundMessage(obj);
                int iEszJ2B0a = MY3jR.this.pipeline.rCZ0V().eszJ2B0a(obj);
                if (iEszJ2B0a < 0) {
                    iEszJ2B0a = 0;
                }
                aXWzg4r.aXYSYCVY(obj, iEszJ2B0a, iMpOqqn);
            } catch (Throwable th2) {
                try {
                    ReferenceCountUtil.release(obj);
                } finally {
                    eTQUrp(iMpOqqn, th2);
                }
            }
        }

        public final void wtGiK9b(IMpOqqn iMpOqqn, Throwable th2) {
            if (iMpOqqn.rtsRj()) {
                AXWzg4r aXWzg4r = this.eszJ2B0a;
                if (aXWzg4r == null) {
                    iMpOqqn.oZ7qYn((Throwable) new ClosedChannelException());
                    return;
                }
                this.eszJ2B0a = null;
                Ba.AAnYcst aAnYcst = th2 == null ? new Ba.AAnYcst("Channel output shutdown") : new Ba.AAnYcst("Channel output shutdown", th2);
                try {
                    MY3jR.this.doShutdownOutput();
                    iMpOqqn.zPJpxWz();
                    mTWLV(MY3jR.this.pipeline, aXWzg4r, aAnYcst);
                } catch (Throwable th3) {
                    try {
                        iMpOqqn.oZ7qYn(th3);
                    } finally {
                        mTWLV(MY3jR.this.pipeline, aXWzg4r, aAnYcst);
                    }
                }
            }
        }

        public final void yxejkub() {
            if (MY3jR.this.isOpen()) {
                return;
            }
            close(voidPromise());
        }

        public final void uTIfLNK0() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends NoRouteToHostException {
        private static final long serialVersionUID = -6801433937592080623L;

        public RFQ3AA8(NoRouteToHostException noRouteToHostException, SocketAddress socketAddress) {
            super(noRouteToHostException.getMessage() + ": " + socketAddress);
            initCause(noRouteToHostException);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    public void doDeregister() {
    }

    public void doRegister() {
    }

    public Object filterOutboundMessage(Object obj) {
        return obj;
    }
}
