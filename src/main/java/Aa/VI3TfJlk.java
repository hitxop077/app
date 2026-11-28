package Aa;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class VI3TfJlk extends Aa.N1vNRFSd implements Iterable {
    public final boolean cOkM2;
    public LNd998w kEFka3;
    public LNd998w[] lw3QOa;
    public boolean qLTwSRg;
    public final int sRtu3PUY;
    public final VVpVRy xnFvJEz;
    public int ytgMq;
    public static final ByteBuffer nhkrxQ = QLaNltKD.zDWsfFRp.nioBuffer();
    public static final Iterator gzG2nSGx = Collections.EMPTY_LIST.iterator();
    public static final RFQ3AA8 aunfN = new MY3jR();
    public static final RFQ3AA8 lxTJQA = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final Bv3FS aXYSYCVY;
        public Bv3FS dUI84;
        public int eLbhX59K;
        public final Bv3FS eszJ2B0a;
        public int ivfTYNl;
        public int osx7Pl0E;
        public int zDWsfFRp;

        public LNd998w(Bv3FS bv3FS, int i10, Bv3FS bv3FS2, int i11, int i12, int i13, Bv3FS bv3FS3) {
            this.eszJ2B0a = bv3FS;
            this.eLbhX59K = i10 - i12;
            this.aXYSYCVY = bv3FS2;
            this.zDWsfFRp = i11 - i12;
            this.ivfTYNl = i12;
            this.osx7Pl0E = i12 + i13;
            this.dUI84 = bv3FS3;
        }

        public void dUI84(int i10) {
            int i11 = i10 - this.ivfTYNl;
            this.osx7Pl0E += i11;
            this.eLbhX59K -= i11;
            this.zDWsfFRp -= i11;
            this.ivfTYNl = i10;
        }

        public void eLbhX59K() {
            this.dUI84 = null;
            this.eszJ2B0a.release();
        }

        public ByteBuffer ivfTYNl(int i10, int i11) {
            return this.eszJ2B0a.internalNioBuffer(rjljd6i(i10), i11);
        }

        public Bv3FS oZ7qYn() {
            Bv3FS bv3FS = this.dUI84;
            if (bv3FS != null) {
                return bv3FS;
            }
            Bv3FS bv3FSSlice = this.eszJ2B0a.slice(rjljd6i(this.ivfTYNl), osx7Pl0E());
            this.dUI84 = bv3FSSlice;
            return bv3FSSlice;
        }

        public int osx7Pl0E() {
            return this.osx7Pl0E - this.ivfTYNl;
        }

        public int rjljd6i(int i10) {
            return i10 + this.eLbhX59K;
        }

        public int zDWsfFRp(int i10) {
            return i10 + this.zDWsfFRp;
        }

        public void zPJpxWz(Bv3FS bv3FS) {
            bv3FS.writeBytes(this.aXYSYCVY, zDWsfFRp(this.ivfTYNl), osx7Pl0E());
            eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public VI3TfJlk(VVpVRy vVpVRy, boolean z10, int i10, int i11) {
        super(IntCompanionObject.MAX_VALUE);
        this.xnFvJEz = (VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "alloc");
        if (i10 >= 1) {
            this.cOkM2 = z10;
            this.sRtu3PUY = i10;
            this.lw3QOa = dSqtT(i11, i10);
        } else {
            throw new IllegalArgumentException("maxNumComponents: " + i10 + " (expected: >= 1)");
        }
    }

    public static LNd998w[] dSqtT(int i10, int i11) {
        return new LNd998w[Math.max(i10, Math.min(16, i11))];
    }

    public static void g6RGH0(int i10, int i11) {
        if (i10 + i11 >= 0) {
            return;
        }
        throw new IllegalArgumentException("Can't increase by " + i11 + " as capacity(" + i10 + ") would overflow " + IntCompanionObject.MAX_VALUE);
    }

    public static Bv3FS iQJlO(Bv3FS bv3FS) {
        if (!Aa.MY3jR.vskcqLTQ || bv3FS.isAccessible()) {
            return bv3FS;
        }
        throw new p269io.netty.util.SFMiYa(0);
    }

    @Override // Aa.MY3jR
    public long akPTh9t(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 8 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getLong(lNd998wYRR2N.zDWsfFRp(i10));
        }
        return order() == ByteOrder.BIG_ENDIAN ? ((((long) kOOHmYh(i10)) & 4294967295L) << 32) | (((long) kOOHmYh(i10 + 4)) & 4294967295L) : (((long) kOOHmYh(i10)) & 4294967295L) | ((4294967295L & ((long) kOOHmYh(i10 + 4))) << 32);
    }

    @Override // Aa.Bv3FS
    public VVpVRy alloc() {
        return this.xnFvJEz;
    }

    @Override // Aa.Bv3FS
    public byte[] array() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return p269io.netty.util.internal.XbU7b.aXYSYCVY;
        }
        if (i10 == 1) {
            return this.lw3QOa[0].aXYSYCVY.array();
        }
        throw new UnsupportedOperationException();
    }

    @Override // Aa.Bv3FS
    public int arrayOffset() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return 0;
        }
        if (i10 != 1) {
            throw new UnsupportedOperationException();
        }
        LNd998w lNd998w = this.lw3QOa[0];
        return lNd998w.zDWsfFRp(lNd998w.aXYSYCVY.arrayOffset());
    }

    @Override // Aa.MY3jR
    public void baBvqf(int i10, int i11) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        lNd998wYRR2N.aXYSYCVY.setByte(lNd998wYRR2N.zDWsfFRp(i10), i11);
    }

    @Override // Aa.MY3jR
    public byte bzHsCEa(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        return lNd998wYRR2N.aXYSYCVY.getByte(lNd998wYRR2N.zDWsfFRp(i10));
    }

    @Override // Aa.Bv3FS
    public Bv3FS copy(int i10, int i11) {
        qCP0O(i10, i11);
        Bv3FS bv3FSYeAakhkZ = yeAakhkZ(i11);
        if (i11 != 0) {
            kuaYnerb(i10, i11, pYrsb(i10), bv3FSYeAakhkZ);
        }
        return bv3FSYeAakhkZ;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: dQccS3, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writerIndex(int i10) {
        super.writerIndex(i10);
        return this;
    }

    @Override // Aa.MY3jR
    public short dhljW(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 2 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getShortLE(lNd998wYRR2N.zDWsfFRp(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) (((bzHsCEa(i10 + 1) & UByte.MAX_VALUE) << 8) | (bzHsCEa(i10) & UByte.MAX_VALUE));
        }
        return (short) ((bzHsCEa(i10 + 1) & UByte.MAX_VALUE) | ((bzHsCEa(i10) & UByte.MAX_VALUE) << 8));
    }

    public final void e0iijGfH() {
        ksKCnVS(0, this.ytgMq);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: eS7gMnr, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk getBytes(int i10, byte[] bArr) {
        return getBytes(i10, bArr, 0, bArr.length);
    }

    public final void fJF5ikJ(int i10, int i11) {
        if (i11 <= 1) {
            return;
        }
        int i12 = i10 + i11;
        Bv3FS bv3FSYeAakhkZ = yeAakhkZ(this.lw3QOa[i12 - 1].osx7Pl0E - (i10 != 0 ? this.lw3QOa[i10].ivfTYNl : 0));
        for (int i13 = i10; i13 < i12; i13++) {
            this.lw3QOa[i13].zPJpxWz(bv3FSYeAakhkZ);
        }
        this.kEFka3 = null;
        ksKCnVS(i10 + 1, i12);
        this.lw3QOa[i10] = owktvLvb(bv3FSYeAakhkZ, 0);
        if (i10 == 0 && i11 == this.ytgMq) {
            return;
        }
        znIff(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: fxjjp3L, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeBytes(Bv3FS bv3FS, int i10, int i11) {
        super.writeBytes(bv3FS, i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public byte getByte(int i10) {
        LNd998w lNd998wIqeJCB = iqeJCB(i10);
        return lNd998wIqeJCB.aXYSYCVY.getByte(lNd998wIqeJCB.zDWsfFRp(i10));
    }

    @Override // Aa.Bv3FS
    public boolean hasArray() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        return this.lw3QOa[0].aXYSYCVY.hasArray();
    }

    @Override // Aa.Bv3FS
    public boolean hasMemoryAddress() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return QLaNltKD.zDWsfFRp.hasMemoryAddress();
        }
        if (i10 != 1) {
            return false;
        }
        return this.lw3QOa[0].aXYSYCVY.hasMemoryAddress();
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: hdY4U1I, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk retain() {
        super.retain();
        return this;
    }

    public final void hk3cm(int i10, int i11) {
        LNd998w[] lNd998wArr;
        int i12 = this.ytgMq;
        int i13 = i12 + i11;
        LNd998w[] lNd998wArr2 = this.lw3QOa;
        if (i13 > lNd998wArr2.length) {
            int iMax = Math.max((i12 >> 1) + i12, i13);
            if (i10 == i12) {
                lNd998wArr = (LNd998w[]) Arrays.copyOf(this.lw3QOa, iMax, LNd998w[].class);
            } else {
                LNd998w[] lNd998wArr3 = new LNd998w[iMax];
                if (i10 > 0) {
                    System.arraycopy(this.lw3QOa, 0, lNd998wArr3, 0, i10);
                }
                if (i10 < i12) {
                    System.arraycopy(this.lw3QOa, i10, lNd998wArr3, i11 + i10, i12 - i10);
                }
                lNd998wArr = lNd998wArr3;
            }
            this.lw3QOa = lNd998wArr;
        } else if (i10 < i12) {
            System.arraycopy(lNd998wArr2, i10, lNd998wArr2, i11 + i10, i12 - i10);
        }
        this.ytgMq = i13;
    }

    public final void hykDcAq(int i10) {
        ksKCnVS(i10, i10 + 1);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: i8UtiT, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setInt(int i10, int i11) {
        qCP0O(i10, 4);
        zlPyDfl(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: iH2Sq1o7, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk readerIndex(int i10) {
        super.readerIndex(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        int i12 = this.ytgMq;
        if (i12 == 0) {
            return nhkrxQ;
        }
        if (i12 == 1) {
            return this.lw3QOa[0].ivfTYNl(i10, i11);
        }
        throw new UnsupportedOperationException();
    }

    public final LNd998w iqeJCB(int i10) {
        LNd998w lNd998w = this.kEFka3;
        if (lNd998w == null || i10 < lNd998w.ivfTYNl || i10 >= lNd998w.osx7Pl0E) {
            cn2fu(i10);
            return leZeY(i10);
        }
        sgCXktTD();
        return lNd998w;
    }

    @Override // Aa.N1vNRFSd, Aa.Bv3FS
    public boolean isAccessible() {
        return !this.qLTwSRg;
    }

    @Override // Aa.Bv3FS
    public boolean isDirect() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return false;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (!this.lw3QOa[i11].aXYSYCVY.isDirect()) {
                return false;
            }
        }
        return true;
    }

    public Iterator iterator() {
        sgCXktTD();
        return this.ytgMq == 0 ? gzG2nSGx : new N1vNRFSd(this, null);
    }

    public VI3TfJlk ixFdeR(boolean z10, Bv3FS bv3FS) {
        int i10;
        p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, "buffer");
        int i11 = bv3FS.readerIndex();
        int iWriterIndex = bv3FS.writerIndex();
        if (i11 == iWriterIndex) {
            bv3FS.release();
            return this;
        }
        if (!(bv3FS instanceof VI3TfJlk)) {
            pjLCAo(z10, this.ytgMq, bv3FS);
            xtDvlagA();
            return this;
        }
        VI3TfJlk vI3TfJlk = bv3FS instanceof B7egvu ? (VI3TfJlk) bv3FS.unwrap() : (VI3TfJlk) bv3FS;
        int i12 = iWriterIndex - i11;
        vI3TfJlk.qCP0O(i11, i12);
        LNd998w[] lNd998wArr = vI3TfJlk.lw3QOa;
        int i13 = this.ytgMq;
        int i14 = this.vo5p9AUA;
        try {
            int iPYrsb = vI3TfJlk.pYrsb(i11);
            int iCapacity = capacity();
            while (true) {
                LNd998w lNd998w = lNd998wArr[iPYrsb];
                int iMax = Math.max(i11, lNd998w.ivfTYNl);
                int iMin = Math.min(iWriterIndex, lNd998w.osx7Pl0E);
                int i15 = iMin - iMax;
                if (i15 > 0) {
                    i10 = iMin;
                    k85yoboL(this.ytgMq, new LNd998w(lNd998w.eszJ2B0a.retain(), lNd998w.rjljd6i(iMax), lNd998w.aXYSYCVY, lNd998w.zDWsfFRp(iMax), iCapacity, i15, null));
                } else {
                    i10 = iMin;
                }
                if (iWriterIndex == i10) {
                    break;
                }
                iCapacity += i15;
                iPYrsb++;
            }
            if (z10) {
                this.vo5p9AUA = i12 + i14;
            }
            xtDvlagA();
            bv3FS.release();
            return this;
        } catch (Throwable th2) {
            if (z10) {
                this.vo5p9AUA = i14;
            }
            for (int i16 = this.ytgMq - 1; i16 >= i13; i16--) {
                this.lw3QOa[i16].eLbhX59K();
                hykDcAq(i16);
            }
            throw th2;
        }
    }

    public int jAMNa31d() {
        return this.ytgMq;
    }

    public VI3TfJlk k3b39g5() {
        sgCXktTD();
        int i10 = readerIndex();
        if (i10 != 0) {
            int iWriterIndex = writerIndex();
            if (i10 == iWriterIndex && iWriterIndex == capacity()) {
                int i11 = this.ytgMq;
                for (int i12 = 0; i12 < i11; i12++) {
                    this.lw3QOa[i12].eLbhX59K();
                }
                this.kEFka3 = null;
                e0iijGfH();
                setIndex(0, 0);
                gbFHS2(i10);
                return this;
            }
            int i13 = this.ytgMq;
            LNd998w lNd998w = null;
            int i14 = 0;
            while (i14 < i13) {
                lNd998w = this.lw3QOa[i14];
                if (lNd998w.osx7Pl0E > i10) {
                    break;
                }
                lNd998w.eLbhX59K();
                i14++;
            }
            if (i14 != 0) {
                LNd998w lNd998w2 = this.kEFka3;
                if (lNd998w2 != null && lNd998w2.osx7Pl0E <= i10) {
                    this.kEFka3 = null;
                }
                ksKCnVS(0, i14);
                int i15 = lNd998w.ivfTYNl;
                znIff(0);
                setIndex(i10 - i15, iWriterIndex - i15);
                gbFHS2(i15);
                return this;
            }
        }
        return this;
    }

    public final void k85yoboL(int i10, LNd998w lNd998w) {
        hk3cm(i10, 1);
        this.lw3QOa[i10] = lNd998w;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: kHUok5hr, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeBytes(Bv3FS bv3FS) {
        super.oZuW0(bv3FS, bv3FS.readableBytes());
        return this;
    }

    @Override // Aa.MY3jR
    public int kOOHmYh(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 4 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getInt(lNd998wYRR2N.zDWsfFRp(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (oqgjooY(i10 + 2) & UShort.MAX_VALUE) | ((oqgjooY(i10) & UShort.MAX_VALUE) << 16);
        }
        return ((oqgjooY(i10 + 2) & UShort.MAX_VALUE) << 16) | (oqgjooY(i10) & UShort.MAX_VALUE);
    }

    public final void ksKCnVS(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        int i12 = this.ytgMq;
        if (i11 < i12) {
            LNd998w[] lNd998wArr = this.lw3QOa;
            System.arraycopy(lNd998wArr, i11, lNd998wArr, i10, i12 - i11);
        }
        int i13 = (i12 - i11) + i10;
        for (int i14 = i13; i14 < i12; i14++) {
            this.lw3QOa[i14] = null;
        }
        this.ytgMq = i13;
    }

    public final void kuaYnerb(int i10, int i11, int i12, Bv3FS bv3FS) {
        int i13 = 0;
        while (i11 > 0) {
            LNd998w lNd998w = this.lw3QOa[i12];
            int iMin = Math.min(i11, lNd998w.osx7Pl0E - i10);
            lNd998w.aXYSYCVY.getBytes(lNd998w.zDWsfFRp(i10), bv3FS, i13, iMin);
            i10 += iMin;
            i13 += iMin;
            i11 -= iMin;
            i12++;
        }
        bv3FS.writerIndex(bv3FS.capacity());
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lAA5v0F, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeBytes(byte[] bArr) {
        super.writeBytes(bArr, 0, bArr.length);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: lRish, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeBytes(byte[] bArr, int i10, int i11) {
        super.writeBytes(bArr, i10, i11);
        return this;
    }

    public final LNd998w leZeY(int i10) {
        int i11 = this.ytgMq;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            LNd998w lNd998w = this.lw3QOa[i13];
            if (lNd998w == null) {
                throw new IllegalStateException("No component found for offset. Composite buffer layout might be outdated, e.g. from a discardReadBytes call.");
            }
            if (i10 >= lNd998w.osx7Pl0E) {
                i12 = i13 + 1;
            } else {
                if (i10 >= lNd998w.ivfTYNl) {
                    this.kEFka3 = lNd998w;
                    return lNd998w;
                }
                i11 = i13 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: mO2eijT, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeByte(int i10) {
        nZaGFW(1);
        int i11 = this.vo5p9AUA;
        this.vo5p9AUA = i11 + 1;
        baBvqf(i11, i10);
        return this;
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: mdZSo, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        cNOKsX(i10, i12, i11, bv3FS.capacity());
        if (i12 != 0) {
            int iPYrsb = pYrsb(i10);
            while (i12 > 0) {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                int iMin = Math.min(i12, lNd998w.osx7Pl0E - i10);
                lNd998w.aXYSYCVY.setBytes(lNd998w.zDWsfFRp(i10), bv3FS, i11, iMin);
                i10 += iMin;
                i11 += iMin;
                i12 -= iMin;
                iPYrsb++;
            }
        }
        return this;
    }

    @Override // Aa.Bv3FS
    public long memoryAddress() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return QLaNltKD.zDWsfFRp.memoryAddress();
        }
        if (i10 != 1) {
            throw new UnsupportedOperationException();
        }
        LNd998w lNd998w = this.lw3QOa[0];
        return lNd998w.aXYSYCVY.memoryAddress() + ((long) lNd998w.zDWsfFRp);
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: n40GqHTQ, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setBytes(int i10, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iRemaining = byteBuffer.remaining();
        qCP0O(i10, iRemaining);
        if (iRemaining == 0) {
            return this;
        }
        int iPYrsb = pYrsb(i10);
        while (iRemaining > 0) {
            try {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                int iMin = Math.min(iRemaining, lNd998w.osx7Pl0E - i10);
                byteBuffer.limit(byteBuffer.position() + iMin);
                lNd998w.aXYSYCVY.setBytes(lNd998w.zDWsfFRp(i10), byteBuffer);
                i10 += iMin;
                iRemaining -= iMin;
                iPYrsb++;
            } catch (Throwable th2) {
                byteBuffer.limit(iLimit);
                throw th2;
            }
        }
        byteBuffer.limit(iLimit);
        return this;
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: nCkWf, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk capacity(int i10) {
        rCZ0V(i10);
        int i11 = this.ytgMq;
        int iCapacity = capacity();
        if (i10 > iCapacity) {
            int i12 = i10 - iCapacity;
            pjLCAo(false, i11, yeAakhkZ(i12).setIndex(0, i12));
            if (this.ytgMq >= this.sRtu3PUY) {
                xtDvlagA();
                return this;
            }
        } else if (i10 < iCapacity) {
            this.kEFka3 = null;
            int i13 = i11 - 1;
            int i14 = iCapacity - i10;
            while (i13 >= 0) {
                LNd998w lNd998w = this.lw3QOa[i13];
                int iOsx7Pl0E = lNd998w.osx7Pl0E();
                if (i14 < iOsx7Pl0E) {
                    lNd998w.osx7Pl0E -= i14;
                    Bv3FS bv3FS = lNd998w.dUI84;
                    if (bv3FS == null) {
                        break;
                    }
                    lNd998w.dUI84 = bv3FS.slice(0, lNd998w.osx7Pl0E());
                    break;
                }
                lNd998w.eLbhX59K();
                i14 -= iOsx7Pl0E;
                i13--;
            }
            ksKCnVS(i13 + 1, i11);
            if (readerIndex() > i10) {
                cSo0B(i10, i10);
                return this;
            }
            if (this.vo5p9AUA > i10) {
                this.vo5p9AUA = i10;
            }
        }
        return this;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer nioBuffer(int i10, int i11) {
        qCP0O(i10, i11);
        int i12 = this.ytgMq;
        if (i12 == 0) {
            return nhkrxQ;
        }
        if (i12 == 1) {
            LNd998w lNd998w = this.lw3QOa[0];
            Bv3FS bv3FS = lNd998w.aXYSYCVY;
            if (bv3FS.nioBufferCount() == 1) {
                return bv3FS.nioBuffer(lNd998w.zDWsfFRp(i10), i11);
            }
        }
        ByteBuffer[] byteBufferArrNioBuffers = nioBuffers(i10, i11);
        if (byteBufferArrNioBuffers.length == 1) {
            return byteBufferArrNioBuffers[0];
        }
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i11).order(order());
        for (ByteBuffer byteBuffer : byteBufferArrNioBuffers) {
            byteBufferOrder.put(byteBuffer);
        }
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // Aa.Bv3FS
    public int nioBufferCount() {
        int i10 = this.ytgMq;
        if (i10 == 0) {
            return 1;
        }
        if (i10 == 1) {
            return this.lw3QOa[0].aXYSYCVY.nioBufferCount();
        }
        int iNioBufferCount = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iNioBufferCount += this.lw3QOa[i11].aXYSYCVY.nioBufferCount();
        }
        return iNioBufferCount;
    }

    @Override // Aa.Bv3FS
    public ByteBuffer[] nioBuffers(int i10, int i11) {
        qCP0O(i10, i11);
        if (i11 == 0) {
            return new ByteBuffer[]{nhkrxQ};
        }
        p269io.netty.util.internal.AXWzg4r aXWzg4rNewInstance = p269io.netty.util.internal.AXWzg4r.newInstance(this.ytgMq);
        try {
            int iPYrsb = pYrsb(i10);
            while (i11 > 0) {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                Bv3FS bv3FS = lNd998w.aXYSYCVY;
                int iMin = Math.min(i11, lNd998w.osx7Pl0E - i10);
                int iNioBufferCount = bv3FS.nioBufferCount();
                if (iNioBufferCount == 0) {
                    throw new UnsupportedOperationException();
                }
                if (iNioBufferCount != 1) {
                    Collections.addAll(aXWzg4rNewInstance, bv3FS.nioBuffers(lNd998w.zDWsfFRp(i10), iMin));
                } else {
                    aXWzg4rNewInstance.add(bv3FS.nioBuffer(lNd998w.zDWsfFRp(i10), iMin));
                }
                i10 += iMin;
                i11 -= iMin;
                iPYrsb++;
            }
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) aXWzg4rNewInstance.toArray(p269io.netty.util.internal.XbU7b.rjljd6i);
            aXWzg4rNewInstance.recycle();
            return byteBufferArr;
        } catch (Throwable th2) {
            aXWzg4rNewInstance.recycle();
            throw th2;
        }
    }

    @Override // Aa.MY3jR
    public void oFBLnx7(int i10, int i11) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 2 <= lNd998wYRR2N.osx7Pl0E) {
            lNd998wYRR2N.aXYSYCVY.setShort(lNd998wYRR2N.zDWsfFRp(i10), i11);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            baBvqf(i10, (byte) (i11 >>> 8));
            baBvqf(i10 + 1, (byte) i11);
        } else {
            baBvqf(i10, (byte) i11);
            baBvqf(i10 + 1, (byte) (i11 >>> 8));
        }
    }

    @Override // Aa.MY3jR
    public short oqgjooY(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 2 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getShort(lNd998wYRR2N.zDWsfFRp(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (short) ((bzHsCEa(i10 + 1) & UByte.MAX_VALUE) | ((bzHsCEa(i10) & UByte.MAX_VALUE) << 8));
        }
        return (short) (((bzHsCEa(i10 + 1) & UByte.MAX_VALUE) << 8) | (bzHsCEa(i10) & UByte.MAX_VALUE));
    }

    @Override // Aa.Bv3FS
    public ByteOrder order() {
        return ByteOrder.BIG_ENDIAN;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    public final LNd998w owktvLvb(Bv3FS bv3FS, int i10) {
        int i11;
        int iYeAakhkZ;
        Bv3FS bv3FS2;
        int i12 = bv3FS.readerIndex();
        int i13 = bv3FS.readableBytes();
        Bv3FS bv3FSUnwrap = bv3FS;
        while (true) {
            if (!(bv3FSUnwrap instanceof DrXCNOo9) && !(bv3FSUnwrap instanceof O0DWnU)) {
                break;
            }
            int i14 = i10;
            bv3FSUnwrap = bv3FSUnwrap.unwrap();
            i10 = i14;
        }
        if (!(bv3FSUnwrap instanceof XbU7b)) {
            if (bv3FSUnwrap instanceof AfGFIA) {
                iYeAakhkZ = ((AfGFIA) bv3FSUnwrap).ytgMq + i12;
                bv3FSUnwrap = bv3FSUnwrap.unwrap();
            } else {
                if ((bv3FSUnwrap instanceof Gyx10a) || (bv3FSUnwrap instanceof EY5bX)) {
                    bv3FSUnwrap = bv3FSUnwrap.unwrap();
                }
                i11 = i12;
            }
            if (bv3FS.capacity() == i13) {
                bv3FS2 = bv3FS;
            } else {
                bv3FS2 = null;
            }
            Bv3FS bv3FS3 = bv3FSUnwrap;
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            return new LNd998w(bv3FS.order(byteOrder), i12, bv3FS3.order(byteOrder), i11, i10, i13, bv3FS2);
        }
        iYeAakhkZ = ((XbU7b) bv3FSUnwrap).yeAakhkZ(0) + i12;
        bv3FSUnwrap = bv3FSUnwrap.unwrap();
        i11 = iYeAakhkZ;
        if (bv3FS.capacity() == i13) {
            bv3FS2 = bv3FS;
        } else {
            bv3FS2 = null;
        }
        Bv3FS bv3FS4 = bv3FSUnwrap;
        ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
        return new LNd998w(bv3FS.order(byteOrder2), i12, bv3FS4.order(byteOrder2), i11, i10, i13, bv3FS2);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: p5ixf7A, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk skipBytes(int i10) {
        super.skipBytes(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: pCNha, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk getBytes(int i10, byte[] bArr, int i11, int i12) {
        supclA(i10, i12, i11, bArr.length);
        if (i12 != 0) {
            int iPYrsb = pYrsb(i10);
            while (i12 > 0) {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                int iMin = Math.min(i12, lNd998w.osx7Pl0E - i10);
                lNd998w.aXYSYCVY.getBytes(lNd998w.zDWsfFRp(i10), bArr, i11, iMin);
                i10 += iMin;
                i11 += iMin;
                i12 -= iMin;
                iPYrsb++;
            }
        }
        return this;
    }

    @Override // Aa.MY3jR
    public int pXVfQS(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 3 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getUnsignedMedium(lNd998wYRR2N.zDWsfFRp(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return (bzHsCEa(i10 + 2) & UByte.MAX_VALUE) | ((oqgjooY(i10) & UShort.MAX_VALUE) << 8);
        }
        return ((bzHsCEa(i10 + 2) & UByte.MAX_VALUE) << 16) | (oqgjooY(i10) & UShort.MAX_VALUE);
    }

    public final int pYrsb(int i10) {
        int i11 = this.ytgMq;
        int i12 = 0;
        if (i10 == 0) {
            for (int i13 = 0; i13 < i11; i13++) {
                if (this.lw3QOa[i13].osx7Pl0E > 0) {
                    return i13;
                }
            }
        }
        if (i11 <= 2) {
            return (i11 == 1 || i10 < this.lw3QOa[0].osx7Pl0E) ? 0 : 1;
        }
        while (i12 <= i11) {
            int i14 = (i12 + i11) >>> 1;
            LNd998w lNd998w = this.lw3QOa[i14];
            if (i10 >= lNd998w.osx7Pl0E) {
                i12 = i14 + 1;
            } else {
                if (i10 >= lNd998w.ivfTYNl) {
                    return i14;
                }
                i11 = i14 - 1;
            }
        }
        throw new Error("should not reach here");
    }

    @Override // Aa.MY3jR
    /* JADX INFO: renamed from: pe41HzYS, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk pv6OM(int i10) {
        super.pv6OM(i10);
        return this;
    }

    public final int pjLCAo(boolean z10, int i10, Bv3FS bv3FS) {
        boolean z11 = false;
        try {
            wzitIAJ8(i10);
            LNd998w lNd998wOwktvLvb = owktvLvb(iQJlO(bv3FS), 0);
            int iOsx7Pl0E = lNd998wOwktvLvb.osx7Pl0E();
            g6RGH0(capacity(), iOsx7Pl0E);
            k85yoboL(i10, lNd998wOwktvLvb);
            z11 = true;
            if (iOsx7Pl0E > 0 && i10 < this.ytgMq - 1) {
                znIff(i10);
            } else if (i10 > 0) {
                lNd998wOwktvLvb.dUI84(this.lw3QOa[i10 - 1].osx7Pl0E);
            }
            if (z10) {
                this.vo5p9AUA += iOsx7Pl0E;
            }
            return i10;
        } catch (Throwable th2) {
            if (!z11) {
                bv3FS.release();
            }
            throw th2;
        }
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: q621agW, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: qTUhfZ, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk getBytes(int i10, Bv3FS bv3FS, int i11, int i12) {
        supclA(i10, i12, i11, bv3FS.capacity());
        if (i12 != 0) {
            int iPYrsb = pYrsb(i10);
            while (i12 > 0) {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                int iMin = Math.min(i12, lNd998w.osx7Pl0E - i10);
                lNd998w.aXYSYCVY.getBytes(lNd998w.zDWsfFRp(i10), bv3FS, i11, iMin);
                i10 += iMin;
                i11 += iMin;
                i12 -= iMin;
                iPYrsb++;
            }
        }
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: r1Qlf, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk discardSomeReadBytes() {
        return k3b39g5();
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: rOicYIrx, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeShort(int i10) {
        super.writeShort(i10);
        return this;
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return super.release(i10);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: tLvuDX9, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk markReaderIndex() {
        super.markReaderIndex();
        return this;
    }

    @Override // Aa.N1vNRFSd
    public void tV9jQB5() {
        if (this.qLTwSRg) {
            return;
        }
        this.qLTwSRg = true;
        int i10 = this.ytgMq;
        for (int i11 = 0; i11 < i10; i11++) {
            this.lw3QOa[i11].eLbhX59K();
        }
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    public String toString() {
        String string = super.toString();
        return string.substring(0, string.length() - 1) + ", components=" + this.ytgMq + ')';
    }

    @Override // Aa.Bv3FS
    /* JADX INFO: renamed from: ueK9oLv, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setBytes(int i10, byte[] bArr, int i11, int i12) {
        cNOKsX(i10, i12, i11, bArr.length);
        if (i12 != 0) {
            int iPYrsb = pYrsb(i10);
            while (i12 > 0) {
                LNd998w lNd998w = this.lw3QOa[iPYrsb];
                int iMin = Math.min(i12, lNd998w.osx7Pl0E - i10);
                lNd998w.aXYSYCVY.setBytes(lNd998w.zDWsfFRp(i10), bArr, i11, iMin);
                i10 += iMin;
                i11 += iMin;
                i12 -= iMin;
                iPYrsb++;
            }
        }
        return this;
    }

    @Override // Aa.Bv3FS
    public Bv3FS unwrap() {
        return null;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vBYu1, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk resetReaderIndex() {
        super.resetReaderIndex();
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vY04b, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setIndex(int i10, int i11) {
        super.setIndex(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vZ7b2, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setShort(int i10, int i11) {
        qCP0O(i10, 2);
        oFBLnx7(i10, i11);
        return this;
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: vtWRdB6, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeInt(int i10) {
        super.writeInt(i10);
        return this;
    }

    @Override // Aa.MY3jR
    public int wZvYQ(int i10) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 4 <= lNd998wYRR2N.osx7Pl0E) {
            return lNd998wYRR2N.aXYSYCVY.getIntLE(lNd998wYRR2N.zDWsfFRp(i10));
        }
        if (order() == ByteOrder.BIG_ENDIAN) {
            return ((dhljW(i10 + 2) & UShort.MAX_VALUE) << 16) | (dhljW(i10) & UShort.MAX_VALUE);
        }
        return (dhljW(i10 + 2) & UShort.MAX_VALUE) | ((dhljW(i10) & UShort.MAX_VALUE) << 16);
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: wsnPLH, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk setByte(int i10, int i11) {
        LNd998w lNd998wIqeJCB = iqeJCB(i10);
        lNd998wIqeJCB.aXYSYCVY.setByte(lNd998wIqeJCB.zDWsfFRp(i10), i11);
        return this;
    }

    public final void wzitIAJ8(int i10) {
        sgCXktTD();
        if (i10 < 0 || i10 > this.ytgMq) {
            throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", Integer.valueOf(i10), Integer.valueOf(this.ytgMq)));
        }
    }

    @Override // Aa.MY3jR, Aa.Bv3FS
    /* JADX INFO: renamed from: xaBTL6e, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk writeBytes(ByteBuffer byteBuffer) {
        super.writeBytes(byteBuffer);
        return this;
    }

    public final void xtDvlagA() {
        int i10 = this.ytgMq;
        if (i10 > this.sRtu3PUY) {
            fJF5ikJ(0, i10);
        }
    }

    public final LNd998w yRR2N(int i10) {
        LNd998w lNd998w = this.kEFka3;
        return (lNd998w == null || i10 < lNd998w.ivfTYNl || i10 >= lNd998w.osx7Pl0E) ? leZeY(i10) : lNd998w;
    }

    public final Bv3FS yeAakhkZ(int i10) {
        return this.cOkM2 ? alloc().directBuffer(i10) : alloc().heapBuffer(i10);
    }

    @Override // Aa.MY3jR
    /* JADX INFO: renamed from: zY0gbzI, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk oZuW0(Bv3FS bv3FS, int i10) {
        super.oZuW0(bv3FS, i10);
        return this;
    }

    @Override // Aa.MY3jR
    public void zlPyDfl(int i10, int i11) {
        LNd998w lNd998wYRR2N = yRR2N(i10);
        if (i10 + 4 <= lNd998wYRR2N.osx7Pl0E) {
            lNd998wYRR2N.aXYSYCVY.setInt(lNd998wYRR2N.zDWsfFRp(i10), i11);
        } else if (order() == ByteOrder.BIG_ENDIAN) {
            oFBLnx7(i10, (short) (i11 >>> 16));
            oFBLnx7(i10 + 2, (short) i11);
        } else {
            oFBLnx7(i10, (short) i11);
            oFBLnx7(i10 + 2, (short) (i11 >>> 16));
        }
    }

    public final void znIff(int i10) {
        int i11 = this.ytgMq;
        if (i11 <= i10) {
            return;
        }
        int i12 = i10 > 0 ? this.lw3QOa[i10 - 1].osx7Pl0E : 0;
        while (i10 < i11) {
            LNd998w lNd998w = this.lw3QOa[i10];
            lNd998w.dUI84(i12);
            i12 = lNd998w.osx7Pl0E;
            i10++;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd implements Iterator {
        public final int njNibPNp;
        public int vo5p9AUA;

        public N1vNRFSd() {
            this.njNibPNp = VI3TfJlk.this.jAMNa31d();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Bv3FS next() {
            if (this.njNibPNp != VI3TfJlk.this.jAMNa31d()) {
                throw new ConcurrentModificationException();
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            try {
                LNd998w[] lNd998wArr = VI3TfJlk.this.lw3QOa;
                int i10 = this.vo5p9AUA;
                this.vo5p9AUA = i10 + 1;
                return lNd998wArr[i10].oZ7qYn();
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.njNibPNp > this.vo5p9AUA;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-Only");
        }

        public /* synthetic */ N1vNRFSd(VI3TfJlk vI3TfJlk, MY3jR mY3jR) {
            this();
        }
    }

    @Override // Aa.Bv3FS
    public int capacity() {
        int i10 = this.ytgMq;
        if (i10 > 0) {
            return this.lw3QOa[i10 - 1].osx7Pl0E;
        }
        return 0;
    }

    public VI3TfJlk(VVpVRy vVpVRy, boolean z10, int i10) {
        this(vVpVRy, z10, i10, 0);
    }

    public VI3TfJlk(VVpVRy vVpVRy) {
        super(IntCompanionObject.MAX_VALUE);
        this.xnFvJEz = vVpVRy;
        this.cOkM2 = false;
        this.sRtu3PUY = 0;
        this.lw3QOa = null;
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: t6NhO2, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk touch() {
        return this;
    }

    @Override // Aa.N1vNRFSd, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: bbHLTg0, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk touch(Object obj) {
        return this;
    }
}
