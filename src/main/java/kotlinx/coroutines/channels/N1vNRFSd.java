package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.SvaBAkIt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p257ib.GMtmhHQ;
import p257ib.ItX6BnZf;
import p257ib.Kuh1mAB7;
import p257ib.RkdvoZ;
import p257ib.ZKBAd;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd implements kotlinx.coroutines.channels.W7Cnq5 {
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final Function3 gmzPK;
    public final int njNibPNp;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public final Function1 vo5p9AUA;
    public static final /* synthetic */ AtomicLongFieldUpdater zYD7SXW6 = AtomicLongFieldUpdater.newUpdater(N1vNRFSd.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater xINpNt2d = AtomicLongFieldUpdater.newUpdater(N1vNRFSd.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater fdmP9GD = AtomicLongFieldUpdater.newUpdater(N1vNRFSd.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater vskcqLTQ = AtomicLongFieldUpdater.newUpdater(N1vNRFSd.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater pz7TsV = AtomicReferenceFieldUpdater.newUpdater(N1vNRFSd.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater dNE3s = AtomicReferenceFieldUpdater.newUpdater(N1vNRFSd.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater i2VlO = AtomicReferenceFieldUpdater.newUpdater(N1vNRFSd.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater zigsCJW = AtomicReferenceFieldUpdater.newUpdater(N1vNRFSd.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater ca3iT = AtomicReferenceFieldUpdater.newUpdater(N1vNRFSd.class, Object.class, "closeHandler$volatile");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function3 {
        public AAnYcst(Object obj) {
            super(3, obj, N1vNRFSd.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((Throwable) obj, obj2, (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2, Object obj, CoroutineContext coroutineContext) {
            ((N1vNRFSd) this.receiver).r5PETn(th2, obj, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class LNd998w extends FunctionReferenceImpl implements Function3 {
        public static final LNd998w INSTANCE = new LNd998w();

        public LNd998w() {
            super(3, N1vNRFSd.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((N1vNRFSd) obj, (kotlinx.coroutines.selects.Lx1jI) obj2, obj3);
            return Unit.INSTANCE;
        }

        public final void invoke(N1vNRFSd n1vNRFSd, kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
            n1vNRFSd.ixFdeR(lx1jI, obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements HicDZW, SvaBAkIt {
        public Object njNibPNp = kotlinx.coroutines.channels.XbU7b.mTWLV;
        public kotlinx.coroutines.VI3TfJlk vo5p9AUA;

        public MY3jR() {
        }

        public final boolean dUI84() throws Throwable {
            this.njNibPNp = kotlinx.coroutines.channels.XbU7b.mK94T();
            Throwable thPXVfQS = N1vNRFSd.this.pXVfQS();
            if (thPXVfQS == null) {
                return false;
            }
            throw ZKBAd.eszJ2B0a(thPXVfQS);
        }

        @Override // kotlinx.coroutines.channels.HicDZW
        public Object eszJ2B0a(Continuation continuation) throws Throwable {
            Bv3FS bv3FSWZvYQ;
            boolean zDUI84 = true;
            if (this.njNibPNp == kotlinx.coroutines.channels.XbU7b.mTWLV || this.njNibPNp == kotlinx.coroutines.channels.XbU7b.mK94T()) {
                N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                Bv3FS bv3FS = (Bv3FS) N1vNRFSd.gbFHS2().get(n1vNRFSd);
                while (!n1vNRFSd.pIeOLUO0()) {
                    long andIncrement = N1vNRFSd.supclA().getAndIncrement(n1vNRFSd);
                    int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                    long j10 = andIncrement / ((long) i10);
                    int i11 = (int) (andIncrement % ((long) i10));
                    if (bv3FS.gmzPK != j10) {
                        bv3FSWZvYQ = n1vNRFSd.wZvYQ(j10, bv3FS);
                        if (bv3FSWZvYQ == null) {
                            continue;
                        }
                    } else {
                        bv3FSWZvYQ = bv3FS;
                    }
                    Object objIQJlO = n1vNRFSd.iQJlO(bv3FSWZvYQ, i11, andIncrement, null);
                    if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objIQJlO == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                        if (andIncrement < n1vNRFSd.yRhi0ouT()) {
                            bv3FSWZvYQ.eLbhX59K();
                        }
                        bv3FS = bv3FSWZvYQ;
                    } else {
                        if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                            return osx7Pl0E(bv3FSWZvYQ, i11, andIncrement, continuation);
                        }
                        bv3FSWZvYQ.eLbhX59K();
                        this.njNibPNp = objIQJlO;
                    }
                }
                zDUI84 = dUI84();
            }
            return Boxing.boxBoolean(zDUI84);
        }

        @Override // kotlinx.coroutines.SvaBAkIt
        public void ivfTYNl(ItX6BnZf itX6BnZf, int i10) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            if (vI3TfJlk != null) {
                vI3TfJlk.ivfTYNl(itX6BnZf, i10);
            }
        }

        @Override // kotlinx.coroutines.channels.HicDZW
        public Object next() throws Throwable {
            Object obj = this.njNibPNp;
            if (obj == kotlinx.coroutines.channels.XbU7b.mTWLV) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.njNibPNp = kotlinx.coroutines.channels.XbU7b.mTWLV;
            if (obj != kotlinx.coroutines.channels.XbU7b.mK94T()) {
                return obj;
            }
            throw ZKBAd.eszJ2B0a(N1vNRFSd.this.oFBLnx7());
        }

        public final void oZ7qYn() {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            Intrinsics.checkNotNull(vI3TfJlk);
            this.vo5p9AUA = null;
            this.njNibPNp = kotlinx.coroutines.channels.XbU7b.mK94T();
            Throwable thPXVfQS = N1vNRFSd.this.pXVfQS();
            if (thPXVfQS == null) {
                Result.Companion companion = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thPXVfQS)));
            }
        }

        public final Object osx7Pl0E(Bv3FS bv3FS, int i10, long j10, Continuation continuation) throws Throwable {
            Boolean boolBoxBoolean;
            Bv3FS bv3FSWZvYQ;
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            kotlinx.coroutines.VI3TfJlk vI3TfJlkAXYSYCVY = kotlinx.coroutines.NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(continuation));
            try {
                this.vo5p9AUA = vI3TfJlkAXYSYCVY;
                try {
                    Object objIQJlO = n1vNRFSd.iQJlO(bv3FS, i10, j10, this);
                    if (objIQJlO != kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                        Function3 function3F4bPf = null;
                        if (objIQJlO == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                            if (j10 < n1vNRFSd.yRhi0ouT()) {
                                bv3FS.eLbhX59K();
                            }
                            Bv3FS bv3FS2 = (Bv3FS) N1vNRFSd.gbFHS2().get(n1vNRFSd);
                            while (true) {
                                if (n1vNRFSd.pIeOLUO0()) {
                                    oZ7qYn();
                                    break;
                                }
                                long andIncrement = N1vNRFSd.supclA().getAndIncrement(n1vNRFSd);
                                int i11 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                                long j11 = andIncrement / ((long) i11);
                                int i12 = (int) (andIncrement % ((long) i11));
                                if (bv3FS2.gmzPK != j11) {
                                    bv3FSWZvYQ = n1vNRFSd.wZvYQ(j11, bv3FS2);
                                    if (bv3FSWZvYQ == null) {
                                    }
                                } else {
                                    bv3FSWZvYQ = bv3FS2;
                                }
                                Object objIQJlO2 = n1vNRFSd.iQJlO(bv3FSWZvYQ, i12, andIncrement, this);
                                if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                                    n1vNRFSd.sxIF4R1(this, bv3FSWZvYQ, i12);
                                    break;
                                }
                                if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                                    if (andIncrement < n1vNRFSd.yRhi0ouT()) {
                                        bv3FSWZvYQ.eLbhX59K();
                                    }
                                    bv3FS2 = bv3FSWZvYQ;
                                } else {
                                    if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    bv3FSWZvYQ.eLbhX59K();
                                    this.njNibPNp = objIQJlO2;
                                    this.vo5p9AUA = null;
                                    boolBoxBoolean = Boxing.boxBoolean(true);
                                    Function1 function1 = n1vNRFSd.vo5p9AUA;
                                    if (function1 != null) {
                                        function3F4bPf = n1vNRFSd.f4bPf(function1, objIQJlO2);
                                    }
                                }
                            }
                        } else {
                            bv3FS.eLbhX59K();
                            this.njNibPNp = objIQJlO;
                            this.vo5p9AUA = null;
                            boolBoxBoolean = Boxing.boxBoolean(true);
                            Function1 function2 = n1vNRFSd.vo5p9AUA;
                            if (function2 != null) {
                                function3F4bPf = n1vNRFSd.f4bPf(function2, objIQJlO);
                            }
                        }
                        vI3TfJlkAXYSYCVY.oyaOvpOs(boolBoxBoolean, function3F4bPf);
                        break;
                    }
                    n1vNRFSd.sxIF4R1(this, bv3FS, i10);
                    Object objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    return objSMxPLer;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    vI3TfJlkAXYSYCVY.fIz14cTt();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }

        public final boolean rjljd6i(Object obj) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            Intrinsics.checkNotNull(vI3TfJlk);
            this.vo5p9AUA = null;
            this.njNibPNp = obj;
            Boolean bool = Boolean.TRUE;
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            Function1 function1 = n1vNRFSd.vo5p9AUA;
            return kotlinx.coroutines.channels.XbU7b.nyeBEo(vI3TfJlk, bool, function1 != null ? n1vNRFSd.f4bPf(function1, obj) : null);
        }

        public final void zPJpxWz() {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = this.vo5p9AUA;
            Intrinsics.checkNotNull(vI3TfJlk);
            this.vo5p9AUA = null;
            this.njNibPNp = kotlinx.coroutines.channels.XbU7b.mK94T();
            Throwable thPXVfQS = N1vNRFSd.this.pXVfQS();
            if (thPXVfQS == null) {
                Result.Companion companion = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thPXVfQS)));
            }
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class C1503N1vNRFSd extends FunctionReferenceImpl implements Function3 {
        public static final C1503N1vNRFSd INSTANCE = new C1503N1vNRFSd();

        public C1503N1vNRFSd() {
            super(3, N1vNRFSd.class, "processResultSelectReceiveCatching", qYkcJkCHDCbfS.vtadCxFSNa, 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(N1vNRFSd n1vNRFSd, Object obj, Object obj2) {
            return n1vNRFSd.elpzZmY(obj, obj2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class RFQ3AA8 extends FunctionReferenceImpl implements Function3 {
        public RFQ3AA8(Object obj) {
            super(3, obj, N1vNRFSd.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m1948invoke5_sEAP8((Throwable) obj, ((Lx1jI) obj2).qLLw0g(), (CoroutineContext) obj3);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-5_sEAP8, reason: not valid java name */
        public final void m1948invoke5_sEAP8(Throwable th2, Object obj, CoroutineContext coroutineContext) {
            ((N1vNRFSd) this.receiver).jwHWK(th2, obj, coroutineContext);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objK85yoboL = N1vNRFSd.this.k85yoboL(null, 0, 0L, this);
            return objK85yoboL == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objK85yoboL : Lx1jI.aXYSYCVY(objK85yoboL);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objJQ1un5PA = N1vNRFSd.jQ1un5PA(N1vNRFSd.this, this);
            return objJQ1un5PA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJQ1un5PA : Lx1jI.aXYSYCVY(objJQ1un5PA);
        }
    }

    public N1vNRFSd(int i10, Function1 function1) {
        this.njNibPNp = i10;
        this.vo5p9AUA = function1;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = kotlinx.coroutines.channels.XbU7b.eTQUrp(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = htsFy();
        Bv3FS bv3FS = new Bv3FS(0L, null, this, 3);
        this.sendSegment$volatile = bv3FS;
        this.receiveSegment$volatile = bv3FS;
        if (sgCXktTD()) {
            bv3FS = kotlinx.coroutines.channels.XbU7b.eszJ2B0a;
            Intrinsics.checkNotNull(bv3FS, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = bv3FS;
        this.gmzPK = function1 != null ? new Function3() { // from class: kotlinx.coroutines.channels.AAnYcst
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return N1vNRFSd.xAepMXB(this.njNibPNp, (kotlinx.coroutines.selects.Lx1jI) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = kotlinx.coroutines.channels.XbU7b.rtsRj;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater ajI4U() {
        return zYD7SXW6;
    }

    public static /* synthetic */ Object bYzRfh(N1vNRFSd n1vNRFSd, Object obj, Continuation continuation) throws Throwable {
        Bv3FS bv3FS;
        Bv3FS bv3FS2 = (Bv3FS) e13FQ6().get(n1vNRFSd);
        while (true) {
            long andIncrement = ajI4U().getAndIncrement(n1vNRFSd);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zU4hrVG5i = n1vNRFSd.u4hrVG5i(andIncrement);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bv3FS2.gmzPK != j11) {
                Bv3FS bv3FSAkPTh9t = n1vNRFSd.akPTh9t(j11, bv3FS2);
                if (bv3FSAkPTh9t != null) {
                    bv3FS = bv3FSAkPTh9t;
                } else if (zU4hrVG5i) {
                    Object objOZuW0 = n1vNRFSd.oZuW0(obj, continuation);
                    if (objOZuW0 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOZuW0;
                }
            } else {
                bv3FS = bv3FS2;
            }
            N1vNRFSd n1vNRFSd2 = n1vNRFSd;
            Object obj2 = obj;
            int iIqeJCB = n1vNRFSd2.iqeJCB(bv3FS, i11, obj2, j10, null, zU4hrVG5i);
            if (iIqeJCB == 0) {
                bv3FS.eLbhX59K();
                break;
            }
            if (iIqeJCB != 1) {
                if (iIqeJCB == 2) {
                    if (!zU4hrVG5i) {
                        break;
                    }
                    bv3FS.oyaOvpOs();
                    Object objOZuW1 = n1vNRFSd2.oZuW0(obj2, continuation);
                    if (objOZuW1 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOZuW1;
                }
                if (iIqeJCB == 3) {
                    Object objFDw2PHn = n1vNRFSd2.fDw2PHn(bv3FS, i11, obj2, j10, continuation);
                    if (objFDw2PHn != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objFDw2PHn;
                }
                if (iIqeJCB == 4) {
                    if (j10 < n1vNRFSd2.cn2fu()) {
                        bv3FS.eLbhX59K();
                    }
                    Object objOZuW2 = n1vNRFSd2.oZuW0(obj2, continuation);
                    if (objOZuW2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        break;
                    }
                    return objOZuW2;
                }
                if (iIqeJCB == 5) {
                    bv3FS.eLbhX59K();
                }
                n1vNRFSd = n1vNRFSd2;
                bv3FS2 = bv3FS;
                obj = obj2;
            } else {
                break;
            }
        }
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater e13FQ6() {
        return pz7TsV;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater gbFHS2() {
        return dNE3s;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static /* synthetic */ Object jQ1un5PA(N1vNRFSd n1vNRFSd, Continuation continuation) throws Throwable {
        XbU7b xbU7b;
        Bv3FS bv3FS;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = n1vNRFSd.new XbU7b(continuation);
            }
        } else {
            xbU7b = n1vNRFSd.new XbU7b(continuation);
        }
        XbU7b xbU7b2 = xbU7b;
        Object obj = xbU7b2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b2.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ((Lx1jI) obj).qLLw0g();
        }
        ResultKt.throwOnFailure(obj);
        Bv3FS bv3FS2 = (Bv3FS) gbFHS2().get(n1vNRFSd);
        while (!n1vNRFSd.pIeOLUO0()) {
            long andIncrement = supclA().getAndIncrement(n1vNRFSd);
            int i12 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j10 = andIncrement / ((long) i12);
            int i13 = (int) (andIncrement % ((long) i12));
            if (bv3FS2.gmzPK != j10) {
                Bv3FS bv3FSWZvYQ = n1vNRFSd.wZvYQ(j10, bv3FS2);
                if (bv3FSWZvYQ == null) {
                    continue;
                } else {
                    bv3FS = bv3FSWZvYQ;
                }
            } else {
                bv3FS = bv3FS2;
            }
            N1vNRFSd n1vNRFSd2 = n1vNRFSd;
            Object objIQJlO = n1vNRFSd2.iQJlO(bv3FS, i13, andIncrement, null);
            if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                throw new IllegalStateException("unexpected");
            }
            if (objIQJlO != kotlinx.coroutines.channels.XbU7b.yxejkub) {
                if (objIQJlO != kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                    bv3FS.eLbhX59K();
                    return Lx1jI.aXYSYCVY.eLbhX59K(objIQJlO);
                }
                xbU7b2.label = 1;
                Object objK85yoboL = n1vNRFSd2.k85yoboL(bv3FS, i13, andIncrement, xbU7b2);
                return objK85yoboL == coroutine_suspended ? coroutine_suspended : objK85yoboL;
            }
            if (andIncrement < n1vNRFSd2.yRhi0ouT()) {
                bv3FS.eLbhX59K();
            }
            n1vNRFSd = n1vNRFSd2;
            bv3FS2 = bv3FS;
        }
        return Lx1jI.aXYSYCVY.eszJ2B0a(n1vNRFSd.pXVfQS());
    }

    public static /* synthetic */ Object rxiMtKDl(N1vNRFSd n1vNRFSd, Continuation continuation) throws Throwable {
        Bv3FS bv3FS;
        Bv3FS bv3FS2 = (Bv3FS) gbFHS2().get(n1vNRFSd);
        while (!n1vNRFSd.pIeOLUO0()) {
            long andIncrement = supclA().getAndIncrement(n1vNRFSd);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (bv3FS2.gmzPK != j10) {
                Bv3FS bv3FSWZvYQ = n1vNRFSd.wZvYQ(j10, bv3FS2);
                if (bv3FSWZvYQ == null) {
                    continue;
                } else {
                    bv3FS = bv3FSWZvYQ;
                }
            } else {
                bv3FS = bv3FS2;
            }
            N1vNRFSd n1vNRFSd2 = n1vNRFSd;
            Object objIQJlO = n1vNRFSd2.iQJlO(bv3FS, i11, andIncrement, null);
            if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                throw new IllegalStateException("unexpected");
            }
            if (objIQJlO != kotlinx.coroutines.channels.XbU7b.yxejkub) {
                if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                    return n1vNRFSd2.pjLCAo(bv3FS, i11, andIncrement, continuation);
                }
                bv3FS.eLbhX59K();
                return objIQJlO;
            }
            if (andIncrement < n1vNRFSd2.yRhi0ouT()) {
                bv3FS.eLbhX59K();
            }
            n1vNRFSd = n1vNRFSd2;
            bv3FS2 = bv3FS;
        }
        throw ZKBAd.eszJ2B0a(n1vNRFSd.oFBLnx7());
    }

    public static final Unit sgXstV(Function1 function1, Object obj, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        RkdvoZ.eszJ2B0a(function1, obj, coroutineContext);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater supclA() {
        return xINpNt2d;
    }

    public static final Unit tV9jQB5(Object obj, N1vNRFSd n1vNRFSd, kotlinx.coroutines.selects.Lx1jI lx1jI, Throwable th2, Object obj2, CoroutineContext coroutineContext) {
        if (obj != kotlinx.coroutines.channels.XbU7b.mK94T()) {
            RkdvoZ.eszJ2B0a(n1vNRFSd.vo5p9AUA, obj, lx1jI.getContext());
        }
        return Unit.INSTANCE;
    }

    public static final Function3 xAepMXB(final N1vNRFSd n1vNRFSd, final kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj, final Object obj2) {
        return new Function3() { // from class: kotlinx.coroutines.channels.LNd998w
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return N1vNRFSd.tV9jQB5(obj2, n1vNRFSd, lx1jI, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    public static /* synthetic */ void zgyCN88q(N1vNRFSd n1vNRFSd, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        n1vNRFSd.pGHyP(j10);
    }

    public boolean aB0u11() {
        return false;
    }

    public final boolean aNB31q(long j10) {
        return j10 < htsFy() || j10 < cn2fu() + ((long) this.njNibPNp);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public void aXYSYCVY(Function1 function1) {
        if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(ca3iT, this, null, function1)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ca3iT;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != kotlinx.coroutines.channels.XbU7b.rJCQt16) {
                if (obj == kotlinx.coroutines.channels.XbU7b.jAM6dcNA) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(ca3iT, this, kotlinx.coroutines.channels.XbU7b.rJCQt16, kotlinx.coroutines.channels.XbU7b.jAM6dcNA));
        function1.invoke(pXVfQS());
    }

    public final Bv3FS akPTh9t(long j10, Bv3FS bv3FS) {
        Object objELbhX59K;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pz7TsV;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.XbU7b.eImdmIyv();
        loop0: while (true) {
            objELbhX59K = p257ib.AAnYcst.eLbhX59K(bv3FS, j10, function2);
            if (!GMtmhHQ.eLbhX59K(objELbhX59K)) {
                ItX6BnZf itX6BnZfAXYSYCVY = GMtmhHQ.aXYSYCVY(objELbhX59K);
                while (true) {
                    ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                    if (itX6BnZf.gmzPK >= itX6BnZfAXYSYCVY.gmzPK) {
                        break loop0;
                    }
                    if (!itX6BnZfAXYSYCVY.n84TFkA9()) {
                        break;
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, itX6BnZfAXYSYCVY)) {
                        if (!itX6BnZf.mTWLV()) {
                            break loop0;
                        }
                        itX6BnZf.uYRSwDm();
                        break loop0;
                    }
                    if (itX6BnZfAXYSYCVY.mTWLV()) {
                        itX6BnZfAXYSYCVY.uYRSwDm();
                    }
                }
            } else {
                break;
            }
        }
        if (GMtmhHQ.eLbhX59K(objELbhX59K)) {
            gOqrBax();
            if (bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY) < cn2fu()) {
                bv3FS.eLbhX59K();
            }
            return null;
        }
        Bv3FS bv3FS2 = (Bv3FS) GMtmhHQ.aXYSYCVY(objELbhX59K);
        long j11 = bv3FS2.gmzPK;
        if (j11 <= j10) {
            return bv3FS2;
        }
        int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
        leZeY(j11 * ((long) i10));
        if (bv3FS2.gmzPK * ((long) i10) < cn2fu()) {
            bv3FS2.eLbhX59K();
        }
        return null;
    }

    public final boolean asrpyB(Bv3FS bv3FS, int i10, long j10) {
        Object objNyeBEo;
        do {
            objNyeBEo = bv3FS.nyeBEo(i10);
            if (objNyeBEo != null && objNyeBEo != kotlinx.coroutines.channels.XbU7b.ivfTYNl) {
                if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.zDWsfFRp) {
                    return true;
                }
                if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.zPJpxWz || objNyeBEo == kotlinx.coroutines.channels.XbU7b.mK94T() || objNyeBEo == kotlinx.coroutines.channels.XbU7b.rjljd6i || objNyeBEo == kotlinx.coroutines.channels.XbU7b.oZ7qYn) {
                    return false;
                }
                if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.dUI84) {
                    return true;
                }
                return objNyeBEo != kotlinx.coroutines.channels.XbU7b.osx7Pl0E && j10 == cn2fu();
            }
        } while (!bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.oZ7qYn));
        jNLC3lHE();
        return false;
    }

    public final void ax4dV() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ca3iT;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, obj, obj == null ? kotlinx.coroutines.channels.XbU7b.rJCQt16 : kotlinx.coroutines.channels.XbU7b.jAM6dcNA));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(pXVfQS());
    }

    public final void bJd1xA(kotlinx.coroutines.selects.Lx1jI lx1jI) {
        lx1jI.eLbhX59K(kotlinx.coroutines.channels.XbU7b.mK94T());
    }

    public final void bzHsCEa(long j10) {
        Bv3FS bv3FSWZvYQ;
        Kuh1mAB7 kuh1mAB7ELbhX59K;
        Bv3FS bv3FS = (Bv3FS) dNE3s.get(this);
        while (true) {
            long j11 = xINpNt2d.get(this);
            if (j10 < Math.max(((long) this.njNibPNp) + j11, htsFy())) {
                return;
            }
            if (xINpNt2d.compareAndSet(this, j11, 1 + j11)) {
                int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (bv3FS.gmzPK != j12) {
                    bv3FSWZvYQ = wZvYQ(j12, bv3FS);
                    if (bv3FSWZvYQ == null) {
                        continue;
                    }
                } else {
                    bv3FSWZvYQ = bv3FS;
                }
                Object objIQJlO = iQJlO(bv3FSWZvYQ, i11, j11, null);
                if (objIQJlO != kotlinx.coroutines.channels.XbU7b.yxejkub) {
                    bv3FSWZvYQ.eLbhX59K();
                    Function1 function1 = this.vo5p9AUA;
                    if (function1 != null && (kuh1mAB7ELbhX59K = RkdvoZ.eLbhX59K(function1, objIQJlO, null, 2, null)) != null) {
                        throw kuh1mAB7ELbhX59K;
                    }
                } else if (j11 < yRhi0ouT()) {
                    bv3FSWZvYQ.eLbhX59K();
                }
                bv3FS = bv3FSWZvYQ;
            }
        }
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public boolean c1pvtY(Throwable th2) {
        return rrOpSI(th2, false);
    }

    public final boolean cNOKsX(long j10) {
        return k1RnCK1W(j10, true);
    }

    public final void cSo0B(kotlinx.coroutines.SFMiYa sFMiYa) {
        Result.Companion companion = Result.INSTANCE;
        sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(oFBLnx7())));
    }

    public final long cn2fu() {
        return xINpNt2d.get(this);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public final void dUI84(CancellationException cancellationException) {
        fIz14cTt(cancellationException);
    }

    public final boolean e0iijGfH(long j10) {
        if (u4hrVG5i(j10)) {
            return false;
        }
        return !aNB31q(j10 & 1152921504606846975L);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object eLbhX59K(Object obj) {
        Bv3FS bv3FS;
        if (e0iijGfH(zYD7SXW6.get(this))) {
            return Lx1jI.aXYSYCVY.aXYSYCVY();
        }
        Object obj2 = kotlinx.coroutines.channels.XbU7b.zPJpxWz;
        Bv3FS bv3FS2 = (Bv3FS) e13FQ6().get(this);
        while (true) {
            long andIncrement = ajI4U().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zU4hrVG5i = u4hrVG5i(andIncrement);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bv3FS2.gmzPK != j11) {
                Bv3FS bv3FSAkPTh9t = akPTh9t(j11, bv3FS2);
                if (bv3FSAkPTh9t != null) {
                    bv3FS = bv3FSAkPTh9t;
                } else if (zU4hrVG5i) {
                    return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
                }
            } else {
                bv3FS = bv3FS2;
            }
            int iIqeJCB = iqeJCB(bv3FS, i11, obj, j10, obj2, zU4hrVG5i);
            bv3FS2 = bv3FS;
            if (iIqeJCB == 0) {
                bv3FS2.eLbhX59K();
                return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
            }
            if (iIqeJCB == 1) {
                return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
            }
            if (iIqeJCB == 2) {
                if (zU4hrVG5i) {
                    bv3FS2.oyaOvpOs();
                    return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
                }
                SvaBAkIt svaBAkIt = obj2 instanceof SvaBAkIt ? (SvaBAkIt) obj2 : null;
                if (svaBAkIt != null) {
                    hFmLjv(svaBAkIt, bv3FS2, i11);
                }
                bv3FS2.oyaOvpOs();
                return Lx1jI.aXYSYCVY.aXYSYCVY();
            }
            if (iIqeJCB == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iIqeJCB == 4) {
                if (j10 < cn2fu()) {
                    bv3FS2.eLbhX59K();
                }
                return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
            }
            if (iIqeJCB == 5) {
                bv3FS2.eLbhX59K();
            }
            obj = obj;
        }
    }

    public final Object elpzZmY(Object obj, Object obj2) {
        return Lx1jI.aXYSYCVY(obj2 == kotlinx.coroutines.channels.XbU7b.mK94T() ? Lx1jI.aXYSYCVY.eszJ2B0a(pXVfQS()) : Lx1jI.aXYSYCVY.eLbhX59K(obj2));
    }

    public final Function3 f4bPf(final Function1 function1, final Object obj) {
        return new Function3() { // from class: kotlinx.coroutines.channels.RFQ3AA8
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                return N1vNRFSd.sgXstV(function1, obj, (Throwable) obj2, obj3, (CoroutineContext) obj4);
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    public final Object fDw2PHn(Bv3FS bv3FS, int i10, Object obj, long j10, Continuation continuation) throws Throwable {
        Object objM429constructorimpl;
        Object objSMxPLer;
        Bv3FS bv3FSAkPTh9t;
        kotlinx.coroutines.VI3TfJlk vI3TfJlkAXYSYCVY = kotlinx.coroutines.NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(continuation));
        try {
            int iIqeJCB = iqeJCB(bv3FS, i10, obj, j10, vI3TfJlkAXYSYCVY, false);
            if (iIqeJCB == 0) {
                bv3FS.eLbhX59K();
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } else {
                if (iIqeJCB != 1) {
                    if (iIqeJCB != 2) {
                        if (iIqeJCB != 4) {
                            String str = "unexpected";
                            if (iIqeJCB != 5) {
                                throw new IllegalStateException("unexpected");
                            }
                            bv3FS.eLbhX59K();
                            Bv3FS bv3FS2 = (Bv3FS) e13FQ6().get(this);
                            while (true) {
                                long andIncrement = ajI4U().getAndIncrement(this);
                                long j11 = 1152921504606846975L & andIncrement;
                                boolean zU4hrVG5i = u4hrVG5i(andIncrement);
                                int i11 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                                long j12 = j11 / ((long) i11);
                                int i12 = (int) (j11 % ((long) i11));
                                str = str;
                                if (bv3FS2.gmzPK != j12) {
                                    bv3FSAkPTh9t = akPTh9t(j12, bv3FS2);
                                    if (bv3FSAkPTh9t == null) {
                                        if (zU4hrVG5i) {
                                        }
                                    }
                                } else {
                                    bv3FSAkPTh9t = bv3FS2;
                                }
                                int iIqeJCB2 = iqeJCB(bv3FSAkPTh9t, i12, obj, j11, vI3TfJlkAXYSYCVY, zU4hrVG5i);
                                if (iIqeJCB2 == 0) {
                                    bv3FSAkPTh9t.eLbhX59K();
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                } else if (iIqeJCB2 == 1) {
                                    Result.Companion companion3 = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                                } else if (iIqeJCB2 == 2) {
                                    if (!zU4hrVG5i) {
                                        kotlinx.coroutines.VI3TfJlk vI3TfJlk = vI3TfJlkAXYSYCVY != null ? vI3TfJlkAXYSYCVY : null;
                                        if (vI3TfJlk == null) {
                                            break;
                                        }
                                        hFmLjv(vI3TfJlk, bv3FSAkPTh9t, i12);
                                        break;
                                    }
                                    bv3FSAkPTh9t.oyaOvpOs();
                                } else {
                                    if (iIqeJCB2 == 3) {
                                        throw new IllegalStateException(str);
                                    }
                                    if (iIqeJCB2 != 4) {
                                        if (iIqeJCB2 == 5) {
                                            bv3FSAkPTh9t.eLbhX59K();
                                        }
                                        bv3FS2 = bv3FSAkPTh9t;
                                    } else if (j11 < cn2fu()) {
                                        bv3FSAkPTh9t.eLbhX59K();
                                    }
                                }
                            }
                        } else if (j10 < cn2fu()) {
                            bv3FS.eLbhX59K();
                        }
                        rD35B(obj, vI3TfJlkAXYSYCVY);
                        break;
                    } else {
                        hFmLjv(vI3TfJlkAXYSYCVY, bv3FS, i10);
                    }
                    objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(continuation);
                    }
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return objSMxPLer;
                    }
                    return Unit.INSTANCE;
                }
                Result.Companion companion4 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            }
            vI3TfJlkAXYSYCVY.resumeWith(objM429constructorimpl);
            objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objSMxPLer;
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            vI3TfJlkAXYSYCVY.fIz14cTt();
            throw th2;
        }
    }

    public boolean fIz14cTt(Throwable th2) {
        if (th2 == null) {
            th2 = new CancellationException("Channel was cancelled");
        }
        return rrOpSI(th2, true);
    }

    public final boolean fJF5ikJ(Object obj, Object obj2) {
        if (obj instanceof kotlinx.coroutines.selects.Lx1jI) {
            return ((kotlinx.coroutines.selects.Lx1jI) obj).osx7Pl0E(this, obj2);
        }
        if (obj instanceof Jg4Z0Io9) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = ((Jg4Z0Io9) obj).njNibPNp;
            Lx1jI lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(Lx1jI.aXYSYCVY.eLbhX59K(obj2));
            Function1 function1 = this.vo5p9AUA;
            return kotlinx.coroutines.channels.XbU7b.nyeBEo(vI3TfJlk, lx1jIAXYSYCVY, (Function3) (function1 != null ? ydGaB1bU(function1) : null));
        }
        if (obj instanceof MY3jR) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((MY3jR) obj).rjljd6i(obj2);
        }
        if (obj instanceof kotlinx.coroutines.SFMiYa) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            kotlinx.coroutines.SFMiYa sFMiYa = (kotlinx.coroutines.SFMiYa) obj;
            Function1 function2 = this.vo5p9AUA;
            return kotlinx.coroutines.channels.XbU7b.nyeBEo(sFMiYa, obj2, (Function3) (function2 != null ? myMyVU(function2) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    public final void g6RGH0(SvaBAkIt svaBAkIt, boolean z10) {
        if (svaBAkIt instanceof kotlinx.coroutines.SFMiYa) {
            Continuation continuation = (Continuation) svaBAkIt;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(z10 ? oFBLnx7() : qCP0O())));
        } else if (svaBAkIt instanceof Jg4Z0Io9) {
            kotlinx.coroutines.VI3TfJlk vI3TfJlk = ((Jg4Z0Io9) svaBAkIt).njNibPNp;
            Result.Companion companion2 = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(Lx1jI.aXYSYCVY(Lx1jI.aXYSYCVY.eszJ2B0a(pXVfQS()))));
        } else if (svaBAkIt instanceof MY3jR) {
            ((MY3jR) svaBAkIt).zPJpxWz();
        } else {
            if (svaBAkIt instanceof kotlinx.coroutines.selects.Lx1jI) {
                ((kotlinx.coroutines.selects.Lx1jI) svaBAkIt).osx7Pl0E(this, kotlinx.coroutines.channels.XbU7b.mK94T());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + svaBAkIt).toString());
        }
    }

    public final void gGesuy64(long j10, Bv3FS bv3FS) {
        Bv3FS bv3FS2;
        Bv3FS bv3FS3;
        while (bv3FS.gmzPK < j10 && (bv3FS3 = (Bv3FS) bv3FS.osx7Pl0E()) != null) {
            bv3FS = bv3FS3;
        }
        while (true) {
            if (!bv3FS.qLLw0g() || (bv3FS2 = (Bv3FS) bv3FS.osx7Pl0E()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i2VlO;
                while (true) {
                    ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                    if (itX6BnZf.gmzPK >= bv3FS.gmzPK) {
                        return;
                    }
                    if (!bv3FS.n84TFkA9()) {
                        break;
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, bv3FS)) {
                        if (itX6BnZf.mTWLV()) {
                            itX6BnZf.uYRSwDm();
                            return;
                        }
                        return;
                    } else if (bv3FS.mTWLV()) {
                        bv3FS.uYRSwDm();
                    }
                }
            } else {
                bv3FS = bv3FS2;
            }
        }
    }

    public final void gOqrBax() {
        n84TFkA9();
    }

    public final void hFmLjv(SvaBAkIt svaBAkIt, Bv3FS bv3FS, int i10) {
        svaBAkIt.ivfTYNl(bv3FS, i10 + kotlinx.coroutines.channels.XbU7b.aXYSYCVY);
    }

    public final void hOK23P5(long j10) {
        yeAakhkZ(yiLiUsMh(j10));
    }

    public final long htsFy() {
        return fdmP9GD.get(this);
    }

    public final Object iQJlO(Bv3FS bv3FS, int i10, long j10, Object obj) {
        Object objNyeBEo = bv3FS.nyeBEo(i10);
        if (objNyeBEo == null) {
            if (j10 >= (zYD7SXW6.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return kotlinx.coroutines.channels.XbU7b.uYRSwDm;
                }
                if (bv3FS.bsO5Vo(i10, objNyeBEo, obj)) {
                    jNLC3lHE();
                    return kotlinx.coroutines.channels.XbU7b.uTIfLNK0;
                }
            }
        } else if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.zDWsfFRp && bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.rjljd6i)) {
            jNLC3lHE();
            return bv3FS.jdF33N(i10);
        }
        return pe41HzYS(bv3FS, i10, j10, obj);
    }

    public final int iqeJCB(Bv3FS bv3FS, int i10, Object obj, long j10, Object obj2, boolean z10) {
        bv3FS.z3luKc(i10, obj);
        if (z10) {
            return yRR2N(bv3FS, i10, obj, j10, obj2, z10);
        }
        Object objNyeBEo = bv3FS.nyeBEo(i10);
        if (objNyeBEo == null) {
            if (aNB31q(j10)) {
                if (bv3FS.bsO5Vo(i10, null, kotlinx.coroutines.channels.XbU7b.zDWsfFRp)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (bv3FS.bsO5Vo(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objNyeBEo instanceof SvaBAkIt) {
            bv3FS.sMxPLer(i10);
            if (fJF5ikJ(objNyeBEo, obj)) {
                bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.rjljd6i);
                pwNLHN6();
                return 0;
            }
            if (bv3FS.c1pvtY(i10, kotlinx.coroutines.channels.XbU7b.qLLw0g) == kotlinx.coroutines.channels.XbU7b.qLLw0g) {
                return 5;
            }
            bv3FS.wtGiK9b(i10, true);
            return 5;
        }
        return yRR2N(bv3FS, i10, obj, j10, obj2, z10);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public boolean isEmpty() {
        if (pIeOLUO0() || rCZ0V()) {
            return false;
        }
        return !pIeOLUO0();
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public HicDZW iterator() {
        return new MY3jR();
    }

    public final void ixFdeR(kotlinx.coroutines.selects.Lx1jI lx1jI, Object obj) {
        Bv3FS bv3FS;
        Bv3FS bv3FS2 = (Bv3FS) gbFHS2().get(this);
        while (!pIeOLUO0()) {
            long andIncrement = supclA().getAndIncrement(this);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (bv3FS2.gmzPK != j10) {
                Bv3FS bv3FSWZvYQ = wZvYQ(j10, bv3FS2);
                if (bv3FSWZvYQ == null) {
                    continue;
                } else {
                    bv3FS = bv3FSWZvYQ;
                }
            } else {
                bv3FS = bv3FS2;
            }
            kotlinx.coroutines.selects.Lx1jI lx1jI2 = lx1jI;
            Object objIQJlO = iQJlO(bv3FS, i11, andIncrement, lx1jI2);
            bv3FS2 = bv3FS;
            if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                SvaBAkIt svaBAkIt = lx1jI2 instanceof SvaBAkIt ? (SvaBAkIt) lx1jI2 : null;
                if (svaBAkIt != null) {
                    sxIF4R1(svaBAkIt, bv3FS2, i11);
                    return;
                }
                return;
            }
            if (objIQJlO != kotlinx.coroutines.channels.XbU7b.yxejkub) {
                if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                    throw new IllegalStateException("unexpected");
                }
                bv3FS2.eLbhX59K();
                lx1jI2.eLbhX59K(objIQJlO);
                return;
            }
            if (andIncrement < yRhi0ouT()) {
                bv3FS2.eLbhX59K();
            }
            lx1jI = lx1jI2;
        }
        bJd1xA(lx1jI);
    }

    public final void jNLC3lHE() {
        if (sgCXktTD()) {
            return;
        }
        Bv3FS bv3FS = (Bv3FS) i2VlO.get(this);
        while (true) {
            long andIncrement = fdmP9GD.getAndIncrement(this);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j10 = andIncrement / ((long) i10);
            if (yRhi0ouT() <= andIncrement) {
                if (bv3FS.gmzPK < j10 && bv3FS.osx7Pl0E() != null) {
                    gGesuy64(j10, bv3FS);
                }
                zgyCN88q(this, 0L, 1, null);
                return;
            }
            if (bv3FS.gmzPK != j10) {
                Bv3FS bv3FSKOOHmYh = kOOHmYh(j10, bv3FS, andIncrement);
                if (bv3FSKOOHmYh == null) {
                    continue;
                } else {
                    bv3FS = bv3FSKOOHmYh;
                }
            }
            if (k3b39g5(bv3FS, (int) (andIncrement % ((long) i10)), andIncrement)) {
                zgyCN88q(this, 0L, 1, null);
                return;
            }
            zgyCN88q(this, 0L, 1, null);
        }
    }

    public final void jwHWK(Throwable th2, Object obj, CoroutineContext coroutineContext) {
        Function1 function1 = this.vo5p9AUA;
        Intrinsics.checkNotNull(function1);
        Object objOsx7Pl0E = Lx1jI.osx7Pl0E(obj);
        Intrinsics.checkNotNull(objOsx7Pl0E);
        RkdvoZ.eszJ2B0a(function1, objOsx7Pl0E, coroutineContext);
    }

    public final boolean k1RnCK1W(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            yiLiUsMh(j10 & 1152921504606846975L);
            return (z10 && rCZ0V()) ? false : true;
        }
        if (i10 == 3) {
            hOK23P5(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    public final boolean k3b39g5(Bv3FS bv3FS, int i10, long j10) {
        Object objNyeBEo = bv3FS.nyeBEo(i10);
        if (!(objNyeBEo instanceof SvaBAkIt) || j10 < xINpNt2d.get(this) || !bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.dUI84)) {
            return r1Qlf(bv3FS, i10, j10);
        }
        if (xtDvlagA(objNyeBEo, bv3FS, i10)) {
            bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.zDWsfFRp);
            return true;
        }
        bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.zPJpxWz);
        bv3FS.wtGiK9b(i10, false);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k85yoboL(Bv3FS bv3FS, int i10, long j10, Continuation continuation) throws Throwable {
        W7Cnq5 w7Cnq5;
        Lx1jI lx1jIAXYSYCVY;
        Function3 function3;
        Bv3FS bv3FS2;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i11 = w7Cnq5.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i11 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objSMxPLer = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = w7Cnq5.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(objSMxPLer);
            w7Cnq5.L$0 = this;
            w7Cnq5.L$1 = bv3FS;
            w7Cnq5.I$0 = i10;
            w7Cnq5.J$0 = j10;
            w7Cnq5.label = 1;
            kotlinx.coroutines.VI3TfJlk vI3TfJlkAXYSYCVY = kotlinx.coroutines.NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(w7Cnq5));
            try {
                Intrinsics.checkNotNull(vI3TfJlkAXYSYCVY, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel>>");
                Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(vI3TfJlkAXYSYCVY);
                try {
                    Object objIQJlO = iQJlO(bv3FS, i10, j10, jg4Z0Io9);
                    if (objIQJlO != kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                        if (objIQJlO == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                            if (j10 < yRhi0ouT()) {
                                bv3FS.eLbhX59K();
                            }
                            Bv3FS bv3FS3 = (Bv3FS) gbFHS2().get(this);
                            while (true) {
                                if (pIeOLUO0()) {
                                    o2Yc6s8(vI3TfJlkAXYSYCVY);
                                    break;
                                }
                                long andIncrement = supclA().getAndIncrement(this);
                                int i13 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                                long j11 = andIncrement / ((long) i13);
                                int i14 = (int) (andIncrement % ((long) i13));
                                if (bv3FS3.gmzPK != j11) {
                                    Bv3FS bv3FSWZvYQ = wZvYQ(j11, bv3FS3);
                                    if (bv3FSWZvYQ != null) {
                                        bv3FS2 = bv3FSWZvYQ;
                                    }
                                } else {
                                    bv3FS2 = bv3FS3;
                                }
                                Object objIQJlO2 = iQJlO(bv3FS2, i14, andIncrement, jg4Z0Io9);
                                Bv3FS bv3FS4 = bv3FS2;
                                if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                                    sxIF4R1(jg4Z0Io9, bv3FS4, i14);
                                    break;
                                }
                                if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                                    if (andIncrement < yRhi0ouT()) {
                                        bv3FS4.eLbhX59K();
                                    }
                                    bv3FS3 = bv3FS4;
                                } else {
                                    if (objIQJlO2 == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    bv3FS4.eLbhX59K();
                                    lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(Lx1jI.aXYSYCVY.eLbhX59K(objIQJlO2));
                                    Function1 function1 = this.vo5p9AUA;
                                    function3 = (Function3) (function1 != null ? ydGaB1bU(function1) : null);
                                }
                            }
                        } else {
                            bv3FS.eLbhX59K();
                            lx1jIAXYSYCVY = Lx1jI.aXYSYCVY(Lx1jI.aXYSYCVY.eLbhX59K(objIQJlO));
                            Function1 function2 = this.vo5p9AUA;
                            function3 = (Function3) (function2 != null ? ydGaB1bU(function2) : null);
                        }
                        vI3TfJlkAXYSYCVY.oyaOvpOs(lx1jIAXYSYCVY, function3);
                        break;
                    }
                    sxIF4R1(jg4Z0Io9, bv3FS, i10);
                    objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(w7Cnq5);
                    }
                    if (objSMxPLer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    vI3TfJlkAXYSYCVY.fIz14cTt();
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objSMxPLer);
        }
        return ((Lx1jI) objSMxPLer).qLLw0g();
    }

    public final Bv3FS kOOHmYh(long j10, Bv3FS bv3FS, long j11) {
        Object objELbhX59K;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i2VlO;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.XbU7b.eImdmIyv();
        loop0: while (true) {
            objELbhX59K = p257ib.AAnYcst.eLbhX59K(bv3FS, j10, function2);
            if (!GMtmhHQ.eLbhX59K(objELbhX59K)) {
                ItX6BnZf itX6BnZfAXYSYCVY = GMtmhHQ.aXYSYCVY(objELbhX59K);
                while (true) {
                    ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                    if (itX6BnZf.gmzPK >= itX6BnZfAXYSYCVY.gmzPK) {
                        break loop0;
                    }
                    if (!itX6BnZfAXYSYCVY.n84TFkA9()) {
                        break;
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, itX6BnZfAXYSYCVY)) {
                        if (!itX6BnZf.mTWLV()) {
                            break loop0;
                        }
                        itX6BnZf.uYRSwDm();
                        break loop0;
                    }
                    if (itX6BnZfAXYSYCVY.mTWLV()) {
                        itX6BnZfAXYSYCVY.uYRSwDm();
                    }
                }
            } else {
                break;
            }
        }
        if (GMtmhHQ.eLbhX59K(objELbhX59K)) {
            gOqrBax();
            gGesuy64(j10, bv3FS);
            zgyCN88q(this, 0L, 1, null);
            return null;
        }
        Bv3FS bv3FS2 = (Bv3FS) GMtmhHQ.aXYSYCVY(objELbhX59K);
        if (bv3FS2.gmzPK <= j10) {
            return bv3FS2;
        }
        long j12 = bv3FS2.gmzPK;
        int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
        if (fdmP9GD.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            pGHyP((bv3FS2.gmzPK * ((long) i10)) - j11);
        } else {
            zgyCN88q(this, 0L, 1, null);
        }
        return null;
    }

    public final Object kuaYnerb(Object obj) {
        Bv3FS bv3FSAkPTh9t;
        Object obj2 = kotlinx.coroutines.channels.XbU7b.zDWsfFRp;
        Bv3FS bv3FS = (Bv3FS) e13FQ6().get(this);
        while (true) {
            long andIncrement = ajI4U().getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zU4hrVG5i = u4hrVG5i(andIncrement);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (bv3FS.gmzPK != j11) {
                bv3FSAkPTh9t = akPTh9t(j11, bv3FS);
                if (bv3FSAkPTh9t == null) {
                    if (zU4hrVG5i) {
                        return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
                    }
                }
            } else {
                bv3FSAkPTh9t = bv3FS;
            }
            Object obj3 = obj;
            int iIqeJCB = iqeJCB(bv3FSAkPTh9t, i11, obj3, j10, obj2, zU4hrVG5i);
            bv3FS = bv3FSAkPTh9t;
            if (iIqeJCB == 0) {
                bv3FS.eLbhX59K();
                return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
            }
            if (iIqeJCB == 1) {
                return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
            }
            if (iIqeJCB == 2) {
                if (zU4hrVG5i) {
                    bv3FS.oyaOvpOs();
                    return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
                }
                SvaBAkIt svaBAkIt = obj2 instanceof SvaBAkIt ? (SvaBAkIt) obj2 : null;
                if (svaBAkIt != null) {
                    hFmLjv(svaBAkIt, bv3FS, i11);
                }
                bzHsCEa((bv3FS.gmzPK * ((long) i10)) + ((long) i11));
                return Lx1jI.aXYSYCVY.eLbhX59K(Unit.INSTANCE);
            }
            if (iIqeJCB == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iIqeJCB == 4) {
                if (j10 < cn2fu()) {
                    bv3FS.eLbhX59K();
                }
                return Lx1jI.aXYSYCVY.eszJ2B0a(qCP0O());
            }
            if (iIqeJCB == 5) {
                bv3FS.eLbhX59K();
            }
            obj = obj3;
        }
    }

    public final void leZeY(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zYD7SXW6;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!zYD7SXW6.compareAndSet(this, j11, kotlinx.coroutines.channels.XbU7b.sMxPLer(j12, (int) (j11 >> 60))));
    }

    public final Bv3FS m7KrVcu() {
        Object obj = i2VlO.get(this);
        Bv3FS bv3FS = (Bv3FS) pz7TsV.get(this);
        if (bv3FS.gmzPK > ((Bv3FS) obj).gmzPK) {
            obj = bv3FS;
        }
        Bv3FS bv3FS2 = (Bv3FS) dNE3s.get(this);
        if (bv3FS2.gmzPK > ((Bv3FS) obj).gmzPK) {
            obj = bv3FS2;
        }
        return (Bv3FS) p257ib.AAnYcst.aXYSYCVY((p257ib.RFQ3AA8) obj);
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object mTWLV() {
        Bv3FS bv3FSWZvYQ;
        long j10 = xINpNt2d.get(this);
        long j11 = zYD7SXW6.get(this);
        if (cNOKsX(j11)) {
            return Lx1jI.aXYSYCVY.eszJ2B0a(pXVfQS());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return Lx1jI.aXYSYCVY.aXYSYCVY();
        }
        Object obj = kotlinx.coroutines.channels.XbU7b.qLLw0g;
        Bv3FS bv3FS = (Bv3FS) gbFHS2().get(this);
        while (!pIeOLUO0()) {
            long andIncrement = supclA().getAndIncrement(this);
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (bv3FS.gmzPK != j12) {
                bv3FSWZvYQ = wZvYQ(j12, bv3FS);
                if (bv3FSWZvYQ == null) {
                    continue;
                }
            } else {
                bv3FSWZvYQ = bv3FS;
            }
            Object objIQJlO = iQJlO(bv3FSWZvYQ, i11, andIncrement, obj);
            if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                SvaBAkIt svaBAkIt = obj instanceof SvaBAkIt ? (SvaBAkIt) obj : null;
                if (svaBAkIt != null) {
                    sxIF4R1(svaBAkIt, bv3FSWZvYQ, i11);
                }
                qTUhfZ(andIncrement);
                bv3FSWZvYQ.oyaOvpOs();
                return Lx1jI.aXYSYCVY.aXYSYCVY();
            }
            if (objIQJlO != kotlinx.coroutines.channels.XbU7b.yxejkub) {
                if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                    throw new IllegalStateException("unexpected");
                }
                bv3FSWZvYQ.eLbhX59K();
                return Lx1jI.aXYSYCVY.eLbhX59K(objIQJlO);
            }
            if (andIncrement < yRhi0ouT()) {
                bv3FSWZvYQ.eLbhX59K();
            }
            bv3FS = bv3FSWZvYQ;
        }
        return Lx1jI.aXYSYCVY.eszJ2B0a(pXVfQS());
    }

    public final KFunction myMyVU(Function1 function1) {
        return new AAnYcst(this);
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public boolean n84TFkA9() {
        return u4hrVG5i(zYD7SXW6.get(this));
    }

    public final void nCkWf(SvaBAkIt svaBAkIt) {
        g6RGH0(svaBAkIt, true);
    }

    public final void nZaGFW() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zYD7SXW6;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, kotlinx.coroutines.channels.XbU7b.sMxPLer(1152921504606846975L & j10, 1)));
    }

    @Override // kotlinx.coroutines.channels.H8UuVVi
    public Object nyeBEo(Object obj, Continuation continuation) {
        return bYzRfh(this, obj, continuation);
    }

    public final void o2Yc6s8(kotlinx.coroutines.SFMiYa sFMiYa) {
        Result.Companion companion = Result.INSTANCE;
        sFMiYa.resumeWith(Result.m429constructorimpl(Lx1jI.aXYSYCVY(Lx1jI.aXYSYCVY.eszJ2B0a(pXVfQS()))));
    }

    public final Throwable oFBLnx7() {
        Throwable thPXVfQS = pXVfQS();
        return thPXVfQS == null ? new U080F("Channel was closed") : thPXVfQS;
    }

    public final void oG3PNj() {
        long j10;
        long jSMxPLer;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zYD7SXW6;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jSMxPLer = kotlinx.coroutines.channels.XbU7b.sMxPLer(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jSMxPLer = kotlinx.coroutines.channels.XbU7b.sMxPLer(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jSMxPLer));
    }

    public final Object oZuW0(Object obj, Continuation continuation) throws Throwable {
        Kuh1mAB7 kuh1mAB7ELbhX59K;
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        Function1 function1 = this.vo5p9AUA;
        if (function1 == null || (kuh1mAB7ELbhX59K = RkdvoZ.eLbhX59K(function1, obj, null, 2, null)) == null) {
            Throwable thQCP0O = qCP0O();
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thQCP0O)));
        } else {
            ExceptionsKt.addSuppressed(kuh1mAB7ELbhX59K, qCP0O());
            Result.Companion companion2 = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(kuh1mAB7ELbhX59K)));
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final void pGHyP(long j10) {
        if ((vskcqLTQ.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((vskcqLTQ.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    public boolean pIeOLUO0() {
        return cNOKsX(zYD7SXW6.get(this));
    }

    public final Throwable pXVfQS() {
        return (Throwable) zigsCJW.get(this);
    }

    public final Object pe41HzYS(Bv3FS bv3FS, int i10, long j10, Object obj) {
        while (true) {
            Object objNyeBEo = bv3FS.nyeBEo(i10);
            if (objNyeBEo == null || objNyeBEo == kotlinx.coroutines.channels.XbU7b.ivfTYNl) {
                if (j10 < (zYD7SXW6.get(this) & 1152921504606846975L)) {
                    if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.oZ7qYn)) {
                        jNLC3lHE();
                        return kotlinx.coroutines.channels.XbU7b.yxejkub;
                    }
                } else {
                    if (obj == null) {
                        return kotlinx.coroutines.channels.XbU7b.uYRSwDm;
                    }
                    if (bv3FS.bsO5Vo(i10, objNyeBEo, obj)) {
                        jNLC3lHE();
                        return kotlinx.coroutines.channels.XbU7b.uTIfLNK0;
                    }
                }
            } else {
                if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.zDWsfFRp) {
                    if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.zPJpxWz && objNyeBEo != kotlinx.coroutines.channels.XbU7b.oZ7qYn) {
                        if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.mK94T()) {
                            jNLC3lHE();
                            return kotlinx.coroutines.channels.XbU7b.yxejkub;
                        }
                        if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.dUI84 && bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.osx7Pl0E)) {
                            boolean z10 = objNyeBEo instanceof LksRT6;
                            if (z10) {
                                objNyeBEo = ((LksRT6) objNyeBEo).eszJ2B0a;
                            }
                            if (xtDvlagA(objNyeBEo, bv3FS, i10)) {
                                bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.rjljd6i);
                                jNLC3lHE();
                                return bv3FS.jdF33N(i10);
                            }
                            bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.zPJpxWz);
                            bv3FS.wtGiK9b(i10, false);
                            if (z10) {
                                jNLC3lHE();
                            }
                            return kotlinx.coroutines.channels.XbU7b.yxejkub;
                        }
                    }
                    return kotlinx.coroutines.channels.XbU7b.yxejkub;
                }
                if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.rjljd6i)) {
                    jNLC3lHE();
                    return bv3FS.jdF33N(i10);
                }
            }
        }
    }

    public final Object pjLCAo(Bv3FS bv3FS, int i10, long j10, Continuation continuation) throws Throwable {
        Function3 function3;
        Bv3FS bv3FS2;
        kotlinx.coroutines.VI3TfJlk vI3TfJlkAXYSYCVY = kotlinx.coroutines.NUIvmoc.aXYSYCVY(IntrinsicsKt.intercepted(continuation));
        try {
            Object objIQJlO = iQJlO(bv3FS, i10, j10, vI3TfJlkAXYSYCVY);
            if (objIQJlO != kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                if (objIQJlO == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                    if (j10 < yRhi0ouT()) {
                        bv3FS.eLbhX59K();
                    }
                    Bv3FS bv3FS3 = (Bv3FS) gbFHS2().get(this);
                    while (true) {
                        if (pIeOLUO0()) {
                            cSo0B(vI3TfJlkAXYSYCVY);
                            break;
                        }
                        long andIncrement = supclA().getAndIncrement(this);
                        int i11 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
                        long j11 = andIncrement / ((long) i11);
                        int i12 = (int) (andIncrement % ((long) i11));
                        if (bv3FS3.gmzPK != j11) {
                            Bv3FS bv3FSWZvYQ = wZvYQ(j11, bv3FS3);
                            if (bv3FSWZvYQ != null) {
                                bv3FS2 = bv3FSWZvYQ;
                            }
                        } else {
                            bv3FS2 = bv3FS3;
                        }
                        objIQJlO = iQJlO(bv3FS2, i12, andIncrement, vI3TfJlkAXYSYCVY);
                        Bv3FS bv3FS4 = bv3FS2;
                        if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uTIfLNK0) {
                            kotlinx.coroutines.VI3TfJlk vI3TfJlk = vI3TfJlkAXYSYCVY != null ? vI3TfJlkAXYSYCVY : null;
                            if (vI3TfJlk == null) {
                                break;
                            }
                            sxIF4R1(vI3TfJlk, bv3FS4, i12);
                            break;
                        }
                        if (objIQJlO == kotlinx.coroutines.channels.XbU7b.yxejkub) {
                            if (andIncrement < yRhi0ouT()) {
                                bv3FS4.eLbhX59K();
                            }
                            bv3FS3 = bv3FS4;
                        } else {
                            if (objIQJlO == kotlinx.coroutines.channels.XbU7b.uYRSwDm) {
                                throw new IllegalStateException("unexpected");
                            }
                            bv3FS4.eLbhX59K();
                            Function1 function1 = this.vo5p9AUA;
                            function3 = (Function3) (function1 != null ? myMyVU(function1) : null);
                        }
                    }
                } else {
                    bv3FS.eLbhX59K();
                    Function1 function2 = this.vo5p9AUA;
                    function3 = (Function3) (function2 != null ? myMyVU(function2) : null);
                }
                vI3TfJlkAXYSYCVY.oyaOvpOs(objIQJlO, function3);
                break;
            }
            sxIF4R1(vI3TfJlkAXYSYCVY, bv3FS, i10);
            Object objSMxPLer = vI3TfJlkAXYSYCVY.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        } catch (Throwable th2) {
            vI3TfJlkAXYSYCVY.fIz14cTt();
            throw th2;
        }
    }

    public final long pv6OM(Bv3FS bv3FS) {
        do {
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY)) + ((long) i10);
                    if (j10 >= cn2fu()) {
                        while (true) {
                            Object objNyeBEo = bv3FS.nyeBEo(i10);
                            if (objNyeBEo != null && objNyeBEo != kotlinx.coroutines.channels.XbU7b.ivfTYNl) {
                                if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.zDWsfFRp) {
                                    break;
                                }
                                return j10;
                            }
                            if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                                bv3FS.oyaOvpOs();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                }
            }
            bv3FS = (Bv3FS) bv3FS.oZ7qYn();
        } while (bv3FS != null);
        return -1L;
    }

    public final Throwable qCP0O() {
        Throwable thPXVfQS = pXVfQS();
        return thPXVfQS == null ? new VI3TfJlk("Channel was closed") : thPXVfQS;
    }

    public final void qTUhfZ(long j10) {
        N1vNRFSd n1vNRFSd = this;
        if (n1vNRFSd.sgCXktTD()) {
            return;
        }
        while (n1vNRFSd.htsFy() <= j10) {
            n1vNRFSd = this;
        }
        int i10 = kotlinx.coroutines.channels.XbU7b.eLbhX59K;
        for (int i11 = 0; i11 < i10; i11++) {
            long jHtsFy = n1vNRFSd.htsFy();
            if (jHtsFy == (DurationKt.MAX_MILLIS & vskcqLTQ.get(n1vNRFSd)) && jHtsFy == n1vNRFSd.htsFy()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = vskcqLTQ;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(n1vNRFSd);
            if (atomicLongFieldUpdater.compareAndSet(n1vNRFSd, j11, kotlinx.coroutines.channels.XbU7b.bsO5Vo(j11 & DurationKt.MAX_MILLIS, true))) {
                break;
            } else {
                n1vNRFSd = this;
            }
        }
        while (true) {
            long jHtsFy2 = n1vNRFSd.htsFy();
            long j12 = vskcqLTQ.get(n1vNRFSd);
            long j13 = j12 & DurationKt.MAX_MILLIS;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jHtsFy2 == j13 && jHtsFy2 == n1vNRFSd.htsFy()) {
                break;
            }
            if (z10) {
                n1vNRFSd = this;
            } else {
                n1vNRFSd = this;
                vskcqLTQ.compareAndSet(n1vNRFSd, j12, kotlinx.coroutines.channels.XbU7b.bsO5Vo(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = vskcqLTQ;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(n1vNRFSd);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(n1vNRFSd, j14, kotlinx.coroutines.channels.XbU7b.bsO5Vo(j14 & DurationKt.MAX_MILLIS, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            n1vNRFSd = this;
        }
    }

    public final boolean r1Qlf(Bv3FS bv3FS, int i10, long j10) {
        while (true) {
            Object objNyeBEo = bv3FS.nyeBEo(i10);
            if (objNyeBEo instanceof SvaBAkIt) {
                if (j10 < xINpNt2d.get(this)) {
                    if (bv3FS.bsO5Vo(i10, objNyeBEo, new LksRT6((SvaBAkIt) objNyeBEo))) {
                        return true;
                    }
                } else if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.dUI84)) {
                    if (xtDvlagA(objNyeBEo, bv3FS, i10)) {
                        bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.zDWsfFRp);
                        return true;
                    }
                    bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.zPJpxWz);
                    bv3FS.wtGiK9b(i10, false);
                    return false;
                }
            } else {
                if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.zPJpxWz) {
                    return false;
                }
                if (objNyeBEo == null) {
                    if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.ivfTYNl)) {
                        return true;
                    }
                } else {
                    if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.zDWsfFRp || objNyeBEo == kotlinx.coroutines.channels.XbU7b.oZ7qYn || objNyeBEo == kotlinx.coroutines.channels.XbU7b.rjljd6i || objNyeBEo == kotlinx.coroutines.channels.XbU7b.qLLw0g || objNyeBEo == kotlinx.coroutines.channels.XbU7b.mK94T()) {
                        return true;
                    }
                    if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.osx7Pl0E) {
                        throw new IllegalStateException(("Unexpected cell state: " + objNyeBEo).toString());
                    }
                }
            }
        }
    }

    public final void r5PETn(Throwable th2, Object obj, CoroutineContext coroutineContext) {
        Function1 function1 = this.vo5p9AUA;
        Intrinsics.checkNotNull(function1);
        RkdvoZ.eszJ2B0a(function1, obj, coroutineContext);
    }

    public final boolean rCZ0V() {
        while (true) {
            Bv3FS bv3FSWZvYQ = (Bv3FS) dNE3s.get(this);
            long jCn2fu = cn2fu();
            if (yRhi0ouT() <= jCn2fu) {
                return false;
            }
            int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            long j10 = jCn2fu / ((long) i10);
            if (bv3FSWZvYQ.gmzPK == j10 || (bv3FSWZvYQ = wZvYQ(j10, bv3FSWZvYQ)) != null) {
                bv3FSWZvYQ.eLbhX59K();
                if (asrpyB(bv3FSWZvYQ, (int) (jCn2fu % ((long) i10)), jCn2fu)) {
                    return true;
                }
                xINpNt2d.compareAndSet(this, jCn2fu, 1 + jCn2fu);
            } else if (((Bv3FS) dNE3s.get(this)).gmzPK < j10) {
                return false;
            }
        }
    }

    public final void rD35B(Object obj, kotlinx.coroutines.SFMiYa sFMiYa) {
        Function1 function1 = this.vo5p9AUA;
        if (function1 != null) {
            RkdvoZ.eszJ2B0a(function1, obj, sFMiYa.get$context());
        }
        Throwable thQCP0O = qCP0O();
        Result.Companion companion = Result.INSTANCE;
        sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thQCP0O)));
    }

    public final void rE2D9ww() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zYD7SXW6;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, kotlinx.coroutines.channels.XbU7b.sMxPLer(1152921504606846975L & j10, 3)));
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object rJCQt16(Continuation continuation) {
        return jQ1un5PA(this, continuation);
    }

    public boolean rrOpSI(Throwable th2, boolean z10) {
        if (z10) {
            nZaGFW();
        }
        boolean zEszJ2B0a = androidx.concurrent.futures.AAnYcst.eszJ2B0a(zigsCJW, this, kotlinx.coroutines.channels.XbU7b.rtsRj, th2);
        if (z10) {
            rE2D9ww();
        } else {
            oG3PNj();
        }
        gOqrBax();
        pfHToxF();
        if (zEszJ2B0a) {
            ax4dV();
        }
        return zEszJ2B0a;
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public Object sMxPLer(Continuation continuation) {
        return rxiMtKDl(this, continuation);
    }

    public final void sVizei(Bv3FS bv3FS, long j10) {
        Object objAXYSYCVY = p257ib.Bv3FS.aXYSYCVY(null, 1, null);
        loop0: while (bv3FS != null) {
            for (int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY - 1; -1 < i10; i10--) {
                if ((bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objNyeBEo = bv3FS.nyeBEo(i10);
                    if (objNyeBEo != null && objNyeBEo != kotlinx.coroutines.channels.XbU7b.ivfTYNl) {
                        if (!(objNyeBEo instanceof LksRT6)) {
                            if (!(objNyeBEo instanceof SvaBAkIt)) {
                                break;
                            }
                            if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                                objAXYSYCVY = p257ib.Bv3FS.eLbhX59K(objAXYSYCVY, objNyeBEo);
                                bv3FS.wtGiK9b(i10, true);
                                break;
                            }
                        } else {
                            if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                                objAXYSYCVY = p257ib.Bv3FS.eLbhX59K(objAXYSYCVY, ((LksRT6) objNyeBEo).eszJ2B0a);
                                bv3FS.wtGiK9b(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                            bv3FS.oyaOvpOs();
                            break;
                        }
                    }
                }
            }
            bv3FS = (Bv3FS) bv3FS.oZ7qYn();
        }
        if (objAXYSYCVY != null) {
            if (!(objAXYSYCVY instanceof ArrayList)) {
                nCkWf((SvaBAkIt) objAXYSYCVY);
                return;
            }
            Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objAXYSYCVY;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                nCkWf((SvaBAkIt) arrayList.get(size));
            }
        }
    }

    public final boolean sgCXktTD() {
        long jHtsFy = htsFy();
        return jHtsFy == 0 || jHtsFy == LongCompanionObject.MAX_VALUE;
    }

    public final void sxIF4R1(SvaBAkIt svaBAkIt, Bv3FS bv3FS, int i10) {
        h50zL1N();
        svaBAkIt.ivfTYNl(bv3FS, i10);
    }

    public final void tF6en9aP(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = xINpNt2d;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (xINpNt2d.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (zYD7SXW6.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.njNibPNp + ',');
        sb2.append("data=[");
        int i11 = 0;
        boolean z10 = true;
        List listListOf = CollectionsKt.listOf((Object[]) new Bv3FS[]{dNE3s.get(this), pz7TsV.get(this), i2VlO.get(this)});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (((Bv3FS) obj) != kotlinx.coroutines.channels.XbU7b.eszJ2B0a) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it2.next();
        if (it2.hasNext()) {
            long j10 = ((Bv3FS) next).gmzPK;
            do {
                Object next2 = it2.next();
                long j11 = ((Bv3FS) next2).gmzPK;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it2.hasNext());
        }
        Bv3FS bv3FS = (Bv3FS) next;
        long jCn2fu = cn2fu();
        long jYRhi0ouT = yRhi0ouT();
        loop2: while (true) {
            int i12 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
            int i13 = i11;
            while (i13 < i12) {
                long j12 = (bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY)) + ((long) i13);
                if (j12 >= jYRhi0ouT && j12 >= jCn2fu) {
                    break loop2;
                }
                Object objNyeBEo = bv3FS.nyeBEo(i13);
                Object objETQUrp = bv3FS.eTQUrp(i13);
                boolean z11 = z10;
                if (objNyeBEo instanceof kotlinx.coroutines.SFMiYa) {
                    string = (j12 >= jCn2fu || j12 < jYRhi0ouT) ? (j12 >= jYRhi0ouT || j12 < jCn2fu) ? "cont" : ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND : "receive";
                } else if (objNyeBEo instanceof kotlinx.coroutines.selects.Lx1jI) {
                    string = (j12 >= jCn2fu || j12 < jYRhi0ouT) ? (j12 >= jYRhi0ouT || j12 < jCn2fu) ? "select" : "onSend" : "onReceive";
                } else if (objNyeBEo instanceof Jg4Z0Io9) {
                    string = "receiveCatching";
                } else if (objNyeBEo instanceof LksRT6) {
                    string = "EB(" + objNyeBEo + ')';
                } else if (Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.osx7Pl0E) || Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.dUI84)) {
                    string = "resuming_sender";
                } else {
                    if (objNyeBEo != null && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.ivfTYNl) && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.rjljd6i) && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.oZ7qYn) && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.qLLw0g) && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.zPJpxWz) && !Intrinsics.areEqual(objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                        string = objNyeBEo.toString();
                    }
                    i13++;
                    z10 = z11;
                }
                if (objETQUrp != null) {
                    sb2.append('(' + string + ',' + objETQUrp + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
                z10 = z11;
            }
            boolean z12 = z10;
            bv3FS = (Bv3FS) bv3FS.osx7Pl0E();
            if (bv3FS == null) {
                break;
            }
            z10 = z12;
            i11 = 0;
        }
        if (StringsKt.last(sb2) == ',') {
            Intrinsics.checkNotNullExpressionValue(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final boolean u4hrVG5i(long j10) {
        return k1RnCK1W(j10, false);
    }

    public final Bv3FS wZvYQ(long j10, Bv3FS bv3FS) {
        Object objELbhX59K;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = dNE3s;
        Function2 function2 = (Function2) kotlinx.coroutines.channels.XbU7b.eImdmIyv();
        loop0: while (true) {
            objELbhX59K = p257ib.AAnYcst.eLbhX59K(bv3FS, j10, function2);
            if (!GMtmhHQ.eLbhX59K(objELbhX59K)) {
                ItX6BnZf itX6BnZfAXYSYCVY = GMtmhHQ.aXYSYCVY(objELbhX59K);
                while (true) {
                    ItX6BnZf itX6BnZf = (ItX6BnZf) atomicReferenceFieldUpdater.get(this);
                    if (itX6BnZf.gmzPK >= itX6BnZfAXYSYCVY.gmzPK) {
                        break loop0;
                    }
                    if (!itX6BnZfAXYSYCVY.n84TFkA9()) {
                        break;
                    }
                    if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, itX6BnZf, itX6BnZfAXYSYCVY)) {
                        if (!itX6BnZf.mTWLV()) {
                            break loop0;
                        }
                        itX6BnZf.uYRSwDm();
                        break loop0;
                    }
                    if (itX6BnZfAXYSYCVY.mTWLV()) {
                        itX6BnZfAXYSYCVY.uYRSwDm();
                    }
                }
            } else {
                break;
            }
        }
        if (GMtmhHQ.eLbhX59K(objELbhX59K)) {
            gOqrBax();
            if (bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY) < yRhi0ouT()) {
                bv3FS.eLbhX59K();
            }
            return null;
        }
        Bv3FS bv3FS2 = (Bv3FS) GMtmhHQ.aXYSYCVY(objELbhX59K);
        if (!sgCXktTD() && j10 <= htsFy() / ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i2VlO;
            while (true) {
                ItX6BnZf itX6BnZf2 = (ItX6BnZf) atomicReferenceFieldUpdater2.get(this);
                if (itX6BnZf2.gmzPK >= bv3FS2.gmzPK || !bv3FS2.n84TFkA9()) {
                    break;
                }
                if (androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater2, this, itX6BnZf2, bv3FS2)) {
                    if (!itX6BnZf2.mTWLV()) {
                        break;
                    }
                    itX6BnZf2.uYRSwDm();
                    break;
                }
                if (bv3FS2.mTWLV()) {
                    bv3FS2.uYRSwDm();
                }
            }
        }
        long j11 = bv3FS2.gmzPK;
        if (j11 <= j10) {
            return bv3FS2;
        }
        int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY;
        tF6en9aP(j11 * ((long) i10));
        if (bv3FS2.gmzPK * ((long) i10) < yRhi0ouT()) {
            bv3FS2.eLbhX59K();
        }
        return null;
    }

    public final void wzitIAJ8(SvaBAkIt svaBAkIt) {
        g6RGH0(svaBAkIt, false);
    }

    public final boolean xtDvlagA(Object obj, Bv3FS bv3FS, int i10) {
        if (obj instanceof kotlinx.coroutines.SFMiYa) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return kotlinx.coroutines.channels.XbU7b.wtGiK9b((kotlinx.coroutines.SFMiYa) obj, Unit.INSTANCE, null, 2, null);
        }
        if (!(obj instanceof kotlinx.coroutines.selects.Lx1jI)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        kotlinx.coroutines.selects.VVpVRy vVpVRyC1pvtY = ((kotlinx.coroutines.selects.JQAVH) obj).c1pvtY(this, Unit.INSTANCE);
        if (vVpVRyC1pvtY == kotlinx.coroutines.selects.VVpVRy.REREGISTER) {
            bv3FS.sMxPLer(i10);
        }
        return vVpVRyC1pvtY == kotlinx.coroutines.selects.VVpVRy.SUCCESSFUL;
    }

    public final int yRR2N(Bv3FS bv3FS, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objNyeBEo = bv3FS.nyeBEo(i10);
            if (objNyeBEo == null) {
                if (!aNB31q(j10) || z10) {
                    if (z10) {
                        if (bv3FS.bsO5Vo(i10, null, kotlinx.coroutines.channels.XbU7b.zPJpxWz)) {
                            bv3FS.wtGiK9b(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (bv3FS.bsO5Vo(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (bv3FS.bsO5Vo(i10, null, kotlinx.coroutines.channels.XbU7b.zDWsfFRp)) {
                    return 1;
                }
            } else {
                if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.ivfTYNl) {
                    if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.qLLw0g) {
                        bv3FS.sMxPLer(i10);
                        return 5;
                    }
                    if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.oZ7qYn) {
                        bv3FS.sMxPLer(i10);
                        return 5;
                    }
                    if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.mK94T()) {
                        bv3FS.sMxPLer(i10);
                        gOqrBax();
                        return 4;
                    }
                    bv3FS.sMxPLer(i10);
                    if (objNyeBEo instanceof LksRT6) {
                        objNyeBEo = ((LksRT6) objNyeBEo).eszJ2B0a;
                    }
                    if (fJF5ikJ(objNyeBEo, obj)) {
                        bv3FS.fk0tr(i10, kotlinx.coroutines.channels.XbU7b.rjljd6i);
                        pwNLHN6();
                        return 0;
                    }
                    if (bv3FS.c1pvtY(i10, kotlinx.coroutines.channels.XbU7b.qLLw0g) != kotlinx.coroutines.channels.XbU7b.qLLw0g) {
                        bv3FS.wtGiK9b(i10, true);
                    }
                    return 5;
                }
                if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.zDWsfFRp)) {
                    return 1;
                }
            }
        }
    }

    public final long yRhi0ouT() {
        return zYD7SXW6.get(this) & 1152921504606846975L;
    }

    public final KFunction ydGaB1bU(Function1 function1) {
        return new RFQ3AA8(this);
    }

    public final void yeAakhkZ(Bv3FS bv3FS) {
        Function1 function1 = this.vo5p9AUA;
        Kuh1mAB7 kuh1mAB7AXYSYCVY = null;
        Object objAXYSYCVY = p257ib.Bv3FS.aXYSYCVY(null, 1, null);
        loop0: do {
            for (int i10 = kotlinx.coroutines.channels.XbU7b.aXYSYCVY - 1; -1 < i10; i10--) {
                long j10 = (bv3FS.gmzPK * ((long) kotlinx.coroutines.channels.XbU7b.aXYSYCVY)) + ((long) i10);
                while (true) {
                    Object objNyeBEo = bv3FS.nyeBEo(i10);
                    if (objNyeBEo == kotlinx.coroutines.channels.XbU7b.rjljd6i) {
                        break loop0;
                    }
                    if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.zDWsfFRp) {
                        if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.ivfTYNl && objNyeBEo != null) {
                            if (!(objNyeBEo instanceof SvaBAkIt) && !(objNyeBEo instanceof LksRT6)) {
                                if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.dUI84 && objNyeBEo != kotlinx.coroutines.channels.XbU7b.osx7Pl0E) {
                                    if (objNyeBEo != kotlinx.coroutines.channels.XbU7b.dUI84) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < cn2fu()) {
                                    break loop0;
                                }
                                SvaBAkIt svaBAkIt = objNyeBEo instanceof LksRT6 ? ((LksRT6) objNyeBEo).eszJ2B0a : (SvaBAkIt) objNyeBEo;
                                if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                                    if (function1 != null) {
                                        kuh1mAB7AXYSYCVY = RkdvoZ.aXYSYCVY(function1, bv3FS.eTQUrp(i10), kuh1mAB7AXYSYCVY);
                                    }
                                    objAXYSYCVY = p257ib.Bv3FS.eLbhX59K(objAXYSYCVY, svaBAkIt);
                                    bv3FS.sMxPLer(i10);
                                    bv3FS.oyaOvpOs();
                                    break;
                                }
                            }
                        } else {
                            if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                                bv3FS.oyaOvpOs();
                                break;
                            }
                        }
                    } else {
                        if (j10 < cn2fu()) {
                            break loop0;
                        }
                        if (bv3FS.bsO5Vo(i10, objNyeBEo, kotlinx.coroutines.channels.XbU7b.mK94T())) {
                            if (function1 != null) {
                                kuh1mAB7AXYSYCVY = RkdvoZ.aXYSYCVY(function1, bv3FS.eTQUrp(i10), kuh1mAB7AXYSYCVY);
                            }
                            bv3FS.sMxPLer(i10);
                            bv3FS.oyaOvpOs();
                            break;
                        }
                    }
                }
            }
            bv3FS = (Bv3FS) bv3FS.oZ7qYn();
        } while (bv3FS != null);
        if (objAXYSYCVY != null) {
            if (objAXYSYCVY instanceof ArrayList) {
                Intrinsics.checkNotNull(objAXYSYCVY, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
                ArrayList arrayList = (ArrayList) objAXYSYCVY;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    wzitIAJ8((SvaBAkIt) arrayList.get(size));
                }
            } else {
                wzitIAJ8((SvaBAkIt) objAXYSYCVY);
            }
        }
        if (kuh1mAB7AXYSYCVY != null) {
            throw kuh1mAB7AXYSYCVY;
        }
    }

    public final Bv3FS yiLiUsMh(long j10) {
        Bv3FS bv3FSM7KrVcu = m7KrVcu();
        if (aB0u11()) {
            long jPv6OM = pv6OM(bv3FSM7KrVcu);
            if (jPv6OM != -1) {
                bzHsCEa(jPv6OM);
            }
        }
        sVizei(bv3FSM7KrVcu, j10);
        return bv3FSM7KrVcu;
    }

    @Override // kotlinx.coroutines.channels.XR9Xco
    public kotlinx.coroutines.selects.W7Cnq5 zDWsfFRp() {
        LNd998w lNd998w = LNd998w.INSTANCE;
        Intrinsics.checkNotNull(lNd998w, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(lNd998w, 3);
        C1503N1vNRFSd c1503N1vNRFSd = C1503N1vNRFSd.INSTANCE;
        Intrinsics.checkNotNull(c1503N1vNRFSd, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new kotlinx.coroutines.selects.GU39Hcg(this, function3, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(c1503N1vNRFSd, 3), this.gmzPK);
    }

    public void h50zL1N() {
    }

    public void pfHToxF() {
    }

    public void pwNLHN6() {
    }
}
