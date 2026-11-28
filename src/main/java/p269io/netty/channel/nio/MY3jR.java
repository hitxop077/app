package p269io.netty.channel.nio;

import Aa.Bv3FS;
import Aa.U080F;
import Aa.VVpVRy;
import Ia.AXWzg4r;
import Ia.JmXmcSi;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.CancelledKeyException;
import java.nio.channels.ConnectionPendingException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.util.concurrent.TimeUnit;
import p269io.netty.channel.AliKj1I;
import p269io.netty.channel.HicDZW;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.JQAVH;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.channel.W7Cnq5;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends p269io.netty.channel.MY3jR {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final p269io.netty.util.internal.logging.LNd998w logger = N1vNRFSd.aXYSYCVY(MY3jR.class);

    /* JADX INFO: renamed from: ch, reason: collision with root package name */
    private final SelectableChannel f3842ch;
    private final Runnable clearReadPendingRunnable;
    private IMpOqqn connectPromise;
    private AXWzg4r connectTimeoutFuture;
    protected final int readInterestOp;
    boolean readPending;
    private SocketAddress requestedRemoteAddress;
    volatile SelectionKey selectionKey;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ boolean njNibPNp;

        public AAnYcst(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR.this.rjljd6i(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends io.netty.channel.N1vNRFSd.MY3jR {
        void ivfTYNl();

        void read();

        void zDWsfFRp();
    }

    /* JADX INFO: renamed from: io.netty.channel.nio.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC1441MY3jR implements Runnable {
        public RunnableC1441MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MY3jR.this.clearReadPending0();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class RFQ3AA8 extends p269io.netty.channel.MY3jR.AbstractC1436MY3jR implements LNd998w {

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements JQAVH {
            public AAnYcst() {
            }

            @Override // Ia.JmXmcSi
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void eszJ2B0a(HicDZW hicDZW) {
                if (hicDZW.isCancelled()) {
                    if (MY3jR.this.connectTimeoutFuture != null) {
                        MY3jR.this.connectTimeoutFuture.cancel(false);
                    }
                    MY3jR.this.connectPromise = null;
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    rfq3aa8.close(rfq3aa8.voidPromise());
                }
            }
        }

        /* JADX INFO: renamed from: io.netty.channel.nio.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1442MY3jR implements Runnable {
            public final /* synthetic */ int njNibPNp;
            public final /* synthetic */ SocketAddress vo5p9AUA;

            public RunnableC1442MY3jR(int i10, SocketAddress socketAddress) {
                this.njNibPNp = i10;
                this.vo5p9AUA = socketAddress;
            }

            @Override // java.lang.Runnable
            public void run() {
                IMpOqqn iMpOqqn = MY3jR.this.connectPromise;
                if (iMpOqqn == null || iMpOqqn.isDone()) {
                    return;
                }
                if (iMpOqqn.oyaOvpOs(new AliKj1I("connection timed out after " + this.njNibPNp + " ms: " + this.vo5p9AUA))) {
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    rfq3aa8.close(rfq3aa8.voidPromise());
                }
            }
        }

        public RFQ3AA8() {
            super();
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public final void connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
            if (iMpOqqn.isDone() || !rtsRj(iMpOqqn)) {
                return;
            }
            try {
                if (MY3jR.this.connectPromise != null) {
                    throw new ConnectionPendingException();
                }
                boolean zIsActive = MY3jR.this.isActive();
                if (MY3jR.this.doConnect(socketAddress, socketAddress2)) {
                    gA0EO(iMpOqqn, zIsActive);
                    return;
                }
                MY3jR.this.connectPromise = iMpOqqn;
                MY3jR.this.requestedRemoteAddress = socketAddress;
                int iRjljd6i = MY3jR.this.config().rjljd6i();
                if (iRjljd6i > 0) {
                    MY3jR mY3jR = MY3jR.this;
                    mY3jR.connectTimeoutFuture = mY3jR.eventLoop().schedule((Runnable) new RunnableC1442MY3jR(iRjljd6i, socketAddress), iRjljd6i, TimeUnit.MILLISECONDS);
                }
                iMpOqqn.eszJ2B0a((JmXmcSi) new AAnYcst());
            } catch (Throwable th2) {
                iMpOqqn.oyaOvpOs(q1ORKN(th2, socketAddress));
                yxejkub();
            }
        }

        public final boolean fk0tr() {
            SelectionKey selectionKey = MY3jR.this.selectionKey();
            return selectionKey.isValid() && (selectionKey.interestOps() & 4) != 0;
        }

        public final void gA0EO(IMpOqqn iMpOqqn, boolean z10) {
            if (iMpOqqn == null) {
                return;
            }
            boolean zIsActive = MY3jR.this.isActive();
            boolean zUYRSwDm = iMpOqqn.uYRSwDm();
            if (!z10 && zIsActive) {
                MY3jR.this.pipeline().z3luKc();
            }
            if (zUYRSwDm) {
                return;
            }
            close(voidPromise());
        }

        @Override // io.netty.channel.nio.MY3jR.LNd998w
        public final void ivfTYNl() {
            super.n84TFkA9();
        }

        public final void jdF33N(IMpOqqn iMpOqqn, Throwable th2) {
            if (iMpOqqn == null) {
                return;
            }
            iMpOqqn.oyaOvpOs(th2);
            yxejkub();
        }

        @Override // p269io.netty.channel.MY3jR.AbstractC1436MY3jR
        public final void n84TFkA9() {
            if (fk0tr()) {
                return;
            }
            super.n84TFkA9();
        }

        public final void z3luKc() {
            SelectionKey selectionKey = MY3jR.this.selectionKey();
            if (selectionKey.isValid()) {
                int iInterestOps = selectionKey.interestOps();
                int i10 = MY3jR.this.readInterestOp;
                if ((iInterestOps & i10) != 0) {
                    selectionKey.interestOps(iInterestOps & (~i10));
                }
            }
        }

        @Override // io.netty.channel.nio.MY3jR.LNd998w
        public final void zDWsfFRp() {
            try {
                boolean zIsActive = MY3jR.this.isActive();
                MY3jR.this.doFinishConnect();
                gA0EO(MY3jR.this.connectPromise, zIsActive);
                if (MY3jR.this.connectTimeoutFuture != null) {
                    MY3jR.this.connectTimeoutFuture.cancel(false);
                }
                MY3jR.this.connectPromise = null;
            } catch (Throwable th2) {
                try {
                    jdF33N(MY3jR.this.connectPromise, q1ORKN(th2, MY3jR.this.requestedRemoteAddress));
                } finally {
                    if (MY3jR.this.connectTimeoutFuture != null) {
                        MY3jR.this.connectTimeoutFuture.cancel(false);
                    }
                    MY3jR.this.connectPromise = null;
                }
            }
        }
    }

    public MY3jR(p269io.netty.channel.N1vNRFSd n1vNRFSd, SelectableChannel selectableChannel, int i10) {
        super(n1vNRFSd);
        this.clearReadPendingRunnable = new RunnableC1441MY3jR();
        this.f3842ch = selectableChannel;
        this.readInterestOp = i10;
        try {
            selectableChannel.configureBlocking(false);
        } catch (IOException e10) {
            try {
                selectableChannel.close();
            } catch (IOException e11) {
                logger.warn("Failed to close a partially initialized socket.", (Throwable) e11);
            }
            throw new W7Cnq5("Failed to enter non-blocking mode.", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadPending0() {
        this.readPending = false;
        ((RFQ3AA8) unsafe()).z3luKc();
    }

    public final void clearReadPending() {
        if (!isRegistered()) {
            this.readPending = false;
            return;
        }
        p269io.netty.channel.nio.RFQ3AA8 rfq3aa8EventLoop = eventLoop();
        if (rfq3aa8EventLoop.jNLC3lHE()) {
            clearReadPending0();
        } else {
            rfq3aa8EventLoop.execute(this.clearReadPendingRunnable);
        }
    }

    @Override // p269io.netty.channel.MY3jR
    public void doBeginRead() {
        SelectionKey selectionKey = this.selectionKey;
        if (selectionKey.isValid()) {
            this.readPending = true;
            int iInterestOps = selectionKey.interestOps();
            int i10 = this.readInterestOp;
            if ((iInterestOps & i10) == 0) {
                selectionKey.interestOps(iInterestOps | i10);
            }
        }
    }

    public abstract boolean doConnect(SocketAddress socketAddress, SocketAddress socketAddress2);

    @Override // p269io.netty.channel.MY3jR
    public void doDeregister() throws Exception {
        eventLoop().ahGz5t(selectionKey());
    }

    public abstract void doFinishConnect();

    @Override // p269io.netty.channel.MY3jR
    public void doRegister() throws Exception {
        boolean z10 = false;
        while (true) {
            try {
                this.selectionKey = javaChannel().register(eventLoop().f65E22u(), 0, this);
                return;
            } catch (CancelledKeyException e10) {
                if (z10) {
                    throw e10;
                }
                eventLoop().jeZdGEk();
                z10 = true;
            }
        }
    }

    @Override // p269io.netty.channel.MY3jR
    public boolean isCompatible(QLaNltKD qLaNltKD) {
        return qLaNltKD instanceof p269io.netty.channel.nio.RFQ3AA8;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public boolean isOpen() {
        return this.f3842ch.isOpen();
    }

    @Deprecated
    public boolean isReadPending() {
        return this.readPending;
    }

    public SelectableChannel javaChannel() {
        return this.f3842ch;
    }

    public final Bv3FS newDirectBuffer(Bv3FS bv3FS) {
        int i10 = bv3FS.readableBytes();
        if (i10 == 0) {
            ReferenceCountUtil.safeRelease(bv3FS);
            return Aa.QLaNltKD.zDWsfFRp;
        }
        VVpVRy vVpVRyAlloc = alloc();
        if (vVpVRyAlloc.eszJ2B0a()) {
            Bv3FS bv3FSDirectBuffer = vVpVRyAlloc.directBuffer(i10);
            bv3FSDirectBuffer.writeBytes(bv3FS, bv3FS.readerIndex(), i10);
            ReferenceCountUtil.safeRelease(bv3FS);
            return bv3FSDirectBuffer;
        }
        Bv3FS bv3FSMTWLV = U080F.mTWLV();
        if (bv3FSMTWLV == null) {
            return bv3FS;
        }
        bv3FSMTWLV.writeBytes(bv3FS, bv3FS.readerIndex(), i10);
        ReferenceCountUtil.safeRelease(bv3FS);
        return bv3FSMTWLV;
    }

    public final void rjljd6i(boolean z10) {
        this.readPending = z10;
        if (z10) {
            return;
        }
        ((RFQ3AA8) unsafe()).z3luKc();
    }

    public SelectionKey selectionKey() {
        return this.selectionKey;
    }

    public void setReadPending(boolean z10) {
        if (!isRegistered()) {
            this.readPending = z10;
            return;
        }
        p269io.netty.channel.nio.RFQ3AA8 rfq3aa8EventLoop = eventLoop();
        if (rfq3aa8EventLoop.jNLC3lHE()) {
            rjljd6i(z10);
        } else {
            rfq3aa8EventLoop.execute(new AAnYcst(z10));
        }
    }

    @Override // p269io.netty.channel.MY3jR, p269io.netty.channel.N1vNRFSd
    public p269io.netty.channel.nio.RFQ3AA8 eventLoop() {
        return (p269io.netty.channel.nio.RFQ3AA8) super.eventLoop();
    }

    @Override // p269io.netty.channel.MY3jR, p269io.netty.channel.N1vNRFSd
    public LNd998w unsafe() {
        return (LNd998w) super.unsafe();
    }

    public final Bv3FS newDirectBuffer(p269io.netty.util.JmXmcSi jmXmcSi, Bv3FS bv3FS) {
        int i10 = bv3FS.readableBytes();
        if (i10 == 0) {
            ReferenceCountUtil.safeRelease(jmXmcSi);
            return Aa.QLaNltKD.zDWsfFRp;
        }
        VVpVRy vVpVRyAlloc = alloc();
        if (vVpVRyAlloc.eszJ2B0a()) {
            Bv3FS bv3FSDirectBuffer = vVpVRyAlloc.directBuffer(i10);
            bv3FSDirectBuffer.writeBytes(bv3FS, bv3FS.readerIndex(), i10);
            ReferenceCountUtil.safeRelease(jmXmcSi);
            return bv3FSDirectBuffer;
        }
        Bv3FS bv3FSMTWLV = U080F.mTWLV();
        if (bv3FSMTWLV != null) {
            bv3FSMTWLV.writeBytes(bv3FS, bv3FS.readerIndex(), i10);
            ReferenceCountUtil.safeRelease(jmXmcSi);
            return bv3FSMTWLV;
        }
        if (jmXmcSi != bv3FS) {
            bv3FS.retain();
            ReferenceCountUtil.safeRelease(jmXmcSi);
        }
        return bv3FS;
    }
}
