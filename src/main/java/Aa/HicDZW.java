package Aa;

import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.atomic.LongAdder;
import java.util.concurrent.locks.StampedLock;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.ByteCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW implements Aa.GU39Hcg.AAnYcst {
    public static final boolean dUI84;
    public static final int oZ7qYn;
    public static final boolean osx7Pl0E;
    public static final int q1ORKN;
    public static final int qLLw0g;
    public static final int rjljd6i;
    public static final int[] uTIfLNK0;
    public static final int uYRSwDm;
    public static final byte[] yxejkub;
    public static final int zPJpxWz;
    public final Lx1jI aXYSYCVY;
    public final VI3TfJlk[] eLbhX59K = qLLw0g(this, false);
    public final W7Cnq5 eszJ2B0a;
    public final Ia.Gyx10a ivfTYNl;
    public final VI3TfJlk zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Aa.N1vNRFSd {
        public int cOkM2;
        public boolean gzG2nSGx;
        public ByteBuffer kEFka3;
        public int lw3QOa;
        public boolean nhkrxQ;
        public int qLTwSRg;
        public Aa.MY3jR sRtu3PUY;
        public final io.netty.util.AXWzg4r.N1vNRFSd xnFvJEz;
        public XbU7b ytgMq;

        public AAnYcst(io.netty.util.AXWzg4r.N1vNRFSd n1vNRFSd) {
            super(0);
            this.xnFvJEz = (io.netty.util.AXWzg4r.N1vNRFSd) p269io.netty.util.internal.VVpVRy.eLbhX59K(n1vNRFSd, "recyclerHandle");
        }

        private int jQ1un5PA(int i10) {
            return i10 + this.cOkM2;
        }

        private ByteBuffer pjLCAo() {
            if (this.kEFka3 == null) {
                this.kEFka3 = ixFdeR().nioBuffer(this.cOkM2, this.qLTwSRg);
            }
            return (ByteBuffer) this.kEFka3.clear();
        }

        @Override // Aa.MY3jR
        public long akPTh9t(int i10) {
            return ixFdeR().akPTh9t(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public Aa.VVpVRy alloc() {
            return ixFdeR().alloc();
        }

        @Override // Aa.Bv3FS
        public byte[] array() {
            sgCXktTD();
            return ixFdeR().array();
        }

        @Override // Aa.Bv3FS
        public int arrayOffset() {
            return jQ1un5PA(ixFdeR().arrayOffset());
        }

        @Override // Aa.MY3jR
        public void baBvqf(int i10, int i11) {
            ixFdeR().baBvqf(jQ1un5PA(i10), i11);
        }

        @Override // Aa.MY3jR
        public byte bzHsCEa(int i10) {
            return ixFdeR().bzHsCEa(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public int capacity() {
            return this.lw3QOa;
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS copy(int i10, int i11) {
            qCP0O(i10, i11);
            return ixFdeR().copy(jQ1un5PA(i10), i11);
        }

        @Override // Aa.MY3jR
        public short dhljW(int i10) {
            return ixFdeR().dhljW(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS getBytes(int i10, Aa.Bv3FS bv3FS, int i11, int i12) {
            qCP0O(i10, i12);
            ixFdeR().getBytes(jQ1un5PA(i10), bv3FS, i11, i12);
            return this;
        }

        @Override // Aa.Bv3FS
        public boolean hasArray() {
            return this.nhkrxQ;
        }

        @Override // Aa.Bv3FS
        public boolean hasMemoryAddress() {
            return this.gzG2nSGx;
        }

        @Override // Aa.Bv3FS
        public ByteBuffer internalNioBuffer(int i10, int i11) {
            qCP0O(i10, i11);
            return (ByteBuffer) pjLCAo().position(i10).limit(i10 + i11);
        }

        @Override // Aa.Bv3FS
        public boolean isContiguous() {
            return ixFdeR().isContiguous();
        }

        @Override // Aa.Bv3FS
        public boolean isDirect() {
            return ixFdeR().isDirect();
        }

        public final Aa.MY3jR ixFdeR() {
            Aa.MY3jR mY3jR = this.sRtu3PUY;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new p269io.netty.util.SFMiYa();
        }

        public void k85yoboL(Aa.MY3jR mY3jR, XbU7b xbU7b, int i10, int i11, int i12, int i13, int i14, int i15) {
            this.cOkM2 = i12;
            this.ytgMq = xbU7b;
            this.lw3QOa = i13;
            this.qLTwSRg = i14;
            oG3PNj(i15);
            cSo0B(i10, i11);
            this.nhkrxQ = mY3jR.hasArray();
            this.gzG2nSGx = mY3jR.hasMemoryAddress();
            this.sRtu3PUY = mY3jR;
            this.kEFka3 = null;
        }

        @Override // Aa.MY3jR
        public int kOOHmYh(int i10) {
            return ixFdeR().kOOHmYh(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public int maxFastWritableBytes() {
            return Math.min(this.qLTwSRg, maxCapacity()) - this.vo5p9AUA;
        }

        @Override // Aa.Bv3FS
        public long memoryAddress() {
            sgCXktTD();
            return ixFdeR().memoryAddress() + ((long) this.cOkM2);
        }

        @Override // Aa.Bv3FS
        public ByteBuffer nioBuffer(int i10, int i11) {
            qCP0O(i10, i11);
            return ixFdeR().nioBuffer(jQ1un5PA(i10), i11);
        }

        @Override // Aa.Bv3FS
        public int nioBufferCount() {
            return ixFdeR().nioBufferCount();
        }

        @Override // Aa.Bv3FS
        public ByteBuffer[] nioBuffers(int i10, int i11) {
            qCP0O(i10, i11);
            return ixFdeR().nioBuffers(jQ1un5PA(i10), i11);
        }

        @Override // Aa.MY3jR
        public void oFBLnx7(int i10, int i11) {
            ixFdeR().oFBLnx7(jQ1un5PA(i10), i11);
        }

        @Override // Aa.MY3jR
        public short oqgjooY(int i10) {
            return ixFdeR().oqgjooY(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public ByteOrder order() {
            return ixFdeR().order();
        }

        @Override // Aa.MY3jR
        public int pXVfQS(int i10) {
            return ixFdeR().pXVfQS(jQ1un5PA(i10));
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS setBytes(int i10, byte[] bArr, int i11, int i12) {
            qCP0O(i10, i12);
            ((ByteBuffer) pjLCAo().clear().position(i10)).put(bArr, i11, i12);
            return this;
        }

        @Override // Aa.N1vNRFSd
        public void tV9jQB5() {
            XbU7b xbU7b = this.ytgMq;
            if (xbU7b != null) {
                xbU7b.rtsRj(this.cOkM2, this.qLTwSRg);
            }
            this.kEFka3 = null;
            this.ytgMq = null;
            this.sRtu3PUY = null;
            this.xnFvJEz.eszJ2B0a(this);
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS unwrap() {
            return null;
        }

        @Override // Aa.MY3jR
        public int wZvYQ(int i10) {
            return ixFdeR().wZvYQ(jQ1un5PA(i10));
        }

        @Override // Aa.MY3jR
        public void zlPyDfl(int i10, int i11) {
            ixFdeR().zlPyDfl(jQ1un5PA(i10), i11);
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS capacity(int i10) {
            rCZ0V(i10);
            if (this.lw3QOa <= i10 && i10 <= this.qLTwSRg) {
                this.lw3QOa = i10;
                return this;
            }
            if (i10 < capacity()) {
                this.lw3QOa = i10;
                bJd1xA(i10);
                return this;
            }
            XbU7b xbU7b = this.ytgMq;
            HicDZW hicDZW = xbU7b.gmzPK;
            int i11 = this.njNibPNp;
            int i12 = this.vo5p9AUA;
            int i13 = this.cOkM2;
            int i14 = this.lw3QOa;
            int i15 = this.qLTwSRg;
            Aa.MY3jR mY3jRIxFdeR = ixFdeR();
            hicDZW.yxejkub(i10, maxCapacity(), this);
            mY3jRIxFdeR.getBytes(i13, this, 0, i14);
            xbU7b.rtsRj(i13, i15);
            this.njNibPNp = i11;
            this.vo5p9AUA = i12;
            return this;
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS getBytes(int i10, byte[] bArr, int i11, int i12) {
            qCP0O(i10, i12);
            ixFdeR().getBytes(jQ1un5PA(i10), bArr, i11, i12);
            return this;
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS setBytes(int i10, Aa.Bv3FS bv3FS, int i11, int i12) {
            qCP0O(i10, i12);
            ((ByteBuffer) pjLCAo().clear().position(i10)).put(bv3FS.nioBuffer(i11, i12));
            return this;
        }

        @Override // Aa.Bv3FS
        public Aa.Bv3FS setBytes(int i10, ByteBuffer byteBuffer) {
            qCP0O(i10, byteBuffer.remaining());
            ((ByteBuffer) pjLCAo().clear().position(i10)).put(byteBuffer);
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements GU39Hcg {
        public final Queue eszJ2B0a;

        public /* synthetic */ Bv3FS(MY3jR mY3jR) {
            this();
        }

        @Override // Aa.HicDZW.GU39Hcg
        public boolean aXYSYCVY(XbU7b xbU7b) {
            return this.eszJ2B0a.offer((O5Z56VT6) xbU7b);
        }

        @Override // Aa.HicDZW.GU39Hcg
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public O5Z56VT6 eszJ2B0a(int i10) {
            O5Z56VT6 o5z56vt6;
            Queue queue = this.eszJ2B0a;
            for (int i11 = 0; i11 < HicDZW.qLLw0g && (o5z56vt6 = (O5Z56VT6) queue.poll()) != null; i11++) {
                if (o5z56vt6.gA0EO()) {
                    return o5z56vt6;
                }
                queue.offer(o5z56vt6);
            }
            return null;
        }

        public Bv3FS() {
            this.eszJ2B0a = HicDZW.q1ORKN();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface GU39Hcg {
        boolean aXYSYCVY(XbU7b xbU7b);

        XbU7b eszJ2B0a(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements InterfaceC0000HicDZW {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final W7Cnq5 eszJ2B0a;
        public final Lx1jI zDWsfFRp;

        public /* synthetic */ Gyx10a(VI3TfJlk vI3TfJlk, int i10, int i11, MY3jR mY3jR) {
            this(vI3TfJlk, i10, i11);
        }

        @Override // Aa.HicDZW.InterfaceC0000HicDZW
        public XbU7b aXYSYCVY(int i10, U080F u080f) {
            W7Cnq5 w7Cnq5 = this.eszJ2B0a;
            int i11 = this.eLbhX59K;
            O5Z56VT6 o5z56vt6 = new O5Z56VT6(w7Cnq5.eszJ2B0a(i11, i11), u080f, this);
            this.zDWsfFRp.eszJ2B0a(o5z56vt6);
            return o5z56vt6;
        }

        @Override // Aa.HicDZW.InterfaceC0000HicDZW
        public int eszJ2B0a(int i10, int i11, boolean z10) {
            return Math.min(this.aXYSYCVY, i11);
        }

        public final Ia.XR9Xco oZ7qYn() {
            return new Ia.XR9Xco(this.eLbhX59K / this.aXYSYCVY, -1);
        }

        public final Ia.XR9Xco rjljd6i() {
            int i10 = this.eLbhX59K / this.aXYSYCVY;
            Ia.XR9Xco xR9Xco = new Ia.XR9Xco(i10, -1);
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                xR9Xco.offer(i11);
                i11 += this.aXYSYCVY;
            }
            return xR9Xco;
        }

        public final SFMiYa zPJpxWz() {
            int i10 = this.eLbhX59K;
            int i11 = i10 / this.aXYSYCVY;
            int[] iArr = new int[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                i10 -= this.aXYSYCVY;
                iArr[i12] = i10;
            }
            return new SFMiYa(iArr);
        }

        public Gyx10a(VI3TfJlk vI3TfJlk, int i10, int i11) {
            this.eszJ2B0a = vI3TfJlk.aXYSYCVY;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
            this.zDWsfFRp = vI3TfJlk.eszJ2B0a.aXYSYCVY;
        }
    }

    /* JADX INFO: renamed from: Aa.HicDZW$HicDZW, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0000HicDZW {
        XbU7b aXYSYCVY(int i10, U080F u080f);

        int eszJ2B0a(int i10, int i11, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface JQAVH {
        InterfaceC0000HicDZW aXYSYCVY(VI3TfJlk vI3TfJlk);

        GU39Hcg eszJ2B0a(boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements InterfaceC0000HicDZW {
        public final Lx1jI aXYSYCVY;
        public final AtomicInteger eLbhX59K;
        public final W7Cnq5 eszJ2B0a;

        public LNd998w(VI3TfJlk vI3TfJlk, AtomicInteger atomicInteger) {
            this.eszJ2B0a = vI3TfJlk.aXYSYCVY;
            this.aXYSYCVY = vI3TfJlk.eszJ2B0a.aXYSYCVY;
            this.eLbhX59K = atomicInteger;
        }

        @Override // Aa.HicDZW.InterfaceC0000HicDZW
        public XbU7b aXYSYCVY(int i10, U080F u080f) {
            int i11 = this.eLbhX59K.get();
            int iMin = Math.min(HicDZW.rjljd6i, Math.max(i11, p269io.netty.util.internal.Lx1jI.eLbhX59K(i10 * 8)));
            if (iMin > i11) {
                this.eLbhX59K.set(iMin);
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.eszJ2B0a.eszJ2B0a(iMin, iMin), u080f);
            this.aXYSYCVY.eszJ2B0a(rfq3aa8);
            return rfq3aa8;
        }

        @Override // Aa.HicDZW.InterfaceC0000HicDZW
        public int eszJ2B0a(int i10, int i11, boolean z10) {
            return p269io.netty.util.internal.Lx1jI.eLbhX59K(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Ia.Gyx10a {
        public final /* synthetic */ boolean aXYSYCVY;

        public MY3jR(boolean z10) {
            this.aXYSYCVY = z10;
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public VI3TfJlk[] ivfTYNl() {
            if (this.aXYSYCVY || p269io.netty.util.internal.RkdvoZ.zDWsfFRp() != null) {
                return HicDZW.qLLw0g(HicDZW.this, true);
            }
            return null;
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
        public void dUI84(VI3TfJlk[] vI3TfJlkArr) {
            if (vI3TfJlkArr != null) {
                for (VI3TfJlk vI3TfJlk : vI3TfJlkArr) {
                    vI3TfJlk.dUI84();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc implements JQAVH {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public /* synthetic */ NUIvmoc(int i10, MY3jR mY3jR) {
            this(i10);
        }

        @Override // Aa.HicDZW.JQAVH
        public InterfaceC0000HicDZW aXYSYCVY(VI3TfJlk vI3TfJlk) {
            return new Gyx10a(vI3TfJlk, this.eszJ2B0a, this.aXYSYCVY, null);
        }

        @Override // Aa.HicDZW.JQAVH
        public GU39Hcg eszJ2B0a(boolean z10) {
            return new Bv3FS(null);
        }

        public NUIvmoc(int i10) {
            this.eszJ2B0a = p269io.netty.util.internal.VVpVRy.osx7Pl0E(i10, "segmentSize");
            this.aXYSYCVY = Math.max(131072, i10 * 32);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends XbU7b {
        public static final AtomicIntegerFieldUpdater sRtu3PUY = AtomicIntegerFieldUpdater.newUpdater(O5Z56VT6.class, "i2VlO");
        public final Ia.H8UuVVi bBHqyf;
        public Thread cOkM2;
        public final int ca3iT;
        public volatile int i2VlO;
        public final SFMiYa xnFvJEz;
        public final int zigsCJW;

        public O5Z56VT6(Aa.MY3jR mY3jR, U080F u080f, Gyx10a gyx10a) {
            super(mY3jR, u080f);
            int i10 = gyx10a.aXYSYCVY;
            this.ca3iT = i10;
            this.zigsCJW = gyx10a.eLbhX59K / i10;
            sRtu3PUY.lazySet(this, -1);
            Thread thread = u080f.eLbhX59K.dUI84;
            this.cOkM2 = thread;
            if (thread == null) {
                this.bBHqyf = gyx10a.rjljd6i();
                this.xnFvJEz = null;
            } else {
                this.bBHqyf = gyx10a.oZ7qYn();
                this.xnFvJEz = gyx10a.zPJpxWz();
            }
        }

        public final void f4bPf(int i10) {
            SFMiYa sFMiYa = this.xnFvJEz;
            if (sFMiYa == null || Thread.currentThread() != this.cOkM2) {
                this.bBHqyf.offer(i10);
            } else {
                sFMiYa.eLbhX59K(i10);
            }
        }

        public boolean gA0EO() {
            if (super.oyaOvpOs() > 0) {
                return true;
            }
            SFMiYa sFMiYa = this.xnFvJEz;
            return sFMiYa != null ? !sFMiYa.eszJ2B0a() : !this.bBHqyf.isEmpty();
        }

        public final void jdF33N(int i10) {
            if (this.bBHqyf.size() + i10 == this.zigsCJW && sRtu3PUY.compareAndSet(this, i10, Integer.MIN_VALUE)) {
                rjljd6i();
            }
        }

        public final void m7KrVcu(int i10, SFMiYa sFMiYa) {
            int iZDWsfFRp = sFMiYa.zDWsfFRp();
            sRtu3PUY.compareAndSet(this, i10, iZDWsfFRp);
            jdF33N(iZDWsfFRp);
        }

        @Override // Aa.HicDZW.XbU7b
        public int oyaOvpOs() {
            int iOyaOvpOs = super.oyaOvpOs();
            return iOyaOvpOs > this.ca3iT ? iOyaOvpOs : sVizei(iOyaOvpOs);
        }

        @Override // Aa.HicDZW.XbU7b
        public boolean rJCQt16(AAnYcst aAnYcst, int i10, int i11, int i12) throws Throwable {
            O5Z56VT6 o5z56vt6;
            int iZ3luKc = z3luKc();
            if (iZ3luKc == -1) {
                return false;
            }
            this.xINpNt2d += this.ca3iT;
            try {
                o5z56vt6 = this;
                try {
                    aAnYcst.k85yoboL(this.njNibPNp, o5z56vt6, 0, 0, iZ3luKc, i10, i11, i12);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    o5z56vt6.xINpNt2d -= o5z56vt6.ca3iT;
                    f4bPf(iZ3luKc);
                    p269io.netty.util.internal.U080F.o2Yc6s8(th3);
                    return true;
                }
            } catch (Throwable th4) {
                th = th4;
                o5z56vt6 = this;
            }
        }

        @Override // Aa.HicDZW.XbU7b
        public void rtsRj(int i10, int i11) {
            SFMiYa sFMiYa = this.xnFvJEz;
            if (sFMiYa == null || Thread.currentThread() != this.cOkM2) {
                this.bBHqyf.offer(i10);
                int i12 = this.i2VlO;
                if (i12 != -1) {
                    jdF33N(i12);
                    return;
                }
                return;
            }
            sFMiYa.eLbhX59K(i10);
            int i13 = this.i2VlO;
            if (i13 != -1) {
                m7KrVcu(i13, sFMiYa);
            }
        }

        public final int sVizei(int i10) {
            int size = this.bBHqyf.size();
            SFMiYa sFMiYa = this.xnFvJEz;
            if (sFMiYa != null) {
                size += sFMiYa.zDWsfFRp();
            }
            int i11 = size * this.ca3iT;
            if (i11 != i10) {
                this.xINpNt2d = osx7Pl0E() - i11;
            }
            return i11;
        }

        @Override // Aa.HicDZW.XbU7b
        public void uYRSwDm() {
            SFMiYa sFMiYa = this.xnFvJEz;
            int iZDWsfFRp = sFMiYa != null ? sFMiYa.zDWsfFRp() : 0;
            sRtu3PUY.set(this, iZDWsfFRp);
            jdF33N(iZDWsfFRp);
        }

        public final int z3luKc() {
            SFMiYa sFMiYa = this.xnFvJEz;
            if (sFMiYa != null) {
                return sFMiYa.eszJ2B0a() ? this.bBHqyf.poll() : sFMiYa.aXYSYCVY();
            }
            return this.bBHqyf.poll();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends XbU7b implements p269io.netty.util.U080F {
        public static final int bBHqyf = 32 - Integer.numberOfLeadingZeros(65535);
        public final int ca3iT;
        public final Ia.XR9Xco i2VlO;
        public final byte[] zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Ia.XR9Xco.MY3jR {
            public MY3jR() {
            }

            @Override // Ia.XR9Xco.MY3jR
            public int eszJ2B0a(int i10, int i11) {
                return i10 + RFQ3AA8.z3luKc(i11);
            }
        }

        public RFQ3AA8(Aa.MY3jR mY3jR, U080F u080f) {
            super(mY3jR, u080f);
            int iCapacity = mY3jR.capacity() / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
            this.ca3iT = iCapacity;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iCapacity);
            this.i2VlO = new Ia.XR9Xco(iCapacity, -1);
            this.zigsCJW = new byte[iCapacity << 1];
            int i10 = 0;
            int i11 = 1;
            int i12 = 1;
            while (iNumberOfTrailingZeros > 0) {
                int i13 = i11 + 1;
                this.zigsCJW[i11] = (byte) iNumberOfTrailingZeros;
                i10++;
                if (i10 == i12) {
                    i12 <<= 1;
                    iNumberOfTrailingZeros--;
                    i10 = 0;
                }
                i11 = i13;
            }
        }

        public static int gA0EO(int i10) {
            return (i10 & 65535) * p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE;
        }

        public static int z3luKc(int i10) {
            return p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE << (i10 >> bBHqyf);
        }

        @Override // p269io.netty.util.U080F
        public void eszJ2B0a(int i10) {
            int iZ3luKc = z3luKc(i10);
            f4bPf(1, iZ3luKc, gA0EO(i10), 0);
            this.xINpNt2d -= iZ3luKc;
        }

        public final boolean f4bPf(int i10, int i11, int i12, int i13) {
            boolean zF4bPf;
            int i14;
            byte[] bArr = this.zigsCJW;
            if (bArr.length <= i10) {
                return false;
            }
            byte b10 = bArr[i10];
            int i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE << (b10 & 63);
            if (i15 == i11) {
                if (i13 == i12) {
                    bArr[i10] = (byte) (b10 & 63);
                    return false;
                }
                throw new IllegalStateException("The intended segment was not found at index " + i10 + ", for size " + i11 + " and offset " + i12);
            }
            int i16 = (i15 >> 1) + i13;
            if (i12 < i16) {
                int i17 = i10 << 1;
                zF4bPf = f4bPf(i17, i11, i12, i13);
                i14 = i17 + 1;
            } else {
                int i18 = i10 << 1;
                zF4bPf = f4bPf(i18 + 1, i11, i12, i16);
                i14 = i18;
            }
            if (!zF4bPf) {
                byte b11 = bArr[i14];
                if ((b11 & 63) == b11) {
                    bArr[i10] = (byte) (bArr[i10] & 63);
                    return false;
                }
            }
            return true;
        }

        public final int jdF33N(int i10, int i11, int i12) {
            byte[] bArr = this.zigsCJW;
            while (i10 < bArr.length) {
                byte b10 = bArr[i10];
                int i13 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE << (b10 & 63);
                if (i13 < i11 || (b10 & ByteCompanionObject.MIN_VALUE) == -128) {
                    break;
                }
                if (i13 == i11 && (b10 & 64) == 0) {
                    bArr[i10] = (byte) (b10 | ByteCompanionObject.MIN_VALUE);
                    return i12;
                }
                int i14 = i10 << 1;
                int iJdF33N = jdF33N(i14, i11, i12);
                if (iJdF33N != -1) {
                    bArr[i10] = (byte) (bArr[i10] | 64);
                    return iJdF33N;
                }
                i10 = i14 + 1;
                i12 += i13 >> 1;
            }
            return -1;
        }

        @Override // Aa.HicDZW.XbU7b
        public void mTWLV() {
            this.i2VlO.drain(this.ca3iT, this);
        }

        @Override // Aa.HicDZW.XbU7b
        public int oyaOvpOs() {
            return super.oyaOvpOs() + (this.i2VlO.isEmpty() ? 0 : this.i2VlO.weakPeekReduce(this.ca3iT, 0, new MY3jR()));
        }

        @Override // Aa.HicDZW.XbU7b
        public boolean rJCQt16(AAnYcst aAnYcst, int i10, int i11, int i12) {
            if (!this.i2VlO.isEmpty()) {
                this.i2VlO.drain(this.ca3iT, this);
            }
            int iJdF33N = jdF33N(1, i11, 0);
            if (iJdF33N == -1) {
                return false;
            }
            retain();
            try {
                aAnYcst.k85yoboL(this.njNibPNp, this, 0, 0, iJdF33N, i10, i11, i12);
                this.xINpNt2d += i11;
                return true;
            } catch (Throwable th2) {
                f4bPf(1, i11, iJdF33N, 0);
                release();
                throw th2;
            }
        }

        @Override // Aa.HicDZW.XbU7b
        public void rtsRj(int i10, int i11) {
            this.i2VlO.offer((i10 / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) | (Integer.numberOfTrailingZeros(i11 / p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) << bBHqyf));
            release();
        }

        public String toString() {
            int iCapacity = this.njNibPNp.capacity();
            return "BuddyChunk[capacity: " + iCapacity + ", remaining: " + (iCapacity - this.xINpNt2d) + ", free list: " + this.i2VlO.size() + ']';
        }

        @Override // Aa.HicDZW.XbU7b
        public boolean uTIfLNK0() {
            return !this.i2VlO.isEmpty();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa {
        public int aXYSYCVY;
        public final int[] eszJ2B0a;

        public SFMiYa(int[] iArr) {
            this.eszJ2B0a = iArr;
            this.aXYSYCVY = iArr.length - 1;
        }

        public int aXYSYCVY() {
            int[] iArr = this.eszJ2B0a;
            int i10 = this.aXYSYCVY;
            int i11 = iArr[i10];
            this.aXYSYCVY = i10 - 1;
            return i11;
        }

        public void eLbhX59K(int i10) {
            int[] iArr = this.eszJ2B0a;
            int i11 = this.aXYSYCVY;
            iArr[i11 + 1] = i10;
            this.aXYSYCVY = i11 + 1;
        }

        public boolean eszJ2B0a() {
            return this.aXYSYCVY == -1;
        }

        public int zDWsfFRp() {
            return this.aXYSYCVY + 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F {
        public static final AtomicReferenceFieldUpdater dUI84 = AtomicReferenceFieldUpdater.newUpdater(U080F.class, XbU7b.class, "aXYSYCVY");
        public static final XbU7b oZ7qYn = new XbU7b();
        public static final MY3jR rjljd6i = MY3jR.zPJpxWz();
        public volatile XbU7b aXYSYCVY;
        public final VI3TfJlk eLbhX59K;
        public XbU7b eszJ2B0a;
        public final StampedLock ivfTYNl;
        public final MY3jR osx7Pl0E;
        public final InterfaceC0000HicDZW zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends p269io.netty.util.AXWzg4r {
            public MY3jR() {
            }

            public static MY3jR rjljd6i(int i10) {
                return new MY3jR(i10);
            }

            public static MY3jR zPJpxWz() {
                return new MY3jR();
            }

            @Override // p269io.netty.util.AXWzg4r
            /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
            public AAnYcst dUI84(io.netty.util.AXWzg4r.XbU7b xbU7b) {
                return new AAnYcst((io.netty.util.AXWzg4r.N1vNRFSd) xbU7b);
            }

            public MY3jR(int i10) {
                super(i10);
            }
        }

        public U080F(VI3TfJlk vI3TfJlk, boolean z10, InterfaceC0000HicDZW interfaceC0000HicDZW) {
            this.eLbhX59K = vI3TfJlk;
            this.zDWsfFRp = interfaceC0000HicDZW;
            if (z10) {
                this.ivfTYNl = new StampedLock();
                this.osx7Pl0E = MY3jR.rjljd6i(HicDZW.q1ORKN);
            } else {
                this.ivfTYNl = null;
                this.osx7Pl0E = null;
            }
        }

        public boolean dUI84(XbU7b xbU7b) {
            return this.eLbhX59K.rjljd6i(xbU7b);
        }

        public final boolean eLbhX59K(int i10, int i11, AAnYcst aAnYcst, boolean z10) throws Throwable {
            boolean zRJCQt16;
            int iEszJ2B0a = this.zDWsfFRp.eszJ2B0a(i10, i11, z10);
            XbU7b xbU7b = this.eszJ2B0a;
            if (xbU7b != null) {
                boolean zRJCQt17 = xbU7b.rJCQt16(aAnYcst, i10, iEszJ2B0a, i11);
                int iOyaOvpOs = xbU7b.oyaOvpOs();
                if (!zRJCQt17 && iOyaOvpOs > 0) {
                    this.eszJ2B0a = null;
                    rjljd6i(xbU7b);
                } else if (iOyaOvpOs == 0) {
                    this.eszJ2B0a = null;
                    xbU7b.jAM6dcNA();
                }
                if (zRJCQt17) {
                    return true;
                }
            }
            XbU7b xbU7b2 = (XbU7b) dUI84.getAndSet(this, null);
            if (xbU7b2 != null) {
                if (xbU7b2 == oZ7qYn) {
                    oZ7qYn();
                    return false;
                }
                int iOyaOvpOs2 = xbU7b2.oyaOvpOs();
                if (iOyaOvpOs2 > iEszJ2B0a && xbU7b2.rJCQt16(aAnYcst, i10, iEszJ2B0a, i11)) {
                    this.eszJ2B0a = xbU7b2;
                    return true;
                }
                if (iOyaOvpOs2 >= i10) {
                    try {
                        return xbU7b2.rJCQt16(aAnYcst, i10, iOyaOvpOs2, i11);
                    } finally {
                        xbU7b2.jAM6dcNA();
                    }
                }
                xbU7b2.jAM6dcNA();
            }
            XbU7b xbU7bZPJpxWz = this.eLbhX59K.zPJpxWz(i10);
            if (xbU7bZPJpxWz == null) {
                xbU7bZPJpxWz = this.zDWsfFRp.aXYSYCVY(i10, this);
            } else {
                xbU7bZPJpxWz.ivfTYNl(this);
                int iOyaOvpOs3 = xbU7bZPJpxWz.oyaOvpOs();
                if (iOyaOvpOs3 == 0 || iOyaOvpOs3 < i10) {
                    if (iOyaOvpOs3 < 256) {
                        xbU7bZPJpxWz.jAM6dcNA();
                    } else {
                        rjljd6i(xbU7bZPJpxWz);
                    }
                    xbU7bZPJpxWz = this.zDWsfFRp.aXYSYCVY(i10, this);
                }
            }
            this.eszJ2B0a = xbU7bZPJpxWz;
            try {
                int iOyaOvpOs4 = xbU7bZPJpxWz.oyaOvpOs();
                if (iOyaOvpOs4 > iEszJ2B0a) {
                    zRJCQt16 = xbU7bZPJpxWz.rJCQt16(aAnYcst, i10, iEszJ2B0a, i11);
                    xbU7bZPJpxWz = null;
                } else {
                    zRJCQt16 = xbU7bZPJpxWz.rJCQt16(aAnYcst, i10, iOyaOvpOs4, i11);
                }
                return zRJCQt16;
            } finally {
                if (xbU7bZPJpxWz != null) {
                    xbU7bZPJpxWz.jAM6dcNA();
                    this.eszJ2B0a = null;
                }
            }
        }

        public void ivfTYNl() {
            oZ7qYn();
            StampedLock stampedLock = this.ivfTYNl;
            long jWriteLock = stampedLock != null ? stampedLock.writeLock() : 0L;
            try {
                XbU7b xbU7b = this.eszJ2B0a;
                if (xbU7b != null) {
                    xbU7b.jAM6dcNA();
                    this.eszJ2B0a = null;
                }
            } finally {
                StampedLock stampedLock2 = this.ivfTYNl;
                if (stampedLock2 != null) {
                    stampedLock2.unlockWrite(jWriteLock);
                }
            }
        }

        public final void oZ7qYn() {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = dUI84;
            XbU7b xbU7b = oZ7qYn;
            XbU7b xbU7b2 = (XbU7b) atomicReferenceFieldUpdater.getAndSet(this, xbU7b);
            if (xbU7b2 == null || xbU7b2 == xbU7b) {
                return;
            }
            xbU7b2.jAM6dcNA();
        }

        public AAnYcst osx7Pl0E() {
            MY3jR mY3jR = this.osx7Pl0E;
            if (mY3jR == null) {
                mY3jR = rjljd6i;
            }
            AAnYcst aAnYcst = (AAnYcst) mY3jR.osx7Pl0E();
            aAnYcst.rxiMtKDl();
            aAnYcst.aB0u11();
            return aAnYcst;
        }

        public final void rjljd6i(XbU7b xbU7b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = dUI84;
            if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, null, xbU7b)) {
                return;
            }
            XbU7b xbU7b2 = (XbU7b) atomicReferenceFieldUpdater.get(this);
            if (xbU7b2 == null || xbU7b2 == oZ7qYn || xbU7b.oyaOvpOs() <= xbU7b2.oyaOvpOs() || !androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, xbU7b2, xbU7b)) {
                xbU7b.jAM6dcNA();
            } else {
                xbU7b2.jAM6dcNA();
            }
        }

        public final boolean zDWsfFRp(int i10, int i11, AAnYcst aAnYcst) {
            XbU7b xbU7b = null;
            XbU7b xbU7bZPJpxWz = (XbU7b) dUI84.getAndSet(this, null);
            boolean z10 = false;
            if (xbU7bZPJpxWz == oZ7qYn) {
                oZ7qYn();
                return false;
            }
            if (xbU7bZPJpxWz == null) {
                xbU7bZPJpxWz = this.eLbhX59K.zPJpxWz(i10);
                if (xbU7bZPJpxWz == null) {
                    return false;
                }
                xbU7bZPJpxWz.ivfTYNl(this);
            }
            int iOyaOvpOs = xbU7bZPJpxWz.oyaOvpOs();
            int iEszJ2B0a = this.zDWsfFRp.eszJ2B0a(i10, i11, true);
            if (iOyaOvpOs >= i10 && xbU7bZPJpxWz.rJCQt16(aAnYcst, i10, Math.min(iOyaOvpOs, iEszJ2B0a), i11)) {
                iOyaOvpOs = xbU7bZPJpxWz.oyaOvpOs();
                z10 = true;
            }
            if (iOyaOvpOs >= 256) {
                try {
                    rjljd6i(xbU7bZPJpxWz);
                } catch (Throwable th2) {
                    xbU7bZPJpxWz.jAM6dcNA();
                    throw th2;
                }
            } else {
                xbU7b = xbU7bZPJpxWz;
            }
            if (xbU7b != null) {
                xbU7b.jAM6dcNA();
            }
            return z10;
        }

        public boolean zPJpxWz(int i10, int i11, AAnYcst aAnYcst, boolean z10) {
            StampedLock stampedLock = this.ivfTYNl;
            if (stampedLock == null) {
                return eLbhX59K(i10, i11, aAnYcst, z10);
            }
            long jTryWriteLock = stampedLock.tryWriteLock();
            if (jTryWriteLock == 0) {
                return zDWsfFRp(i10, i11, aAnYcst);
            }
            try {
                return eLbhX59K(i10, i11, aAnYcst, z10);
            } finally {
                this.ivfTYNl.unlockWrite(jTryWriteLock);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk {
        public final W7Cnq5 aXYSYCVY;
        public Thread dUI84;
        public final JQAVH eLbhX59K;
        public final HicDZW eszJ2B0a;
        public final StampedLock ivfTYNl;
        public volatile U080F[] oZ7qYn;
        public final U080F osx7Pl0E;
        public volatile boolean rjljd6i;
        public final GU39Hcg zDWsfFRp;

        public VI3TfJlk(HicDZW hicDZW, W7Cnq5 w7Cnq5, JQAVH jqavh, boolean z10) {
            this.eszJ2B0a = hicDZW;
            this.aXYSYCVY = w7Cnq5;
            this.eLbhX59K = jqavh;
            this.zDWsfFRp = jqavh.eszJ2B0a(z10);
            if (z10) {
                this.dUI84 = Thread.currentThread();
                this.ivfTYNl = null;
                this.osx7Pl0E = new U080F(this, false, jqavh.aXYSYCVY(this));
            } else {
                this.dUI84 = null;
                this.ivfTYNl = new StampedLock();
                this.osx7Pl0E = null;
                this.oZ7qYn = new U080F[]{new U080F(this, true, jqavh.aXYSYCVY(this))};
            }
        }

        public final void dUI84() {
            this.rjljd6i = true;
            Thread thread = this.dUI84;
            U080F u080f = this.osx7Pl0E;
            if (u080f != null) {
                this.dUI84 = null;
                u080f.ivfTYNl();
            } else {
                long jWriteLock = this.ivfTYNl.writeLock();
                try {
                    for (U080F u080f2 : this.oZ7qYn) {
                        u080f2.ivfTYNl();
                    }
                    this.ivfTYNl.unlockWrite(jWriteLock);
                } catch (Throwable th2) {
                    this.ivfTYNl.unlockWrite(jWriteLock);
                    throw th2;
                }
            }
            oZ7qYn(thread);
        }

        public final void oZ7qYn(Thread thread) {
            while (true) {
                XbU7b xbU7bEszJ2B0a = this.zDWsfFRp.eszJ2B0a(0);
                if (xbU7bEszJ2B0a == null) {
                    return;
                }
                if (thread != null && (xbU7bEszJ2B0a instanceof O5Z56VT6)) {
                    ((O5Z56VT6) xbU7bEszJ2B0a).cOkM2 = null;
                }
                xbU7bEszJ2B0a.uYRSwDm();
            }
        }

        public AAnYcst osx7Pl0E(int i10, int i11, Thread thread, AAnYcst aAnYcst) {
            U080F[] u080fArr;
            boolean z10 = aAnYcst != null;
            U080F u080f = this.osx7Pl0E;
            if (u080f != null) {
                if (aAnYcst == null) {
                    aAnYcst = u080f.osx7Pl0E();
                }
                u080f.zPJpxWz(i10, i11, aAnYcst, z10);
                return aAnYcst;
            }
            long id2 = thread.getId();
            int i12 = 0;
            do {
                u080fArr = this.oZ7qYn;
                int length = u080fArr.length - 1;
                int i13 = (int) (((long) length) & id2);
                int length2 = u080fArr.length << 1;
                for (int i14 = 0; i14 < length2; i14++) {
                    U080F u080f2 = u080fArr[(i13 + i14) & length];
                    if (aAnYcst == null) {
                        aAnYcst = u080f2.osx7Pl0E();
                    }
                    if (u080f2.zPJpxWz(i10, i11, aAnYcst, z10)) {
                        return aAnYcst;
                    }
                }
                i12++;
                if (i12 > 3) {
                    break;
                }
            } while (qLLw0g(u080fArr.length));
            if (z10 || aAnYcst == null) {
                return null;
            }
            aAnYcst.release();
            return null;
        }

        public final boolean qLLw0g(int i10) {
            if (i10 >= HicDZW.oZ7qYn) {
                return true;
            }
            long jTryWriteLock = this.ivfTYNl.tryWriteLock();
            if (jTryWriteLock != 0) {
                try {
                    U080F[] u080fArr = this.oZ7qYn;
                    if (u080fArr.length < HicDZW.oZ7qYn && u080fArr.length <= i10 && !this.rjljd6i) {
                        int length = u080fArr.length * 2;
                        U080F[] u080fArr2 = new U080F[length];
                        for (int i11 = 0; i11 < length; i11++) {
                            u080fArr2[i11] = new U080F(this, true, this.eLbhX59K.aXYSYCVY(this));
                        }
                        this.oZ7qYn = u080fArr2;
                        this.ivfTYNl.unlockWrite(jTryWriteLock);
                        for (U080F u080f : u080fArr) {
                            u080f.ivfTYNl();
                        }
                    }
                    this.ivfTYNl.unlockWrite(jTryWriteLock);
                    return true;
                } catch (Throwable th2) {
                    this.ivfTYNl.unlockWrite(jTryWriteLock);
                    throw th2;
                }
            }
            return true;
        }

        public boolean rjljd6i(XbU7b xbU7b) {
            if (this.rjljd6i) {
                return false;
            }
            if (xbU7b.uTIfLNK0()) {
                xbU7b.mTWLV();
            }
            boolean zAXYSYCVY = this.zDWsfFRp.aXYSYCVY(xbU7b);
            if (this.rjljd6i && zAXYSYCVY) {
                oZ7qYn(this.dUI84);
            }
            return zAXYSYCVY;
        }

        public XbU7b zPJpxWz(int i10) {
            return this.zDWsfFRp.eszJ2B0a(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements GU39Hcg {
        public final Ia.W7Cnq5 eszJ2B0a;

        public /* synthetic */ VVpVRy(MY3jR mY3jR) {
            this();
        }

        @Override // Aa.HicDZW.GU39Hcg
        public boolean aXYSYCVY(XbU7b xbU7b) {
            this.eszJ2B0a.fk0tr(xbU7b.oyaOvpOs(), xbU7b);
            int size = this.eszJ2B0a.size();
            while (size > HicDZW.qLLw0g) {
                int iOsx7Pl0E = -1;
                XbU7b xbU7b2 = null;
                for (Ia.W7Cnq5.RFQ3AA8 rfq3aa8 : this.eszJ2B0a) {
                    XbU7b xbU7b3 = (XbU7b) rfq3aa8.dUI84();
                    if (xbU7b3 != null) {
                        if (xbU7b2 == null) {
                            iOsx7Pl0E = rfq3aa8.osx7Pl0E();
                        } else {
                            int iRefCnt = xbU7b3.refCnt();
                            int iRefCnt2 = xbU7b2.refCnt();
                            if (iRefCnt < iRefCnt2 || (iRefCnt == iRefCnt2 && xbU7b3.osx7Pl0E() < xbU7b2.osx7Pl0E())) {
                                iOsx7Pl0E = rfq3aa8.osx7Pl0E();
                            }
                        }
                        xbU7b2 = xbU7b3;
                    }
                }
                if (xbU7b2 == null) {
                    return true;
                }
                if (this.eszJ2B0a.egsKh(iOsx7Pl0E, xbU7b2)) {
                    xbU7b2.uYRSwDm();
                }
                size = this.eszJ2B0a.size();
            }
            return true;
        }

        @Override // Aa.HicDZW.GU39Hcg
        public XbU7b eszJ2B0a(int i10) {
            XbU7b xbU7b = null;
            if (this.eszJ2B0a.isEmpty()) {
                return null;
            }
            Ia.W7Cnq5.RFQ3AA8 rfq3aa8WtGiK9b = this.eszJ2B0a.wtGiK9b(i10);
            if (rfq3aa8WtGiK9b != null) {
                XbU7b xbU7b2 = (XbU7b) rfq3aa8WtGiK9b.dUI84();
                if (xbU7b2.uTIfLNK0()) {
                    xbU7b2.mTWLV();
                }
                return xbU7b2;
            }
            int i11 = 0;
            for (Ia.W7Cnq5.RFQ3AA8 rfq3aa8 : this.eszJ2B0a) {
                if (rfq3aa8 != null) {
                    XbU7b xbU7b3 = (XbU7b) rfq3aa8.dUI84();
                    if (xbU7b3.uTIfLNK0() && this.eszJ2B0a.egsKh(rfq3aa8.osx7Pl0E(), rfq3aa8.dUI84())) {
                        xbU7b3.mTWLV();
                        int iOyaOvpOs = xbU7b3.oyaOvpOs();
                        if (iOyaOvpOs < i10 || (xbU7b != null && iOyaOvpOs <= i11)) {
                            this.eszJ2B0a.fk0tr(iOyaOvpOs, xbU7b3);
                        } else {
                            if (xbU7b != null) {
                                this.eszJ2B0a.fk0tr(i11, xbU7b);
                            }
                            i11 = iOyaOvpOs;
                            xbU7b = xbU7b3;
                        }
                    }
                }
            }
            return xbU7b;
        }

        public VVpVRy() {
            this.eszJ2B0a = new Ia.W7Cnq5(-1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        Aa.MY3jR eszJ2B0a(int i10, int i11);
    }

    public HicDZW(W7Cnq5 w7Cnq5, boolean z10) {
        this.eszJ2B0a = (W7Cnq5) p269io.netty.util.internal.VVpVRy.eLbhX59K(w7Cnq5, "chunkAllocator");
        MY3jR mY3jR = null;
        this.aXYSYCVY = new Lx1jI(mY3jR);
        this.zDWsfFRp = new VI3TfJlk(this, w7Cnq5, new N1vNRFSd(mY3jR), false);
        this.ivfTYNl = (osx7Pl0E && dUI84) ? null : new MY3jR(z10);
    }

    public static int mTWLV(int i10) {
        int iRJCQt16 = rJCQt16(i10);
        byte[] bArr = yxejkub;
        return iRJCQt16 < bArr.length ? bArr[iRJCQt16] : uYRSwDm;
    }

    public static Queue q1ORKN() {
        return p269io.netty.util.internal.U080F.ajI4U(qLLw0g);
    }

    public static VI3TfJlk[] qLLw0g(HicDZW hicDZW, boolean z10) {
        VI3TfJlk[] vI3TfJlkArr = new VI3TfJlk[uTIfLNK0.length];
        int i10 = 0;
        while (true) {
            int[] iArr = uTIfLNK0;
            if (i10 >= iArr.length) {
                return vI3TfJlkArr;
            }
            vI3TfJlkArr[i10] = new VI3TfJlk(hicDZW, hicDZW.eszJ2B0a, new NUIvmoc(iArr[i10], null), z10);
            i10++;
        }
    }

    public static int rJCQt16(int i10) {
        return (i10 + 31) >> 5;
    }

    @Override // Aa.GU39Hcg.AAnYcst
    public Aa.Bv3FS eszJ2B0a(int i10, int i11) {
        return rjljd6i(i10, i11, Thread.currentThread(), null);
    }

    public void finalize() {
        try {
            super.finalize();
        } finally {
            uTIfLNK0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    public final AAnYcst rjljd6i(int i10, int i11, Thread thread, AAnYcst aAnYcst) {
        AAnYcst aAnYcstOsx7Pl0E;
        VI3TfJlk[] vI3TfJlkArr;
        if (i10 <= zPJpxWz) {
            int iMTWLV = mTWLV(i10);
            if (!Ia.O5Z56VT6.zDWsfFRp(Thread.currentThread()) || osx7Pl0E || (vI3TfJlkArr = (VI3TfJlk[]) this.ivfTYNl.aXYSYCVY()) == null) {
                vI3TfJlkArr = this.eLbhX59K;
            }
            if (iMTWLV < vI3TfJlkArr.length) {
                aAnYcstOsx7Pl0E = vI3TfJlkArr[iMTWLV].osx7Pl0E(i10, i11, thread, aAnYcst);
            } else if (osx7Pl0E) {
                aAnYcstOsx7Pl0E = null;
            } else {
                aAnYcstOsx7Pl0E = this.zDWsfFRp.osx7Pl0E(i10, i11, thread, aAnYcst);
            }
        } else {
            aAnYcstOsx7Pl0E = null;
        }
        return aAnYcstOsx7Pl0E == null ? zPJpxWz(i10, i11, thread, aAnYcst) : aAnYcstOsx7Pl0E;
    }

    public final void uTIfLNK0() {
        this.zDWsfFRp.dUI84();
    }

    public final U080F uYRSwDm(Thread thread) {
        U080F[] u080fArr = this.zDWsfFRp.oZ7qYn;
        return u080fArr[((int) thread.getId()) & (u080fArr.length - 1)];
    }

    public void yxejkub(int i10, int i11, AAnYcst aAnYcst) {
        rjljd6i(i10, i11, Thread.currentThread(), aAnYcst);
    }

    public final AAnYcst zPJpxWz(int i10, int i11, Thread thread, AAnYcst aAnYcst) {
        U080F u080fUYRSwDm;
        if (aAnYcst != null) {
            XbU7b xbU7b = aAnYcst.ytgMq;
            if (xbU7b == null || xbU7b == U080F.oZ7qYn || (u080fUYRSwDm = xbU7b.oZ7qYn()) == null) {
                u080fUYRSwDm = uYRSwDm(thread);
            }
        } else {
            u080fUYRSwDm = uYRSwDm(thread);
            aAnYcst = u080fUYRSwDm.osx7Pl0E();
        }
        XbU7b xbU7b2 = new XbU7b(this.eszJ2B0a.eszJ2B0a(i10, i11), u080fUYRSwDm);
        this.aXYSYCVY.eszJ2B0a(xbU7b2);
        try {
            xbU7b2.rJCQt16(aAnYcst, i10, i10, i11);
            return aAnYcst;
        } finally {
            xbU7b2.release();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI {
        public final LongAdder eszJ2B0a;

        public Lx1jI() {
            this.eszJ2B0a = new LongAdder();
        }

        public void aXYSYCVY(XbU7b xbU7b) {
            this.eszJ2B0a.add(-xbU7b.osx7Pl0E());
        }

        public void eszJ2B0a(XbU7b xbU7b) {
            this.eszJ2B0a.add(xbU7b.osx7Pl0E());
        }

        public /* synthetic */ Lx1jI(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements JQAVH {
        public final AtomicInteger eszJ2B0a;

        public N1vNRFSd() {
            this.eszJ2B0a = new AtomicInteger();
        }

        @Override // Aa.HicDZW.JQAVH
        public InterfaceC0000HicDZW aXYSYCVY(VI3TfJlk vI3TfJlk) {
            return new LNd998w(vI3TfJlk, this.eszJ2B0a);
        }

        @Override // Aa.HicDZW.JQAVH
        public GU39Hcg eszJ2B0a(boolean z10) {
            return new VVpVRy(null);
        }

        public /* synthetic */ N1vNRFSd(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b implements p269io.netty.util.JmXmcSi {
        public volatile int fdmP9GD;
        public final HicDZW gmzPK;
        public final Aa.MY3jR njNibPNp;
        public U080F vo5p9AUA;
        public int xINpNt2d;
        public final int zYD7SXW6;
        public static final long vskcqLTQ = p269io.netty.util.internal.JmXmcSi.eszJ2B0a(XbU7b.class, "refCnt");
        public static final AtomicIntegerFieldUpdater pz7TsV = AtomicIntegerFieldUpdater.newUpdater(XbU7b.class, "fdmP9GD");
        public static final p269io.netty.util.internal.JmXmcSi dNE3s = new MY3jR();

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR extends p269io.netty.util.internal.JmXmcSi {
            @Override // p269io.netty.util.internal.JmXmcSi
            public long jAM6dcNA() {
                if (p269io.netty.util.internal.U080F.sVizei()) {
                    return XbU7b.vskcqLTQ;
                }
                return -1L;
            }

            @Override // p269io.netty.util.internal.JmXmcSi
            public AtomicIntegerFieldUpdater rtsRj() {
                return XbU7b.pz7TsV;
            }
        }

        public XbU7b() {
            this.njNibPNp = null;
            this.vo5p9AUA = null;
            this.gmzPK = null;
            this.zYD7SXW6 = 0;
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: bsO5Vo, reason: merged with bridge method [inline-methods] */
        public XbU7b retain(int i10) {
            return (XbU7b) dNE3s.q1ORKN(this, i10);
        }

        public void ivfTYNl(U080F u080f) {
            this.vo5p9AUA = u080f;
        }

        public void jAM6dcNA() {
            U080F u080f = this.vo5p9AUA;
            zPJpxWz();
            if (u080f.dUI84(this)) {
                return;
            }
            uYRSwDm();
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
        public XbU7b retain() {
            return (XbU7b) dNE3s.qLLw0g(this);
        }

        public U080F oZ7qYn() {
            return this.vo5p9AUA;
        }

        public int osx7Pl0E() {
            return this.zYD7SXW6;
        }

        public int oyaOvpOs() {
            return this.zYD7SXW6 - this.xINpNt2d;
        }

        public boolean rJCQt16(AAnYcst aAnYcst, int i10, int i11, int i12) throws Throwable {
            XbU7b xbU7b;
            int i13 = this.xINpNt2d;
            this.xINpNt2d = i13 + i11;
            retain();
            try {
                xbU7b = this;
                try {
                    aAnYcst.k85yoboL(this.njNibPNp, xbU7b, 0, 0, i13, i10, i11, i12);
                    return true;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    xbU7b.xINpNt2d = i13;
                    release();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                xbU7b = this;
            }
        }

        @Override // p269io.netty.util.JmXmcSi
        public int refCnt() {
            return dNE3s.dUI84(this);
        }

        @Override // p269io.netty.util.JmXmcSi
        public boolean release() {
            if (!dNE3s.oZ7qYn(this)) {
                return false;
            }
            rjljd6i();
            return true;
        }

        public void rjljd6i() {
            this.gmzPK.aXYSYCVY.aXYSYCVY(this);
            this.njNibPNp.release();
        }

        public void rtsRj(int i10, int i11) {
            release();
        }

        public boolean uTIfLNK0() {
            return false;
        }

        public void uYRSwDm() {
            release();
        }

        public void zPJpxWz() {
            if (this.vo5p9AUA != null) {
                this.vo5p9AUA = null;
            }
        }

        @Override // p269io.netty.util.JmXmcSi
        public boolean release(int i10) {
            if (!dNE3s.rjljd6i(this, i10)) {
                return false;
            }
            rjljd6i();
            return true;
        }

        public XbU7b(Aa.MY3jR mY3jR, U080F u080f) {
            this.njNibPNp = mY3jR;
            this.zYD7SXW6 = mY3jR.capacity();
            dNE3s.yxejkub(this);
            ivfTYNl(u080f);
            this.gmzPK = u080f.eLbhX59K.eszJ2B0a;
        }

        public void mTWLV() {
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
        public XbU7b touch() {
            return this;
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
        public XbU7b touch(Object obj) {
            return this;
        }
    }

    static {
        int i10 = 0;
        boolean z10 = Runtime.getRuntime().maxMemory() <= 536870912;
        osx7Pl0E = z10;
        dUI84 = p269io.netty.util.internal.LksRT6.zDWsfFRp("io.netty.allocator.disableThreadLocalMagazinesOnLowMemory", true);
        oZ7qYn = z10 ? 1 : p269io.netty.util.O5Z56VT6.eszJ2B0a() * 2;
        int i11 = z10 ? 2097152 : 8388608;
        rjljd6i = i11;
        zPJpxWz = i11 / 8;
        qLLw0g = Math.max(2, p269io.netty.util.internal.LksRT6.ivfTYNl(zkhTrzmEWKTQ.qWLLhJJMWkqSc, p269io.netty.util.O5Z56VT6.eszJ2B0a() * 2));
        int iIvfTYNl = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.allocator.magazineBufferQueueCapacity", RedirectTrail.MAX_SERIALIZED_LEN);
        q1ORKN = iIvfTYNl;
        int[] iArr = {32, 64, 128, 256, ConstantsKt.MINIMUM_BLOCK_SIZE, 640, RedirectTrail.MAX_SERIALIZED_LEN, 1152, EmiUtil.EMI_PLAN_REQUEST_CODE, 2304, 4096, 4352, 8192, 8704, p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE, 16896};
        uTIfLNK0 = iArr;
        int length = iArr.length;
        uYRSwDm = length;
        yxejkub = new byte[(iArr[length - 1] / 32) + 1];
        if (iIvfTYNl >= 2) {
            int i12 = 0;
            while (i10 < uYRSwDm) {
                int iRJCQt16 = rJCQt16(uTIfLNK0[i10]);
                Arrays.fill(yxejkub, i12 + 1, iRJCQt16 + 1, (byte) i10);
                i10++;
                i12 = iRJCQt16;
            }
            return;
        }
        throw new IllegalArgumentException("MAGAZINE_BUFFER_QUEUE_CAPACITY: " + iIvfTYNl + " (expected: >= 2)");
    }
}
