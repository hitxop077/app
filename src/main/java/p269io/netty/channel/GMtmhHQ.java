package p269io.netty.channel;

import Aa.VVpVRy;
import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GMtmhHQ implements XbU7b {
    public static final ECK8f q1ORKN = QChIE25g.aXYSYCVY;
    public static final AtomicIntegerFieldUpdater uTIfLNK0 = AtomicIntegerFieldUpdater.newUpdater(GMtmhHQ.class, "oZ7qYn");
    public static final AtomicReferenceFieldUpdater uYRSwDm = AtomicReferenceFieldUpdater.newUpdater(GMtmhHQ.class, Q5YIo.class, "zPJpxWz");
    public volatile VVpVRy aXYSYCVY;
    public volatile int dUI84;
    public volatile ZQB7k eLbhX59K;
    public final N1vNRFSd eszJ2B0a;
    public volatile int ivfTYNl;
    public volatile int oZ7qYn;
    public volatile int osx7Pl0E;
    public volatile boolean qLLw0g;
    public volatile boolean rjljd6i;
    public volatile ECK8f zDWsfFRp;
    public volatile Q5YIo zPJpxWz;

    public GMtmhHQ(N1vNRFSd n1vNRFSd) {
        this(n1vNRFSd, new RFQ3AA8());
    }

    @Override // p269io.netty.channel.XbU7b
    public int aXYSYCVY() {
        return this.zPJpxWz.aXYSYCVY();
    }

    public XbU7b bsO5Vo(int i10) {
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "connectTimeoutMillis");
        this.ivfTYNl = i10;
        return this;
    }

    public XbU7b c1pvtY(int i10) {
        this.dUI84 = p269io.netty.util.internal.VVpVRy.osx7Pl0E(i10, "maxMessagesPerWrite");
        return this;
    }

    @Override // p269io.netty.channel.XbU7b
    public boolean dUI84() {
        return this.oZ7qYn == 1;
    }

    public XbU7b eImdmIyv(ECK8f eCK8f) {
        this.zDWsfFRp = (ECK8f) p269io.netty.util.internal.VVpVRy.eLbhX59K(eCK8f, "estimator");
        return this;
    }

    @Override // p269io.netty.channel.XbU7b
    public boolean eLbhX59K(O5Z56VT6 o5z56vt6, Object obj) {
        z3luKc(o5z56vt6, obj);
        if (o5z56vt6 == O5Z56VT6.dNE3s) {
            bsO5Vo(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.i2VlO) {
            sMxPLer(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.ca3iT) {
            fk0tr(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.fdmP9GD) {
            rtsRj((VVpVRy) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.vskcqLTQ) {
            eTQUrp((ZQB7k) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.ytgMq) {
            n84TFkA9(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.lw3QOa) {
            oyaOvpOs(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.bBHqyf) {
            wtGiK9b(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.xnFvJEz) {
            jdF33N(((Integer) obj).intValue());
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.cOkM2) {
            gA0EO((Q5YIo) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.pz7TsV) {
            eImdmIyv((ECK8f) obj);
            return true;
        }
        if (o5z56vt6 == O5Z56VT6.iAc5tE) {
            mK94T(((Boolean) obj).booleanValue());
            return true;
        }
        if (o5z56vt6 != O5Z56VT6.zigsCJW) {
            return false;
        }
        c1pvtY(((Integer) obj).intValue());
        return true;
    }

    public XbU7b eTQUrp(ZQB7k zQB7k) {
        this.eLbhX59K = (ZQB7k) p269io.netty.util.internal.VVpVRy.eLbhX59K(zQB7k, "allocator");
        return this;
    }

    @Override // p269io.netty.channel.XbU7b
    public VVpVRy eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public XbU7b fk0tr(int i10) {
        p269io.netty.util.internal.VVpVRy.osx7Pl0E(i10, "writeSpinCount");
        if (i10 == Integer.MAX_VALUE) {
            i10--;
        }
        this.osx7Pl0E = i10;
        return this;
    }

    public XbU7b gA0EO(Q5YIo q5YIo) {
        this.zPJpxWz = (Q5YIo) p269io.netty.util.internal.VVpVRy.eLbhX59K(q5YIo, "writeBufferWaterMark");
        return this;
    }

    @Override // p269io.netty.channel.XbU7b
    public boolean ivfTYNl() {
        return this.rjljd6i;
    }

    public Q5YIo jAM6dcNA() {
        return this.zPJpxWz;
    }

    public XbU7b jdF33N(int i10) {
        Q5YIo q5YIo;
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "writeBufferLowWaterMark");
        do {
            q5YIo = this.zPJpxWz;
            if (i10 > q5YIo.eszJ2B0a()) {
                throw new IllegalArgumentException("writeBufferLowWaterMark cannot be greater than writeBufferHighWaterMark (" + q5YIo.eszJ2B0a() + "): " + i10);
            }
        } while (!AAnYcst.eszJ2B0a(uYRSwDm, this, q5YIo, new Q5YIo(i10, q5YIo.eszJ2B0a(), false)));
        return this;
    }

    public final XbU7b mK94T(boolean z10) {
        this.qLLw0g = z10;
        return this;
    }

    public int mTWLV() {
        return this.dUI84;
    }

    public XbU7b n84TFkA9(boolean z10) {
        boolean z11 = uTIfLNK0.getAndSet(this, z10 ? 1 : 0) == 1;
        if (z10 && !z11) {
            this.eszJ2B0a.read();
            return this;
        }
        if (!z10 && z11) {
            uYRSwDm();
        }
        return this;
    }

    public final void nyeBEo(ZQB7k zQB7k, NUIvmoc nUIvmoc) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(zQB7k, "allocator");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(nUIvmoc, "metadata");
        if (zQB7k instanceof Kuh1mAB7) {
            ((Kuh1mAB7) zQB7k).aXYSYCVY(nUIvmoc.eszJ2B0a());
        }
        eTQUrp(zQB7k);
    }

    @Override // p269io.netty.channel.XbU7b
    public int osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public XbU7b oyaOvpOs(boolean z10) {
        this.rjljd6i = z10;
        return this;
    }

    @Override // p269io.netty.channel.XbU7b
    public ECK8f q1ORKN() {
        return this.zDWsfFRp;
    }

    public final boolean rJCQt16() {
        return this.qLLw0g;
    }

    @Override // p269io.netty.channel.XbU7b
    public int rjljd6i() {
        return this.ivfTYNl;
    }

    public XbU7b rtsRj(VVpVRy vVpVRy) {
        this.aXYSYCVY = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "allocator");
        return this;
    }

    public XbU7b sMxPLer(int i10) {
        try {
            ((Kuh1mAB7) uTIfLNK0()).aXYSYCVY(i10);
            return this;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("getRecvByteBufAllocator() must return an object of type MaxMessagesRecvByteBufAllocator", e10);
        }
    }

    @Override // p269io.netty.channel.XbU7b
    public ZQB7k uTIfLNK0() {
        return this.eLbhX59K;
    }

    public XbU7b wtGiK9b(int i10) {
        Q5YIo q5YIo;
        p269io.netty.util.internal.VVpVRy.oZ7qYn(i10, "writeBufferHighWaterMark");
        do {
            q5YIo = this.zPJpxWz;
            if (i10 < q5YIo.aXYSYCVY()) {
                throw new IllegalArgumentException("writeBufferHighWaterMark cannot be less than writeBufferLowWaterMark (" + q5YIo.aXYSYCVY() + "): " + i10);
            }
        } while (!AAnYcst.eszJ2B0a(uYRSwDm, this, q5YIo, new Q5YIo(q5YIo.aXYSYCVY(), i10, false)));
        return this;
    }

    public int yxejkub() {
        try {
            return ((Kuh1mAB7) uTIfLNK0()).eLbhX59K();
        } catch (ClassCastException e10) {
            throw new IllegalStateException("getRecvByteBufAllocator() must return an object of type MaxMessagesRecvByteBufAllocator", e10);
        }
    }

    public void z3luKc(O5Z56VT6 o5z56vt6, Object obj) {
        ((O5Z56VT6) p269io.netty.util.internal.VVpVRy.eLbhX59K(o5z56vt6, "option")).oZ7qYn(obj);
    }

    @Override // p269io.netty.channel.XbU7b
    public Object zDWsfFRp(O5Z56VT6 o5z56vt6) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(o5z56vt6, "option");
        if (o5z56vt6 == O5Z56VT6.dNE3s) {
            return Integer.valueOf(rjljd6i());
        }
        if (o5z56vt6 == O5Z56VT6.i2VlO) {
            return Integer.valueOf(yxejkub());
        }
        if (o5z56vt6 == O5Z56VT6.ca3iT) {
            return Integer.valueOf(osx7Pl0E());
        }
        if (o5z56vt6 == O5Z56VT6.fdmP9GD) {
            return eszJ2B0a();
        }
        if (o5z56vt6 == O5Z56VT6.vskcqLTQ) {
            return uTIfLNK0();
        }
        if (o5z56vt6 == O5Z56VT6.ytgMq) {
            return Boolean.valueOf(dUI84());
        }
        if (o5z56vt6 == O5Z56VT6.lw3QOa) {
            return Boolean.valueOf(ivfTYNl());
        }
        if (o5z56vt6 == O5Z56VT6.bBHqyf) {
            return Integer.valueOf(zPJpxWz());
        }
        if (o5z56vt6 == O5Z56VT6.xnFvJEz) {
            return Integer.valueOf(aXYSYCVY());
        }
        if (o5z56vt6 == O5Z56VT6.cOkM2) {
            return jAM6dcNA();
        }
        if (o5z56vt6 == O5Z56VT6.pz7TsV) {
            return q1ORKN();
        }
        if (o5z56vt6 == O5Z56VT6.iAc5tE) {
            return Boolean.valueOf(rJCQt16());
        }
        if (o5z56vt6 == O5Z56VT6.zigsCJW) {
            return Integer.valueOf(mTWLV());
        }
        return null;
    }

    @Override // p269io.netty.channel.XbU7b
    public int zPJpxWz() {
        return this.zPJpxWz.eszJ2B0a();
    }

    public GMtmhHQ(N1vNRFSd n1vNRFSd, ZQB7k zQB7k) {
        this.aXYSYCVY = VVpVRy.eszJ2B0a;
        this.zDWsfFRp = q1ORKN;
        this.ivfTYNl = SDKConstants.DEFAULT_TIMEOUT;
        this.osx7Pl0E = 16;
        this.dUI84 = IntCompanionObject.MAX_VALUE;
        this.oZ7qYn = 1;
        this.rjljd6i = true;
        this.zPJpxWz = Q5YIo.eLbhX59K;
        this.qLLw0g = true;
        nyeBEo(zQB7k, n1vNRFSd.metadata());
        this.eszJ2B0a = n1vNRFSd;
    }

    public void uYRSwDm() {
    }
}
