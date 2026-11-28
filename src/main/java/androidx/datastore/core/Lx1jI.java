package androidx.datastore.core;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Lx1jI implements androidx.datastore.core.HicDZW {
    public static final MY3jR uTIfLNK0 = new MY3jR(null);
    public final androidx.datastore.core.N1vNRFSd aXYSYCVY;
    public IDClkQ0 dUI84;
    public final QLaNltKD eLbhX59K;
    public final GMtmhHQ eszJ2B0a;
    public final p349lb.MY3jR ivfTYNl;
    public final androidx.datastore.core.Bv3FS oZ7qYn;
    public int osx7Pl0E;
    public final PGzD6265 q1ORKN;
    public final Lazy qLLw0g;
    public final AAnYcst rjljd6i;
    public final kotlinx.coroutines.flow.HicDZW zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends RkdvoZ {
        public List eLbhX59K;
        public final /* synthetic */ Lx1jI zDWsfFRp;

        /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0586AAnYcst extends SuspendLambda implements Function1 {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            final /* synthetic */ Lx1jI this$0;
            final /* synthetic */ androidx.datastore.core.Lx1jI.AAnYcst this$1;

            /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$AAnYcst$AAnYcst$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements androidx.datastore.core.O5Z56VT6 {
                public final /* synthetic */ Ref.BooleanRef aXYSYCVY;
                public final /* synthetic */ Ref.ObjectRef eLbhX59K;
                public final /* synthetic */ p349lb.MY3jR eszJ2B0a;
                public final /* synthetic */ Lx1jI zDWsfFRp;

                /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$AAnYcst$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0587MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    /* synthetic */ Object result;

                    public C0587MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.eszJ2B0a(null, this);
                    }
                }

                public MY3jR(p349lb.MY3jR mY3jR, Ref.BooleanRef booleanRef, Ref.ObjectRef objectRef, Lx1jI lx1jI) {
                    this.eszJ2B0a = mY3jR;
                    this.aXYSYCVY = booleanRef;
                    this.eLbhX59K = objectRef;
                    this.zDWsfFRp = lx1jI;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.datastore.core.O5Z56VT6
                public Object eszJ2B0a(Function2 function2, Continuation continuation) throws Throwable {
                    C0587MY3jR c0587MY3jR;
                    p349lb.MY3jR mY3jR;
                    Lx1jI lx1jI;
                    Ref.BooleanRef booleanRef;
                    Ref.ObjectRef objectRef;
                    p349lb.MY3jR mY3jR2;
                    p349lb.MY3jR mY3jR3;
                    Lx1jI lx1jI2;
                    T t10;
                    Ref.ObjectRef objectRef2;
                    if (continuation instanceof C0587MY3jR) {
                        c0587MY3jR = (C0587MY3jR) continuation;
                        int i10 = c0587MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0587MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0587MY3jR = new C0587MY3jR(continuation);
                        }
                    } else {
                        c0587MY3jR = new C0587MY3jR(continuation);
                    }
                    Object obj = c0587MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0587MY3jR.label;
                    try {
                        if (i11 == 0) {
                            ResultKt.throwOnFailure(obj);
                            mY3jR = this.eszJ2B0a;
                            Ref.BooleanRef booleanRef2 = this.aXYSYCVY;
                            Ref.ObjectRef objectRef3 = this.eLbhX59K;
                            lx1jI = this.zDWsfFRp;
                            c0587MY3jR.L$0 = function2;
                            c0587MY3jR.L$1 = mY3jR;
                            c0587MY3jR.L$2 = booleanRef2;
                            c0587MY3jR.L$3 = objectRef3;
                            c0587MY3jR.L$4 = lx1jI;
                            c0587MY3jR.label = 1;
                            if (mY3jR.osx7Pl0E(null, c0587MY3jR) != coroutine_suspended) {
                                booleanRef = booleanRef2;
                                objectRef = objectRef3;
                            }
                            return coroutine_suspended;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Object obj2 = c0587MY3jR.L$2;
                                objectRef2 = (Ref.ObjectRef) c0587MY3jR.L$1;
                                mY3jR2 = (p349lb.MY3jR) c0587MY3jR.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    t10 = obj2;
                                    objectRef2.element = t10;
                                    objectRef = objectRef2;
                                    T t11 = objectRef.element;
                                    mY3jR2.dUI84(null);
                                    return t11;
                                } catch (Throwable th2) {
                                    th = th2;
                                    mY3jR2.dUI84(null);
                                    throw th;
                                }
                            }
                            lx1jI2 = (Lx1jI) c0587MY3jR.L$2;
                            objectRef = (Ref.ObjectRef) c0587MY3jR.L$1;
                            mY3jR3 = (p349lb.MY3jR) c0587MY3jR.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                if (!Intrinsics.areEqual(obj, objectRef.element)) {
                                    c0587MY3jR.L$0 = mY3jR3;
                                    c0587MY3jR.L$1 = objectRef;
                                    c0587MY3jR.L$2 = obj;
                                    c0587MY3jR.label = 3;
                                    if (lx1jI2.nyeBEo(obj, false, c0587MY3jR) != coroutine_suspended) {
                                        t10 = obj;
                                        objectRef2 = objectRef;
                                        mY3jR2 = mY3jR3;
                                        objectRef2.element = t10;
                                        objectRef = objectRef2;
                                    }
                                    return coroutine_suspended;
                                }
                                mY3jR2 = mY3jR3;
                                T t12 = objectRef.element;
                                mY3jR2.dUI84(null);
                                return t12;
                            } catch (Throwable th3) {
                                th = th3;
                                mY3jR2 = mY3jR3;
                                mY3jR2.dUI84(null);
                                throw th;
                            }
                        }
                        Lx1jI lx1jI3 = (Lx1jI) c0587MY3jR.L$4;
                        objectRef = (Ref.ObjectRef) c0587MY3jR.L$3;
                        booleanRef = (Ref.BooleanRef) c0587MY3jR.L$2;
                        p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) c0587MY3jR.L$1;
                        Function2 function3 = (Function2) c0587MY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                        lx1jI = lx1jI3;
                        function2 = function3;
                        mY3jR = mY3jR4;
                        if (booleanRef.element) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        T t13 = objectRef.element;
                        c0587MY3jR.L$0 = mY3jR;
                        c0587MY3jR.L$1 = objectRef;
                        c0587MY3jR.L$2 = lx1jI;
                        c0587MY3jR.L$3 = null;
                        c0587MY3jR.L$4 = null;
                        c0587MY3jR.label = 2;
                        Object objInvoke = function2.invoke(t13, c0587MY3jR);
                        if (objInvoke != coroutine_suspended) {
                            mY3jR3 = mY3jR;
                            obj = objInvoke;
                            lx1jI2 = lx1jI;
                            if (!Intrinsics.areEqual(obj, objectRef.element)) {
                                c0587MY3jR.L$0 = mY3jR3;
                                c0587MY3jR.L$1 = objectRef;
                                c0587MY3jR.L$2 = obj;
                                c0587MY3jR.label = 3;
                                if (lx1jI2.nyeBEo(obj, false, c0587MY3jR) != coroutine_suspended) {
                                    t10 = obj;
                                    objectRef2 = objectRef;
                                    mY3jR2 = mY3jR3;
                                    objectRef2.element = t10;
                                    objectRef = objectRef2;
                                }
                            } else {
                                mY3jR2 = mY3jR3;
                            }
                            T t14 = objectRef.element;
                            mY3jR2.dUI84(null);
                            return t14;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th4) {
                        th = th4;
                        mY3jR2 = mY3jR;
                        mY3jR2.dUI84(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0586AAnYcst(Lx1jI lx1jI, androidx.datastore.core.Lx1jI.AAnYcst aAnYcst, Continuation<? super C0586AAnYcst> continuation) {
                super(1, continuation);
                this.this$0 = lx1jI;
                this.this$1 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C0586AAnYcst(this.this$0, this.this$1, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00b1  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
            /* JADX WARN: Code duplicated, block: B:39:0x010f  */
            /* JADX WARN: Code duplicated, block: B:48:0x010e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00ab->B:50:?, LOOP_END, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r13v5, types: [T, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws androidx.datastore.core.LNd998w {
                p349lb.MY3jR mY3jRAXYSYCVY;
                Ref.BooleanRef booleanRef;
                Ref.ObjectRef objectRef;
                Ref.ObjectRef objectRef2;
                Ref.BooleanRef booleanRef2;
                p349lb.MY3jR mY3jR;
                Iterator it2;
                p349lb.MY3jR mY3jR2;
                Ref.BooleanRef booleanRef3;
                Ref.ObjectRef objectRef3;
                MY3jR mY3jR3;
                Ref.ObjectRef objectRef4;
                Function2 function2;
                Object obj2;
                int iHashCode;
                int i10;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = this.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    mY3jRAXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
                    booleanRef = new Ref.BooleanRef();
                    objectRef = new Ref.ObjectRef();
                    Lx1jI lx1jI = this.this$0;
                    this.L$0 = mY3jRAXYSYCVY;
                    this.L$1 = booleanRef;
                    this.L$2 = objectRef;
                    this.L$3 = objectRef;
                    this.label = 1;
                    obj = lx1jI.eImdmIyv(true, this);
                    if (obj != coroutine_suspended) {
                        objectRef2 = objectRef;
                    }
                    return coroutine_suspended;
                }
                if (i11 == 1) {
                    objectRef = (Ref.ObjectRef) this.L$3;
                    objectRef2 = (Ref.ObjectRef) this.L$2;
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    mY3jRAXYSYCVY = (p349lb.MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i11 == 2) {
                        it2 = (Iterator) this.L$4;
                        mY3jR3 = (MY3jR) this.L$3;
                        objectRef3 = (Ref.ObjectRef) this.L$2;
                        booleanRef3 = (Ref.BooleanRef) this.L$1;
                        mY3jR2 = (p349lb.MY3jR) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        while (it2.hasNext()) {
                            function2 = (Function2) it2.next();
                            this.L$0 = mY3jR2;
                            this.L$1 = booleanRef3;
                            this.L$2 = objectRef3;
                            this.L$3 = mY3jR3;
                            this.L$4 = it2;
                            this.label = 2;
                            if (function2.invoke(mY3jR3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        objectRef2 = objectRef3;
                        booleanRef2 = booleanRef3;
                        mY3jR = mY3jR2;
                        this.this$1.eLbhX59K = null;
                        this.L$0 = booleanRef2;
                        this.L$1 = objectRef2;
                        this.L$2 = mY3jR;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.label = 3;
                        if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                            objectRef4 = objectRef2;
                            booleanRef2.element = true;
                            Unit unit = Unit.INSTANCE;
                            mY3jR.dUI84(null);
                            obj2 = objectRef4.element;
                            if (obj2 != null) {
                            }
                            androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = this.this$0.jAM6dcNA();
                            this.L$0 = obj2;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.I$0 = iHashCode;
                            this.label = 4;
                            obj = aXWzg4rJAM6dcNA.zDWsfFRp(this);
                            if (obj != coroutine_suspended) {
                                i10 = iHashCode;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i11 == 3) {
                        mY3jR = (p349lb.MY3jR) this.L$2;
                        objectRef4 = (Ref.ObjectRef) this.L$1;
                        booleanRef2 = (Ref.BooleanRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        try {
                            booleanRef2.element = true;
                            Unit unit2 = Unit.INSTANCE;
                            mY3jR.dUI84(null);
                            obj2 = objectRef4.element;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA2 = this.this$0.jAM6dcNA();
                            this.L$0 = obj2;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.I$0 = iHashCode;
                            this.label = 4;
                            obj = aXWzg4rJAM6dcNA2.zDWsfFRp(this);
                            if (obj != coroutine_suspended) {
                                i10 = iHashCode;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th2) {
                            mY3jR.dUI84(null);
                            throw th2;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.I$0;
                    obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                return new androidx.datastore.core.XbU7b(obj2, i10, ((Number) obj).intValue());
                objectRef.element = ((androidx.datastore.core.XbU7b) obj).eLbhX59K();
                MY3jR mY3jR4 = new MY3jR(mY3jRAXYSYCVY, booleanRef, objectRef2, this.this$0);
                List list = this.this$1.eLbhX59K;
                if (list != null) {
                    it2 = list.iterator();
                    mY3jR2 = mY3jRAXYSYCVY;
                    booleanRef3 = booleanRef;
                    objectRef3 = objectRef2;
                    mY3jR3 = mY3jR4;
                    while (it2.hasNext()) {
                        function2 = (Function2) it2.next();
                        this.L$0 = mY3jR2;
                        this.L$1 = booleanRef3;
                        this.L$2 = objectRef3;
                        this.L$3 = mY3jR3;
                        this.L$4 = it2;
                        this.label = 2;
                        if (function2.invoke(mY3jR3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    objectRef2 = objectRef3;
                    booleanRef2 = booleanRef3;
                    mY3jR = mY3jR2;
                } else {
                    booleanRef2 = booleanRef;
                    mY3jR = mY3jRAXYSYCVY;
                }
                this.this$1.eLbhX59K = null;
                this.L$0 = booleanRef2;
                this.L$1 = objectRef2;
                this.L$2 = mY3jR;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 3;
                if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                    objectRef4 = objectRef2;
                    booleanRef2.element = true;
                    Unit unit3 = Unit.INSTANCE;
                    mY3jR.dUI84(null);
                    obj2 = objectRef4.element;
                    if (obj2 != null) {
                    }
                    androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA3 = this.this$0.jAM6dcNA();
                    this.L$0 = obj2;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.I$0 = iHashCode;
                    this.label = 4;
                    obj = aXWzg4rJAM6dcNA3.zDWsfFRp(this);
                    if (obj != coroutine_suspended) {
                        i10 = iHashCode;
                        return new androidx.datastore.core.XbU7b(obj2, i10, ((Number) obj).intValue());
                    }
                }
                return coroutine_suspended;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super androidx.datastore.core.XbU7b> continuation) {
                return ((C0586AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ androidx.datastore.core.Lx1jI.AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.datastore.core.Lx1jI.AAnYcst aAnYcst, Continuation<? super MY3jR> continuation) {
                super(continuation);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.aXYSYCVY(this);
            }
        }

        public AAnYcst(Lx1jI lx1jI, List initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.zDWsfFRp = lx1jI;
            this.eLbhX59K = CollectionsKt.toList(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.datastore.core.RkdvoZ
        public Object aXYSYCVY(Continuation continuation) throws androidx.datastore.core.LNd998w {
            MY3jR mY3jR;
            AAnYcst aAnYcst;
            androidx.datastore.core.XbU7b xbU7b;
            if (continuation instanceof MY3jR) {
                mY3jR = (MY3jR) continuation;
                int i10 = mY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    mY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    mY3jR = new MY3jR(this, continuation);
                }
            } else {
                mY3jR = new MY3jR(this, continuation);
            }
            Object objEImdmIyv = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objEImdmIyv);
                List list = this.eLbhX59K;
                if (list != null) {
                    Intrinsics.checkNotNull(list);
                    if (list.isEmpty()) {
                        Lx1jI lx1jI = this.zDWsfFRp;
                        mY3jR.L$0 = this;
                        mY3jR.label = 1;
                        objEImdmIyv = lx1jI.eImdmIyv(false, mY3jR);
                        if (objEImdmIyv != coroutine_suspended) {
                            aAnYcst = this;
                            xbU7b = (androidx.datastore.core.XbU7b) objEImdmIyv;
                        }
                    } else {
                        androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = this.zDWsfFRp.jAM6dcNA();
                        C0586AAnYcst c0586AAnYcst = new C0586AAnYcst(this.zDWsfFRp, this, null);
                        mY3jR.L$0 = this;
                        mY3jR.label = 2;
                        objEImdmIyv = aXWzg4rJAM6dcNA.eszJ2B0a(c0586AAnYcst, mY3jR);
                        if (objEImdmIyv != coroutine_suspended) {
                            aAnYcst = this;
                            xbU7b = (androidx.datastore.core.XbU7b) objEImdmIyv;
                        }
                    }
                } else {
                    Lx1jI lx1jI2 = this.zDWsfFRp;
                    mY3jR.L$0 = this;
                    mY3jR.label = 1;
                    objEImdmIyv = lx1jI2.eImdmIyv(false, mY3jR);
                    if (objEImdmIyv != coroutine_suspended) {
                        aAnYcst = this;
                        xbU7b = (androidx.datastore.core.XbU7b) objEImdmIyv;
                    }
                }
                return coroutine_suspended;
            }
            if (i11 == 1) {
                aAnYcst = (AAnYcst) mY3jR.L$0;
                ResultKt.throwOnFailure(objEImdmIyv);
                xbU7b = (androidx.datastore.core.XbU7b) objEImdmIyv;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aAnYcst = (AAnYcst) mY3jR.L$0;
                ResultKt.throwOnFailure(objEImdmIyv);
                xbU7b = (androidx.datastore.core.XbU7b) objEImdmIyv;
            }
            aAnYcst.zDWsfFRp.oZ7qYn.eLbhX59K(xbU7b);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Object, Continuation<Object>, Object> $transform;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AXWzg4r(Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AXWzg4r aXWzg4r = Lx1jI.this.new AXWzg4r(this.$transform, continuation);
            aXWzg4r.L$0 = obj;
            return aXWzg4r;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            kotlinx.coroutines.H8UuVVi h8UuVViAXYSYCVY = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);
            Lx1jI.this.q1ORKN.ivfTYNl(new androidx.datastore.core.XR9Xco.MY3jR(this.$transform, h8UuVViAXYSYCVY, Lx1jI.this.oZ7qYn.eszJ2B0a(), qLaNltKD.getCoroutineContext()));
            this.label = 1;
            Object objRjljd6i = h8UuVViAXYSYCVY.rjljd6i(this);
            return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class Bv3FS extends SuspendLambda implements Function1 {
        Object L$0;
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return Lx1jI.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            ItX6BnZf h8UuVVi;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lx1jI lx1jI = Lx1jI.this;
                    this.label = 1;
                    obj = lx1jI.eImdmIyv(true, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        h8UuVVi = new androidx.datastore.core.H8UuVVi(th2, ((Number) obj).intValue());
                        return TuplesKt.to(h8UuVVi, Boxing.boxBoolean(true));
                    }
                    ResultKt.throwOnFailure(obj);
                }
                h8UuVVi = (ItX6BnZf) obj;
            } catch (Throwable th3) {
                androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = Lx1jI.this.jAM6dcNA();
                this.L$0 = th3;
                this.label = 2;
                Object objZDWsfFRp = aXWzg4rJAM6dcNA.zDWsfFRp(this);
                if (objZDWsfFRp != coroutine_suspended) {
                    th2 = th3;
                    obj = objZDWsfFRp;
                }
                return coroutine_suspended;
            }
            return TuplesKt.to(h8UuVVi, Boxing.boxBoolean(true));
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Pair<? extends ItX6BnZf, Boolean>> continuation) {
            return ((Bv3FS) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.n84TFkA9(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $requireLock;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(boolean z10, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$requireLock = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new Gyx10a(this.$requireLock, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r5 == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L54
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L1e
                goto L47
            L1e:
                r5 = move-exception
                goto L57
            L20:
                kotlin.ResultKt.throwOnFailure(r5)
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this
                androidx.datastore.core.Bv3FS r5 = androidx.datastore.core.Lx1jI.zDWsfFRp(r5)
                androidx.datastore.core.ItX6BnZf r5 = r5.eszJ2B0a()
                boolean r5 = r5 instanceof androidx.datastore.core.NUIvmoc
                if (r5 == 0) goto L3c
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this
                androidx.datastore.core.Bv3FS r5 = androidx.datastore.core.Lx1jI.zDWsfFRp(r5)
                androidx.datastore.core.ItX6BnZf r5 = r5.eszJ2B0a()
                return r5
            L3c:
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this     // Catch: java.lang.Throwable -> L1e
                r4.label = r3     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r5 = androidx.datastore.core.Lx1jI.qLLw0g(r5, r4)     // Catch: java.lang.Throwable -> L1e
                if (r5 != r0) goto L47
                goto L53
            L47:
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this
                boolean r1 = r4.$requireLock
                r4.label = r2
                java.lang.Object r5 = androidx.datastore.core.Lx1jI.q1ORKN(r5, r1, r4)
                if (r5 != r0) goto L54
            L53:
                return r0
            L54:
                androidx.datastore.core.ItX6BnZf r5 = (androidx.datastore.core.ItX6BnZf) r5
                return r5
            L57:
                androidx.datastore.core.H8UuVVi r0 = new androidx.datastore.core.H8UuVVi
                r1 = -1
                r0.<init>(r5, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.Gyx10a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super ItX6BnZf> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public H8UuVVi(Continuation<? super H8UuVVi> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.nyeBEo(null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Lx1jI njNibPNp;

            public MY3jR(Lx1jI lx1jI) {
                this.njNibPNp = lx1jI;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Unit unit, Continuation continuation) {
                if (this.njNibPNp.oZ7qYn.eszJ2B0a() instanceof androidx.datastore.core.NUIvmoc) {
                    return Unit.INSTANCE;
                }
                Object objSMxPLer = this.njNibPNp.sMxPLer(true, continuation);
                return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
            }
        }

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Lx1jI.this.new HicDZW(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.collect(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L4e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L30
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this
                androidx.datastore.core.Lx1jI$AAnYcst r5 = androidx.datastore.core.Lx1jI.ivfTYNl(r5)
                r4.label = r3
                java.lang.Object r5 = r5.eszJ2B0a(r4)
                if (r5 != r0) goto L30
                goto L4d
            L30:
                androidx.datastore.core.Lx1jI r5 = androidx.datastore.core.Lx1jI.this
                androidx.datastore.core.AXWzg4r r5 = androidx.datastore.core.Lx1jI.eLbhX59K(r5)
                kotlinx.coroutines.flow.HicDZW r5 = r5.aXYSYCVY()
                kotlinx.coroutines.flow.HicDZW r5 = kotlinx.coroutines.flow.Lx1jI.uTIfLNK0(r5)
                androidx.datastore.core.Lx1jI$HicDZW$MY3jR r1 = new androidx.datastore.core.Lx1jI$HicDZW$MY3jR
                androidx.datastore.core.Lx1jI r3 = androidx.datastore.core.Lx1jI.this
                r1.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r5.collect(r1, r4)
                if (r5 != r0) goto L4e
            L4d:
                return r0
            L4e:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.HicDZW.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.bsO5Vo(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends Lambda implements Function2 {
        public static final Jg4Z0Io9 INSTANCE = new Jg4Z0Io9();

        public Jg4Z0Io9() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.datastore.core.XR9Xco.MY3jR) obj, (Throwable) obj2);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.datastore.core.XR9Xco.MY3jR msg, Throwable th2) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            kotlinx.coroutines.H8UuVVi h8UuVViEszJ2B0a = msg.eszJ2B0a();
            if (th2 == null) {
                th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            h8UuVViEszJ2B0a.eszJ2B0a(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends Lambda implements Function1 {
        public JmXmcSi() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            if (th2 != null) {
                Lx1jI.this.oZ7qYn.eLbhX59K(new androidx.datastore.core.NUIvmoc(th2));
            }
            if (Lx1jI.this.zPJpxWz.isInitialized()) {
                Lx1jI.this.rtsRj().close();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Boolean> continuation) {
                return ((AAnYcst) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!(((ItX6BnZf) this.L$0) instanceof androidx.datastore.core.NUIvmoc));
            }
        }

        /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$LNd998w$LNd998w, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0588LNd998w extends SuspendLambda implements Function3 {
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0588LNd998w(Lx1jI lx1jI, Continuation<? super C0588LNd998w> continuation) {
                super(3, continuation);
                this.this$0 = lx1jI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lx1jI lx1jI = this.this$0;
                    this.label = 1;
                    if (lx1jI.mTWLV(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                return new C0588LNd998w(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ Lx1jI this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Lx1jI lx1jI, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lx1jI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Lx1jI lx1jI = this.this$0;
                    this.label = 1;
                    if (lx1jI.n84TFkA9(this) == coroutine_suspended) {
                        return coroutine_suspended;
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
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$LNd998w$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0589MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C0589MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) throws Throwable {
                    C0589MY3jR c0589MY3jR;
                    if (continuation instanceof C0589MY3jR) {
                        c0589MY3jR = (C0589MY3jR) continuation;
                        int i10 = c0589MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0589MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c0589MY3jR = new C0589MY3jR(continuation);
                        }
                    } else {
                        c0589MY3jR = new C0589MY3jR(continuation);
                    }
                    Object obj2 = c0589MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c0589MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        ItX6BnZf itX6BnZf = (ItX6BnZf) obj;
                        if (itX6BnZf instanceof androidx.datastore.core.H8UuVVi) {
                            throw ((androidx.datastore.core.H8UuVVi) itX6BnZf).aXYSYCVY();
                        }
                        if (!(itX6BnZf instanceof androidx.datastore.core.XbU7b)) {
                            if (itX6BnZf instanceof androidx.datastore.core.NUIvmoc ? true : itX6BnZf instanceof Qq2TyU2J) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        Object objELbhX59K = ((androidx.datastore.core.XbU7b) itX6BnZf).eLbhX59K();
                        c0589MY3jR.label = 1;
                        if (jqavh.emit(objELbhX59K, c0589MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            public N1vNRFSd(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ ItX6BnZf $startState;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(ItX6BnZf itX6BnZf, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.$startState = itX6BnZf;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$startState, continuation);
                rfq3aa8.L$0 = obj;
                return rfq3aa8;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ItX6BnZf itX6BnZf, Continuation<? super Boolean> continuation) {
                return ((RFQ3AA8) create(itX6BnZf, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = (ItX6BnZf) this.L$0;
                return Boxing.boxBoolean((itX6BnZf instanceof androidx.datastore.core.XbU7b) && itX6BnZf.eszJ2B0a() <= this.$startState.eszJ2B0a());
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = Lx1jI.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.bsO5Vo(r1, r9, r8) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $newData;
        final /* synthetic */ Ref.IntRef $newVersion;
        final /* synthetic */ boolean $updateCache;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Lx1jI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LksRT6(Ref.IntRef intRef, Lx1jI lx1jI, Object obj, boolean z10, Continuation<? super LksRT6> continuation) {
            super(2, continuation);
            this.$newVersion = intRef;
            this.this$0 = lx1jI;
            this.$newData = obj;
            this.$updateCache = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LksRT6 lksRT6 = new LksRT6(this.$newVersion, this.this$0, this.$newData, this.$updateCache, continuation);
            lksRT6.L$0 = obj;
            return lksRT6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(I1KGSb0S i1KGSb0S, Continuation<? super Unit> continuation) {
            return ((LksRT6) create(i1KGSb0S, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.eszJ2B0a(r7, r6) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5d
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.L$1
                kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref.IntRef) r1
                java.lang.Object r3 = r6.L$0
                androidx.datastore.core.I1KGSb0S r3 = (androidx.datastore.core.I1KGSb0S) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L45
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                androidx.datastore.core.I1KGSb0S r7 = (androidx.datastore.core.I1KGSb0S) r7
                kotlin.jvm.internal.Ref$IntRef r1 = r6.$newVersion
                androidx.datastore.core.Lx1jI r4 = r6.this$0
                androidx.datastore.core.AXWzg4r r4 = androidx.datastore.core.Lx1jI.eLbhX59K(r4)
                r6.L$0 = r7
                r6.L$1 = r1
                r6.label = r3
                java.lang.Object r3 = r4.ivfTYNl(r6)
                if (r3 != r0) goto L42
                goto L5c
            L42:
                r5 = r3
                r3 = r7
                r7 = r5
            L45:
                java.lang.Number r7 = (java.lang.Number) r7
                int r7 = r7.intValue()
                r1.element = r7
                java.lang.Object r7 = r6.$newData
                r1 = 0
                r6.L$0 = r1
                r6.L$1 = r1
                r6.label = r2
                java.lang.Object r7 = r3.eszJ2B0a(r7, r6)
                if (r7 != r0) goto L5d
            L5c:
                return r0
            L5d:
                boolean r7 = r6.$updateCache
                if (r7 == 0) goto L7d
                androidx.datastore.core.Lx1jI r7 = r6.this$0
                androidx.datastore.core.Bv3FS r7 = androidx.datastore.core.Lx1jI.zDWsfFRp(r7)
                androidx.datastore.core.XbU7b r0 = new androidx.datastore.core.XbU7b
                java.lang.Object r1 = r6.$newData
                if (r1 == 0) goto L72
                int r2 = r1.hashCode()
                goto L73
            L72:
                r2 = 0
            L73:
                kotlin.jvm.internal.Ref$IntRef r3 = r6.$newVersion
                int r3 = r3.element
                r0.<init>(r1, r2, r3)
                r7.eLbhX59K(r0)
            L7d:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.LksRT6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.Lx1jI$Lx1jI, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0590Lx1jI extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C0590Lx1jI(Continuation<? super C0590Lx1jI> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.sMxPLer(false, this);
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
    /* JADX INFO: loaded from: classes7.dex */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.mTWLV(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        public NUIvmoc() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ZKBAd invoke() {
            return Lx1jI.this.eszJ2B0a.eszJ2B0a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function1 {
        final /* synthetic */ CoroutineContext $callerContext;
        final /* synthetic */ Function2<Object, Continuation<Object>, Object> $transform;
        Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.datastore.core.XbU7b $curData;
            final /* synthetic */ Function2<Object, Continuation<Object>, Object> $transform;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function2<Object, ? super Continuation<Object>, ? extends Object> function2, androidx.datastore.core.XbU7b xbU7b, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$transform = function2;
                this.$curData = xbU7b;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$transform, this.$curData, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Function2<Object, Continuation<Object>, Object> function2 = this.$transform;
                Object objELbhX59K = this.$curData.eLbhX59K();
                this.label = 1;
                Object objInvoke = function2.invoke(objELbhX59K, this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public O5Z56VT6(CoroutineContext coroutineContext, Function2<Object, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super O5Z56VT6> continuation) {
            super(1, continuation);
            this.$callerContext = coroutineContext;
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return Lx1jI.this.new O5Z56VT6(this.$callerContext, this.$transform, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws androidx.datastore.core.LNd998w {
            androidx.datastore.core.XbU7b xbU7b;
            Lx1jI lx1jI;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Lx1jI lx1jI2 = Lx1jI.this;
                this.label = 1;
                obj = lx1jI2.eImdmIyv(true, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return obj2;
                }
                xbU7b = (androidx.datastore.core.XbU7b) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            xbU7b.aXYSYCVY();
            if (!Intrinsics.areEqual(xbU7b.eLbhX59K(), obj)) {
                lx1jI = Lx1jI.this;
                this.L$0 = obj;
                this.label = 3;
                if (lx1jI.nyeBEo(obj, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
            xbU7b = (androidx.datastore.core.XbU7b) obj;
            CoroutineContext coroutineContext = this.$callerContext;
            MY3jR mY3jR = new MY3jR(this.$transform, xbU7b, null);
            this.L$0 = xbU7b;
            this.label = 2;
            obj = kotlinx.coroutines.HicDZW.dUI84(coroutineContext, mY3jR, this);
            if (obj != coroutine_suspended) {
                xbU7b.aXYSYCVY();
                if (!Intrinsics.areEqual(xbU7b.eLbhX59K(), obj)) {
                    lx1jI = Lx1jI.this;
                    this.L$0 = obj;
                    this.label = 3;
                    if (lx1jI.nyeBEo(obj, true, this) == coroutine_suspended) {
                    }
                }
                return obj;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((O5Z56VT6) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.datastore.core.AXWzg4r invoke() {
            return Lx1jI.this.rtsRj().eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.eImdmIyv(false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ int $preLockVersion;
        Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(int i10, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$preLockVersion = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            U080F u080f = Lx1jI.this.new U080F(this.$preLockVersion, continuation);
            u080f.Z$0 = ((Boolean) obj).booleanValue();
            return u080f;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super androidx.datastore.core.XbU7b>) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0059  */
        /* JADX WARN: Code duplicated, block: B:23:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            Object obj2;
            int iIntValue;
            int iHashCode;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                z10 = this.Z$0;
                Lx1jI lx1jI = Lx1jI.this;
                this.Z$0 = z10;
                this.label = 1;
                obj = lx1jI.c1pvtY(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                z10 = this.Z$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new androidx.datastore.core.XbU7b(obj2, iHashCode, iIntValue);
            if (z10) {
                androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = Lx1jI.this.jAM6dcNA();
                this.L$0 = obj;
                this.label = 2;
                Object objZDWsfFRp = aXWzg4rJAM6dcNA.zDWsfFRp(this);
                if (objZDWsfFRp != coroutine_suspended) {
                    obj2 = obj;
                    obj = objZDWsfFRp;
                    iIntValue = ((Number) obj).intValue();
                }
                return coroutine_suspended;
            }
            obj2 = obj;
            iIntValue = this.$preLockVersion;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new androidx.datastore.core.XbU7b(obj2, iHashCode, iIntValue);
        }

        public final Object invoke(boolean z10, Continuation<? super androidx.datastore.core.XbU7b> continuation) {
            return ((U080F) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class VI3TfJlk extends SuspendLambda implements Function1 {
        final /* synthetic */ Ref.ObjectRef<Object> $newData;
        final /* synthetic */ Ref.IntRef $version;
        Object L$0;
        int label;
        final /* synthetic */ Lx1jI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Ref.ObjectRef<Object> objectRef, Lx1jI lx1jI, Ref.IntRef intRef, Continuation<? super VI3TfJlk> continuation) {
            super(1, continuation);
            this.$newData = objectRef;
            this.this$0 = lx1jI;
            this.$version = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new VI3TfJlk(this.$newData, this.this$0, this.$version, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.IntRef intRef;
            Object obj2;
            Ref.ObjectRef<Object> objectRef;
            T t10;
            Ref.IntRef intRef2;
            Object obj3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    objectRef = this.$newData;
                    Lx1jI lx1jI = this.this$0;
                    this.L$0 = objectRef;
                    this.label = 1;
                    Object objC1pvtY = lx1jI.c1pvtY(this);
                    t10 = objC1pvtY;
                    if (objC1pvtY == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t10 = obj;
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        intRef = (Ref.IntRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj;
                        intRef.element = ((Number) obj2).intValue();
                        return Unit.INSTANCE;
                    }
                    intRef2 = (Ref.IntRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj3 = obj;
                }
                intRef2.element = ((Number) obj3).intValue();
                return Unit.INSTANCE;
                objectRef.element = t10;
                intRef2 = this.$version;
                androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = this.this$0.jAM6dcNA();
                this.L$0 = intRef2;
                this.label = 2;
                Object objZDWsfFRp = aXWzg4rJAM6dcNA.zDWsfFRp(this);
                obj3 = objZDWsfFRp;
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef2.element = ((Number) obj3).intValue();
            } catch (androidx.datastore.core.LNd998w unused) {
                Ref.IntRef intRef3 = this.$version;
                Lx1jI lx1jI2 = this.this$0;
                Object obj4 = this.$newData.element;
                this.L$0 = intRef3;
                this.label = 3;
                Object objNyeBEo = lx1jI2.nyeBEo(obj4, true, this);
                if (objNyeBEo != coroutine_suspended) {
                    intRef = intRef3;
                    obj2 = objNyeBEo;
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ int $cachedVersion;
        Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(int i10, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$cachedVersion = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VVpVRy vVpVRy = Lx1jI.this.new VVpVRy(this.$cachedVersion, continuation);
            vVpVRy.Z$0 = ((Boolean) obj).booleanValue();
            return vVpVRy;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Pair<? extends ItX6BnZf, Boolean>>) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            int iIntValue;
            ?? r10;
            ?? r11;
            ItX6BnZf itX6BnZf;
            ?? r12;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r13 = this.label;
            try {
                if (r13 == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z10 = this.Z$0;
                    Lx1jI lx1jI = Lx1jI.this;
                    this.Z$0 = z10;
                    this.label = 1;
                    obj = lx1jI.eImdmIyv(z10, this);
                    r13 = z10;
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (r13 != 1) {
                        if (r13 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z11 = this.Z$0;
                        th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r11 = z11;
                        iIntValue = ((Number) obj).intValue();
                        r10 = r11;
                        androidx.datastore.core.H8UuVVi h8UuVVi = new androidx.datastore.core.H8UuVVi(th2, iIntValue);
                        r12 = r10;
                        itX6BnZf = h8UuVVi;
                        return TuplesKt.to(itX6BnZf, Boxing.boxBoolean(r12));
                    }
                    boolean z12 = this.Z$0;
                    ResultKt.throwOnFailure(obj);
                    r13 = z12;
                }
                itX6BnZf = (ItX6BnZf) obj;
                r12 = r13;
            } catch (Throwable th3) {
                if (r13 != 0) {
                    androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = Lx1jI.this.jAM6dcNA();
                    this.L$0 = th3;
                    this.Z$0 = r13;
                    this.label = 2;
                    Object objZDWsfFRp = aXWzg4rJAM6dcNA.zDWsfFRp(this);
                    if (objZDWsfFRp != coroutine_suspended) {
                        r11 = r13;
                        th2 = th3;
                        obj = objZDWsfFRp;
                    }
                    return coroutine_suspended;
                }
                ?? r14 = r13;
                th2 = th3;
                iIntValue = this.$cachedVersion;
                r10 = r14 == true ? 1 : 0;
            }
            return TuplesKt.to(itX6BnZf, Boxing.boxBoolean(r12));
        }

        public final Object invoke(boolean z10, Continuation<? super Pair<? extends ItX6BnZf, Boolean>> continuation) {
            return ((VVpVRy) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.this.oyaOvpOs(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public XR9Xco(Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XR9Xco xR9Xco = Lx1jI.this.new XR9Xco(continuation);
            xR9Xco.L$0 = obj;
            return xR9Xco;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.datastore.core.XR9Xco.MY3jR mY3jR, Continuation<? super Unit> continuation) {
            return ((XR9Xco) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.datastore.core.XR9Xco.MY3jR mY3jR = (androidx.datastore.core.XR9Xco.MY3jR) this.L$0;
                Lx1jI lx1jI = Lx1jI.this;
                this.label = 1;
                if (lx1jI.oyaOvpOs(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class XbU7b extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<Continuation<Object>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super XbU7b> continuation) {
            super(1, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new XbU7b(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<Object>, Object> function1 = this.$block;
            this.label = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<Object> continuation) {
            return ((XbU7b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Lx1jI(GMtmhHQ storage, List initTasksList, androidx.datastore.core.N1vNRFSd corruptionHandler, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = storage;
        this.aXYSYCVY = corruptionHandler;
        this.eLbhX59K = scope;
        this.zDWsfFRp = kotlinx.coroutines.flow.Lx1jI.egsKh(new LNd998w(null));
        this.ivfTYNl = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.oZ7qYn = new androidx.datastore.core.Bv3FS();
        this.rjljd6i = new AAnYcst(this, initTasksList);
        this.zPJpxWz = LazyKt.lazy(new NUIvmoc());
        this.qLLw0g = LazyKt.lazy(new RFQ3AA8());
        this.q1ORKN = new PGzD6265(scope, new JmXmcSi(), Jg4Z0Io9.INSTANCE, new XR9Xco(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (r4.eLbhX59K(r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object bsO5Vo(kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.core.Lx1jI.JQAVH
            if (r0 == 0) goto L13
            r0 = r6
            androidx.datastore.core.Lx1jI$JQAVH r0 = (androidx.datastore.core.Lx1jI.JQAVH) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.Lx1jI$JQAVH r0 = new androidx.datastore.core.Lx1jI$JQAVH
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            int r1 = r0.I$0
            java.lang.Object r0 = r0.L$0
            androidx.datastore.core.Lx1jI r0 = (androidx.datastore.core.Lx1jI) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L6c
        L32:
            r6 = move-exception
            goto L73
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3c:
            java.lang.Object r2 = r0.L$0
            androidx.datastore.core.Lx1jI r2 = (androidx.datastore.core.Lx1jI) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L57
        L44:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.datastore.core.AXWzg4r r6 = r5.jAM6dcNA()
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = r6.zDWsfFRp(r0)
            if (r6 != r1) goto L56
            goto L6b
        L56:
            r2 = r5
        L57:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            androidx.datastore.core.Lx1jI$AAnYcst r4 = r2.rjljd6i     // Catch: java.lang.Throwable -> L6f
            r0.L$0 = r2     // Catch: java.lang.Throwable -> L6f
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L6f
            r0.label = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r6 = r4.eLbhX59K(r0)     // Catch: java.lang.Throwable -> L6f
            if (r6 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L6f:
            r0 = move-exception
            r1 = r6
            r6 = r0
            r0 = r2
        L73:
            androidx.datastore.core.Bv3FS r0 = r0.oZ7qYn
            androidx.datastore.core.H8UuVVi r2 = new androidx.datastore.core.H8UuVVi
            r2.<init>(r6, r1)
            r0.eLbhX59K(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.bsO5Vo(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object c1pvtY(Continuation continuation) {
        return EY5bX.eszJ2B0a(rtsRj(), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    public final Object eImdmIyv(boolean z10, Continuation continuation) throws androidx.datastore.core.LNd998w {
        SFMiYa sFMiYa;
        Lx1jI lx1jI;
        Ref.ObjectRef objectRef;
        Object objEszJ2B0a;
        androidx.datastore.core.LNd998w lNd998w;
        T t10;
        Ref.ObjectRef objectRef2;
        Lx1jI lx1jI2;
        Ref.IntRef intRef;
        androidx.datastore.core.LNd998w lNd998w2;
        Function1 vI3TfJlk;
        Ref.IntRef intRef2;
        Ref.ObjectRef objectRef3;
        Lx1jI lx1jI3;
        Lx1jI lx1jI4;
        Object obj;
        int iHashCode;
        Object objZDWsfFRp;
        boolean z11;
        int i10;
        Object obj2;
        Object obj3;
        Object obj4;
        Object objELbhX59K;
        Object obj5;
        if (continuation instanceof SFMiYa) {
            sFMiYa = (SFMiYa) continuation;
            int i11 = sFMiYa.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                sFMiYa.label = i11 - Integer.MIN_VALUE;
            } else {
                sFMiYa = new SFMiYa(continuation);
            }
        } else {
            sFMiYa = new SFMiYa(continuation);
        }
        Object obj6 = sFMiYa.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r10 = sFMiYa.label;
        try {
            switch (r10) {
                case 0:
                    ResultKt.throwOnFailure(obj6);
                    try {
                        if (z10) {
                            sFMiYa.L$0 = this;
                            sFMiYa.Z$0 = z10;
                            sFMiYa.label = 1;
                            Object objC1pvtY = c1pvtY(sFMiYa);
                            if (objC1pvtY != coroutine_suspended) {
                                lx1jI4 = this;
                                obj = objC1pvtY;
                                if (obj != null) {
                                    try {
                                        iHashCode = obj.hashCode();
                                    } catch (androidx.datastore.core.LNd998w e10) {
                                        e = e10;
                                        lx1jI = lx1jI4;
                                        objectRef = new Ref.ObjectRef();
                                        androidx.datastore.core.N1vNRFSd n1vNRFSd = lx1jI.aXYSYCVY;
                                        sFMiYa.L$0 = lx1jI;
                                        sFMiYa.L$1 = e;
                                        sFMiYa.L$2 = objectRef;
                                        sFMiYa.L$3 = objectRef;
                                        sFMiYa.Z$0 = z10;
                                        sFMiYa.label = 5;
                                        objEszJ2B0a = n1vNRFSd.eszJ2B0a(e, sFMiYa);
                                        if (objEszJ2B0a != coroutine_suspended) {
                                            lNd998w = e;
                                            t10 = objEszJ2B0a;
                                            objectRef2 = objectRef;
                                            lx1jI2 = lx1jI;
                                            objectRef2.element = t10;
                                            intRef = new Ref.IntRef();
                                            try {
                                                vI3TfJlk = new VI3TfJlk(objectRef, lx1jI2, intRef, null);
                                                sFMiYa.L$0 = lNd998w;
                                                sFMiYa.L$1 = objectRef;
                                                sFMiYa.L$2 = intRef;
                                                sFMiYa.L$3 = null;
                                                sFMiYa.label = 6;
                                                if (lx1jI2.rJCQt16(z10, vI3TfJlk, sFMiYa) != coroutine_suspended) {
                                                    intRef2 = intRef;
                                                    objectRef3 = objectRef;
                                                    T t11 = objectRef3.element;
                                                    return new androidx.datastore.core.XbU7b(t11, t11 != 0 ? t11.hashCode() : 0, intRef2.element);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                lNd998w2 = lNd998w;
                                                ExceptionsKt.addSuppressed(lNd998w2, th);
                                                throw lNd998w2;
                                            }
                                        }
                                    }
                                } else {
                                    iHashCode = 0;
                                }
                                androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA = lx1jI4.jAM6dcNA();
                                sFMiYa.L$0 = lx1jI4;
                                sFMiYa.L$1 = obj;
                                sFMiYa.Z$0 = z10;
                                sFMiYa.I$0 = iHashCode;
                                sFMiYa.label = 2;
                                objZDWsfFRp = aXWzg4rJAM6dcNA.zDWsfFRp(sFMiYa);
                                if (objZDWsfFRp != coroutine_suspended) {
                                    int i12 = iHashCode;
                                    z11 = z10;
                                    i10 = i12;
                                    obj2 = obj;
                                    obj3 = objZDWsfFRp;
                                    return new androidx.datastore.core.XbU7b(obj2, i10, ((Number) obj3).intValue());
                                }
                            }
                        } else {
                            androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA2 = jAM6dcNA();
                            sFMiYa.L$0 = this;
                            sFMiYa.Z$0 = z10;
                            sFMiYa.label = 3;
                            Object objZDWsfFRp2 = aXWzg4rJAM6dcNA2.zDWsfFRp(sFMiYa);
                            if (objZDWsfFRp2 != coroutine_suspended) {
                                lx1jI3 = this;
                                obj4 = objZDWsfFRp2;
                                int iIntValue = ((Number) obj4).intValue();
                                androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA3 = lx1jI3.jAM6dcNA();
                                U080F u080f = lx1jI3.new U080F(iIntValue, null);
                                sFMiYa.L$0 = lx1jI3;
                                sFMiYa.Z$0 = z10;
                                sFMiYa.label = 4;
                                objELbhX59K = aXWzg4rJAM6dcNA3.eLbhX59K(u080f, sFMiYa);
                                obj5 = objELbhX59K;
                                if (objELbhX59K == coroutine_suspended) {
                                }
                                return (androidx.datastore.core.XbU7b) obj5;
                            }
                        }
                    } catch (androidx.datastore.core.LNd998w e11) {
                        e = e11;
                        lx1jI = this;
                        objectRef = new Ref.ObjectRef();
                        androidx.datastore.core.N1vNRFSd n1vNRFSd2 = lx1jI.aXYSYCVY;
                        sFMiYa.L$0 = lx1jI;
                        sFMiYa.L$1 = e;
                        sFMiYa.L$2 = objectRef;
                        sFMiYa.L$3 = objectRef;
                        sFMiYa.Z$0 = z10;
                        sFMiYa.label = 5;
                        objEszJ2B0a = n1vNRFSd2.eszJ2B0a(e, sFMiYa);
                        if (objEszJ2B0a != coroutine_suspended) {
                            lNd998w = e;
                            t10 = objEszJ2B0a;
                            objectRef2 = objectRef;
                            lx1jI2 = lx1jI;
                            objectRef2.element = t10;
                            intRef = new Ref.IntRef();
                            vI3TfJlk = new VI3TfJlk(objectRef, lx1jI2, intRef, null);
                            sFMiYa.L$0 = lNd998w;
                            sFMiYa.L$1 = objectRef;
                            sFMiYa.L$2 = intRef;
                            sFMiYa.L$3 = null;
                            sFMiYa.label = 6;
                            if (lx1jI2.rJCQt16(z10, vI3TfJlk, sFMiYa) != coroutine_suspended) {
                                intRef2 = intRef;
                                objectRef3 = objectRef;
                                T t12 = objectRef3.element;
                                return new androidx.datastore.core.XbU7b(t12, t12 != 0 ? t12.hashCode() : 0, intRef2.element);
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    z10 = sFMiYa.Z$0;
                    Lx1jI lx1jI5 = (Lx1jI) sFMiYa.L$0;
                    ResultKt.throwOnFailure(obj6);
                    lx1jI4 = lx1jI5;
                    obj = obj6;
                    if (obj != null) {
                        iHashCode = obj.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA4 = lx1jI4.jAM6dcNA();
                    sFMiYa.L$0 = lx1jI4;
                    sFMiYa.L$1 = obj;
                    sFMiYa.Z$0 = z10;
                    sFMiYa.I$0 = iHashCode;
                    sFMiYa.label = 2;
                    objZDWsfFRp = aXWzg4rJAM6dcNA4.zDWsfFRp(sFMiYa);
                    if (objZDWsfFRp != coroutine_suspended) {
                        int i13 = iHashCode;
                        z11 = z10;
                        i10 = i13;
                        obj2 = obj;
                        obj3 = objZDWsfFRp;
                        return new androidx.datastore.core.XbU7b(obj2, i10, ((Number) obj3).intValue());
                    }
                    return coroutine_suspended;
                case 2:
                    i10 = sFMiYa.I$0;
                    z11 = sFMiYa.Z$0;
                    Object obj7 = sFMiYa.L$1;
                    lx1jI4 = (Lx1jI) sFMiYa.L$0;
                    try {
                        ResultKt.throwOnFailure(obj6);
                        obj2 = obj7;
                        obj3 = obj6;
                        return new androidx.datastore.core.XbU7b(obj2, i10, ((Number) obj3).intValue());
                    } catch (androidx.datastore.core.LNd998w e12) {
                        e = e12;
                        z10 = z11;
                        lx1jI = lx1jI4;
                        objectRef = new Ref.ObjectRef();
                        androidx.datastore.core.N1vNRFSd n1vNRFSd3 = lx1jI.aXYSYCVY;
                        sFMiYa.L$0 = lx1jI;
                        sFMiYa.L$1 = e;
                        sFMiYa.L$2 = objectRef;
                        sFMiYa.L$3 = objectRef;
                        sFMiYa.Z$0 = z10;
                        sFMiYa.label = 5;
                        objEszJ2B0a = n1vNRFSd3.eszJ2B0a(e, sFMiYa);
                        if (objEszJ2B0a != coroutine_suspended) {
                            lNd998w = e;
                            t10 = objEszJ2B0a;
                            objectRef2 = objectRef;
                            lx1jI2 = lx1jI;
                            objectRef2.element = t10;
                            intRef = new Ref.IntRef();
                            vI3TfJlk = new VI3TfJlk(objectRef, lx1jI2, intRef, null);
                            sFMiYa.L$0 = lNd998w;
                            sFMiYa.L$1 = objectRef;
                            sFMiYa.L$2 = intRef;
                            sFMiYa.L$3 = null;
                            sFMiYa.label = 6;
                            if (lx1jI2.rJCQt16(z10, vI3TfJlk, sFMiYa) != coroutine_suspended) {
                                intRef2 = intRef;
                                objectRef3 = objectRef;
                                T t13 = objectRef3.element;
                                return new androidx.datastore.core.XbU7b(t13, t13 != 0 ? t13.hashCode() : 0, intRef2.element);
                            }
                        }
                        return coroutine_suspended;
                    }
                case 3:
                    z10 = sFMiYa.Z$0;
                    lx1jI3 = (Lx1jI) sFMiYa.L$0;
                    ResultKt.throwOnFailure(obj6);
                    obj4 = obj6;
                    int iIntValue2 = ((Number) obj4).intValue();
                    androidx.datastore.core.AXWzg4r aXWzg4rJAM6dcNA5 = lx1jI3.jAM6dcNA();
                    U080F u080f2 = lx1jI3.new U080F(iIntValue2, null);
                    sFMiYa.L$0 = lx1jI3;
                    sFMiYa.Z$0 = z10;
                    sFMiYa.label = 4;
                    objELbhX59K = aXWzg4rJAM6dcNA5.eLbhX59K(u080f2, sFMiYa);
                    obj5 = objELbhX59K;
                    if (objELbhX59K == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (androidx.datastore.core.XbU7b) obj5;
                case 4:
                    boolean z12 = sFMiYa.Z$0;
                    ResultKt.throwOnFailure(obj6);
                    obj5 = obj6;
                    return (androidx.datastore.core.XbU7b) obj5;
                case 5:
                    z10 = sFMiYa.Z$0;
                    Ref.ObjectRef objectRef4 = (Ref.ObjectRef) sFMiYa.L$3;
                    Ref.ObjectRef objectRef5 = (Ref.ObjectRef) sFMiYa.L$2;
                    lNd998w = (androidx.datastore.core.LNd998w) sFMiYa.L$1;
                    Lx1jI lx1jI6 = (Lx1jI) sFMiYa.L$0;
                    ResultKt.throwOnFailure(obj6);
                    objectRef2 = objectRef4;
                    objectRef = objectRef5;
                    lx1jI2 = lx1jI6;
                    t10 = obj6;
                    objectRef2.element = t10;
                    intRef = new Ref.IntRef();
                    vI3TfJlk = new VI3TfJlk(objectRef, lx1jI2, intRef, null);
                    sFMiYa.L$0 = lNd998w;
                    sFMiYa.L$1 = objectRef;
                    sFMiYa.L$2 = intRef;
                    sFMiYa.L$3 = null;
                    sFMiYa.label = 6;
                    if (lx1jI2.rJCQt16(z10, vI3TfJlk, sFMiYa) != coroutine_suspended) {
                        intRef2 = intRef;
                        objectRef3 = objectRef;
                        T t14 = objectRef3.element;
                        return new androidx.datastore.core.XbU7b(t14, t14 != 0 ? t14.hashCode() : 0, intRef2.element);
                    }
                    return coroutine_suspended;
                case 6:
                    intRef2 = (Ref.IntRef) sFMiYa.L$2;
                    objectRef3 = (Ref.ObjectRef) sFMiYa.L$1;
                    lNd998w2 = (androidx.datastore.core.LNd998w) sFMiYa.L$0;
                    try {
                        ResultKt.throwOnFailure(obj6);
                        T t15 = objectRef3.element;
                        return new androidx.datastore.core.XbU7b(t15, t15 != 0 ? t15.hashCode() : 0, intRef2.element);
                    } catch (Throwable th3) {
                        th = th3;
                        ExceptionsKt.addSuppressed(lNd998w2, th);
                        throw lNd998w2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (androidx.datastore.core.LNd998w e13) {
            e = e13;
            lx1jI = r10;
        }
    }

    public final Object eTQUrp(Function2 function2, CoroutineContext coroutineContext, Continuation continuation) {
        return jAM6dcNA().eszJ2B0a(new O5Z56VT6(coroutineContext, function2, null), continuation);
    }

    @Override // androidx.datastore.core.HicDZW
    public Object eszJ2B0a(Function2 function2, Continuation continuation) {
        RNKsLmd rNKsLmd = (RNKsLmd) continuation.get$context().get(RNKsLmd.MY3jR.C0591MY3jR.njNibPNp);
        if (rNKsLmd != null) {
            rNKsLmd.aXYSYCVY(this);
        }
        return kotlinx.coroutines.HicDZW.dUI84(new RNKsLmd(rNKsLmd, this), new AXWzg4r(function2, null), continuation);
    }

    @Override // androidx.datastore.core.HicDZW
    public kotlinx.coroutines.flow.HicDZW getData() {
        return this.zDWsfFRp;
    }

    public final androidx.datastore.core.AXWzg4r jAM6dcNA() {
        return (androidx.datastore.core.AXWzg4r) this.qLLw0g.getValue();
    }

    public final Object mK94T(boolean z10, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K.getCoroutineContext(), new Gyx10a(z10, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mTWLV(Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Lx1jI lx1jI;
        p349lb.MY3jR mY3jR;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = this.ivfTYNl;
            n1vNRFSd.L$0 = this;
            n1vNRFSd.L$1 = mY3jR2;
            n1vNRFSd.label = 1;
            if (mY3jR2.osx7Pl0E(null, n1vNRFSd) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lx1jI = this;
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p349lb.MY3jR) n1vNRFSd.L$1;
            lx1jI = (Lx1jI) n1vNRFSd.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            int i12 = lx1jI.osx7Pl0E - 1;
            lx1jI.osx7Pl0E = i12;
            if (i12 == 0) {
                IDClkQ0 iDClkQ0 = lx1jI.dUI84;
                if (iDClkQ0 != null) {
                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                }
                lx1jI.dUI84 = null;
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n84TFkA9(Continuation continuation) {
        GU39Hcg gU39Hcg;
        Lx1jI lx1jI;
        p349lb.MY3jR mY3jR;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.MY3jR mY3jR2 = this.ivfTYNl;
            gU39Hcg.L$0 = this;
            gU39Hcg.L$1 = mY3jR2;
            gU39Hcg.label = 1;
            if (mY3jR2.osx7Pl0E(null, gU39Hcg) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lx1jI = this;
            mY3jR = mY3jR2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p349lb.MY3jR) gU39Hcg.L$1;
            lx1jI = (Lx1jI) gU39Hcg.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            int i12 = lx1jI.osx7Pl0E + 1;
            lx1jI.osx7Pl0E = i12;
            if (i12 == 1) {
                lx1jI.dUI84 = kotlinx.coroutines.Lx1jI.zDWsfFRp(lx1jI.eLbhX59K, null, null, lx1jI.new HicDZW(null), 3, null);
            }
            Unit unit = Unit.INSTANCE;
            return Unit.INSTANCE;
        } finally {
            mY3jR.dUI84(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object nyeBEo(Object obj, boolean z10, Continuation continuation) {
        H8UuVVi h8UuVVi;
        Ref.IntRef intRef;
        if (continuation instanceof H8UuVVi) {
            h8UuVVi = (H8UuVVi) continuation;
            int i10 = h8UuVVi.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                h8UuVVi.label = i10 - Integer.MIN_VALUE;
            } else {
                h8UuVVi = new H8UuVVi(continuation);
            }
        } else {
            h8UuVVi = new H8UuVVi(continuation);
        }
        Object obj2 = h8UuVVi.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = h8UuVVi.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            Ref.IntRef intRef2 = new Ref.IntRef();
            ZKBAd zKBAdRtsRj = rtsRj();
            LksRT6 lksRT6 = new LksRT6(intRef2, this, obj, z10, null);
            h8UuVVi.L$0 = intRef2;
            h8UuVVi.label = 1;
            if (zKBAdRtsRj.aXYSYCVY(lksRT6, h8UuVVi) == coroutine_suspended) {
                return coroutine_suspended;
            }
            intRef = intRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) h8UuVVi.L$0;
            ResultKt.throwOnFailure(obj2);
        }
        return Boxing.boxInt(intRef.element);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b9, code lost:
    
        if (r9 == r1) goto L46;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.XR9Xco$MY3jR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.datastore.core.XR9Xco$MY3jR] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.H8UuVVi] */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object oyaOvpOs(androidx.datastore.core.XR9Xco.MY3jR r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.oyaOvpOs(androidx.datastore.core.XR9Xco$MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object rJCQt16(boolean z10, Function1 function1, Continuation continuation) {
        return z10 ? function1.invoke(continuation) : jAM6dcNA().eszJ2B0a(new XbU7b(function1, null), continuation);
    }

    public final ZKBAd rtsRj() {
        return (ZKBAd) this.zPJpxWz.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object sMxPLer(boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.Lx1jI.sMxPLer(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
