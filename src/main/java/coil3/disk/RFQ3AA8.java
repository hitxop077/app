package coil3.disk;

import coil3.util.GMtmhHQ;
import coil3.util.JQAVH;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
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
public final class RFQ3AA8 implements AutoCloseable {
    public static final MY3jR kEFka3 = new MY3jR(null);
    public static final Regex nhkrxQ = new Regex("[a-z0-9_-]{1,120}");
    public p090cr.XbU7b bBHqyf;
    public boolean cOkM2;
    public int ca3iT;
    public final QLaNltKD dNE3s;
    public final UjGBKKw fdmP9GD;
    public final int gmzPK;
    public final Object i2VlO;
    public boolean lw3QOa;
    public final UjGBKKw njNibPNp;
    public final Map pz7TsV;
    public final N1vNRFSd qLTwSRg;
    public boolean sRtu3PUY;
    public final long vo5p9AUA;
    public final UjGBKKw vskcqLTQ;
    public final UjGBKKw xINpNt2d;
    public boolean xnFvJEz;
    public boolean ytgMq;
    public final int zYD7SXW6;
    public long zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst {
        public boolean aXYSYCVY;
        public final boolean[] eLbhX59K;
        public final C0816RFQ3AA8 eszJ2B0a;

        public AAnYcst(C0816RFQ3AA8 c0816rfq3aa8) {
            this.eszJ2B0a = c0816rfq3aa8;
            this.eLbhX59K = new boolean[RFQ3AA8.this.zYD7SXW6];
        }

        public final void aXYSYCVY() {
            zDWsfFRp(true);
        }

        public final C0816RFQ3AA8 dUI84() {
            return this.eszJ2B0a;
        }

        public final LNd998w eLbhX59K() {
            LNd998w lNd998wETQUrp;
            Object obj = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj) {
                aXYSYCVY();
                lNd998wETQUrp = rfq3aa8.eTQUrp(this.eszJ2B0a.zDWsfFRp());
            }
            return lNd998wETQUrp;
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
            Object obj = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj) {
                if (this.aXYSYCVY) {
                    throw new IllegalStateException("editor is closed");
                }
                this.eLbhX59K[i10] = true;
                Object obj2 = this.eszJ2B0a.eLbhX59K().get(i10);
                JQAVH.aXYSYCVY(rfq3aa8.qLTwSRg, (UjGBKKw) obj2, false, 2, null);
                ujGBKKw = (UjGBKKw) obj2;
            }
            return ujGBKKw;
        }

        public final void zDWsfFRp(boolean z10) {
            Object obj = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj) {
                try {
                    if (this.aXYSYCVY) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(this.eszJ2B0a.aXYSYCVY(), this)) {
                        rfq3aa8.n84TFkA9(this, z10);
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
    public final class LNd998w implements AutoCloseable {
        public final C0816RFQ3AA8 njNibPNp;
        public boolean vo5p9AUA;

        public LNd998w(C0816RFQ3AA8 c0816rfq3aa8) {
            this.njNibPNp = c0816rfq3aa8;
        }

        @Override // java.lang.AutoCloseable
        public void close() {
            if (this.vo5p9AUA) {
                return;
            }
            this.vo5p9AUA = true;
            Object obj = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj) {
                try {
                    C0816RFQ3AA8 c0816rfq3aa8 = this.njNibPNp;
                    c0816rfq3aa8.qLLw0g(c0816rfq3aa8.osx7Pl0E() - 1);
                    if (this.njNibPNp.osx7Pl0E() == 0 && this.njNibPNp.oZ7qYn()) {
                        rfq3aa8.wZvYQ(this.njNibPNp);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final AAnYcst eszJ2B0a() {
            AAnYcst aAnYcstMK94T;
            Object obj = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj) {
                close();
                aAnYcstMK94T = rfq3aa8.mK94T(this.njNibPNp.zDWsfFRp());
            }
            return aAnYcstMK94T;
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

    /* JADX INFO: renamed from: coil3.disk.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0816RFQ3AA8 {
        public final long[] aXYSYCVY;
        public AAnYcst dUI84;
        public final ArrayList eLbhX59K;
        public final String eszJ2B0a;
        public boolean ivfTYNl;
        public int oZ7qYn;
        public boolean osx7Pl0E;
        public final ArrayList zDWsfFRp;

        public C0816RFQ3AA8(String str) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = new long[RFQ3AA8.this.zYD7SXW6];
            this.eLbhX59K = new ArrayList(RFQ3AA8.this.zYD7SXW6);
            this.zDWsfFRp = new ArrayList(RFQ3AA8.this.zYD7SXW6);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = RFQ3AA8.this.zYD7SXW6;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.eLbhX59K.add(RFQ3AA8.this.njNibPNp.yxejkub(sb2.toString()));
                sb2.append(".tmp");
                this.zDWsfFRp.add(RFQ3AA8.this.njNibPNp.yxejkub(sb2.toString()));
                sb2.setLength(length);
            }
        }

        public final AAnYcst aXYSYCVY() {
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

        public final void rjljd6i(AAnYcst aAnYcst) {
            this.dUI84 = aAnYcst;
        }

        public final void uTIfLNK0(boolean z10) {
            this.osx7Pl0E = z10;
        }

        public final LNd998w uYRSwDm() {
            if (!this.ivfTYNl || this.dUI84 != null || this.osx7Pl0E) {
                return null;
            }
            ArrayList arrayList = this.eLbhX59K;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!rfq3aa8.qLTwSRg.uTIfLNK0((UjGBKKw) arrayList.get(i10))) {
                    try {
                        rfq3aa8.wZvYQ(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.oZ7qYn++;
            return RFQ3AA8.this.new LNd998w(this);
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
            if (list.size() != RFQ3AA8.this.zYD7SXW6) {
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
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Object obj2 = RFQ3AA8.this.i2VlO;
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (obj2) {
                if (!rfq3aa8.cOkM2 || rfq3aa8.sRtu3PUY) {
                    return Unit.INSTANCE;
                }
                try {
                    rfq3aa8.gbFHS2();
                } catch (IOException unused) {
                    rfq3aa8.ytgMq = true;
                }
                try {
                    if (rfq3aa8.gA0EO()) {
                        rfq3aa8.qCP0O();
                    }
                } catch (IOException unused2) {
                    rfq3aa8.lw3QOa = true;
                    rfq3aa8.bBHqyf = ZKBAd.aXYSYCVY(ZKBAd.eszJ2B0a());
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RFQ3AA8(Bv3FS bv3FS, UjGBKKw ujGBKKw, CoroutineContext coroutineContext, long j10, int i10, int i11) {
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
        this.pz7TsV = coil3.util.RFQ3AA8.aXYSYCVY(0, 0.0f, 3, null);
        CoroutineContext coroutineContextPlus = coroutineContext.plus(S104V.aXYSYCVY(null, 1, null));
        kotlinx.coroutines.UjGBKKw ujGBKKwZPJpxWz = GMtmhHQ.zPJpxWz(coroutineContext);
        this.dNE3s = YcaGN.eszJ2B0a(coroutineContextPlus.plus(kotlinx.coroutines.UjGBKKw.gbFHS2(ujGBKKwZPJpxWz == null ? coil3.util.N1vNRFSd.eszJ2B0a() : ujGBKKwZPJpxWz, 1, null, 2, null)));
        this.i2VlO = new Object();
        this.qLTwSRg = new N1vNRFSd(bv3FS);
    }

    public static final Unit f4bPf(RFQ3AA8 rfq3aa8, IOException iOException) {
        rfq3aa8.xnFvJEz = true;
        return Unit.INSTANCE;
    }

    public final void bsO5Vo() throws IOException {
        close();
        JQAVH.eLbhX59K(this.qLTwSRg, this.njNibPNp);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.i2VlO) {
            try {
                if (this.cOkM2 && !this.sRtu3PUY) {
                    for (C0816RFQ3AA8 c0816rfq3aa8 : (C0816RFQ3AA8[]) this.pz7TsV.values().toArray(new C0816RFQ3AA8[0])) {
                        AAnYcst aAnYcstAXYSYCVY = c0816rfq3aa8.aXYSYCVY();
                        if (aAnYcstAXYSYCVY != null) {
                            aAnYcstAXYSYCVY.ivfTYNl();
                        }
                    }
                    gbFHS2();
                    YcaGN.osx7Pl0E(this.dNE3s, null, 1, null);
                    p090cr.XbU7b xbU7b = this.bBHqyf;
                    Intrinsics.checkNotNull(xbU7b);
                    xbU7b.close();
                    this.bBHqyf = null;
                    this.sRtu3PUY = true;
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                this.sRtu3PUY = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cn2fu(String str) {
        if (nhkrxQ.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + Typography.quote).toString());
    }

    public final LNd998w eTQUrp(String str) {
        LNd998w lNd998wUYRSwDm;
        synchronized (this.i2VlO) {
            oyaOvpOs();
            cn2fu(str);
            jdF33N();
            C0816RFQ3AA8 c0816rfq3aa8 = (C0816RFQ3AA8) this.pz7TsV.get(str);
            if (c0816rfq3aa8 != null && (lNd998wUYRSwDm = c0816rfq3aa8.uYRSwDm()) != null) {
                this.ca3iT++;
                p090cr.XbU7b xbU7b = this.bBHqyf;
                Intrinsics.checkNotNull(xbU7b);
                xbU7b.p5ixf7A("READ");
                xbU7b.bJd1xA(32);
                xbU7b.p5ixf7A(str);
                xbU7b.bJd1xA(10);
                xbU7b.flush();
                if (gA0EO()) {
                    z3luKc();
                }
                return lNd998wUYRSwDm;
            }
            return null;
        }
    }

    public final p090cr.XbU7b egsKh() {
        return ZKBAd.aXYSYCVY(new coil3.disk.LNd998w(this.qLTwSRg.eszJ2B0a(this.xINpNt2d), new Function1() { // from class: coil3.disk.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.f4bPf(this.njNibPNp, (IOException) obj);
            }
        }));
    }

    public final void fIz14cTt() {
        Iterator it2 = this.pz7TsV.values().iterator();
        long j10 = 0;
        while (it2.hasNext()) {
            C0816RFQ3AA8 c0816rfq3aa8 = (C0816RFQ3AA8) it2.next();
            int i10 = 0;
            if (c0816rfq3aa8.aXYSYCVY() == null) {
                int i11 = this.zYD7SXW6;
                while (i10 < i11) {
                    j10 += c0816rfq3aa8.ivfTYNl()[i10];
                    i10++;
                }
            } else {
                c0816rfq3aa8.rjljd6i(null);
                int i12 = this.zYD7SXW6;
                while (i10 < i12) {
                    this.qLTwSRg.qLLw0g((UjGBKKw) c0816rfq3aa8.eszJ2B0a().get(i10));
                    this.qLTwSRg.qLLw0g((UjGBKKw) c0816rfq3aa8.eLbhX59K().get(i10));
                    i10++;
                }
                it2.remove();
            }
        }
        this.zigsCJW = j10;
    }

    public final boolean gA0EO() {
        return this.ca3iT >= 2000;
    }

    public final void gOqrBax(String str) throws IOException {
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
            if (iIndexOf$default == 6 && StringsKt.startsWith$default(str, "REMOVE", false, 2, (Object) null)) {
                this.pz7TsV.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        Map map = this.pz7TsV;
        Object c0816rfq3aa8 = map.get(strSubstring);
        if (c0816rfq3aa8 == null) {
            c0816rfq3aa8 = new C0816RFQ3AA8(strSubstring);
            map.put(strSubstring, c0816rfq3aa8);
        }
        C0816RFQ3AA8 c0816rfq3aa9 = (C0816RFQ3AA8) c0816rfq3aa8;
        if (iIndexOf$default2 != -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "CLEAN", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            List listSplit$default = StringsKt.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
            c0816rfq3aa9.q1ORKN(true);
            c0816rfq3aa9.rjljd6i(null);
            c0816rfq3aa9.zPJpxWz(listSplit$default);
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 5 && StringsKt.startsWith$default(str, "DIRTY", false, 2, (Object) null)) {
            c0816rfq3aa9.rjljd6i(new AAnYcst(c0816rfq3aa9));
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 4 && StringsKt.startsWith$default(str, "READ", false, 2, (Object) null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final void gbFHS2() {
        while (this.zigsCJW > this.vo5p9AUA) {
            if (!zlPyDfl()) {
                return;
            }
        }
        this.ytgMq = false;
    }

    public final void jdF33N() {
        synchronized (this.i2VlO) {
            try {
                if (this.cOkM2) {
                    return;
                }
                this.qLTwSRg.qLLw0g(this.fdmP9GD);
                if (this.qLTwSRg.uTIfLNK0(this.vskcqLTQ)) {
                    if (this.qLTwSRg.uTIfLNK0(this.xINpNt2d)) {
                        this.qLTwSRg.qLLw0g(this.vskcqLTQ);
                    } else {
                        this.qLTwSRg.osx7Pl0E(this.vskcqLTQ, this.xINpNt2d);
                    }
                }
                if (this.qLTwSRg.uTIfLNK0(this.xINpNt2d)) {
                    try {
                        rrOpSI();
                        fIz14cTt();
                        this.cOkM2 = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            bsO5Vo();
                            this.sRtu3PUY = false;
                            qCP0O();
                            this.cOkM2 = true;
                            Unit unit = Unit.INSTANCE;
                        } catch (Throwable th2) {
                            this.sRtu3PUY = false;
                            throw th2;
                        }
                    }
                }
                qCP0O();
                this.cOkM2 = true;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final AAnYcst mK94T(String str) {
        synchronized (this.i2VlO) {
            oyaOvpOs();
            cn2fu(str);
            jdF33N();
            C0816RFQ3AA8 c0816rfq3aa8 = (C0816RFQ3AA8) this.pz7TsV.get(str);
            if ((c0816rfq3aa8 != null ? c0816rfq3aa8.aXYSYCVY() : null) != null) {
                return null;
            }
            if (c0816rfq3aa8 != null && c0816rfq3aa8.osx7Pl0E() != 0) {
                return null;
            }
            if (!this.ytgMq && !this.lw3QOa) {
                p090cr.XbU7b xbU7b = this.bBHqyf;
                Intrinsics.checkNotNull(xbU7b);
                xbU7b.p5ixf7A("DIRTY");
                xbU7b.bJd1xA(32);
                xbU7b.p5ixf7A(str);
                xbU7b.bJd1xA(10);
                xbU7b.flush();
                if (this.xnFvJEz) {
                    return null;
                }
                if (c0816rfq3aa8 == null) {
                    c0816rfq3aa8 = new C0816RFQ3AA8(str);
                    this.pz7TsV.put(str, c0816rfq3aa8);
                }
                AAnYcst aAnYcst = new AAnYcst(c0816rfq3aa8);
                c0816rfq3aa8.rjljd6i(aAnYcst);
                return aAnYcst;
            }
            z3luKc();
            return null;
        }
    }

    public final void n84TFkA9(AAnYcst aAnYcst, boolean z10) {
        synchronized (this.i2VlO) {
            C0816RFQ3AA8 c0816rfq3aa8DUI84 = aAnYcst.dUI84();
            if (!Intrinsics.areEqual(c0816rfq3aa8DUI84.aXYSYCVY(), aAnYcst)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z10 || c0816rfq3aa8DUI84.oZ7qYn()) {
                int i10 = this.zYD7SXW6;
                for (int i11 = 0; i11 < i10; i11++) {
                    this.qLTwSRg.qLLw0g((UjGBKKw) c0816rfq3aa8DUI84.eLbhX59K().get(i11));
                }
            } else {
                int i12 = this.zYD7SXW6;
                for (int i13 = 0; i13 < i12; i13++) {
                    if (aAnYcst.oZ7qYn()[i13] && !this.qLTwSRg.uTIfLNK0((UjGBKKw) c0816rfq3aa8DUI84.eLbhX59K().get(i13))) {
                        aAnYcst.eszJ2B0a();
                        return;
                    }
                }
                int i14 = this.zYD7SXW6;
                for (int i15 = 0; i15 < i14; i15++) {
                    UjGBKKw ujGBKKw = (UjGBKKw) c0816rfq3aa8DUI84.eLbhX59K().get(i15);
                    UjGBKKw ujGBKKw2 = (UjGBKKw) c0816rfq3aa8DUI84.eszJ2B0a().get(i15);
                    if (this.qLTwSRg.uTIfLNK0(ujGBKKw)) {
                        this.qLTwSRg.osx7Pl0E(ujGBKKw, ujGBKKw2);
                    } else {
                        JQAVH.aXYSYCVY(this.qLTwSRg, (UjGBKKw) c0816rfq3aa8DUI84.eszJ2B0a().get(i15), false, 2, null);
                    }
                    long j10 = c0816rfq3aa8DUI84.ivfTYNl()[i15];
                    Long lZDWsfFRp = this.qLTwSRg.yxejkub(ujGBKKw2).zDWsfFRp();
                    long jLongValue = lZDWsfFRp != null ? lZDWsfFRp.longValue() : 0L;
                    c0816rfq3aa8DUI84.ivfTYNl()[i15] = jLongValue;
                    this.zigsCJW = (this.zigsCJW - j10) + jLongValue;
                }
            }
            c0816rfq3aa8DUI84.rjljd6i(null);
            if (c0816rfq3aa8DUI84.oZ7qYn()) {
                wZvYQ(c0816rfq3aa8DUI84);
                return;
            }
            this.ca3iT++;
            p090cr.XbU7b xbU7b = this.bBHqyf;
            Intrinsics.checkNotNull(xbU7b);
            if (z10 || c0816rfq3aa8DUI84.dUI84()) {
                c0816rfq3aa8DUI84.q1ORKN(true);
                xbU7b.p5ixf7A("CLEAN");
                xbU7b.bJd1xA(32);
                xbU7b.p5ixf7A(c0816rfq3aa8DUI84.zDWsfFRp());
                c0816rfq3aa8DUI84.yxejkub(xbU7b);
                xbU7b.bJd1xA(10);
            } else {
                this.pz7TsV.remove(c0816rfq3aa8DUI84.zDWsfFRp());
                xbU7b.p5ixf7A("REMOVE");
                xbU7b.bJd1xA(32);
                xbU7b.p5ixf7A(c0816rfq3aa8DUI84.zDWsfFRp());
                xbU7b.bJd1xA(10);
            }
            xbU7b.flush();
            if (this.zigsCJW > this.vo5p9AUA || gA0EO()) {
                z3luKc();
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void oyaOvpOs() {
        if (this.sRtu3PUY) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final void qCP0O() {
        Throwable th2;
        synchronized (this.i2VlO) {
            try {
                p090cr.XbU7b xbU7b = this.bBHqyf;
                if (xbU7b != null) {
                    xbU7b.close();
                }
                p090cr.XbU7b xbU7bAXYSYCVY = ZKBAd.aXYSYCVY(this.qLTwSRg.oyaOvpOs(this.fdmP9GD, false));
                try {
                    xbU7bAXYSYCVY.p5ixf7A("libcore.io.DiskLruCache").bJd1xA(10);
                    xbU7bAXYSYCVY.p5ixf7A("1").bJd1xA(10);
                    xbU7bAXYSYCVY.cNOKsX(this.gmzPK).bJd1xA(10);
                    xbU7bAXYSYCVY.cNOKsX(this.zYD7SXW6).bJd1xA(10);
                    xbU7bAXYSYCVY.bJd1xA(10);
                    for (C0816RFQ3AA8 c0816rfq3aa8 : this.pz7TsV.values()) {
                        if (c0816rfq3aa8.aXYSYCVY() != null) {
                            xbU7bAXYSYCVY.p5ixf7A("DIRTY");
                            xbU7bAXYSYCVY.bJd1xA(32);
                            xbU7bAXYSYCVY.p5ixf7A(c0816rfq3aa8.zDWsfFRp());
                            xbU7bAXYSYCVY.bJd1xA(10);
                        } else {
                            xbU7bAXYSYCVY.p5ixf7A("CLEAN");
                            xbU7bAXYSYCVY.bJd1xA(32);
                            xbU7bAXYSYCVY.p5ixf7A(c0816rfq3aa8.zDWsfFRp());
                            c0816rfq3aa8.yxejkub(xbU7bAXYSYCVY);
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
                if (this.qLTwSRg.uTIfLNK0(this.xINpNt2d)) {
                    this.qLTwSRg.osx7Pl0E(this.xINpNt2d, this.vskcqLTQ);
                    this.qLTwSRg.osx7Pl0E(this.fdmP9GD, this.xINpNt2d);
                    this.qLTwSRg.qLLw0g(this.vskcqLTQ);
                } else {
                    this.qLTwSRg.osx7Pl0E(this.fdmP9GD, this.xINpNt2d);
                }
                this.bBHqyf = egsKh();
                this.ca3iT = 0;
                this.xnFvJEz = false;
                this.lw3QOa = false;
                Unit unit2 = Unit.INSTANCE;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    public final void rrOpSI() throws Throwable {
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(this.qLTwSRg.n84TFkA9(this.xINpNt2d));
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
                    gOqrBax(w7Cnq5ELbhX59K.lAA5v0F());
                    i10++;
                } catch (EOFException unused) {
                    this.ca3iT = i10 - this.pz7TsV.size();
                    if (w7Cnq5ELbhX59K.d3penA()) {
                        this.bBHqyf = egsKh();
                    } else {
                        qCP0O();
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

    public final boolean wZvYQ(C0816RFQ3AA8 c0816rfq3aa8) {
        p090cr.XbU7b xbU7b;
        if (c0816rfq3aa8.osx7Pl0E() > 0 && (xbU7b = this.bBHqyf) != null) {
            xbU7b.p5ixf7A("DIRTY");
            xbU7b.bJd1xA(32);
            xbU7b.p5ixf7A(c0816rfq3aa8.zDWsfFRp());
            xbU7b.bJd1xA(10);
            xbU7b.flush();
        }
        if (c0816rfq3aa8.osx7Pl0E() > 0 || c0816rfq3aa8.aXYSYCVY() != null) {
            c0816rfq3aa8.uTIfLNK0(true);
            return true;
        }
        int i10 = this.zYD7SXW6;
        for (int i11 = 0; i11 < i10; i11++) {
            this.qLTwSRg.qLLw0g((UjGBKKw) c0816rfq3aa8.eszJ2B0a().get(i11));
            this.zigsCJW -= c0816rfq3aa8.ivfTYNl()[i11];
            c0816rfq3aa8.ivfTYNl()[i11] = 0;
        }
        this.ca3iT++;
        p090cr.XbU7b xbU7b2 = this.bBHqyf;
        if (xbU7b2 != null) {
            xbU7b2.p5ixf7A("REMOVE");
            xbU7b2.bJd1xA(32);
            xbU7b2.p5ixf7A(c0816rfq3aa8.zDWsfFRp());
            xbU7b2.bJd1xA(10);
            xbU7b2.flush();
        }
        this.pz7TsV.remove(c0816rfq3aa8.zDWsfFRp());
        if (gA0EO()) {
            z3luKc();
        }
        return true;
    }

    public final void z3luKc() {
        Lx1jI.zDWsfFRp(this.dNE3s, null, null, new XbU7b(null), 3, null);
    }

    public final boolean zlPyDfl() {
        for (C0816RFQ3AA8 c0816rfq3aa8 : this.pz7TsV.values()) {
            if (!c0816rfq3aa8.oZ7qYn()) {
                wZvYQ(c0816rfq3aa8);
                return true;
            }
        }
        return false;
    }
}
