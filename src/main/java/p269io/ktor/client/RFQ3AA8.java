package p269io.ktor.client;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.IMpOqqn;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import n0wir8t.U080F;
import p269io.ktor.client.engine.JQAVH;
import p269io.ktor.client.plugins.AliKj1I;
import p269io.ktor.client.plugins.Bv3FS;
import p269io.ktor.client.plugins.GMtmhHQ;
import p269io.ktor.client.plugins.GU39Hcg;
import p269io.ktor.client.plugins.Jg4Z0Io9;
import p269io.ktor.client.plugins.LksRT6;
import p269io.ktor.client.plugins.O5Z56VT6;
import p269io.ktor.client.plugins.VI3TfJlk;
import p269io.ktor.client.statement.LNd998w;
import p269io.ktor.client.statement.XbU7b;
import p269io.ktor.util.pipeline.N1vNRFSd;
import p317ka.HicDZW;
import p317ka.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 implements QLaNltKD, Closeable, AutoCloseable {
    public static final /* synthetic */ AtomicIntegerFieldUpdater xnFvJEz = AtomicIntegerFieldUpdater.newUpdater(RFQ3AA8.class, "closed");
    public final HicDZW bBHqyf;
    public final p379ma.AAnYcst ca3iT;
    private volatile /* synthetic */ int closed;
    public final p269io.ktor.client.statement.AAnYcst dNE3s;
    public final W7Cnq5 fdmP9GD;
    public boolean gmzPK;
    public final p499qa.AAnYcst i2VlO;
    public final p269io.ktor.client.engine.AAnYcst njNibPNp;
    public final HicDZW pz7TsV;
    public final HicDZW vo5p9AUA;
    public final XbU7b vskcqLTQ;
    public final CoroutineContext xINpNt2d;
    public final IMpOqqn zYD7SXW6;
    public final JQAVH zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, LNd998w lNd998w, Continuation<? super Unit> continuation) {
            AAnYcst aAnYcst = RFQ3AA8.this.new AAnYcst(continuation);
            aAnYcst.L$0 = n1vNRFSd;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            N1vNRFSd n1vNRFSd;
            Throwable th2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd n1vNRFSd2 = (N1vNRFSd) this.L$0;
                try {
                    this.L$0 = n1vNRFSd2;
                    this.label = 1;
                    Object objZDWsfFRp = n1vNRFSd2.zDWsfFRp(this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    n1vNRFSd = n1vNRFSd2;
                    obj = objZDWsfFRp;
                } catch (Throwable th3) {
                    n1vNRFSd = n1vNRFSd2;
                    th2 = th3;
                    RFQ3AA8.this.rjljd6i().eszJ2B0a(p348la.MY3jR.zDWsfFRp(), new p348la.N1vNRFSd(((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).ivfTYNl(), th2));
                    throw th2;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n1vNRFSd = (N1vNRFSd) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th4) {
                    th2 = th4;
                    RFQ3AA8.this.rjljd6i().eszJ2B0a(p348la.MY3jR.zDWsfFRp(), new p348la.N1vNRFSd(((p269io.ktor.client.call.AAnYcst) n1vNRFSd.aXYSYCVY()).ivfTYNl(), th2));
                    throw th2;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = RFQ3AA8.this.new MY3jR(continuation);
            mY3jR.L$0 = n1vNRFSd;
            mY3jR.L$1 = obj;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0063, code lost:
        
            if (r3.ivfTYNl(r1, r8) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L24
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r9)
                goto L66
            L12:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L1a:
                java.lang.Object r1 = r8.L$1
                java.lang.Object r3 = r8.L$0
                io.ktor.util.pipeline.N1vNRFSd r3 = (p269io.ktor.util.pipeline.N1vNRFSd) r3
                kotlin.ResultKt.throwOnFailure(r9)
                goto L50
            L24:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                io.ktor.util.pipeline.N1vNRFSd r9 = (p269io.ktor.util.pipeline.N1vNRFSd) r9
                java.lang.Object r1 = r8.L$1
                boolean r4 = r1 instanceof p269io.ktor.client.call.AAnYcst
                if (r4 == 0) goto L69
                io.ktor.client.RFQ3AA8 r4 = p269io.ktor.client.RFQ3AA8.this
                io.ktor.client.statement.AAnYcst r4 = r4.zPJpxWz()
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                r6 = r1
                io.ktor.client.call.AAnYcst r6 = (p269io.ktor.client.call.AAnYcst) r6
                io.ktor.client.statement.RFQ3AA8 r6 = r6.ivfTYNl()
                r8.L$0 = r9
                r8.L$1 = r1
                r8.label = r3
                java.lang.Object r3 = r4.zDWsfFRp(r5, r6, r8)
                if (r3 != r0) goto L4d
                goto L65
            L4d:
                r7 = r3
                r3 = r9
                r9 = r7
            L50:
                io.ktor.client.statement.RFQ3AA8 r9 = (p269io.ktor.client.statement.RFQ3AA8) r9
                r4 = r1
                io.ktor.client.call.AAnYcst r4 = (p269io.ktor.client.call.AAnYcst) r4
                r4.zPJpxWz(r9)
                r9 = 0
                r8.L$0 = r9
                r8.L$1 = r9
                r8.label = r2
                java.lang.Object r9 = r3.ivfTYNl(r1, r8)
                if (r9 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L69:
                java.lang.StringBuilder r9 = new java.lang.StringBuilder
                r9.<init>()
                java.lang.String r0 = "Error: HttpClientCall expected, but found "
                r9.append(r0)
                r9.append(r1)
                r0 = 40
                r9.append(r0)
                java.lang.Class r0 = r1.getClass()
                kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
                r9.append(r0)
                java.lang.String r0 = ")."
                r9.append(r0)
                java.lang.String r9 = r9.toString()
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r9 = r9.toString()
                r0.<init>(r9)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.RFQ3AA8.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1415RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1415RFQ3AA8(Continuation<? super C1415RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.dUI84(null, this);
        }
    }

    public RFQ3AA8(p269io.ktor.client.engine.AAnYcst engine, HicDZW userConfig) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        this.njNibPNp = engine;
        this.vo5p9AUA = userConfig;
        boolean z10 = false;
        this.closed = 0;
        IMpOqqn iMpOqqnEszJ2B0a = FtzTzIH2.eszJ2B0a((IDClkQ0) engine.getCoroutineContext().get(IDClkQ0.eTQUrp));
        this.zYD7SXW6 = iMpOqqnEszJ2B0a;
        this.xINpNt2d = engine.getCoroutineContext().plus(iMpOqqnEszJ2B0a);
        int i10 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.fdmP9GD = new W7Cnq5(z10, i10, defaultConstructorMarker);
        XbU7b xbU7b = new XbU7b(z10, i10, defaultConstructorMarker);
        this.vskcqLTQ = xbU7b;
        HicDZW hicDZW = new HicDZW(z10, i10, defaultConstructorMarker);
        this.pz7TsV = hicDZW;
        this.dNE3s = new p269io.ktor.client.statement.AAnYcst(z10, i10, defaultConstructorMarker);
        this.i2VlO = p499qa.LNd998w.eszJ2B0a(true);
        this.zigsCJW = engine.getConfig();
        this.ca3iT = new p379ma.AAnYcst();
        HicDZW hicDZW2 = new HicDZW();
        this.bBHqyf = hicDZW2;
        if (this.gmzPK) {
            iMpOqqnEszJ2B0a.q1ORKN(new Function1() { // from class: io.ktor.client.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.osx7Pl0E(this.njNibPNp, (Throwable) obj);
                }
            });
        }
        engine.eeLOeo0r(this);
        hicDZW.q1ORKN(HicDZW.dUI84.aXYSYCVY(), new MY3jR(null));
        HicDZW.uYRSwDm(hicDZW2, AliKj1I.rjljd6i(), null, 2, null);
        HicDZW.uYRSwDm(hicDZW2, p269io.ktor.client.plugins.LNd998w.ivfTYNl(), null, 2, null);
        HicDZW.uYRSwDm(hicDZW2, Bv3FS.ivfTYNl(), null, 2, null);
        if (userConfig.zPJpxWz()) {
            hicDZW2.uTIfLNK0("DefaultTransformers", new Function1() { // from class: io.ktor.client.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.ivfTYNl((RFQ3AA8) obj);
                }
            });
        }
        HicDZW.uYRSwDm(hicDZW2, GMtmhHQ.eLbhX59K, null, 2, null);
        HicDZW.uYRSwDm(hicDZW2, VI3TfJlk.qLLw0g(), null, 2, null);
        if (userConfig.rjljd6i()) {
            HicDZW.uYRSwDm(hicDZW2, LksRT6.osx7Pl0E(), null, 2, null);
        }
        hicDZW2.rtsRj(userConfig);
        if (userConfig.zPJpxWz()) {
            HicDZW.uYRSwDm(hicDZW2, Jg4Z0Io9.rjljd6i(), null, 2, null);
        }
        p269io.ktor.client.plugins.W7Cnq5.zDWsfFRp(hicDZW2);
        hicDZW2.qLLw0g(this);
        xbU7b.q1ORKN(XbU7b.dUI84.aXYSYCVY(), new AAnYcst(null));
    }

    public static Unit ivfTYNl(RFQ3AA8 install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        GU39Hcg.zDWsfFRp(install);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(RFQ3AA8 rfq3aa8, Throwable th2) {
        if (th2 != null) {
            YcaGN.osx7Pl0E(rfq3aa8.njNibPNp, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        if (xnFvJEz.compareAndSet(this, 0, 1)) {
            p499qa.AAnYcst aAnYcst = (p499qa.AAnYcst) this.i2VlO.ivfTYNl(O5Z56VT6.eszJ2B0a());
            for (p499qa.MY3jR mY3jR : aAnYcst.zDWsfFRp()) {
                Intrinsics.checkNotNull(mY3jR, "null cannot be cast to non-null type io.ktor.util.AttributeKey<kotlin.Any>");
                Object objIvfTYNl = aAnYcst.ivfTYNl(mY3jR);
                if (objIvfTYNl instanceof AutoCloseable) {
                    U080F.eszJ2B0a((AutoCloseable) objIvfTYNl);
                }
            }
            this.zYD7SXW6.ivfTYNl();
            if (this.gmzPK) {
                this.njNibPNp.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dUI84(p317ka.LNd998w lNd998w, Continuation continuation) {
        C1415RFQ3AA8 c1415rfq3aa8;
        if (continuation instanceof C1415RFQ3AA8) {
            c1415rfq3aa8 = (C1415RFQ3AA8) continuation;
            int i10 = c1415rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1415rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c1415rfq3aa8 = new C1415RFQ3AA8(continuation);
            }
        } else {
            c1415rfq3aa8 = new C1415RFQ3AA8(continuation);
        }
        Object objZDWsfFRp = c1415rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1415rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objZDWsfFRp);
            this.ca3iT.eszJ2B0a(p348la.MY3jR.eszJ2B0a(), lNd998w);
            W7Cnq5 w7Cnq5 = this.fdmP9GD;
            Object objIvfTYNl = lNd998w.ivfTYNl();
            c1415rfq3aa8.label = 1;
            objZDWsfFRp = w7Cnq5.zDWsfFRp(lNd998w, objIvfTYNl, c1415rfq3aa8);
            if (objZDWsfFRp == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objZDWsfFRp);
        }
        Intrinsics.checkNotNull(objZDWsfFRp, "null cannot be cast to non-null type io.ktor.client.call.HttpClientCall");
        return (p269io.ktor.client.call.AAnYcst) objZDWsfFRp;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.xINpNt2d;
    }

    public final HicDZW oZ7qYn() {
        return this.bBHqyf;
    }

    public final XbU7b q1ORKN() {
        return this.vskcqLTQ;
    }

    public final W7Cnq5 qLLw0g() {
        return this.fdmP9GD;
    }

    public final p379ma.AAnYcst rjljd6i() {
        return this.ca3iT;
    }

    public String toString() {
        return "HttpClient[" + this.njNibPNp + ']';
    }

    public final HicDZW uTIfLNK0() {
        return this.pz7TsV;
    }

    public final p499qa.AAnYcst xh7Miikf() {
        return this.i2VlO;
    }

    public final p269io.ktor.client.statement.AAnYcst zPJpxWz() {
        return this.dNE3s;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(p269io.ktor.client.engine.AAnYcst engine, HicDZW userConfig, boolean z10) {
        this(engine, userConfig);
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        this.gmzPK = z10;
    }
}
