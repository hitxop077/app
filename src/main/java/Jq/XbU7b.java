package Jq;

import Hq.Lx1jI;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ExceptionsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import p090cr.Bv3FS;
import p090cr.FsJiNjAN;
import p090cr.Kuh1mAB7;
import p090cr.U080F;
import p090cr.UjGBKKw;
import p090cr.VVpVRy;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b implements Closeable, Flushable, AutoCloseable {
    public boolean bBHqyf;
    public boolean cOkM2;
    public int ca3iT;
    public long dNE3s;
    public final UjGBKKw fdmP9GD;
    public final int gmzPK;
    public p090cr.XbU7b i2VlO;
    public final Kq.RFQ3AA8 kEFka3;
    public boolean lw3QOa;
    public final N1vNRFSd nhkrxQ;
    public final UjGBKKw njNibPNp;
    public final UjGBKKw pz7TsV;
    public long qLTwSRg;
    public boolean sRtu3PUY;
    public final int vo5p9AUA;
    public final UjGBKKw vskcqLTQ;
    public long xINpNt2d;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public final Bv3FS zYD7SXW6;
    public final LinkedHashMap zigsCJW;
    public static final MY3jR gzG2nSGx = new MY3jR(null);
    public static final String aunfN = "journal";
    public static final String lxTJQA = "journal.tmp";
    public static final String c7YX1WU9 = "journal.bkp";
    public static final String unpHX = "libcore.io.DiskLruCache";
    public static final String jac3rpKK = "1";
    public static final long egwiL = -1;
    public static final Regex hPPIn = new Regex("[a-z0-9_-]{1,120}");
    public static final String tEbMphw = "CLEAN";
    public static final String vzUOf = "DIRTY";
    public static final String tsE7SX = "REMOVE";
    public static final String rNBr2J6 = "READ";

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst {
        public final boolean[] aXYSYCVY;
        public boolean eLbhX59K;
        public final RFQ3AA8 eszJ2B0a;
        public final /* synthetic */ XbU7b zDWsfFRp;

        public AAnYcst(XbU7b xbU7b, RFQ3AA8 entry) {
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.zDWsfFRp = xbU7b;
            this.eszJ2B0a = entry;
            this.aXYSYCVY = entry.dUI84() ? null : new boolean[xbU7b.gA0EO()];
        }

        public static final Unit oZ7qYn(XbU7b xbU7b, AAnYcst aAnYcst, IOException it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            synchronized (xbU7b) {
                aAnYcst.zDWsfFRp();
            }
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY() {
            XbU7b xbU7b = this.zDWsfFRp;
            synchronized (xbU7b) {
                try {
                    if (this.eLbhX59K) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                        xbU7b.uYRSwDm(this, false);
                    }
                    this.eLbhX59K = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final FsJiNjAN dUI84(int i10) {
            final XbU7b xbU7b = this.zDWsfFRp;
            synchronized (xbU7b) {
                if (this.eLbhX59K) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                    return ZKBAd.eszJ2B0a();
                }
                if (!this.eszJ2B0a.dUI84()) {
                    boolean[] zArr = this.aXYSYCVY;
                    Intrinsics.checkNotNull(zArr);
                    zArr[i10] = true;
                }
                try {
                    return new GU39Hcg(xbU7b.mK94T().rtsRj((UjGBKKw) this.eszJ2B0a.eLbhX59K().get(i10)), new Function1() { // from class: Jq.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XbU7b.AAnYcst.oZ7qYn(xbU7b, this, (IOException) obj);
                        }
                    });
                } catch (FileNotFoundException unused) {
                    return ZKBAd.eszJ2B0a();
                }
            }
        }

        public final void eLbhX59K() {
            XbU7b xbU7b = this.zDWsfFRp;
            synchronized (xbU7b) {
                try {
                    if (this.eLbhX59K) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                        xbU7b.uYRSwDm(this, true);
                    }
                    this.eLbhX59K = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final RFQ3AA8 ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean[] osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public final void zDWsfFRp() {
            if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                if (this.zDWsfFRp.xnFvJEz) {
                    this.zDWsfFRp.uYRSwDm(this, false);
                } else {
                    this.eszJ2B0a.rJCQt16(true);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements Closeable, AutoCloseable {
        public final List gmzPK;
        public final String njNibPNp;
        public final long vo5p9AUA;
        public final /* synthetic */ XbU7b xINpNt2d;
        public final long[] zYD7SXW6;

        public LNd998w(XbU7b xbU7b, String key, long j10, List sources, long[] lengths) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(lengths, "lengths");
            this.xINpNt2d = xbU7b;
            this.njNibPNp = key;
            this.vo5p9AUA = j10;
            this.gmzPK = sources;
            this.zYD7SXW6 = lengths;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator it2 = this.gmzPK.iterator();
            while (it2.hasNext()) {
                Hq.GU39Hcg.osx7Pl0E((Kuh1mAB7) it2.next());
            }
        }

        public final AAnYcst eszJ2B0a() {
            return this.xINpNt2d.rJCQt16(this.njNibPNp, this.vo5p9AUA);
        }

        public final Kuh1mAB7 ivfTYNl(int i10) {
            return (Kuh1mAB7) this.gmzPK.get(i10);
        }

        public final String osx7Pl0E() {
            return this.njNibPNp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Kq.MY3jR {
        public N1vNRFSd(String str) {
            super(str, false, 2, null);
        }

        @Override // Kq.MY3jR
        public long osx7Pl0E() {
            XbU7b xbU7b = XbU7b.this;
            synchronized (xbU7b) {
                if (!xbU7b.cOkM2 || xbU7b.n84TFkA9()) {
                    return -1L;
                }
                try {
                    xbU7b.iQPti();
                } catch (IOException unused) {
                    xbU7b.ytgMq = true;
                }
                try {
                    if (xbU7b.egsKh()) {
                        xbU7b.zlPyDfl();
                        xbU7b.ca3iT = 0;
                    }
                } catch (IOException unused2) {
                    xbU7b.lw3QOa = true;
                    p090cr.XbU7b xbU7b2 = xbU7b.i2VlO;
                    if (xbU7b2 != null) {
                        Hq.GU39Hcg.osx7Pl0E(xbU7b2);
                    }
                    xbU7b.i2VlO = ZKBAd.aXYSYCVY(ZKBAd.eszJ2B0a());
                }
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public final long[] aXYSYCVY;
        public AAnYcst dUI84;
        public final List eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public int oZ7qYn;
        public boolean osx7Pl0E;
        public long rjljd6i;
        public final List zDWsfFRp;
        public final /* synthetic */ XbU7b zPJpxWz;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends U080F {
            public final /* synthetic */ RFQ3AA8 gmzPK;
            public boolean njNibPNp;
            public final /* synthetic */ XbU7b vo5p9AUA;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Kuh1mAB7 kuh1mAB7, XbU7b xbU7b, RFQ3AA8 rfq3aa8) {
                super(kuh1mAB7);
                this.vo5p9AUA = xbU7b;
                this.gmzPK = rfq3aa8;
            }

            @Override // p090cr.U080F, p090cr.Kuh1mAB7, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.njNibPNp) {
                    return;
                }
                this.njNibPNp = true;
                XbU7b xbU7b = this.vo5p9AUA;
                RFQ3AA8 rfq3aa8 = this.gmzPK;
                synchronized (xbU7b) {
                    try {
                        rfq3aa8.uYRSwDm(rfq3aa8.osx7Pl0E() - 1);
                        if (rfq3aa8.osx7Pl0E() == 0 && rfq3aa8.rjljd6i()) {
                            xbU7b.cn2fu(rfq3aa8);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        public RFQ3AA8(XbU7b xbU7b, String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.zPJpxWz = xbU7b;
            this.eszJ2B0a = key;
            this.aXYSYCVY = new long[xbU7b.gA0EO()];
            this.eLbhX59K = new ArrayList();
            this.zDWsfFRp = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int iGA0EO = xbU7b.gA0EO();
            for (int i10 = 0; i10 < iGA0EO; i10++) {
                sb2.append(i10);
                List list = this.eLbhX59K;
                UjGBKKw ujGBKKwBsO5Vo = this.zPJpxWz.bsO5Vo();
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                list.add(ujGBKKwBsO5Vo.yxejkub(string));
                sb2.append(".tmp");
                List list2 = this.zDWsfFRp;
                UjGBKKw ujGBKKwBsO5Vo2 = this.zPJpxWz.bsO5Vo();
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                list2.add(ujGBKKwBsO5Vo2.yxejkub(string2));
                sb2.setLength(length);
            }
        }

        public final AAnYcst aXYSYCVY() {
            return this.dUI84;
        }

        public final boolean dUI84() {
            return this.ivfTYNl;
        }

        public final List eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final List eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final long[] ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final LNd998w jAM6dcNA() {
            XbU7b xbU7b = this.zPJpxWz;
            if (Lx1jI.aXYSYCVY && !Thread.holdsLock(xbU7b)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + xbU7b);
            }
            if (!this.ivfTYNl) {
                return null;
            }
            if (!this.zPJpxWz.xnFvJEz && (this.dUI84 != null || this.osx7Pl0E)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.aXYSYCVY.clone();
            try {
                int iGA0EO = this.zPJpxWz.gA0EO();
                for (int i10 = 0; i10 < iGA0EO; i10++) {
                    arrayList.add(qLLw0g(i10));
                }
                return new LNd998w(this.zPJpxWz, this.eszJ2B0a, this.rjljd6i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Hq.GU39Hcg.osx7Pl0E((Kuh1mAB7) it2.next());
                }
                try {
                    this.zPJpxWz.cn2fu(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void mTWLV(long j10) {
            this.rjljd6i = j10;
        }

        public final long oZ7qYn() {
            return this.rjljd6i;
        }

        public final int osx7Pl0E() {
            return this.oZ7qYn;
        }

        public final void q1ORKN(AAnYcst aAnYcst) {
            this.dUI84 = aAnYcst;
        }

        public final Kuh1mAB7 qLLw0g(int i10) {
            Kuh1mAB7 kuh1mAB7N84TFkA9 = this.zPJpxWz.mK94T().n84TFkA9((UjGBKKw) this.eLbhX59K.get(i10));
            if (this.zPJpxWz.xnFvJEz) {
                return kuh1mAB7N84TFkA9;
            }
            this.oZ7qYn++;
            return new MY3jR(kuh1mAB7N84TFkA9, this.zPJpxWz, this);
        }

        public final void rJCQt16(boolean z10) {
            this.osx7Pl0E = z10;
        }

        public final boolean rjljd6i() {
            return this.osx7Pl0E;
        }

        public final void rtsRj(p090cr.XbU7b writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            for (long j10 : this.aXYSYCVY) {
                writer.bJd1xA(32).cNOKsX(j10);
            }
        }

        public final void uTIfLNK0(List strings) throws IOException {
            Intrinsics.checkNotNullParameter(strings, "strings");
            if (strings.size() != this.zPJpxWz.gA0EO()) {
                zPJpxWz(strings);
                throw new KotlinNothingValueException();
            }
            try {
                int size = strings.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.aXYSYCVY[i10] = Long.parseLong((String) strings.get(i10));
                }
            } catch (NumberFormatException unused) {
                zPJpxWz(strings);
                throw new KotlinNothingValueException();
            }
        }

        public final void uYRSwDm(int i10) {
            this.oZ7qYn = i10;
        }

        public final void yxejkub(boolean z10) {
            this.ivfTYNl = z10;
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public final Void zPJpxWz(List list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Iterator, KMutableIterator {
        public LNd998w gmzPK;
        public final Iterator njNibPNp;
        public LNd998w vo5p9AUA;

        public W7Cnq5() {
            Iterator it2 = new ArrayList(XbU7b.this.eTQUrp().values()).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            this.njNibPNp = it2;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public LNd998w next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            LNd998w lNd998w = this.vo5p9AUA;
            this.gmzPK = lNd998w;
            this.vo5p9AUA = null;
            Intrinsics.checkNotNull(lNd998w);
            return lNd998w;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            LNd998w lNd998wJAM6dcNA;
            if (this.vo5p9AUA != null) {
                return true;
            }
            XbU7b xbU7b = XbU7b.this;
            synchronized (xbU7b) {
                if (xbU7b.n84TFkA9()) {
                    return false;
                }
                while (this.njNibPNp.hasNext()) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.njNibPNp.next();
                    if (rfq3aa8 != null && (lNd998wJAM6dcNA = rfq3aa8.jAM6dcNA()) != null) {
                        this.vo5p9AUA = lNd998wJAM6dcNA;
                        return true;
                    }
                }
                Unit unit = Unit.INSTANCE;
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            LNd998w lNd998w = this.gmzPK;
            if (lNd998w == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                XbU7b.this.gbFHS2(lNd998w.osx7Pl0E());
            } catch (IOException unused) {
            } finally {
                this.gmzPK = null;
            }
        }
    }

    /* JADX INFO: renamed from: Jq.XbU7b$XbU7b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0100XbU7b extends VVpVRy {
        public C0100XbU7b(Bv3FS bv3FS) {
            super(bv3FS);
        }

        @Override // p090cr.VVpVRy, p090cr.Bv3FS
        public FsJiNjAN oyaOvpOs(UjGBKKw file, boolean z10) {
            Intrinsics.checkNotNullParameter(file, "file");
            UjGBKKw ujGBKKwQ1ORKN = file.q1ORKN();
            if (ujGBKKwQ1ORKN != null) {
                dUI84(ujGBKKwQ1ORKN);
            }
            return super.oyaOvpOs(file, z10);
        }
    }

    public XbU7b(Bv3FS fileSystem, UjGBKKw directory, int i10, int i11, long j10, Kq.LNd998w taskRunner) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.njNibPNp = directory;
        this.vo5p9AUA = i10;
        this.gmzPK = i11;
        this.zYD7SXW6 = new C0100XbU7b(fileSystem);
        this.xINpNt2d = j10;
        this.zigsCJW = new LinkedHashMap(0, 0.75f, true);
        this.kEFka3 = taskRunner.qLLw0g();
        this.nhkrxQ = new N1vNRFSd(Lx1jI.eLbhX59K + " Cache");
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.fdmP9GD = directory.yxejkub(aunfN);
        this.vskcqLTQ = directory.yxejkub(lxTJQA);
        this.pz7TsV = directory.yxejkub(c7YX1WU9);
    }

    public static final Unit fIz14cTt(XbU7b xbU7b, IOException it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (!Lx1jI.aXYSYCVY || Thread.holdsLock(xbU7b)) {
            xbU7b.bBHqyf = true;
            return Unit.INSTANCE;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + xbU7b);
    }

    public static /* synthetic */ AAnYcst jAM6dcNA(XbU7b xbU7b, String str, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = egwiL;
        }
        return xbU7b.rJCQt16(str, j10);
    }

    public final synchronized Iterator ajI4U() {
        z3luKc();
        return new W7Cnq5();
    }

    public final UjGBKKw bsO5Vo() {
        return this.njNibPNp;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        AAnYcst aAnYcstAXYSYCVY;
        try {
            if (this.cOkM2 && !this.sRtu3PUY) {
                Collection collectionValues = this.zigsCJW.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                for (RFQ3AA8 rfq3aa8 : (RFQ3AA8[]) collectionValues.toArray(new RFQ3AA8[0])) {
                    Intrinsics.checkNotNull(rfq3aa8);
                    if (rfq3aa8.aXYSYCVY() != null && (aAnYcstAXYSYCVY = rfq3aa8.aXYSYCVY()) != null) {
                        aAnYcstAXYSYCVY.zDWsfFRp();
                    }
                }
                iQPti();
                p090cr.XbU7b xbU7b = this.i2VlO;
                if (xbU7b != null) {
                    Hq.GU39Hcg.osx7Pl0E(xbU7b);
                }
                this.i2VlO = null;
                this.sRtu3PUY = true;
                return;
            }
            this.sRtu3PUY = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final boolean cn2fu(RFQ3AA8 entry) {
        p090cr.XbU7b xbU7b;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.xnFvJEz) {
            if (entry.osx7Pl0E() > 0 && (xbU7b = this.i2VlO) != null) {
                xbU7b.p5ixf7A(vzUOf);
                xbU7b.bJd1xA(32);
                xbU7b.p5ixf7A(entry.zDWsfFRp());
                xbU7b.bJd1xA(10);
                xbU7b.flush();
            }
            if (entry.osx7Pl0E() > 0 || entry.aXYSYCVY() != null) {
                entry.rJCQt16(true);
                return true;
            }
        }
        AAnYcst aAnYcstAXYSYCVY = entry.aXYSYCVY();
        if (aAnYcstAXYSYCVY != null) {
            aAnYcstAXYSYCVY.zDWsfFRp();
        }
        int i10 = this.gmzPK;
        for (int i11 = 0; i11 < i10; i11++) {
            Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, (UjGBKKw) entry.eszJ2B0a().get(i11));
            this.dNE3s -= entry.ivfTYNl()[i11];
            entry.ivfTYNl()[i11] = 0;
        }
        this.ca3iT++;
        p090cr.XbU7b xbU7b2 = this.i2VlO;
        if (xbU7b2 != null) {
            xbU7b2.p5ixf7A(tsE7SX);
            xbU7b2.bJd1xA(32);
            xbU7b2.p5ixf7A(entry.zDWsfFRp());
            xbU7b2.bJd1xA(10);
        }
        this.zigsCJW.remove(entry.zDWsfFRp());
        if (egsKh()) {
            Kq.RFQ3AA8.uTIfLNK0(this.kEFka3, this.nhkrxQ, 0L, 2, null);
        }
        return true;
    }

    public final LinkedHashMap eTQUrp() {
        return this.zigsCJW;
    }

    public final boolean egsKh() {
        int i10 = this.ca3iT;
        return i10 >= 2000 && i10 >= this.zigsCJW.size();
    }

    public final p090cr.XbU7b f4bPf() {
        return ZKBAd.aXYSYCVY(new GU39Hcg(this.zYD7SXW6.eszJ2B0a(this.fdmP9GD), new Function1() { // from class: Jq.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.fIz14cTt(this.njNibPNp, (IOException) obj);
            }
        }));
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.cOkM2) {
            uTIfLNK0();
            iQPti();
            p090cr.XbU7b xbU7b = this.i2VlO;
            Intrinsics.checkNotNull(xbU7b);
            xbU7b.flush();
        }
    }

    public final int gA0EO() {
        return this.gmzPK;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    public final void gOqrBax() throws Throwable {
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(this.zYD7SXW6.n84TFkA9(this.fdmP9GD));
        try {
            String strLAA5v0F = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F2 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F3 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F4 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F5 = w7Cnq5ELbhX59K.lAA5v0F();
            if (!Intrinsics.areEqual(unpHX, strLAA5v0F) || !Intrinsics.areEqual(jac3rpKK, strLAA5v0F2) || !Intrinsics.areEqual(String.valueOf(this.vo5p9AUA), strLAA5v0F3) || !Intrinsics.areEqual(String.valueOf(this.gmzPK), strLAA5v0F4) || strLAA5v0F5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strLAA5v0F + ", " + strLAA5v0F2 + ", " + strLAA5v0F4 + ", " + strLAA5v0F5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    wZvYQ(w7Cnq5ELbhX59K.lAA5v0F());
                    i10++;
                } catch (EOFException unused) {
                    this.ca3iT = i10 - this.zigsCJW.size();
                    if (w7Cnq5ELbhX59K.d3penA()) {
                        p090cr.XbU7b xbU7b = this.i2VlO;
                        if (xbU7b != null) {
                            Hq.GU39Hcg.osx7Pl0E(xbU7b);
                        }
                        this.i2VlO = f4bPf();
                    } else {
                        zlPyDfl();
                    }
                    Unit unit = Unit.INSTANCE;
                    if (w7Cnq5ELbhX59K != null) {
                        try {
                            w7Cnq5ELbhX59K.close();
                        } catch (Throwable th2) {
                            th = th2;
                            if (th != null) {
                                throw th;
                            }
                        }
                    }
                    th = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (w7Cnq5ELbhX59K != null) {
                try {
                    w7Cnq5ELbhX59K.close();
                } catch (Throwable th4) {
                    ExceptionsKt.addSuppressed(th, th4);
                }
            }
            if (th != null) {
                throw th;
            }
        }
    }

    public final synchronized boolean gbFHS2(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        z3luKc();
        uTIfLNK0();
        k1RnCK1W(key);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zigsCJW.get(key);
        if (rfq3aa8 == null) {
            return false;
        }
        boolean zCn2fu = cn2fu(rfq3aa8);
        if (zCn2fu && this.dNE3s <= this.xINpNt2d) {
            this.ytgMq = false;
        }
        return zCn2fu;
    }

    public final void iQPti() {
        while (this.dNE3s > this.xINpNt2d) {
            if (!qCP0O()) {
                return;
            }
        }
        this.ytgMq = false;
    }

    public final synchronized boolean isClosed() {
        return this.sRtu3PUY;
    }

    public final synchronized long jdF33N() {
        return this.xINpNt2d;
    }

    public final void k1RnCK1W(String str) {
        if (hPPIn.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + Typography.quote).toString());
    }

    public final Bv3FS mK94T() {
        return this.zYD7SXW6;
    }

    public final boolean n84TFkA9() {
        return this.sRtu3PUY;
    }

    public final synchronized LNd998w oyaOvpOs(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        z3luKc();
        uTIfLNK0();
        k1RnCK1W(key);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zigsCJW.get(key);
        if (rfq3aa8 == null) {
            return null;
        }
        LNd998w lNd998wJAM6dcNA = rfq3aa8.jAM6dcNA();
        if (lNd998wJAM6dcNA == null) {
            return null;
        }
        this.ca3iT++;
        p090cr.XbU7b xbU7b = this.i2VlO;
        Intrinsics.checkNotNull(xbU7b);
        xbU7b.p5ixf7A(rNBr2J6).bJd1xA(32).p5ixf7A(key).bJd1xA(10);
        if (egsKh()) {
            Kq.RFQ3AA8.uTIfLNK0(this.kEFka3, this.nhkrxQ, 0L, 2, null);
        }
        return lNd998wJAM6dcNA;
    }

    public final boolean qCP0O() {
        for (Object obj : this.zigsCJW.values()) {
            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            if (!rfq3aa8.rjljd6i()) {
                cn2fu(rfq3aa8);
                return true;
            }
        }
        return false;
    }

    public final synchronized AAnYcst rJCQt16(String key, long j10) {
        Intrinsics.checkNotNullParameter(key, "key");
        z3luKc();
        uTIfLNK0();
        k1RnCK1W(key);
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zigsCJW.get(key);
        if (j10 != egwiL && (rfq3aa8 == null || rfq3aa8.oZ7qYn() != j10)) {
            return null;
        }
        if ((rfq3aa8 != null ? rfq3aa8.aXYSYCVY() : null) != null) {
            return null;
        }
        if (rfq3aa8 != null && rfq3aa8.osx7Pl0E() != 0) {
            return null;
        }
        if (!this.ytgMq && !this.lw3QOa) {
            p090cr.XbU7b xbU7b = this.i2VlO;
            Intrinsics.checkNotNull(xbU7b);
            xbU7b.p5ixf7A(vzUOf).bJd1xA(32).p5ixf7A(key).bJd1xA(10);
            xbU7b.flush();
            if (this.bBHqyf) {
                return null;
            }
            if (rfq3aa8 == null) {
                rfq3aa8 = new RFQ3AA8(this, key);
                this.zigsCJW.put(key, rfq3aa8);
            }
            AAnYcst aAnYcst = new AAnYcst(this, rfq3aa8);
            rfq3aa8.q1ORKN(aAnYcst);
            return aAnYcst;
        }
        Kq.RFQ3AA8.uTIfLNK0(this.kEFka3, this.nhkrxQ, 0L, 2, null);
        return null;
    }

    public final void rrOpSI() {
        Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, this.vskcqLTQ);
        Iterator it2 = this.zigsCJW.values().iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) next;
            int i10 = 0;
            if (rfq3aa8.aXYSYCVY() == null) {
                int i11 = this.gmzPK;
                while (i10 < i11) {
                    this.dNE3s += rfq3aa8.ivfTYNl()[i10];
                    i10++;
                }
            } else {
                rfq3aa8.q1ORKN(null);
                int i12 = this.gmzPK;
                while (i10 < i12) {
                    Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, (UjGBKKw) rfq3aa8.eszJ2B0a().get(i10));
                    Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, (UjGBKKw) rfq3aa8.eLbhX59K().get(i10));
                    i10++;
                }
                it2.remove();
            }
        }
    }

    public final synchronized void rtsRj() {
        try {
            z3luKc();
            Collection collectionValues = this.zigsCJW.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (RFQ3AA8 rfq3aa8 : (RFQ3AA8[]) collectionValues.toArray(new RFQ3AA8[0])) {
                Intrinsics.checkNotNull(rfq3aa8);
                cn2fu(rfq3aa8);
            }
            this.ytgMq = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long size() {
        z3luKc();
        return this.dNE3s;
    }

    public final synchronized void uTIfLNK0() {
        if (this.sRtu3PUY) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void uYRSwDm(AAnYcst editor, boolean z10) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        RFQ3AA8 rfq3aa8IvfTYNl = editor.ivfTYNl();
        if (!Intrinsics.areEqual(rfq3aa8IvfTYNl.aXYSYCVY(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z10 && !rfq3aa8IvfTYNl.dUI84()) {
            int i10 = this.gmzPK;
            for (int i11 = 0; i11 < i10; i11++) {
                boolean[] zArrOsx7Pl0E = editor.osx7Pl0E();
                Intrinsics.checkNotNull(zArrOsx7Pl0E);
                if (!zArrOsx7Pl0E[i11]) {
                    editor.aXYSYCVY();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                }
                if (!this.zYD7SXW6.uTIfLNK0((UjGBKKw) rfq3aa8IvfTYNl.eLbhX59K().get(i11))) {
                    editor.aXYSYCVY();
                    return;
                }
            }
        }
        int i12 = this.gmzPK;
        for (int i13 = 0; i13 < i12; i13++) {
            UjGBKKw ujGBKKw = (UjGBKKw) rfq3aa8IvfTYNl.eLbhX59K().get(i13);
            if (!z10 || rfq3aa8IvfTYNl.rjljd6i()) {
                Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, ujGBKKw);
            } else if (this.zYD7SXW6.uTIfLNK0(ujGBKKw)) {
                UjGBKKw ujGBKKw2 = (UjGBKKw) rfq3aa8IvfTYNl.eszJ2B0a().get(i13);
                this.zYD7SXW6.osx7Pl0E(ujGBKKw, ujGBKKw2);
                long j10 = rfq3aa8IvfTYNl.ivfTYNl()[i13];
                Long lZDWsfFRp = this.zYD7SXW6.yxejkub(ujGBKKw2).zDWsfFRp();
                long jLongValue = lZDWsfFRp != null ? lZDWsfFRp.longValue() : 0L;
                rfq3aa8IvfTYNl.ivfTYNl()[i13] = jLongValue;
                this.dNE3s = (this.dNE3s - j10) + jLongValue;
            }
        }
        rfq3aa8IvfTYNl.q1ORKN(null);
        if (rfq3aa8IvfTYNl.rjljd6i()) {
            cn2fu(rfq3aa8IvfTYNl);
            return;
        }
        this.ca3iT++;
        p090cr.XbU7b xbU7b = this.i2VlO;
        Intrinsics.checkNotNull(xbU7b);
        if (rfq3aa8IvfTYNl.dUI84() || z10) {
            rfq3aa8IvfTYNl.yxejkub(true);
            xbU7b.p5ixf7A(tEbMphw).bJd1xA(32);
            xbU7b.p5ixf7A(rfq3aa8IvfTYNl.zDWsfFRp());
            rfq3aa8IvfTYNl.rtsRj(xbU7b);
            xbU7b.bJd1xA(10);
            if (z10) {
                long j11 = this.qLTwSRg;
                this.qLTwSRg = 1 + j11;
                rfq3aa8IvfTYNl.mTWLV(j11);
            }
        } else {
            this.zigsCJW.remove(rfq3aa8IvfTYNl.zDWsfFRp());
            xbU7b.p5ixf7A(tsE7SX).bJd1xA(32);
            xbU7b.p5ixf7A(rfq3aa8IvfTYNl.zDWsfFRp());
            xbU7b.bJd1xA(10);
        }
        xbU7b.flush();
        if (this.dNE3s > this.xINpNt2d || egsKh()) {
            Kq.RFQ3AA8.uTIfLNK0(this.kEFka3, this.nhkrxQ, 0L, 2, null);
        }
    }

    public final void wZvYQ(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ' ', i10, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String str2 = tsE7SX;
            if (iIndexOf$default == str2.length() && StringsKt.startsWith$default(str, str2, false, 2, (Object) null)) {
                this.zigsCJW.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.zigsCJW.get(strSubstring);
        if (rfq3aa8 == null) {
            rfq3aa8 = new RFQ3AA8(this, strSubstring);
            this.zigsCJW.put(strSubstring, rfq3aa8);
        }
        if (iIndexOf$default2 != -1) {
            String str3 = tEbMphw;
            if (iIndexOf$default == str3.length() && StringsKt.startsWith$default(str, str3, false, 2, (Object) null)) {
                String strSubstring2 = str.substring(iIndexOf$default2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                List listSplit$default = StringsKt.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
                rfq3aa8.yxejkub(true);
                rfq3aa8.q1ORKN(null);
                rfq3aa8.uTIfLNK0(listSplit$default);
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str4 = vzUOf;
            if (iIndexOf$default == str4.length() && StringsKt.startsWith$default(str, str4, false, 2, (Object) null)) {
                rfq3aa8.q1ORKN(new AAnYcst(this, rfq3aa8));
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str5 = rNBr2J6;
            if (iIndexOf$default == str5.length() && StringsKt.startsWith$default(str, str5, false, 2, (Object) null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final void yxejkub() throws IOException {
        close();
        Hq.GU39Hcg.oZ7qYn(this.zYD7SXW6, this.njNibPNp);
    }

    public final synchronized void z3luKc() {
        try {
            if (Lx1jI.aXYSYCVY && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.cOkM2) {
                return;
            }
            if (this.zYD7SXW6.uTIfLNK0(this.pz7TsV)) {
                if (this.zYD7SXW6.uTIfLNK0(this.fdmP9GD)) {
                    this.zYD7SXW6.qLLw0g(this.pz7TsV);
                } else {
                    this.zYD7SXW6.osx7Pl0E(this.pz7TsV, this.fdmP9GD);
                }
            }
            this.xnFvJEz = Hq.GU39Hcg.c1pvtY(this.zYD7SXW6, this.pz7TsV);
            if (this.zYD7SXW6.uTIfLNK0(this.fdmP9GD)) {
                try {
                    gOqrBax();
                    rrOpSI();
                    this.cOkM2 = true;
                    return;
                } catch (IOException e10) {
                    okhttp3.internal.platform.RFQ3AA8.eszJ2B0a.ivfTYNl().q1ORKN("DiskLruCache " + this.njNibPNp + " is corrupt: " + e10.getMessage() + ", removing", 5, e10);
                    try {
                        yxejkub();
                        this.sRtu3PUY = false;
                        zlPyDfl();
                        this.cOkM2 = true;
                    } catch (Throwable th2) {
                        this.sRtu3PUY = false;
                        throw th2;
                    }
                }
            }
            zlPyDfl();
            this.cOkM2 = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized void zlPyDfl() {
        Throwable th2;
        try {
            p090cr.XbU7b xbU7b = this.i2VlO;
            if (xbU7b != null) {
                xbU7b.close();
            }
            p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(this.zYD7SXW6.oyaOvpOs(this.vskcqLTQ, false));
            try {
                xbU7bAXYSYCVY.p5ixf7A(unpHX).bJd1xA(10);
                xbU7bAXYSYCVY.p5ixf7A(jac3rpKK).bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.vo5p9AUA).bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.gmzPK).bJd1xA(10);
                xbU7bAXYSYCVY.bJd1xA(10);
                for (Object obj : this.zigsCJW.values()) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                    if (rfq3aa8.aXYSYCVY() != null) {
                        xbU7bAXYSYCVY.p5ixf7A(vzUOf).bJd1xA(32);
                        xbU7bAXYSYCVY.p5ixf7A(rfq3aa8.zDWsfFRp());
                        xbU7bAXYSYCVY.bJd1xA(10);
                    } else {
                        xbU7bAXYSYCVY.p5ixf7A(tEbMphw).bJd1xA(32);
                        xbU7bAXYSYCVY.p5ixf7A(rfq3aa8.zDWsfFRp());
                        rfq3aa8.rtsRj(xbU7bAXYSYCVY);
                        xbU7bAXYSYCVY.bJd1xA(10);
                    }
                }
                Unit unit = Unit.INSTANCE;
                if (xbU7bAXYSYCVY != null) {
                    try {
                        xbU7bAXYSYCVY.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                th2 = null;
            } catch (Throwable th4) {
                if (xbU7bAXYSYCVY != null) {
                    try {
                        xbU7bAXYSYCVY.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th4, th5);
                    }
                }
                th2 = th4;
            }
            if (th2 != null) {
                throw th2;
            }
            if (this.zYD7SXW6.uTIfLNK0(this.fdmP9GD)) {
                this.zYD7SXW6.osx7Pl0E(this.fdmP9GD, this.pz7TsV);
                this.zYD7SXW6.osx7Pl0E(this.vskcqLTQ, this.fdmP9GD);
                Hq.GU39Hcg.rjljd6i(this.zYD7SXW6, this.pz7TsV);
            } else {
                this.zYD7SXW6.osx7Pl0E(this.vskcqLTQ, this.fdmP9GD);
            }
            p090cr.XbU7b xbU7b2 = this.i2VlO;
            if (xbU7b2 != null) {
                Hq.GU39Hcg.osx7Pl0E(xbU7b2);
            }
            this.i2VlO = f4bPf();
            this.bBHqyf = false;
            this.lw3QOa = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }
}
