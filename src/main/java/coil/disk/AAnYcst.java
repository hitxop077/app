package coil.disk;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import p090cr.Bv3FS;
import p090cr.FsJiNjAN;
import p090cr.UjGBKKw;
import p090cr.VVpVRy;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements Closeable, Flushable, AutoCloseable {
    public boolean bBHqyf;
    public boolean cOkM2;
    public p090cr.XbU7b ca3iT;
    public final QLaNltKD dNE3s;
    public final UjGBKKw fdmP9GD;
    public final int gmzPK;
    public long i2VlO;
    public final N1vNRFSd lw3QOa;
    public final UjGBKKw njNibPNp;
    public final LinkedHashMap pz7TsV;
    public boolean sRtu3PUY;
    public final long vo5p9AUA;
    public final UjGBKKw vskcqLTQ;
    public final UjGBKKw xINpNt2d;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public final int zYD7SXW6;
    public int zigsCJW;
    public static final MY3jR qLTwSRg = new MY3jR(null);
    public static final Regex kEFka3 = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: coil.disk.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0804AAnYcst {
        public boolean aXYSYCVY;
        public final boolean[] eLbhX59K;
        public final RFQ3AA8 eszJ2B0a;

        public C0804AAnYcst(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
            this.eLbhX59K = new boolean[AAnYcst.this.zYD7SXW6];
        }

        public final void aXYSYCVY() {
            zDWsfFRp(true);
        }

        public final RFQ3AA8 dUI84() {
            return this.eszJ2B0a;
        }

        public final LNd998w eLbhX59K() {
            LNd998w lNd998wMK94T;
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                aXYSYCVY();
                lNd998wMK94T = aAnYcst.mK94T(this.eszJ2B0a.zDWsfFRp());
            }
            return lNd998wMK94T;
        }

        public final void eszJ2B0a() {
            zDWsfFRp(false);
        }

        public final void ivfTYNl() {
            if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                this.eszJ2B0a.uTIfLNK0(true);
            }
        }

        public final boolean[] oZ7qYn() {
            return this.eLbhX59K;
        }

        public final UjGBKKw osx7Pl0E(int i10) {
            UjGBKKw ujGBKKw;
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                if (this.aXYSYCVY) {
                    throw new IllegalStateException("editor is closed");
                }
                this.eLbhX59K[i10] = true;
                Object obj = this.eszJ2B0a.eLbhX59K().get(i10);
                coil.util.N1vNRFSd.eszJ2B0a(aAnYcst.lw3QOa, (UjGBKKw) obj);
                ujGBKKw = (UjGBKKw) obj;
            }
            return ujGBKKw;
        }

        public final void zDWsfFRp(boolean z10) {
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                try {
                    if (this.aXYSYCVY) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                        aAnYcst.oyaOvpOs(this, z10);
                    }
                    this.aXYSYCVY = true;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements Closeable, AutoCloseable {
        public final RFQ3AA8 njNibPNp;
        public boolean vo5p9AUA;

        public LNd998w(RFQ3AA8 rfq3aa8) {
            this.njNibPNp = rfq3aa8;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                try {
                    RFQ3AA8 rfq3aa8 = this.njNibPNp;
                    rfq3aa8.qLLw0g(rfq3aa8.osx7Pl0E() - 1);
                    if (this.njNibPNp.osx7Pl0E() == 0 && this.njNibPNp.oZ7qYn()) {
                        aAnYcst.rrOpSI(this.njNibPNp);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final C0804AAnYcst eszJ2B0a() {
            C0804AAnYcst c0804AAnYcstBsO5Vo;
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                close();
                c0804AAnYcstBsO5Vo = aAnYcst.bsO5Vo(this.njNibPNp.zDWsfFRp());
            }
            return c0804AAnYcstBsO5Vo;
        }

        public final UjGBKKw ivfTYNl(int i10) {
            if (this.vo5p9AUA) {
                throw new IllegalStateException("snapshot is closed");
            }
            return (UjGBKKw) this.njNibPNp.eszJ2B0a().get(i10);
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
    public static final class N1vNRFSd extends VVpVRy {
        public N1vNRFSd(Bv3FS bv3FS) {
            super(bv3FS);
        }

        @Override // p090cr.VVpVRy, p090cr.Bv3FS
        public FsJiNjAN oyaOvpOs(UjGBKKw ujGBKKw, boolean z10) {
            UjGBKKw ujGBKKwQ1ORKN = ujGBKKw.q1ORKN();
            if (ujGBKKwQ1ORKN != null) {
                dUI84(ujGBKKwQ1ORKN);
            }
            return super.oyaOvpOs(ujGBKKw, z10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public final long[] aXYSYCVY;
        public C0804AAnYcst dUI84;
        public final ArrayList eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public int oZ7qYn;
        public boolean osx7Pl0E;
        public final ArrayList zDWsfFRp;

        public RFQ3AA8(String str) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = new long[AAnYcst.this.zYD7SXW6];
            this.eLbhX59K = new ArrayList(AAnYcst.this.zYD7SXW6);
            this.zDWsfFRp = new ArrayList(AAnYcst.this.zYD7SXW6);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = AAnYcst.this.zYD7SXW6;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.eLbhX59K.add(AAnYcst.this.njNibPNp.yxejkub(sb2.toString()));
                sb2.append(".tmp");
                this.zDWsfFRp.add(AAnYcst.this.njNibPNp.yxejkub(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final C0804AAnYcst aXYSYCVY() {
            return this.dUI84;
        }

        public final boolean dUI84() {
            return this.ivfTYNl;
        }

        public final ArrayList eLbhX59K() {
            return this.zDWsfFRp;
        }

        public final ArrayList eszJ2B0a() {
            return this.eLbhX59K;
        }

        public final long[] ivfTYNl() {
            return this.aXYSYCVY;
        }

        public final boolean oZ7qYn() {
            return this.osx7Pl0E;
        }

        public final int osx7Pl0E() {
            return this.oZ7qYn;
        }

        public final void q1ORKN(boolean z10) {
            this.ivfTYNl = z10;
        }

        public final void qLLw0g(int i10) {
            this.oZ7qYn = i10;
        }

        public final void rjljd6i(C0804AAnYcst c0804AAnYcst) {
            this.dUI84 = c0804AAnYcst;
        }

        public final void uTIfLNK0(boolean z10) {
            this.osx7Pl0E = z10;
        }

        public final LNd998w uYRSwDm() {
            if (!this.ivfTYNl || this.dUI84 != null || this.osx7Pl0E) {
                return null;
            }
            ArrayList arrayList = this.eLbhX59K;
            AAnYcst aAnYcst = AAnYcst.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!aAnYcst.lw3QOa.uTIfLNK0((UjGBKKw) arrayList.get(i10))) {
                    try {
                        aAnYcst.rrOpSI(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.oZ7qYn++;
            return AAnYcst.this.new LNd998w(this);
        }

        public final void yxejkub(p090cr.XbU7b xbU7b) {
            for (long j10 : this.aXYSYCVY) {
                xbU7b.bJd1xA(32).cNOKsX(j10);
            }
        }

        public final String zDWsfFRp() {
            return this.eszJ2B0a;
        }

        public final void zPJpxWz(List list) throws IOException {
            if (list.size() != AAnYcst.this.zYD7SXW6) {
                throw new IOException("unexpected journal line: " + list);
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.aXYSYCVY[i10] = Long.parseLong((String) list.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((IOException) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(IOException iOException) {
            AAnYcst.this.bBHqyf = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            synchronized (aAnYcst) {
                try {
                    if (!aAnYcst.xnFvJEz || aAnYcst.cOkM2) {
                        return Unit.INSTANCE;
                    }
                    try {
                        aAnYcst.wZvYQ();
                    } catch (IOException unused) {
                        aAnYcst.sRtu3PUY = true;
                    }
                    try {
                        if (aAnYcst.jdF33N()) {
                            aAnYcst.gbFHS2();
                        }
                    } catch (IOException unused2) {
                        aAnYcst.ytgMq = true;
                        aAnYcst.ca3iT = ZKBAd.aXYSYCVY(ZKBAd.eszJ2B0a());
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Bv3FS bv3FS, UjGBKKw ujGBKKw, kotlinx.coroutines.UjGBKKw ujGBKKw2, long j10, int i10, int i11) {
        this.njNibPNp = ujGBKKw;
        this.vo5p9AUA = j10;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.xINpNt2d = ujGBKKw.yxejkub("journal");
        this.fdmP9GD = ujGBKKw.yxejkub("journal.tmp");
        this.vskcqLTQ = ujGBKKw.yxejkub("journal.bkp");
        this.pz7TsV = new LinkedHashMap(0, 0.75f, true);
        this.dNE3s = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(ujGBKKw2.gA0EO(1)));
        this.lw3QOa = new N1vNRFSd(bv3FS);
    }

    public final synchronized C0804AAnYcst bsO5Vo(String str) {
        rtsRj();
        zlPyDfl(str);
        eTQUrp();
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.pz7TsV.get(str);
        if ((rfq3aa8 != null ? rfq3aa8.aXYSYCVY() : null) != null) {
            return null;
        }
        if (rfq3aa8 != null && rfq3aa8.osx7Pl0E() != 0) {
            return null;
        }
        if (!this.sRtu3PUY && !this.ytgMq) {
            p090cr.XbU7b xbU7b = this.ca3iT;
            Intrinsics.checkNotNull(xbU7b);
            xbU7b.p5ixf7A("DIRTY");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(str);
            xbU7b.bJd1xA(10);
            xbU7b.flush();
            if (this.bBHqyf) {
                return null;
            }
            if (rfq3aa8 == null) {
                rfq3aa8 = new RFQ3AA8(str);
                this.pz7TsV.put(str, rfq3aa8);
            }
            C0804AAnYcst c0804AAnYcst = new C0804AAnYcst(rfq3aa8);
            rfq3aa8.rjljd6i(c0804AAnYcst);
            return c0804AAnYcst;
        }
        gA0EO();
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.xnFvJEz && !this.cOkM2) {
                for (RFQ3AA8 rfq3aa8 : (RFQ3AA8[]) this.pz7TsV.values().toArray(new RFQ3AA8[0])) {
                    C0804AAnYcst c0804AAnYcstAXYSYCVY = rfq3aa8.aXYSYCVY();
                    if (c0804AAnYcstAXYSYCVY != null) {
                        c0804AAnYcstAXYSYCVY.ivfTYNl();
                    }
                }
                wZvYQ();
                YcaGN.osx7Pl0E(this.dNE3s, null, 1, null);
                p090cr.XbU7b xbU7b = this.ca3iT;
                Intrinsics.checkNotNull(xbU7b);
                xbU7b.close();
                this.ca3iT = null;
                this.cOkM2 = true;
                return;
            }
            this.cOkM2 = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void eTQUrp() {
        try {
            if (this.xnFvJEz) {
                return;
            }
            this.lw3QOa.qLLw0g(this.fdmP9GD);
            if (this.lw3QOa.uTIfLNK0(this.vskcqLTQ)) {
                if (this.lw3QOa.uTIfLNK0(this.xINpNt2d)) {
                    this.lw3QOa.qLLw0g(this.vskcqLTQ);
                } else {
                    this.lw3QOa.osx7Pl0E(this.vskcqLTQ, this.xINpNt2d);
                }
            }
            if (this.lw3QOa.uTIfLNK0(this.xINpNt2d)) {
                try {
                    f4bPf();
                    egsKh();
                    this.xnFvJEz = true;
                    return;
                } catch (IOException unused) {
                    try {
                        n84TFkA9();
                        this.cOkM2 = false;
                        gbFHS2();
                        this.xnFvJEz = true;
                    } catch (Throwable th2) {
                        this.cOkM2 = false;
                        throw th2;
                    }
                }
            }
            gbFHS2();
            this.xnFvJEz = true;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void egsKh() {
        Iterator it2 = this.pz7TsV.values().iterator();
        long j10 = 0;
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
            int i10 = 0;
            if (rfq3aa8.aXYSYCVY() == null) {
                int i11 = this.zYD7SXW6;
                while (i10 < i11) {
                    j10 += rfq3aa8.ivfTYNl()[i10];
                    i10++;
                }
            } else {
                rfq3aa8.rjljd6i(null);
                int i12 = this.zYD7SXW6;
                while (i10 < i12) {
                    this.lw3QOa.qLLw0g((UjGBKKw) rfq3aa8.eszJ2B0a().get(i10));
                    this.lw3QOa.qLLw0g((UjGBKKw) rfq3aa8.eLbhX59K().get(i10));
                    i10++;
                }
                it2.remove();
            }
        }
        this.i2VlO = j10;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    public final void f4bPf() throws Throwable {
        Unit unit;
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(this.lw3QOa.n84TFkA9(this.xINpNt2d));
        Throwable th2 = null;
        try {
            String strLAA5v0F = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F2 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F3 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F4 = w7Cnq5ELbhX59K.lAA5v0F();
            String strLAA5v0F5 = w7Cnq5ELbhX59K.lAA5v0F();
            if (!Intrinsics.areEqual("libcore.io.DiskLruCache", strLAA5v0F) || !Intrinsics.areEqual("1", strLAA5v0F2) || !Intrinsics.areEqual(String.valueOf(this.gmzPK), strLAA5v0F3) || !Intrinsics.areEqual(String.valueOf(this.zYD7SXW6), strLAA5v0F4) || strLAA5v0F5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strLAA5v0F + ", " + strLAA5v0F2 + ", " + strLAA5v0F3 + ", " + strLAA5v0F4 + ", " + strLAA5v0F5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    fIz14cTt(w7Cnq5ELbhX59K.lAA5v0F());
                    i10++;
                } catch (EOFException unused) {
                    this.zigsCJW = i10 - this.pz7TsV.size();
                    if (w7Cnq5ELbhX59K.d3penA()) {
                        this.ca3iT = z3luKc();
                    } else {
                        gbFHS2();
                    }
                    unit = Unit.INSTANCE;
                    if (w7Cnq5ELbhX59K != null) {
                        try {
                            w7Cnq5ELbhX59K.close();
                        } catch (Throwable th3) {
                            th2 = th3;
                        }
                    }
                    if (th2 == null) {
                        throw th2;
                    }
                    Intrinsics.checkNotNull(unit);
                }
            }
        } catch (Throwable th4) {
            if (w7Cnq5ELbhX59K != null) {
                try {
                    w7Cnq5ELbhX59K.close();
                } catch (Throwable th5) {
                    ExceptionsKt.addSuppressed(th4, th5);
                }
            }
            th2 = th4;
            unit = null;
            if (th2 == null) {
                throw th2;
            }
            Intrinsics.checkNotNull(unit);
        }
    }

    public final void fIz14cTt(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf$default + 1;
        int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, ' ', i10, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (iIndexOf$default == 6 && StringsKt.startsWith$default(str, "REMOVE", false, 2, (Object) null)) {
                this.pz7TsV.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        LinkedHashMap linkedHashMap = this.pz7TsV;
        Object rfq3aa8 = linkedHashMap.get(strSubstring);
        if (rfq3aa8 == null) {
            rfq3aa8 = new RFQ3AA8(strSubstring);
            linkedHashMap.put(strSubstring, rfq3aa8);
        }
        RFQ3AA8 rfq3aa9 = (RFQ3AA8) rfq3aa8;
        if (iIndexOf$default2 != -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "CLEAN", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
            rfq3aa9.q1ORKN(true);
            rfq3aa9.rjljd6i(null);
            rfq3aa9.zPJpxWz(listSplit$default);
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "DIRTY", false, 2, (Object) null)) {
            rfq3aa9.rjljd6i(new C0804AAnYcst(rfq3aa9));
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 4 && StringsKt.startsWith$default(str, "READ", false, 2, (Object) null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.xnFvJEz) {
            rtsRj();
            wZvYQ();
            p090cr.XbU7b xbU7b = this.ca3iT;
            Intrinsics.checkNotNull(xbU7b);
            xbU7b.flush();
        }
    }

    public final void gA0EO() {
        Lx1jI.zDWsfFRp(this.dNE3s, null, null, new XbU7b(null), 3, null);
    }

    public final boolean gOqrBax() {
        for (RFQ3AA8 rfq3aa8 : this.pz7TsV.values()) {
            if (!rfq3aa8.oZ7qYn()) {
                rrOpSI(rfq3aa8);
                return true;
            }
        }
        return false;
    }

    public final synchronized void gbFHS2() {
        Unit unit;
        try {
            p090cr.XbU7b xbU7b = this.ca3iT;
            if (xbU7b != null) {
                xbU7b.close();
            }
            p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(this.lw3QOa.oyaOvpOs(this.fdmP9GD, false));
            Throwable th2 = null;
            try {
                xbU7bAXYSYCVY.p5ixf7A("libcore.io.DiskLruCache").bJd1xA(10);
                xbU7bAXYSYCVY.p5ixf7A("1").bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.gmzPK).bJd1xA(10);
                xbU7bAXYSYCVY.cNOKsX(this.zYD7SXW6).bJd1xA(10);
                xbU7bAXYSYCVY.bJd1xA(10);
                for (RFQ3AA8 rfq3aa8 : this.pz7TsV.values()) {
                    if (rfq3aa8.aXYSYCVY() != null) {
                        xbU7bAXYSYCVY.p5ixf7A("DIRTY");
                        xbU7bAXYSYCVY.bJd1xA(32);
                        xbU7bAXYSYCVY.p5ixf7A(rfq3aa8.zDWsfFRp());
                        xbU7bAXYSYCVY.bJd1xA(10);
                    } else {
                        xbU7bAXYSYCVY.p5ixf7A("CLEAN");
                        xbU7bAXYSYCVY.bJd1xA(32);
                        xbU7bAXYSYCVY.p5ixf7A(rfq3aa8.zDWsfFRp());
                        rfq3aa8.yxejkub(xbU7bAXYSYCVY);
                        xbU7bAXYSYCVY.bJd1xA(10);
                    }
                }
                unit = Unit.INSTANCE;
                if (xbU7bAXYSYCVY != null) {
                    try {
                        xbU7bAXYSYCVY.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
            } catch (Throwable th4) {
                if (xbU7bAXYSYCVY != null) {
                    try {
                        xbU7bAXYSYCVY.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th4, th5);
                    }
                }
                unit = null;
                th2 = th4;
            }
            if (th2 != null) {
                throw th2;
            }
            Intrinsics.checkNotNull(unit);
            if (this.lw3QOa.uTIfLNK0(this.xINpNt2d)) {
                this.lw3QOa.osx7Pl0E(this.xINpNt2d, this.vskcqLTQ);
                this.lw3QOa.osx7Pl0E(this.fdmP9GD, this.xINpNt2d);
                this.lw3QOa.qLLw0g(this.vskcqLTQ);
            } else {
                this.lw3QOa.osx7Pl0E(this.fdmP9GD, this.xINpNt2d);
            }
            this.ca3iT = z3luKc();
            this.zigsCJW = 0;
            this.bBHqyf = false;
            this.ytgMq = false;
        } catch (Throwable th6) {
            throw th6;
        }
    }

    public final boolean jdF33N() {
        return this.zigsCJW >= 2000;
    }

    public final synchronized LNd998w mK94T(String str) {
        LNd998w lNd998wUYRSwDm;
        rtsRj();
        zlPyDfl(str);
        eTQUrp();
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.pz7TsV.get(str);
        if (rfq3aa8 != null && (lNd998wUYRSwDm = rfq3aa8.uYRSwDm()) != null) {
            this.zigsCJW++;
            p090cr.XbU7b xbU7b = this.ca3iT;
            Intrinsics.checkNotNull(xbU7b);
            xbU7b.p5ixf7A("READ");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(str);
            xbU7b.bJd1xA(10);
            if (jdF33N()) {
                gA0EO();
            }
            return lNd998wUYRSwDm;
        }
        return null;
    }

    public final void n84TFkA9() throws IOException {
        close();
        coil.util.N1vNRFSd.aXYSYCVY(this.lw3QOa, this.njNibPNp);
    }

    public final synchronized void oyaOvpOs(C0804AAnYcst c0804AAnYcst, boolean z10) {
        RFQ3AA8 rfq3aa8DUI84 = c0804AAnYcst.dUI84();
        if (!Intrinsics.areEqual(rfq3aa8DUI84.aXYSYCVY(), c0804AAnYcst)) {
            throw new IllegalStateException("Check failed.");
        }
        int i10 = 0;
        if (!z10 || rfq3aa8DUI84.oZ7qYn()) {
            int i11 = this.zYD7SXW6;
            while (i10 < i11) {
                this.lw3QOa.qLLw0g((UjGBKKw) rfq3aa8DUI84.eLbhX59K().get(i10));
                i10++;
            }
        } else {
            int i12 = this.zYD7SXW6;
            for (int i13 = 0; i13 < i12; i13++) {
                if (c0804AAnYcst.oZ7qYn()[i13] && !this.lw3QOa.uTIfLNK0((UjGBKKw) rfq3aa8DUI84.eLbhX59K().get(i13))) {
                    c0804AAnYcst.eszJ2B0a();
                    return;
                }
            }
            int i14 = this.zYD7SXW6;
            while (i10 < i14) {
                UjGBKKw ujGBKKw = (UjGBKKw) rfq3aa8DUI84.eLbhX59K().get(i10);
                UjGBKKw ujGBKKw2 = (UjGBKKw) rfq3aa8DUI84.eszJ2B0a().get(i10);
                if (this.lw3QOa.uTIfLNK0(ujGBKKw)) {
                    this.lw3QOa.osx7Pl0E(ujGBKKw, ujGBKKw2);
                } else {
                    coil.util.N1vNRFSd.eszJ2B0a(this.lw3QOa, (UjGBKKw) rfq3aa8DUI84.eszJ2B0a().get(i10));
                }
                long j10 = rfq3aa8DUI84.ivfTYNl()[i10];
                Long lZDWsfFRp = this.lw3QOa.yxejkub(ujGBKKw2).zDWsfFRp();
                long jLongValue = lZDWsfFRp != null ? lZDWsfFRp.longValue() : 0L;
                rfq3aa8DUI84.ivfTYNl()[i10] = jLongValue;
                this.i2VlO = (this.i2VlO - j10) + jLongValue;
                i10++;
            }
        }
        rfq3aa8DUI84.rjljd6i(null);
        if (rfq3aa8DUI84.oZ7qYn()) {
            rrOpSI(rfq3aa8DUI84);
            return;
        }
        this.zigsCJW++;
        p090cr.XbU7b xbU7b = this.ca3iT;
        Intrinsics.checkNotNull(xbU7b);
        if (z10 || rfq3aa8DUI84.dUI84()) {
            rfq3aa8DUI84.q1ORKN(true);
            xbU7b.p5ixf7A("CLEAN");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(rfq3aa8DUI84.zDWsfFRp());
            rfq3aa8DUI84.yxejkub(xbU7b);
            xbU7b.bJd1xA(10);
        } else {
            this.pz7TsV.remove(rfq3aa8DUI84.zDWsfFRp());
            xbU7b.p5ixf7A("REMOVE");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(rfq3aa8DUI84.zDWsfFRp());
            xbU7b.bJd1xA(10);
        }
        xbU7b.flush();
        if (this.i2VlO > this.vo5p9AUA || jdF33N()) {
            gA0EO();
        }
    }

    public final boolean rrOpSI(RFQ3AA8 rfq3aa8) {
        p090cr.XbU7b xbU7b;
        if (rfq3aa8.osx7Pl0E() > 0 && (xbU7b = this.ca3iT) != null) {
            xbU7b.p5ixf7A("DIRTY");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(rfq3aa8.zDWsfFRp());
            xbU7b.bJd1xA(10);
            xbU7b.flush();
        }
        if (rfq3aa8.osx7Pl0E() > 0 || rfq3aa8.aXYSYCVY() != null) {
            rfq3aa8.uTIfLNK0(true);
            return true;
        }
        int i10 = this.zYD7SXW6;
        for (int i11 = 0; i11 < i10; i11++) {
            this.lw3QOa.qLLw0g((UjGBKKw) rfq3aa8.eszJ2B0a().get(i11));
            this.i2VlO -= rfq3aa8.ivfTYNl()[i11];
            rfq3aa8.ivfTYNl()[i11] = 0;
        }
        this.zigsCJW++;
        p090cr.XbU7b xbU7b2 = this.ca3iT;
        if (xbU7b2 != null) {
            xbU7b2.p5ixf7A("REMOVE");
            xbU7b2.bJd1xA(32);
            xbU7b2.p5ixf7A(rfq3aa8.zDWsfFRp());
            xbU7b2.bJd1xA(10);
        }
        this.pz7TsV.remove(rfq3aa8.zDWsfFRp());
        if (jdF33N()) {
            gA0EO();
        }
        return true;
    }

    public final void rtsRj() {
        if (this.cOkM2) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final void wZvYQ() {
        while (this.i2VlO > this.vo5p9AUA) {
            if (!gOqrBax()) {
                return;
            }
        }
        this.sRtu3PUY = false;
    }

    public final p090cr.XbU7b z3luKc() {
        return ZKBAd.aXYSYCVY(new coil.disk.RFQ3AA8(this.lw3QOa.eszJ2B0a(this.xINpNt2d), new W7Cnq5()));
    }

    public final void zlPyDfl(String str) {
        if (kEFka3.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + Typography.quote).toString());
    }
}
