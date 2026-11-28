package androidx.room;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 extends androidx.lifecycle.ZKBAd {
    public final SFMiYa aXYSYCVY;
    public final AtomicBoolean dUI84;
    public final boolean eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final AtomicBoolean ivfTYNl;
    public final CoroutineContext oZ7qYn;
    public final AtomicBoolean osx7Pl0E;
    public final NUIvmoc.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends NUIvmoc.AAnYcst {
        public final /* synthetic */ Kuh1mAB7 aXYSYCVY;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String[] strArr, Kuh1mAB7 kuh1mAB7) {
            super(strArr);
            this.aXYSYCVY = kuh1mAB7;
        }

        public static final void ivfTYNl(Kuh1mAB7 kuh1mAB7) {
            kuh1mAB7.oZ7qYn();
        }

        @Override // androidx.room.NUIvmoc.AAnYcst
        public void eLbhX59K(Set tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            tggxc6x.MY3jR mY3jROsx7Pl0E = tggxc6x.MY3jR.osx7Pl0E();
            final Kuh1mAB7 kuh1mAB7 = this.aXYSYCVY;
            mY3jROsx7Pl0E.aXYSYCVY(new Runnable() { // from class: androidx.room.ECK8f
                @Override // java.lang.Runnable
                public final void run() {
                    Kuh1mAB7.AAnYcst.ivfTYNl(kuh1mAB7);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Kuh1mAB7.this.rjljd6i(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kuh1mAB7.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
                this.label = 1;
                if (kuh1mAB7.rjljd6i(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Kuh1mAB7.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Kuh1mAB7 kuh1mAB7 = Kuh1mAB7.this;
                this.label = 1;
                if (kuh1mAB7.rjljd6i(this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ Kuh1mAB7(Qq2TyU2J qq2TyU2J, SFMiYa sFMiYa, boolean z10, String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(qq2TyU2J, sFMiYa, z10, strArr);
    }

    public final boolean dUI84() {
        return this.eLbhX59K;
    }

    public abstract Object ivfTYNl(Continuation continuation);

    public final void oZ7qYn() {
        boolean zHasActiveObservers = hasActiveObservers();
        if (this.ivfTYNl.compareAndSet(false, true) && zHasActiveObservers) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a.getCoroutineScope(), this.oZ7qYn, null, new MY3jR(null), 2, null);
        }
    }

    @Override // androidx.lifecycle.ZKBAd
    public void onActive() {
        super.onActive();
        this.aXYSYCVY.eLbhX59K(this);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eszJ2B0a.getCoroutineScope(), this.oZ7qYn, null, new RFQ3AA8(null), 2, null);
    }

    @Override // androidx.lifecycle.ZKBAd
    public void onInactive() {
        super.onInactive();
        this.aXYSYCVY.zDWsfFRp(this);
    }

    public final Qq2TyU2J osx7Pl0E() {
        return this.eszJ2B0a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069 A[Catch: all -> 0x0033, Exception -> 0x0035, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0035, blocks: (B:12:0x002c, B:29:0x0069), top: B:49:0x002c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0076 A[LOOP:0: B:27:0x0061->B:32:0x0076, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:12:0x002c, B:27:0x0061, B:29:0x0069, B:36:0x0083, B:33:0x0079, B:34:0x0080), top: B:48:0x0022, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x005e -> B:27:0x0061). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0092 -> B:41:0x0094). Please report as a decompilation issue!!! */
    public final Object rjljd6i(Continuation continuation) {
        LNd998w lNd998w;
        Kuh1mAB7 kuh1mAB7;
        Kuh1mAB7 kuh1mAB8;
        int i10;
        Object obj;
        Object objIvfTYNl;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i11 = lNd998w.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i11 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj2 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = lNd998w.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(obj2);
                if (this.dUI84.compareAndSet(false, true)) {
                    this.eszJ2B0a.getInvalidationTracker().qLLw0g(this.zDWsfFRp);
                }
                kuh1mAB8 = this;
                if (kuh1mAB8.osx7Pl0E.compareAndSet(false, true)) {
                    obj = null;
                    kuh1mAB7 = kuh1mAB8;
                    i10 = 0;
                    while (kuh1mAB7.ivfTYNl.compareAndSet(true, false)) {
                        lNd998w.L$0 = kuh1mAB7;
                        lNd998w.I$0 = 1;
                        lNd998w.label = 1;
                        objIvfTYNl = kuh1mAB7.ivfTYNl(lNd998w);
                        if (objIvfTYNl == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objIvfTYNl;
                        i10 = 1;
                    }
                    if (i10 != 0) {
                        kuh1mAB7.postValue(obj);
                    }
                    kuh1mAB7.osx7Pl0E.set(false);
                } else {
                    kuh1mAB7 = kuh1mAB8;
                    i10 = 0;
                }
                if (i10 != 0) {
                }
                return Unit.INSTANCE;
            }
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = lNd998w.I$0;
            kuh1mAB7 = (Kuh1mAB7) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
                i10 = i13;
                while (kuh1mAB7.ivfTYNl.compareAndSet(true, false)) {
                    lNd998w.L$0 = kuh1mAB7;
                    lNd998w.I$0 = 1;
                    lNd998w.label = 1;
                    objIvfTYNl = kuh1mAB7.ivfTYNl(lNd998w);
                    if (objIvfTYNl == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objIvfTYNl;
                    i10 = 1;
                }
                if (i10 != 0) {
                    kuh1mAB7.postValue(obj);
                }
                kuh1mAB7.osx7Pl0E.set(false);
                if (i10 != 0 || !kuh1mAB7.ivfTYNl.get()) {
                    return Unit.INSTANCE;
                }
                kuh1mAB8 = kuh1mAB7;
                if (kuh1mAB8.osx7Pl0E.compareAndSet(false, true)) {
                    obj = null;
                    kuh1mAB7 = kuh1mAB8;
                    i10 = 0;
                    while (kuh1mAB7.ivfTYNl.compareAndSet(true, false)) {
                        lNd998w.L$0 = kuh1mAB7;
                        lNd998w.I$0 = 1;
                        lNd998w.label = 1;
                        objIvfTYNl = kuh1mAB7.ivfTYNl(lNd998w);
                        if (objIvfTYNl == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj = objIvfTYNl;
                        i10 = 1;
                    }
                    if (i10 != 0) {
                        kuh1mAB7.postValue(obj);
                    }
                    kuh1mAB7.osx7Pl0E.set(false);
                } else {
                    kuh1mAB7 = kuh1mAB8;
                    i10 = 0;
                }
                if (i10 != 0) {
                }
                return Unit.INSTANCE;
            } catch (Exception e10) {
                throw new RuntimeException("Exception while computing database live data.", e10);
            }
        } catch (Throwable th2) {
            kuh1mAB7.osx7Pl0E.set(false);
            throw th2;
        }
    }

    public Kuh1mAB7(Qq2TyU2J qq2TyU2J, SFMiYa sFMiYa, boolean z10, String[] strArr) {
        this.eszJ2B0a = qq2TyU2J;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = z10;
        this.zDWsfFRp = new AAnYcst(strArr, this);
        this.ivfTYNl = new AtomicBoolean(true);
        this.osx7Pl0E = new AtomicBoolean(false);
        this.dUI84 = new AtomicBoolean(false);
        this.oZ7qYn = qq2TyU2J.inCompatibilityMode$room_runtime_release() ? z10 ? qq2TyU2J.getTransactionContext$room_runtime_release() : qq2TyU2J.getQueryContext() : EmptyCoroutineContext.INSTANCE;
    }
}
