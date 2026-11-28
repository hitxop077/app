package Ia;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class W7Cnq5 implements Iterable {
    public static final AtomicReferenceFieldUpdater fdmP9GD;
    public static volatile int pz7TsV;
    public static final AtomicReferenceFieldUpdater vskcqLTQ;
    public static final AtomicReferenceFieldUpdater xINpNt2d;
    public static final AtomicReferenceFieldUpdater zYD7SXW6;
    public final p269io.netty.util.internal.HicDZW gmzPK = p269io.netty.util.internal.U080F.iQPti();
    public final int njNibPNp;
    public volatile AAnYcst vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final AAnYcst aXYSYCVY;
        public volatile AAnYcst eLbhX59K;
        public final N1vNRFSd eszJ2B0a;

        public AAnYcst(N1vNRFSd n1vNRFSd, AAnYcst aAnYcst, AAnYcst aAnYcst2) {
            this.eszJ2B0a = n1vNRFSd;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = aAnYcst2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class LNd998w implements Iterator {
        public Object gmzPK;
        public N1vNRFSd njNibPNp;
        public N1vNRFSd vo5p9AUA;

        public LNd998w() {
            eszJ2B0a(W7Cnq5.this.dUI84());
        }

        public final void eszJ2B0a(N1vNRFSd n1vNRFSd) {
            this.njNibPNp = n1vNRFSd;
            Object obj = null;
            if (n1vNRFSd != null) {
                do {
                    n1vNRFSd = n1vNRFSd.eLbhX59K;
                    if (n1vNRFSd == null) {
                        break;
                    } else {
                        obj = n1vNRFSd.aXYSYCVY;
                    }
                } while (obj == null);
            } else {
                n1vNRFSd = null;
            }
            this.gmzPK = obj;
            this.vo5p9AUA = n1vNRFSd;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.vo5p9AUA != null;
        }

        @Override // java.util.Iterator
        public final void remove() {
            int i10;
            N1vNRFSd n1vNRFSd = this.njNibPNp;
            if (n1vNRFSd == null || (i10 = n1vNRFSd.eszJ2B0a) == W7Cnq5.this.njNibPNp) {
                throw new IllegalStateException();
            }
            W7Cnq5.this.egsKh(i10, n1vNRFSd.aXYSYCVY);
            this.njNibPNp = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR extends LNd998w {
        public MY3jR() {
            super();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public RFQ3AA8 next() {
            N1vNRFSd n1vNRFSd = this.vo5p9AUA;
            if (n1vNRFSd == null) {
                throw new NoSuchElementException();
            }
            int i10 = n1vNRFSd.eszJ2B0a;
            Object obj = this.gmzPK;
            eszJ2B0a(n1vNRFSd);
            return new RFQ3AA8(i10, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public volatile Object aXYSYCVY;
        public volatile N1vNRFSd eLbhX59K;
        public final int eszJ2B0a;

        public N1vNRFSd(int i10, Object obj, N1vNRFSd n1vNRFSd) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = obj;
            this.eLbhX59K = n1vNRFSd;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparable {
        public final int njNibPNp;
        public final Object vo5p9AUA;

        public RFQ3AA8(int i10, Object obj) {
            this.njNibPNp = i10;
            this.vo5p9AUA = obj;
        }

        public Object dUI84() {
            return this.vo5p9AUA;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (this.njNibPNp == rfq3aa8.njNibPNp) {
                Object obj2 = this.vo5p9AUA;
                Object obj3 = rfq3aa8.vo5p9AUA;
                if (obj2 == obj3) {
                    return true;
                }
                if (obj2 != null && obj2.equals(obj3)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compareTo(RFQ3AA8 rfq3aa8) {
            return W7Cnq5.q1ORKN(this.njNibPNp, rfq3aa8.njNibPNp);
        }

        public int hashCode() {
            int i10 = this.njNibPNp * 31;
            Object obj = this.vo5p9AUA;
            return i10 + (obj == null ? 0 : obj.hashCode());
        }

        public int osx7Pl0E() {
            return this.njNibPNp;
        }

        public String toString() {
            return "IntEntry[" + this.njNibPNp + " => " + this.vo5p9AUA + ']';
        }
    }

    static {
        Class clsQLLw0g = qLLw0g(W7Cnq5.class);
        Class clsQLLw0g2 = qLLw0g(AAnYcst.class);
        Class clsQLLw0g3 = qLLw0g(N1vNRFSd.class);
        zYD7SXW6 = AtomicReferenceFieldUpdater.newUpdater(clsQLLw0g, clsQLLw0g2, ScanNPayPaymentsConstants.HEAD);
        xINpNt2d = AtomicReferenceFieldUpdater.newUpdater(clsQLLw0g3, clsQLLw0g3, "next");
        fdmP9GD = AtomicReferenceFieldUpdater.newUpdater(clsQLLw0g3, Object.class, "val");
        vskcqLTQ = AtomicReferenceFieldUpdater.newUpdater(clsQLLw0g2, clsQLLw0g2, SFConstants.RIGHT);
    }

    public W7Cnq5(int i10) {
        this.njNibPNp = i10;
    }

    public static void d3penA(N1vNRFSd n1vNRFSd, N1vNRFSd n1vNRFSd2, int i10) {
        N1vNRFSd n1vNRFSd3;
        if (n1vNRFSd == null || n1vNRFSd2 == null) {
            return;
        }
        do {
            n1vNRFSd3 = n1vNRFSd2.eLbhX59K;
            if (n1vNRFSd3 != null && n1vNRFSd3.eszJ2B0a == i10) {
                n1vNRFSd3 = n1vNRFSd3.eLbhX59K;
                break;
            }
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, n1vNRFSd2, n1vNRFSd3, new N1vNRFSd(i10, null, n1vNRFSd3)));
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(xINpNt2d, n1vNRFSd, n1vNRFSd2, n1vNRFSd3);
    }

    public static void eLbhX59K() {
        pz7TsV = 1;
    }

    public static boolean ivfTYNl(AAnYcst aAnYcst, int i10, AAnYcst aAnYcst2, int i11) {
        N1vNRFSd n1vNRFSd;
        int i12;
        int iQ1ORKN;
        int i13;
        if (aAnYcst2 != null && (n1vNRFSd = aAnYcst2.eszJ2B0a) != null && (i12 = n1vNRFSd.eszJ2B0a) != i11 && aAnYcst != null) {
            boolean z10 = false;
            while (true) {
                AAnYcst aAnYcst3 = aAnYcst.eLbhX59K;
                if (aAnYcst3 != null) {
                    N1vNRFSd n1vNRFSd2 = aAnYcst3.eszJ2B0a;
                    if (n1vNRFSd2 != null && (i13 = n1vNRFSd2.eszJ2B0a) != i11 && n1vNRFSd2.aXYSYCVY != null) {
                        iQ1ORKN = q1ORKN(i12, i13);
                        if (iQ1ORKN <= 0) {
                            if (iQ1ORKN != 0) {
                                break;
                            }
                            break;
                        }
                        aAnYcst = aAnYcst3;
                    } else {
                        androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, aAnYcst, aAnYcst3, aAnYcst3.eLbhX59K);
                        iQ1ORKN = 0;
                    }
                } else {
                    iQ1ORKN = -1;
                }
                if (iQ1ORKN < 0) {
                    AAnYcst aAnYcst4 = aAnYcst.aXYSYCVY;
                    if (aAnYcst4 != null && i10 > 0) {
                        i10--;
                        aAnYcst = aAnYcst4;
                    } else {
                        if (aAnYcst4 != null && !z10 && !ivfTYNl(aAnYcst4, 0, aAnYcst2.aXYSYCVY, i11)) {
                            break;
                        }
                        aAnYcst2.eLbhX59K = aAnYcst3;
                        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, aAnYcst, aAnYcst3, aAnYcst2)) {
                            return true;
                        }
                        z10 = true;
                    }
                }
            }
        }
        return false;
    }

    public static int q1ORKN(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    public final N1vNRFSd c1pvtY(int i10, int i11) {
        if (i10 == this.njNibPNp) {
            throw new IllegalArgumentException();
        }
        while (true) {
            N1vNRFSd n1vNRFSdEImdmIyv = eImdmIyv(i10);
            if (n1vNRFSdEImdmIyv == null) {
                return null;
            }
            while (true) {
                N1vNRFSd n1vNRFSd = n1vNRFSdEImdmIyv.eLbhX59K;
                if (n1vNRFSd != null) {
                    int i12 = n1vNRFSd.eszJ2B0a;
                    if (i12 == this.njNibPNp) {
                        break;
                    }
                    if (n1vNRFSd.aXYSYCVY == null) {
                        d3penA(n1vNRFSdEImdmIyv, n1vNRFSd, this.njNibPNp);
                    } else {
                        int iQ1ORKN = q1ORKN(i10, i12);
                        if ((iQ1ORKN == 0 && (i11 & 1) != 0) || (iQ1ORKN < 0 && (i11 & 2) == 0)) {
                            return n1vNRFSd;
                        }
                        if (iQ1ORKN > 0 || (i11 & 2) == 0) {
                            n1vNRFSdEImdmIyv = n1vNRFSd;
                        } else if (n1vNRFSdEImdmIyv.eszJ2B0a == this.njNibPNp) {
                            return null;
                        }
                    }
                } else if ((i11 & 2) == 0 || n1vNRFSdEImdmIyv.eszJ2B0a == this.njNibPNp) {
                    return null;
                }
                return n1vNRFSdEImdmIyv;
            }
        }
    }

    public final void ceTXybVl() {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        AAnYcst aAnYcst3 = this.vo5p9AUA;
        if (aAnYcst3 == null || aAnYcst3.eLbhX59K != null || (aAnYcst = aAnYcst3.aXYSYCVY) == null || aAnYcst.eLbhX59K != null || (aAnYcst2 = aAnYcst.aXYSYCVY) == null || aAnYcst2.eLbhX59K != null) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zYD7SXW6;
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, aAnYcst3, aAnYcst) || aAnYcst3.eLbhX59K == null) {
            return;
        }
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, aAnYcst, aAnYcst3);
    }

    public final N1vNRFSd dUI84() {
        eLbhX59K();
        AAnYcst aAnYcst = this.vo5p9AUA;
        if (aAnYcst == null) {
            return null;
        }
        return aAnYcst.eszJ2B0a;
    }

    public final N1vNRFSd eImdmIyv(int i10) {
        int i11;
        eLbhX59K();
        AAnYcst aAnYcst = this.vo5p9AUA;
        if (aAnYcst == null || i10 == this.njNibPNp) {
            return null;
        }
        while (true) {
            AAnYcst aAnYcst2 = aAnYcst.eLbhX59K;
            if (aAnYcst2 != null) {
                N1vNRFSd n1vNRFSd = aAnYcst2.eszJ2B0a;
                if (n1vNRFSd == null || (i11 = n1vNRFSd.eszJ2B0a) == this.njNibPNp || n1vNRFSd.aXYSYCVY == null) {
                    androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, aAnYcst, aAnYcst2, aAnYcst2.eLbhX59K);
                } else {
                    if (q1ORKN(i10, i11) <= 0) {
                    }
                    aAnYcst = aAnYcst2;
                }
            }
            aAnYcst2 = aAnYcst.aXYSYCVY;
            if (aAnYcst2 == null) {
                return aAnYcst.eszJ2B0a;
            }
            aAnYcst = aAnYcst2;
        }
    }

    public boolean egsKh(int i10, Object obj) {
        if (i10 != this.njNibPNp) {
            return (obj == null || mTWLV(i10, obj) == null) ? false : true;
        }
        throw new IllegalArgumentException();
    }

    public void fk0tr(int i10, Object obj) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(obj, "value");
        yxejkub(i10, obj, false);
    }

    public boolean isEmpty() {
        return sMxPLer() == null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new MY3jR();
    }

    public final Object mTWLV(int i10, Object obj) {
        if (i10 == this.njNibPNp) {
            throw new IllegalArgumentException();
        }
        Object obj2 = null;
        loop0: while (true) {
            N1vNRFSd n1vNRFSdEImdmIyv = eImdmIyv(i10);
            if (n1vNRFSdEImdmIyv != null && obj2 == null) {
                while (true) {
                    N1vNRFSd n1vNRFSd = n1vNRFSdEImdmIyv.eLbhX59K;
                    if (n1vNRFSd == null) {
                        break loop0;
                    }
                    int i11 = n1vNRFSd.eszJ2B0a;
                    if (i11 == this.njNibPNp) {
                        break;
                    }
                    Object obj3 = n1vNRFSd.aXYSYCVY;
                    if (obj3 == null) {
                        d3penA(n1vNRFSdEImdmIyv, n1vNRFSd, this.njNibPNp);
                    } else {
                        int iQ1ORKN = q1ORKN(i10, i11);
                        if (iQ1ORKN <= 0) {
                            if (iQ1ORKN < 0) {
                                break loop0;
                            }
                            if (obj == null || obj.equals(obj3)) {
                                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(fdmP9GD, n1vNRFSd, obj3, null)) {
                                    d3penA(n1vNRFSdEImdmIyv, n1vNRFSd, this.njNibPNp);
                                    obj2 = obj3;
                                    break;
                                }
                            }
                        }
                        n1vNRFSdEImdmIyv = n1vNRFSd;
                    }
                }
            } else {
                break;
            }
        }
        if (obj2 != null) {
            ceTXybVl();
            zDWsfFRp(-1L);
        }
        return obj2;
    }

    public final long nyeBEo() {
        long jValue = this.gmzPK.value();
        if (jValue <= 0) {
            return 0L;
        }
        return jValue;
    }

    public final N1vNRFSd sMxPLer() {
        N1vNRFSd n1vNRFSdDUI84 = dUI84();
        if (n1vNRFSdDUI84 == null) {
            return null;
        }
        while (true) {
            N1vNRFSd n1vNRFSd = n1vNRFSdDUI84.eLbhX59K;
            if (n1vNRFSd == null) {
                return null;
            }
            if (n1vNRFSd.aXYSYCVY != null) {
                return n1vNRFSd;
            }
            d3penA(n1vNRFSdDUI84, n1vNRFSd, this.njNibPNp);
        }
    }

    public int size() {
        if (dUI84() == null) {
            return 0;
        }
        long jNyeBEo = nyeBEo();
        return jNyeBEo >= 2147483647L ? IntCompanionObject.MAX_VALUE : (int) jNyeBEo;
    }

    public RFQ3AA8 wtGiK9b(int i10) {
        while (true) {
            N1vNRFSd n1vNRFSdC1pvtY = c1pvtY(i10, 1);
            if (n1vNRFSdC1pvtY == null) {
                return null;
            }
            Object obj = n1vNRFSdC1pvtY.aXYSYCVY;
            if (obj != null && egsKh(n1vNRFSdC1pvtY.eszJ2B0a, obj)) {
                return new RFQ3AA8(n1vNRFSdC1pvtY.eszJ2B0a, obj);
            }
        }
    }

    public final Object yxejkub(int i10, Object obj, boolean z10) {
        int i11;
        AAnYcst aAnYcst;
        N1vNRFSd n1vNRFSd;
        int i12;
        N1vNRFSd n1vNRFSd2;
        int iQ1ORKN;
        AAnYcst aAnYcst2;
        if (i10 == this.njNibPNp) {
            throw new IllegalArgumentException();
        }
        while (true) {
            eLbhX59K();
            AAnYcst aAnYcst3 = this.vo5p9AUA;
            i11 = 0;
            if (aAnYcst3 == null) {
                n1vNRFSd = new N1vNRFSd(this.njNibPNp, null, null);
                aAnYcst = new AAnYcst(n1vNRFSd, null, null);
                if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(zYD7SXW6, this, null, aAnYcst)) {
                    n1vNRFSd = null;
                }
            } else {
                AAnYcst aAnYcst4 = aAnYcst3;
                while (true) {
                    AAnYcst aAnYcst5 = aAnYcst4.eLbhX59K;
                    if (aAnYcst5 != null) {
                        N1vNRFSd n1vNRFSd3 = aAnYcst5.eszJ2B0a;
                        if (n1vNRFSd3 == null || (i12 = n1vNRFSd3.eszJ2B0a) == this.njNibPNp || n1vNRFSd3.aXYSYCVY == null) {
                            androidx.concurrent.futures.AAnYcst.eszJ2B0a(vskcqLTQ, aAnYcst4, aAnYcst5, aAnYcst5.eLbhX59K);
                        } else {
                            if (q1ORKN(i10, i12) <= 0) {
                            }
                            aAnYcst4 = aAnYcst5;
                        }
                    }
                    aAnYcst5 = aAnYcst4.aXYSYCVY;
                    if (aAnYcst5 == null) {
                        break;
                    }
                    i11++;
                    aAnYcst4 = aAnYcst5;
                }
                N1vNRFSd n1vNRFSd4 = aAnYcst4.eszJ2B0a;
                aAnYcst = aAnYcst3;
                n1vNRFSd = n1vNRFSd4;
            }
            if (n1vNRFSd != null) {
                while (true) {
                    N1vNRFSd n1vNRFSd5 = n1vNRFSd.eLbhX59K;
                    if (n1vNRFSd5 == null) {
                        if (n1vNRFSd.eszJ2B0a == this.njNibPNp) {
                            q1ORKN(i10, i10);
                        }
                        iQ1ORKN = -1;
                    } else {
                        int i13 = n1vNRFSd5.eszJ2B0a;
                        if (i13 == this.njNibPNp) {
                            n1vNRFSd2 = null;
                            break;
                        }
                        if (n1vNRFSd5.aXYSYCVY == null) {
                            d3penA(n1vNRFSd, n1vNRFSd5, this.njNibPNp);
                            iQ1ORKN = 1;
                        } else {
                            iQ1ORKN = q1ORKN(i10, i13);
                            if (iQ1ORKN > 0) {
                                n1vNRFSd = n1vNRFSd5;
                            }
                        }
                    }
                    if (iQ1ORKN <= 0) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xINpNt2d;
                        n1vNRFSd2 = new N1vNRFSd(i10, obj, n1vNRFSd5);
                        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, n1vNRFSd, n1vNRFSd5, n1vNRFSd2)) {
                            break;
                        }
                    }
                }
                if (n1vNRFSd2 != null) {
                    break;
                }
            }
        }
        int iNextInt = p269io.netty.util.internal.IMpOqqn.current().nextInt();
        if ((iNextInt & 3) == 0) {
            long jNextInt = (((long) iNextInt) & 4294967295L) | (((long) p269io.netty.util.internal.IMpOqqn.current().nextInt()) << 32);
            AAnYcst aAnYcst6 = null;
            while (true) {
                aAnYcst2 = new AAnYcst(n1vNRFSd2, aAnYcst6, null);
                if (jNextInt >= 0 || (i11 = i11 - 1) < 0) {
                    break;
                }
                jNextInt <<= 1;
                aAnYcst6 = aAnYcst2;
            }
            if (ivfTYNl(aAnYcst, i11, aAnYcst2, this.njNibPNp) && i11 < 0 && this.vo5p9AUA == aAnYcst) {
                androidx.concurrent.futures.AAnYcst.eszJ2B0a(zYD7SXW6, this, aAnYcst, new AAnYcst(aAnYcst.eszJ2B0a, aAnYcst, new AAnYcst(n1vNRFSd2, aAnYcst2, null)));
            }
            if (n1vNRFSd2.aXYSYCVY == null) {
                eImdmIyv(i10);
            }
        }
        zDWsfFRp(1L);
        return null;
    }

    public final void zDWsfFRp(long j10) {
        this.gmzPK.add(j10);
    }

    public static Class qLLw0g(Class cls) {
        return cls;
    }
}
