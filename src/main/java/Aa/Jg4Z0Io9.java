package Aa;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Jg4Z0Io9 {
    public static final boolean oyaOvpOs = p269io.netty.util.internal.U080F.sVizei();
    public final IMpOqqn[] aXYSYCVY;
    public final H8UuVVi dUI84;
    public final H8UuVVi eLbhX59K;
    public final ItX6BnZf eszJ2B0a;
    public final H8UuVVi ivfTYNl;
    public final H8UuVVi oZ7qYn;
    public final H8UuVVi osx7Pl0E;
    public final List rjljd6i;
    public final UvR31Td rtsRj;
    public long uYRSwDm;
    public long yxejkub;
    public final H8UuVVi zDWsfFRp;
    public long zPJpxWz;
    public final p269io.netty.util.internal.HicDZW qLLw0g = p269io.netty.util.internal.U080F.iQPti();
    public final p269io.netty.util.internal.HicDZW q1ORKN = p269io.netty.util.internal.U080F.iQPti();
    public final p269io.netty.util.internal.HicDZW uTIfLNK0 = p269io.netty.util.internal.U080F.iQPti();
    public final p269io.netty.util.internal.HicDZW mTWLV = p269io.netty.util.internal.U080F.iQPti();
    public final AtomicInteger rJCQt16 = new AtomicInteger();
    public final ReentrantLock jAM6dcNA = new ReentrantLock();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Jg4Z0Io9 {
        public AAnYcst(ItX6BnZf itX6BnZf, UvR31Td uvR31Td) {
            super(itX6BnZf, uvR31Td);
        }

        public static ByteBuffer eTQUrp(int i10) {
            return p269io.netty.util.internal.U080F.pwNLHN6() ? p269io.netty.util.internal.U080F.zPJpxWz(i10) : ByteBuffer.allocateDirect(i10);
        }

        @Override // Aa.Jg4Z0Io9
        public void dUI84(XR9Xco xR9Xco) {
            if (p269io.netty.util.internal.U080F.pwNLHN6()) {
                p269io.netty.util.internal.U080F.eImdmIyv((ByteBuffer) xR9Xco.aXYSYCVY);
            } else {
                p269io.netty.util.internal.U080F.c1pvtY((ByteBuffer) xR9Xco.aXYSYCVY);
            }
        }

        @Override // Aa.Jg4Z0Io9
        public AliKj1I mTWLV(int i10) {
            return Jg4Z0Io9.oyaOvpOs ? RNKsLmd.kuaYnerb(i10) : ZKBAd.xtDvlagA(i10);
        }

        @Override // Aa.Jg4Z0Io9
        /* JADX INFO: renamed from: nyeBEo, reason: merged with bridge method [inline-methods] */
        public void yxejkub(ByteBuffer byteBuffer, int i10, AliKj1I aliKj1I, int i11) {
            if (i11 == 0) {
                return;
            }
            if (Jg4Z0Io9.oyaOvpOs) {
                p269io.netty.util.internal.U080F.uYRSwDm(p269io.netty.util.internal.U080F.rtsRj(byteBuffer) + ((long) i10), p269io.netty.util.internal.U080F.rtsRj((ByteBuffer) aliKj1I.ytgMq) + ((long) aliKj1I.lw3QOa), i11);
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            ByteBuffer byteBufferWzitIAJ8 = aliKj1I.wzitIAJ8();
            byteBufferDuplicate.position(i10).limit(i10 + i11);
            byteBufferWzitIAJ8.position(aliKj1I.lw3QOa);
            byteBufferWzitIAJ8.put(byteBufferDuplicate);
        }

        @Override // Aa.Jg4Z0Io9
        public XR9Xco oyaOvpOs(int i10) {
            int i11 = this.rtsRj.zDWsfFRp;
            if (i11 == 0) {
                ByteBuffer byteBufferETQUrp = eTQUrp(i10);
                return new XR9Xco(this, byteBufferETQUrp, byteBufferETQUrp, i10);
            }
            ByteBuffer byteBufferETQUrp2 = eTQUrp(i11 + i10);
            return new XR9Xco(this, byteBufferETQUrp2, p269io.netty.util.internal.U080F.rjljd6i(byteBufferETQUrp2, this.rtsRj.zDWsfFRp), i10);
        }

        @Override // Aa.Jg4Z0Io9
        public XR9Xco rJCQt16(int i10, int i11, int i12, int i13) {
            int i14 = this.rtsRj.zDWsfFRp;
            if (i14 == 0) {
                ByteBuffer byteBufferETQUrp = eTQUrp(i13);
                return new XR9Xco(this, byteBufferETQUrp, byteBufferETQUrp, i10, i12, i13, i11);
            }
            ByteBuffer byteBufferETQUrp2 = eTQUrp(i14 + i13);
            return new XR9Xco(this, byteBufferETQUrp2, p269io.netty.util.internal.U080F.rjljd6i(byteBufferETQUrp2, this.rtsRj.zDWsfFRp), i10, i12, i13, i11);
        }

        @Override // Aa.Jg4Z0Io9
        public boolean uTIfLNK0() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        Small,
        Normal
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[LNd998w.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[LNd998w.Normal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[LNd998w.Small.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Jg4Z0Io9 {
        public final AtomicReference n84TFkA9;

        public RFQ3AA8(ItX6BnZf itX6BnZf, UvR31Td uvR31Td) {
            super(itX6BnZf, uvR31Td);
            this.n84TFkA9 = new AtomicReference();
        }

        public static byte[] nyeBEo(int i10) {
            return p269io.netty.util.internal.U080F.qLLw0g(i10);
        }

        @Override // Aa.Jg4Z0Io9
        public void dUI84(XR9Xco xR9Xco) {
            if (xR9Xco.zDWsfFRp || this.n84TFkA9.get() != null) {
                return;
            }
            this.n84TFkA9.set(xR9Xco);
        }

        @Override // Aa.Jg4Z0Io9
        /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
        public void yxejkub(byte[] bArr, int i10, AliKj1I aliKj1I, int i11) {
            if (i11 == 0) {
                return;
            }
            System.arraycopy(bArr, i10, aliKj1I.ytgMq, aliKj1I.lw3QOa, i11);
        }

        @Override // Aa.Jg4Z0Io9
        public AliKj1I mTWLV(int i10) {
            return Jg4Z0Io9.oyaOvpOs ? I1KGSb0S.kuaYnerb(i10) : Qq2TyU2J.fJF5ikJ(i10);
        }

        @Override // Aa.Jg4Z0Io9
        public XR9Xco oyaOvpOs(int i10) {
            return new XR9Xco(this, null, nyeBEo(i10), i10);
        }

        @Override // Aa.Jg4Z0Io9
        public XR9Xco rJCQt16(int i10, int i11, int i12, int i13) {
            XR9Xco xR9Xco = (XR9Xco) this.n84TFkA9.getAndSet(null);
            return xR9Xco != null ? xR9Xco : new XR9Xco(this, null, nyeBEo(i13), i10, i12, i13, i11);
        }

        @Override // Aa.Jg4Z0Io9
        public boolean uTIfLNK0() {
            return false;
        }
    }

    public Jg4Z0Io9(ItX6BnZf itX6BnZf, UvR31Td uvR31Td) {
        this.eszJ2B0a = itX6BnZf;
        this.rtsRj = uvR31Td;
        this.aXYSYCVY = jAM6dcNA(uvR31Td.osx7Pl0E);
        int i10 = 0;
        while (true) {
            IMpOqqn[] iMpOqqnArr = this.aXYSYCVY;
            if (i10 >= iMpOqqnArr.length) {
                H8UuVVi h8UuVVi = new H8UuVVi(this, null, 100, IntCompanionObject.MAX_VALUE, uvR31Td.eLbhX59K);
                this.oZ7qYn = h8UuVVi;
                H8UuVVi h8UuVVi2 = new H8UuVVi(this, h8UuVVi, 75, 100, uvR31Td.eLbhX59K);
                this.dUI84 = h8UuVVi2;
                H8UuVVi h8UuVVi3 = new H8UuVVi(this, h8UuVVi, 50, 100, uvR31Td.eLbhX59K);
                this.eLbhX59K = h8UuVVi3;
                H8UuVVi h8UuVVi4 = new H8UuVVi(this, h8UuVVi3, 25, 75, uvR31Td.eLbhX59K);
                this.zDWsfFRp = h8UuVVi4;
                H8UuVVi h8UuVVi5 = new H8UuVVi(this, h8UuVVi4, 1, 50, uvR31Td.eLbhX59K);
                this.ivfTYNl = h8UuVVi5;
                H8UuVVi h8UuVVi6 = new H8UuVVi(this, h8UuVVi5, Integer.MIN_VALUE, 25, uvR31Td.eLbhX59K);
                this.osx7Pl0E = h8UuVVi6;
                h8UuVVi.sMxPLer(h8UuVVi2);
                h8UuVVi2.sMxPLer(h8UuVVi3);
                h8UuVVi3.sMxPLer(h8UuVVi4);
                h8UuVVi4.sMxPLer(h8UuVVi5);
                h8UuVVi5.sMxPLer(null);
                h8UuVVi6.sMxPLer(h8UuVVi6);
                ArrayList arrayList = new ArrayList(6);
                arrayList.add(h8UuVVi6);
                arrayList.add(h8UuVVi5);
                arrayList.add(h8UuVVi4);
                arrayList.add(h8UuVVi3);
                arrayList.add(h8UuVVi2);
                arrayList.add(h8UuVVi);
                this.rjljd6i = Collections.unmodifiableList(arrayList);
                return;
            }
            iMpOqqnArr[i10] = rtsRj(i10);
            i10++;
        }
    }

    public static void osx7Pl0E(StringBuilder sb2, IMpOqqn[] iMpOqqnArr) {
        for (int i10 = 0; i10 < iMpOqqnArr.length; i10++) {
            IMpOqqn iMpOqqn = iMpOqqnArr[i10];
            IMpOqqn iMpOqqn2 = iMpOqqn.qLLw0g;
            if (iMpOqqn2 != iMpOqqn && iMpOqqn2 != null) {
                sb2.append(p269io.netty.util.internal.H8UuVVi.eszJ2B0a);
                sb2.append(i10);
                sb2.append(": ");
                IMpOqqn iMpOqqn3 = iMpOqqn.qLLw0g;
                while (iMpOqqn3 != null) {
                    sb2.append(iMpOqqn3);
                    iMpOqqn3 = iMpOqqn3.qLLw0g;
                    if (iMpOqqn3 == iMpOqqn) {
                        break;
                    }
                }
            }
        }
    }

    public static void rjljd6i(IMpOqqn[] iMpOqqnArr) {
        for (IMpOqqn iMpOqqn : iMpOqqnArr) {
            iMpOqqn.eLbhX59K();
        }
    }

    public static LNd998w sMxPLer(long j10) {
        return XR9Xco.rtsRj(j10) ? LNd998w.Small : LNd998w.Normal;
    }

    public AliKj1I aXYSYCVY(PGzD6265 pGzD6265, int i10, int i11) {
        AliKj1I aliKj1IMTWLV = mTWLV(i11);
        eLbhX59K(pGzD6265, aliKj1IMTWLV, i10);
        return aliKj1IMTWLV;
    }

    public void bsO5Vo(AliKj1I aliKj1I, int i10) {
        synchronized (aliKj1I) {
            try {
                int i11 = aliKj1I.qLTwSRg;
                if (i11 == i10) {
                    return;
                }
                XR9Xco xR9Xco = aliKj1I.cOkM2;
                ByteBuffer byteBuffer = aliKj1I.gzG2nSGx;
                long j10 = aliKj1I.sRtu3PUY;
                Object obj = aliKj1I.ytgMq;
                int i12 = aliKj1I.lw3QOa;
                int i13 = aliKj1I.kEFka3;
                PGzD6265 pGzD6265 = aliKj1I.nhkrxQ;
                eLbhX59K(this.eszJ2B0a.oyaOvpOs(), aliKj1I, i10);
                if (i10 > i11) {
                    i10 = i11;
                } else {
                    aliKj1I.bJd1xA(i10);
                }
                yxejkub(obj, i12, aliKj1I, i10);
                zPJpxWz(xR9Xco, byteBuffer, j10, i13, pGzD6265);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c1pvtY(PGzD6265 pGzD6265, AliKj1I aliKj1I, int i10, int i11) {
        if (pGzD6265.eLbhX59K(this, aliKj1I, i10, i11)) {
            return;
        }
        uYRSwDm();
        try {
            ivfTYNl(aliKj1I, i10, i11, pGzD6265);
            this.zPJpxWz++;
        } finally {
            mK94T();
        }
    }

    public abstract void dUI84(XR9Xco xR9Xco);

    public final void eImdmIyv(PGzD6265 pGzD6265, AliKj1I aliKj1I, int i10, int i11) {
        PGzD6265 pGzD6266;
        AliKj1I aliKj1I2;
        int i12;
        if (pGzD6265.zDWsfFRp(this, aliKj1I, i10, i11)) {
            return;
        }
        IMpOqqn iMpOqqn = this.aXYSYCVY[i11];
        iMpOqqn.oZ7qYn();
        try {
            IMpOqqn iMpOqqn2 = iMpOqqn.qLLw0g;
            boolean z10 = iMpOqqn2 == iMpOqqn;
            if (z10) {
                pGzD6266 = pGzD6265;
                aliKj1I2 = aliKj1I;
                i12 = i10;
            } else {
                pGzD6266 = pGzD6265;
                aliKj1I2 = aliKj1I;
                i12 = i10;
                iMpOqqn2.eszJ2B0a.mTWLV(aliKj1I2, null, iMpOqqn2.aXYSYCVY(), i12, pGzD6266);
            }
            iMpOqqn.q1ORKN();
            if (z10) {
                uYRSwDm();
                try {
                    ivfTYNl(aliKj1I2, i12, i11, pGzD6266);
                    mK94T();
                } catch (Throwable th2) {
                    mK94T();
                    throw th2;
                }
            }
            q1ORKN();
        } catch (Throwable th3) {
            iMpOqqn.q1ORKN();
            throw th3;
        }
    }

    public final void eLbhX59K(PGzD6265 pGzD6265, AliKj1I aliKj1I, int i10) {
        int iQ1ORKN = this.rtsRj.q1ORKN(i10);
        UvR31Td uvR31Td = this.rtsRj;
        if (iQ1ORKN <= uvR31Td.rjljd6i) {
            eImdmIyv(pGzD6265, aliKj1I, i10, iQ1ORKN);
        } else {
            if (iQ1ORKN < uvR31Td.ivfTYNl) {
                c1pvtY(pGzD6265, aliKj1I, i10, iQ1ORKN);
                return;
            }
            if (uvR31Td.zDWsfFRp > 0) {
                i10 = uvR31Td.dUI84(i10);
            }
            zDWsfFRp(aliKj1I, i10);
        }
    }

    public final void finalize() {
        try {
            super.finalize();
            rjljd6i(this.aXYSYCVY);
            oZ7qYn(this.osx7Pl0E, this.ivfTYNl, this.zDWsfFRp, this.eLbhX59K, this.dUI84, this.oZ7qYn);
        } catch (Throwable th2) {
            rjljd6i(this.aXYSYCVY);
            oZ7qYn(this.osx7Pl0E, this.ivfTYNl, this.zDWsfFRp, this.eLbhX59K, this.dUI84, this.oZ7qYn);
            throw th2;
        }
    }

    public final void ivfTYNl(AliKj1I aliKj1I, int i10, int i11, PGzD6265 pGzD6265) {
        if (this.eLbhX59K.zDWsfFRp(aliKj1I, i10, i11, pGzD6265) || this.zDWsfFRp.zDWsfFRp(aliKj1I, i10, i11, pGzD6265) || this.ivfTYNl.zDWsfFRp(aliKj1I, i10, i11, pGzD6265) || this.osx7Pl0E.zDWsfFRp(aliKj1I, i10, i11, pGzD6265) || this.dUI84.zDWsfFRp(aliKj1I, i10, i11, pGzD6265)) {
            return;
        }
        UvR31Td uvR31Td = this.rtsRj;
        XR9Xco xR9XcoRJCQt16 = rJCQt16(uvR31Td.eszJ2B0a, uvR31Td.dUI84, uvR31Td.aXYSYCVY, uvR31Td.eLbhX59K);
        xR9XcoRJCQt16.aXYSYCVY(aliKj1I, i10, i11, pGzD6265);
        this.osx7Pl0E.aXYSYCVY(xR9XcoRJCQt16);
    }

    public final IMpOqqn[] jAM6dcNA(int i10) {
        return new IMpOqqn[i10];
    }

    public void mK94T() {
        this.jAM6dcNA.unlock();
    }

    public abstract AliKj1I mTWLV(int i10);

    public long n84TFkA9() {
        long jValue = this.uTIfLNK0.value();
        uYRSwDm();
        for (int i10 = 0; i10 < this.rjljd6i.size(); i10++) {
            try {
                Iterator it2 = ((LksRT6) this.rjljd6i.get(i10)).iterator();
                while (it2.hasNext()) {
                    jValue += (long) ((RkdvoZ) it2.next()).eszJ2B0a();
                }
            } catch (Throwable th2) {
                mK94T();
                throw th2;
            }
        }
        mK94T();
        return Math.max(0L, jValue);
    }

    public final void oZ7qYn(H8UuVVi... h8UuVViArr) {
        for (H8UuVVi h8UuVVi : h8UuVViArr) {
            h8UuVVi.dUI84(this);
        }
    }

    public abstract XR9Xco oyaOvpOs(int i10);

    public final void q1ORKN() {
        this.qLLw0g.increment();
    }

    public void qLLw0g(XR9Xco xR9Xco, long j10, int i10, LNd998w lNd998w, ByteBuffer byteBuffer, boolean z10) {
        uYRSwDm();
        if (!z10) {
            try {
                int i11 = MY3jR.eszJ2B0a[lNd998w.ordinal()];
                if (i11 == 1) {
                    this.yxejkub++;
                } else {
                    if (i11 != 2) {
                        throw new Error();
                    }
                    this.uYRSwDm++;
                }
            } catch (Throwable th2) {
                mK94T();
                throw th2;
            }
        }
        boolean zQLLw0g = xR9Xco.mTWLV.qLLw0g(xR9Xco, j10, i10, byteBuffer);
        mK94T();
        if (zQLLw0g) {
            return;
        }
        dUI84(xR9Xco);
    }

    public abstract XR9Xco rJCQt16(int i10, int i11, int i12, int i13);

    public final IMpOqqn rtsRj(int i10) {
        IMpOqqn iMpOqqn = new IMpOqqn(i10);
        iMpOqqn.zPJpxWz = iMpOqqn;
        iMpOqqn.qLLw0g = iMpOqqn;
        return iMpOqqn;
    }

    public String toString() {
        uYRSwDm();
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Chunk(s) at 0~25%:");
            String str = p269io.netty.util.internal.H8UuVVi.eszJ2B0a;
            sb2.append(str);
            sb2.append(this.osx7Pl0E);
            sb2.append(str);
            sb2.append("Chunk(s) at 0~50%:");
            sb2.append(str);
            sb2.append(this.ivfTYNl);
            sb2.append(str);
            sb2.append("Chunk(s) at 25~75%:");
            sb2.append(str);
            sb2.append(this.zDWsfFRp);
            sb2.append(str);
            sb2.append("Chunk(s) at 50~100%:");
            sb2.append(str);
            sb2.append(this.eLbhX59K);
            sb2.append(str);
            sb2.append("Chunk(s) at 75~100%:");
            sb2.append(str);
            sb2.append(this.dUI84);
            sb2.append(str);
            sb2.append("Chunk(s) at 100%:");
            sb2.append(str);
            sb2.append(this.oZ7qYn);
            sb2.append(str);
            sb2.append("small subpages:");
            osx7Pl0E(sb2, this.aXYSYCVY);
            sb2.append(str);
            return sb2.toString();
        } finally {
            mK94T();
        }
    }

    public abstract boolean uTIfLNK0();

    public void uYRSwDm() {
        this.jAM6dcNA.lock();
    }

    public abstract void yxejkub(Object obj, int i10, AliKj1I aliKj1I, int i11);

    public final void zDWsfFRp(AliKj1I aliKj1I, int i10) {
        XR9Xco xR9XcoOyaOvpOs = oyaOvpOs(i10);
        this.uTIfLNK0.add(xR9XcoOyaOvpOs.eszJ2B0a());
        aliKj1I.nCkWf(xR9XcoOyaOvpOs, i10);
        this.q1ORKN.increment();
    }

    public void zPJpxWz(XR9Xco xR9Xco, ByteBuffer byteBuffer, long j10, int i10, PGzD6265 pGzD6265) {
        XR9Xco xR9Xco2;
        ByteBuffer byteBuffer2;
        long j11;
        int i11;
        xR9Xco.zPJpxWz(i10);
        if (xR9Xco.zDWsfFRp) {
            int iEszJ2B0a = xR9Xco.eszJ2B0a();
            dUI84(xR9Xco);
            this.uTIfLNK0.add(-iEszJ2B0a);
            this.mTWLV.increment();
            return;
        }
        LNd998w lNd998wSMxPLer = sMxPLer(j10);
        if (pGzD6265 != null) {
            xR9Xco2 = xR9Xco;
            if (pGzD6265.eszJ2B0a(this, xR9Xco, byteBuffer, j10, i10, lNd998wSMxPLer)) {
                return;
            }
            byteBuffer2 = byteBuffer;
            j11 = j10;
            i11 = i10;
            lNd998wSMxPLer = lNd998wSMxPLer;
        } else {
            xR9Xco2 = xR9Xco;
            byteBuffer2 = byteBuffer;
            j11 = j10;
            i11 = i10;
        }
        qLLw0g(xR9Xco2, j11, i11, lNd998wSMxPLer, byteBuffer2, false);
    }
}
