package p269io.ktor.utils.io;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlinx.coroutines.VI3TfJlk;
import p497q7.SFMiYa;
import p591tb.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR implements p269io.ktor.utils.io.LNd998w, HicDZW {
    public static final /* synthetic */ AtomicReferenceFieldUpdater dUI84 = AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, Object.class, "suspensionSlot");
    public static final /* synthetic */ AtomicReferenceFieldUpdater oZ7qYn = AtomicReferenceFieldUpdater.newUpdater(MY3jR.class, Object.class, "_closedCause");
    volatile /* synthetic */ Object _closedCause;
    public final boolean aXYSYCVY;
    public final p591tb.MY3jR eLbhX59K;
    private volatile int flushBufferSize;
    public final p591tb.MY3jR ivfTYNl;
    public final p591tb.MY3jR osx7Pl0E;
    volatile /* synthetic */ Object suspensionSlot;
    public final Object zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oZ7qYn(0, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.aXYSYCVY(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1427MY3jR {
        public static final AAnYcst eszJ2B0a = AAnYcst.eszJ2B0a;

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst {
            public static final Object eLbhX59K;
            public static final /* synthetic */ AAnYcst eszJ2B0a = new AAnYcst();
            public static final C1428MY3jR aXYSYCVY = new C1428MY3jR(null);

            static {
                Result.Companion companion = Result.INSTANCE;
                eLbhX59K = Result.m429constructorimpl(Unit.INSTANCE);
            }

            public final Object aXYSYCVY() {
                return eLbhX59K;
            }

            public final C1428MY3jR eszJ2B0a() {
                return aXYSYCVY;
            }
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$LNd998w */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements N1vNRFSd {
            public final Continuation aXYSYCVY;
            public Throwable eLbhX59K;

            public LNd998w(Continuation continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                this.aXYSYCVY = continuation;
                if (p269io.ktor.utils.io.RFQ3AA8.eszJ2B0a()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("ReadTask 0x");
                    String string = Integer.toString(osx7Pl0E().hashCode(), CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb2.append(string);
                    Throwable th2 = new Throwable(sb2.toString());
                    ExceptionsKt.stackTraceToString(th2);
                    eszJ2B0a(th2);
                }
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public void aXYSYCVY() {
                N1vNRFSd.C1429MY3jR.eszJ2B0a(this);
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public String eLbhX59K() {
                return SFMiYa.READ;
            }

            public void eszJ2B0a(Throwable th2) {
                this.eLbhX59K = th2;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public Throwable ivfTYNl() {
                return this.eLbhX59K;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public Continuation osx7Pl0E() {
                return this.aXYSYCVY;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public void zDWsfFRp(Throwable th2) {
                N1vNRFSd.C1429MY3jR.aXYSYCVY(this, th2);
            }
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1428MY3jR implements InterfaceC1427MY3jR {
            public final Throwable aXYSYCVY;

            public C1428MY3jR(Throwable th2) {
                this.aXYSYCVY = th2;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C1428MY3jR) && Intrinsics.areEqual(this.aXYSYCVY, ((C1428MY3jR) obj).aXYSYCVY);
            }

            public final Throwable eszJ2B0a() {
                return this.aXYSYCVY;
            }

            public int hashCode() {
                Throwable th2 = this.aXYSYCVY;
                if (th2 == null) {
                    return 0;
                }
                return th2.hashCode();
            }

            public String toString() {
                return "Closed(cause=" + this.aXYSYCVY + ')';
            }
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$N1vNRFSd */
        /* JADX INFO: compiled from: Obfuscated */
        public interface N1vNRFSd extends InterfaceC1427MY3jR {

            /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1429MY3jR {
                public static void aXYSYCVY(N1vNRFSd n1vNRFSd, Throwable th2) {
                    Object objAXYSYCVY;
                    Continuation continuationOsx7Pl0E = n1vNRFSd.osx7Pl0E();
                    if (th2 != null) {
                        Result.Companion companion = Result.INSTANCE;
                        objAXYSYCVY = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    } else {
                        objAXYSYCVY = InterfaceC1427MY3jR.eszJ2B0a.aXYSYCVY();
                    }
                    continuationOsx7Pl0E.resumeWith(objAXYSYCVY);
                }

                public static void eszJ2B0a(N1vNRFSd n1vNRFSd) {
                    n1vNRFSd.osx7Pl0E().resumeWith(InterfaceC1427MY3jR.eszJ2B0a.aXYSYCVY());
                }
            }

            void aXYSYCVY();

            String eLbhX59K();

            Throwable ivfTYNl();

            Continuation osx7Pl0E();

            void zDWsfFRp(Throwable th2);
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$RFQ3AA8 */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements InterfaceC1427MY3jR {
            public static final RFQ3AA8 aXYSYCVY = new RFQ3AA8();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RFQ3AA8);
            }

            public int hashCode() {
                return -231472095;
            }

            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: renamed from: io.ktor.utils.io.MY3jR$MY3jR$XbU7b */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements N1vNRFSd {
            public final Continuation aXYSYCVY;
            public Throwable eLbhX59K;

            public XbU7b(Continuation continuation) {
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                this.aXYSYCVY = continuation;
                if (p269io.ktor.utils.io.RFQ3AA8.eszJ2B0a()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("WriteTask 0x");
                    String string = Integer.toString(osx7Pl0E().hashCode(), CharsKt.checkRadix(16));
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb2.append(string);
                    Throwable th2 = new Throwable(sb2.toString());
                    ExceptionsKt.stackTraceToString(th2);
                    eszJ2B0a(th2);
                }
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public void aXYSYCVY() {
                N1vNRFSd.C1429MY3jR.eszJ2B0a(this);
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public String eLbhX59K() {
                return SFMiYa.WRITE;
            }

            public void eszJ2B0a(Throwable th2) {
                this.eLbhX59K = th2;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public Throwable ivfTYNl() {
                return this.eLbhX59K;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public Continuation osx7Pl0E() {
                return this.aXYSYCVY;
            }

            @Override // p269io.ktor.utils.io.MY3jR.InterfaceC1427MY3jR.N1vNRFSd
            public void zDWsfFRp(Throwable th2) {
                N1vNRFSd.C1429MY3jR.aXYSYCVY(this, th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd extends FunctionReferenceImpl implements Function1 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(1, NUIvmoc.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final NUIvmoc invoke(Throwable th2) {
            return new NUIvmoc(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b extends FunctionReferenceImpl implements Function1 {
        public static final XbU7b INSTANCE = new XbU7b();

        public XbU7b() {
            super(1, O5Z56VT6.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final O5Z56VT6 invoke(Throwable th2) {
            return new O5Z56VT6(th2);
        }
    }

    public MY3jR(boolean z10) {
        this.aXYSYCVY = z10;
        this.eLbhX59K = new p591tb.MY3jR();
        this.zDWsfFRp = new Object();
        this.suspensionSlot = InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY;
        this.ivfTYNl = new p591tb.MY3jR();
        this.osx7Pl0E = new p591tb.MY3jR();
        this._closedCause = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p269io.ktor.utils.io.HicDZW
    public Object aXYSYCVY(Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                lNd998w.label = 1;
                if (eszJ2B0a(lNd998w) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(oZ7qYn, this, null, VI3TfJlk.eszJ2B0a())) {
            return Unit.INSTANCE;
        }
        uTIfLNK0(null);
        return Unit.INSTANCE;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Throwable dUI84() {
        U080F u080f = (U080F) this._closedCause;
        if (u080f != null) {
            return U080F.eLbhX59K(u080f, null, 1, null);
        }
        return null;
    }

    @Override // p269io.ktor.utils.io.HicDZW
    public boolean eLbhX59K() {
        return this._closedCause != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p269io.ktor.utils.io.HicDZW
    public Object eszJ2B0a(Continuation continuation) throws Throwable {
        RFQ3AA8 rfq3aa8;
        MY3jR mY3jR;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p269io.ktor.utils.io.XbU7b.mTWLV(this);
            uYRSwDm();
            if (this.flushBufferSize < 1048576) {
                return Unit.INSTANCE;
            }
            mY3jR = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (MY3jR) rfq3aa8.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (this.flushBufferSize >= 1048576 && this._closedCause == null) {
            rfq3aa8.L$0 = mY3jR;
            rfq3aa8.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(rfq3aa8), 1);
            vI3TfJlk.z3luKc();
            InterfaceC1427MY3jR.XbU7b xbU7b = new InterfaceC1427MY3jR.XbU7b(vI3TfJlk);
            InterfaceC1427MY3jR interfaceC1427MY3jR = (InterfaceC1427MY3jR) mY3jR.suspensionSlot;
            boolean z10 = interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.C1428MY3jR;
            if (z10 || androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, mY3jR, interfaceC1427MY3jR, xbU7b)) {
                if (interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.XbU7b) {
                    InterfaceC1427MY3jR.N1vNRFSd n1vNRFSd = (InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR;
                    n1vNRFSd.zDWsfFRp(new AXWzg4r(xbU7b.eLbhX59K(), n1vNRFSd.ivfTYNl()));
                } else if (interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.N1vNRFSd) {
                    ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR).aXYSYCVY();
                } else if (z10) {
                    xbU7b.zDWsfFRp(((InterfaceC1427MY3jR.C1428MY3jR) interfaceC1427MY3jR).eszJ2B0a());
                } else if (!Intrinsics.areEqual(interfaceC1427MY3jR, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (this.flushBufferSize < 1048576 || this._closedCause != null) {
                    InterfaceC1427MY3jR interfaceC1427MY3jR2 = (InterfaceC1427MY3jR) mY3jR.suspensionSlot;
                    if ((interfaceC1427MY3jR2 instanceof InterfaceC1427MY3jR.XbU7b) && androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, mY3jR, interfaceC1427MY3jR2, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
                        ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR2).aXYSYCVY();
                    }
                }
            } else {
                xbU7b.aXYSYCVY();
            }
            Object objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(rfq3aa8);
            }
            if (objSMxPLer == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    public final void mTWLV() {
        synchronized (this.zDWsfFRp) {
            this.eLbhX59K.ygu2r(this.ivfTYNl);
            this.flushBufferSize = 0;
            Unit unit = Unit.INSTANCE;
        }
        InterfaceC1427MY3jR interfaceC1427MY3jR = (InterfaceC1427MY3jR) this.suspensionSlot;
        if ((interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.XbU7b) && androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, this, interfaceC1427MY3jR, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
            ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR).aXYSYCVY();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p269io.ktor.utils.io.LNd998w
    public Object oZ7qYn(int i10, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        MY3jR mY3jR;
        Object objSMxPLer;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i11 = aAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = aAnYcst.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            p269io.ktor.utils.io.XbU7b.mTWLV(this);
            if (this.ivfTYNl.rjljd6i() >= i10) {
                return Boxing.boxBoolean(true);
            }
            mY3jR = this;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = aAnYcst.I$0;
            mY3jR = (MY3jR) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
        }
        do {
            long j10 = i10;
            if (((long) this.flushBufferSize) + this.ivfTYNl.rjljd6i() >= j10 || this._closedCause != null) {
                if (this.ivfTYNl.rjljd6i() < 1048576) {
                    mTWLV();
                }
                return Boxing.boxBoolean(this.ivfTYNl.rjljd6i() >= j10);
            }
            aAnYcst.L$0 = mY3jR;
            aAnYcst.I$0 = i10;
            aAnYcst.label = 1;
            VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(aAnYcst), 1);
            vI3TfJlk.z3luKc();
            InterfaceC1427MY3jR.LNd998w lNd998w = new InterfaceC1427MY3jR.LNd998w(vI3TfJlk);
            InterfaceC1427MY3jR interfaceC1427MY3jR = (InterfaceC1427MY3jR) mY3jR.suspensionSlot;
            boolean z10 = interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.C1428MY3jR;
            if (z10 || androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, mY3jR, interfaceC1427MY3jR, lNd998w)) {
                if (interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.LNd998w) {
                    InterfaceC1427MY3jR.N1vNRFSd n1vNRFSd = (InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR;
                    n1vNRFSd.zDWsfFRp(new AXWzg4r(lNd998w.eLbhX59K(), n1vNRFSd.ivfTYNl()));
                } else if (interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.N1vNRFSd) {
                    ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR).aXYSYCVY();
                } else if (z10) {
                    lNd998w.zDWsfFRp(((InterfaceC1427MY3jR.C1428MY3jR) interfaceC1427MY3jR).eszJ2B0a());
                } else if (!Intrinsics.areEqual(interfaceC1427MY3jR, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (((long) this.flushBufferSize) + this.ivfTYNl.rjljd6i() >= j10 || this._closedCause != null) {
                    InterfaceC1427MY3jR interfaceC1427MY3jR2 = (InterfaceC1427MY3jR) mY3jR.suspensionSlot;
                    if ((interfaceC1427MY3jR2 instanceof InterfaceC1427MY3jR.LNd998w) && androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, mY3jR, interfaceC1427MY3jR2, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
                        ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR2).aXYSYCVY();
                    }
                }
            } else {
                lNd998w.aXYSYCVY();
            }
            objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(aAnYcst);
            }
        } while (objSMxPLer != coroutine_suspended);
        return coroutine_suspended;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public void osx7Pl0E(Throwable th2) {
        if (this._closedCause != null) {
            return;
        }
        U080F u080f = new U080F(th2);
        androidx.concurrent.futures.AAnYcst.eszJ2B0a(oZ7qYn, this, null, u080f);
        uTIfLNK0(U080F.eLbhX59K(u080f, null, 1, null));
    }

    public void q1ORKN() {
        uYRSwDm();
        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(oZ7qYn, this, null, VI3TfJlk.eszJ2B0a())) {
            uTIfLNK0(null);
        }
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public Gyx10a rjljd6i() throws Throwable {
        U080F u080f = (U080F) this._closedCause;
        if (u080f != null) {
            u080f.eszJ2B0a(N1vNRFSd.INSTANCE);
        }
        if (this.ivfTYNl.d3penA()) {
            mTWLV();
        }
        return this.ivfTYNl;
    }

    public String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }

    public final void uTIfLNK0(Throwable th2) {
        InterfaceC1427MY3jR interfaceC1427MY3jR = (InterfaceC1427MY3jR) dUI84.getAndSet(this, th2 != null ? new InterfaceC1427MY3jR.C1428MY3jR(th2) : InterfaceC1427MY3jR.eszJ2B0a.eszJ2B0a());
        if (interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.N1vNRFSd) {
            ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR).zDWsfFRp(th2);
        }
    }

    public void uYRSwDm() {
        if (this.osx7Pl0E.d3penA()) {
            return;
        }
        synchronized (this.zDWsfFRp) {
            int iRjljd6i = (int) this.osx7Pl0E.rjljd6i();
            this.eLbhX59K.nMgzJAb(this.osx7Pl0E);
            this.flushBufferSize += iRjljd6i;
            Unit unit = Unit.INSTANCE;
        }
        InterfaceC1427MY3jR interfaceC1427MY3jR = (InterfaceC1427MY3jR) this.suspensionSlot;
        if ((interfaceC1427MY3jR instanceof InterfaceC1427MY3jR.LNd998w) && androidx.concurrent.futures.AAnYcst.eszJ2B0a(dUI84, this, interfaceC1427MY3jR, InterfaceC1427MY3jR.RFQ3AA8.aXYSYCVY)) {
            ((InterfaceC1427MY3jR.N1vNRFSd) interfaceC1427MY3jR).aXYSYCVY();
        }
    }

    public final boolean yxejkub() {
        return this.aXYSYCVY;
    }

    @Override // p269io.ktor.utils.io.HicDZW
    public p591tb.VI3TfJlk zDWsfFRp() throws O5Z56VT6 {
        U080F u080f;
        if (eLbhX59K() && ((u080f = (U080F) this._closedCause) == null || u080f.eszJ2B0a(XbU7b.INSTANCE) == null)) {
            throw new O5Z56VT6(null, 1, null);
        }
        return this.osx7Pl0E;
    }

    @Override // p269io.ktor.utils.io.LNd998w
    public boolean zPJpxWz() {
        if (dUI84() == null) {
            return eLbhX59K() && this.flushBufferSize == 0 && this.ivfTYNl.d3penA();
        }
        return true;
    }

    public /* synthetic */ MY3jR(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
