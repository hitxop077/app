package androidx.paging;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static final AAnYcst qLLw0g = new AAnYcst(null);
    public final androidx.recyclerview.widget.NUIvmoc aXYSYCVY;
    public final RFQ3AA8 dUI84;
    public final CoroutineContext eLbhX59K;
    public final androidx.recyclerview.widget.JQAVH.XbU7b eszJ2B0a;
    public final Bv3FS ivfTYNl;
    public final AtomicInteger oZ7qYn;
    public boolean osx7Pl0E;
    public final kotlinx.coroutines.flow.HicDZW rjljd6i;
    public final CoroutineContext zDWsfFRp;
    public final kotlinx.coroutines.flow.HicDZW zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: renamed from: androidx.paging.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0652LNd998w implements Bv3FS {
        public C0652LNd998w() {
        }

        @Override // androidx.paging.Bv3FS
        public void aXYSYCVY(int i10, int i11) {
            if (i11 > 0) {
                LNd998w.this.aXYSYCVY.aXYSYCVY(i10, i11);
            }
        }

        @Override // androidx.paging.Bv3FS
        public void eLbhX59K(int i10, int i11) {
            if (i11 > 0) {
                LNd998w.this.aXYSYCVY.eLbhX59K(i10, i11, null);
            }
        }

        @Override // androidx.paging.Bv3FS
        public void eszJ2B0a(int i10, int i11) {
            if (i11 > 0) {
                LNd998w.this.aXYSYCVY.eszJ2B0a(i10, i11);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements IMpOqqn {
        @Override // androidx.paging.IMpOqqn
        public void eszJ2B0a(int i10, String message, Throwable th2) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (i10 == 2 || i10 == 3) {
                return;
            }
            throw new IllegalArgumentException("debug level " + i10 + " is requested but Paging only supports default logging for level 2 (DEBUG) or level 3 (VERBOSE)");
        }

        @Override // androidx.paging.IMpOqqn
        public boolean isLoggable(int i10) {
            return Log.isLoggable("Paging", i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ int $id;
        final /* synthetic */ CWlPQz9u $pagingData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(int i10, CWlPQz9u cWlPQz9u, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$id = i10;
            this.$pagingData = cWlPQz9u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new N1vNRFSd(this.$id, this.$pagingData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (LNd998w.this.oZ7qYn.get() == this.$id) {
                    RFQ3AA8 rfq3aa8 = LNd998w.this.dUI84;
                    CWlPQz9u cWlPQz9u = this.$pagingData;
                    this.label = 1;
                    if (rfq3aa8.jAM6dcNA(cWlPQz9u, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends FsJiNjAN {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ EY5bX $newList;
            final /* synthetic */ EY5bX $previousList;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(EY5bX eY5bX, EY5bX eY5bX2, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$previousList = eY5bX;
                this.$newList = eY5bX2;
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$previousList, this.$newList, this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Qq2TyU2J.eszJ2B0a(this.$previousList, this.$newList, this.this$0.eszJ2B0a);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ZKBAd> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return RFQ3AA8.this.eImdmIyv(null, null, 0, null, this);
            }
        }

        public RFQ3AA8(Bv3FS bv3FS, CoroutineContext coroutineContext) {
            super(bv3FS, coroutineContext, null, 4, null);
        }

        @Override // androidx.paging.FsJiNjAN
        public boolean c1pvtY() {
            return LNd998w.this.oZ7qYn();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.paging.FsJiNjAN
        public Object eImdmIyv(EY5bX eY5bX, EY5bX eY5bX2, int i10, Function0 function0, Continuation continuation) {
            MY3jR mY3jR;
            RFQ3AA8 rfq3aa8;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i11 = mY3jR.label;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i11 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(continuation);
                }
            } else {
                mY3jR = new MY3jR(continuation);
            }
            Object objDUI84 = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i12 = mY3jR.label;
            if (i12 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                if (eY5bX.aXYSYCVY() == 0) {
                    function0.invoke();
                    LNd998w.this.dUI84().eszJ2B0a(0, eY5bX2.aXYSYCVY());
                    return null;
                }
                if (eY5bX2.aXYSYCVY() == 0) {
                    function0.invoke();
                    LNd998w.this.dUI84().aXYSYCVY(0, eY5bX.aXYSYCVY());
                    return null;
                }
                CoroutineContext coroutineContext = LNd998w.this.zDWsfFRp;
                AAnYcst aAnYcst = new AAnYcst(eY5bX, eY5bX2, LNd998w.this, null);
                mY3jR.L$0 = this;
                mY3jR.L$1 = eY5bX;
                mY3jR.L$2 = eY5bX2;
                mY3jR.L$3 = function0;
                mY3jR.I$0 = i10;
                mY3jR.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContext, aAnYcst, mY3jR);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                rfq3aa8 = this;
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = mY3jR.I$0;
                function0 = (Function0) mY3jR.L$3;
                eY5bX2 = (EY5bX) mY3jR.L$2;
                eY5bX = (EY5bX) mY3jR.L$1;
                rfq3aa8 = (RFQ3AA8) mY3jR.L$0;
                ResultKt.throwOnFailure(objDUI84);
            }
            ZKBAd zKBAd = (ZKBAd) objDUI84;
            function0.invoke();
            Qq2TyU2J.aXYSYCVY(eY5bX, LNd998w.this.aXYSYCVY, eY5bX2, zKBAd);
            return Boxing.boxInt(Qq2TyU2J.eLbhX59K(eY5bX, zKBAd, eY5bX2, i10));
        }
    }

    static {
        IMpOqqn iMpOqqnEszJ2B0a = PGzD6265.eszJ2B0a();
        if (iMpOqqnEszJ2B0a == null) {
            iMpOqqnEszJ2B0a = new MY3jR();
        }
        PGzD6265.aXYSYCVY(iMpOqqnEszJ2B0a);
    }

    public LNd998w(androidx.recyclerview.widget.JQAVH.XbU7b diffCallback, androidx.recyclerview.widget.NUIvmoc updateCallback, CoroutineContext mainDispatcher, CoroutineContext workerDispatcher) {
        Intrinsics.checkNotNullParameter(diffCallback, "diffCallback");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        Intrinsics.checkNotNullParameter(mainDispatcher, "mainDispatcher");
        Intrinsics.checkNotNullParameter(workerDispatcher, "workerDispatcher");
        this.eszJ2B0a = diffCallback;
        this.aXYSYCVY = updateCallback;
        this.eLbhX59K = mainDispatcher;
        this.zDWsfFRp = workerDispatcher;
        C0652LNd998w c0652LNd998w = new C0652LNd998w();
        this.ivfTYNl = c0652LNd998w;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(c0652LNd998w, mainDispatcher);
        this.dUI84 = rfq3aa8;
        this.oZ7qYn = new AtomicInteger(0);
        this.rjljd6i = kotlinx.coroutines.flow.Lx1jI.eImdmIyv(rfq3aa8.n84TFkA9());
        this.zPJpxWz = rfq3aa8.bsO5Vo();
    }

    public final Bv3FS dUI84() {
        return this.ivfTYNl;
    }

    public final boolean oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final void osx7Pl0E(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dUI84.mTWLV(listener);
    }

    public final kotlinx.coroutines.flow.HicDZW q1ORKN() {
        return this.zPJpxWz;
    }

    public final kotlinx.coroutines.flow.HicDZW qLLw0g() {
        return this.rjljd6i;
    }

    public final Object rjljd6i(int i10) {
        try {
            this.osx7Pl0E = true;
            return this.dUI84.oyaOvpOs(i10);
        } finally {
            this.osx7Pl0E = false;
        }
    }

    public final void uTIfLNK0(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dUI84.eTQUrp(listener);
    }

    public final Object uYRSwDm(CWlPQz9u cWlPQz9u, Continuation continuation) {
        this.oZ7qYn.incrementAndGet();
        Object objJAM6dcNA = this.dUI84.jAM6dcNA(cWlPQz9u, continuation);
        return objJAM6dcNA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJAM6dcNA : Unit.INSTANCE;
    }

    public final void yxejkub(androidx.lifecycle.VI3TfJlk lifecycle, CWlPQz9u pagingData) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(pagingData, "pagingData");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.H8UuVVi.eszJ2B0a(lifecycle), null, null, new N1vNRFSd(this.oZ7qYn.incrementAndGet(), pagingData, null), 3, null);
    }

    public final int zPJpxWz() {
        return this.dUI84.sMxPLer();
    }
}
