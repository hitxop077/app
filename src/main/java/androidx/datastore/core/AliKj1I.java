package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements AXWzg4r {
    public final p349lb.MY3jR aXYSYCVY;
    public final androidx.datastore.core.AAnYcst eLbhX59K;
    public final String eszJ2B0a;
    public final kotlinx.coroutines.flow.HicDZW zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AliKj1I.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AliKj1I.this.eszJ2B0a(null, this);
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
            return new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AliKj1I(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.eszJ2B0a = filePath;
        this.aXYSYCVY = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
        this.eLbhX59K = new androidx.datastore.core.AAnYcst(0);
        this.zDWsfFRp = kotlinx.coroutines.flow.Lx1jI.egsKh(new RFQ3AA8(null));
    }

    @Override // androidx.datastore.core.AXWzg4r
    public kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
        return this.zDWsfFRp;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.AXWzg4r
    public Object eLbhX59K(Function2 function2, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        p349lb.MY3jR mY3jR;
        Throwable th2;
        boolean z10;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = aAnYcst.Z$0;
            mY3jR = (p349lb.MY3jR) aAnYcst.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (z10) {
                    mY3jR.dUI84(null);
                }
                return obj;
            } catch (Throwable th3) {
                th2 = th3;
                if (z10) {
                    mY3jR.dUI84(null);
                }
                throw th2;
            }
        }
        ResultKt.throwOnFailure(obj);
        p349lb.MY3jR mY3jR2 = this.aXYSYCVY;
        boolean zEszJ2B0a = mY3jR2.eszJ2B0a(null);
        try {
            Boolean boolBoxBoolean = Boxing.boxBoolean(zEszJ2B0a);
            aAnYcst.L$0 = mY3jR2;
            aAnYcst.Z$0 = zEszJ2B0a;
            aAnYcst.label = 1;
            Object objInvoke = function2.invoke(boolBoxBoolean, aAnYcst);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = mY3jR2;
            obj = objInvoke;
            z10 = zEszJ2B0a;
            if (z10) {
                mY3jR.dUI84(null);
            }
            return obj;
        } catch (Throwable th4) {
            mY3jR = mY3jR2;
            th2 = th4;
            z10 = zEszJ2B0a;
            if (z10) {
                mY3jR.dUI84(null);
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.datastore.core.AXWzg4r
    public Object eszJ2B0a(Function1 function1, Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        Throwable th2;
        p349lb.MY3jR mY3jR3;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR2 = this.aXYSYCVY;
                mY3jR.L$0 = function1;
                mY3jR.L$1 = mY3jR2;
                mY3jR.label = 1;
                if (mY3jR2.osx7Pl0E(null, mY3jR) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR3 = (p349lb.MY3jR) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mY3jR3.dUI84(null);
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR3.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) mY3jR.L$1;
            Function1 function2 = (Function1) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR2 = mY3jR4;
            function1 = function2;
            mY3jR.L$0 = mY3jR2;
            mY3jR.L$1 = null;
            mY3jR.label = 2;
            Object objInvoke = function1.invoke(mY3jR);
            if (objInvoke != coroutine_suspended) {
                p349lb.MY3jR mY3jR5 = mY3jR2;
                obj = objInvoke;
                mY3jR3 = mY3jR5;
                mY3jR3.dUI84(null);
                return obj;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            p349lb.MY3jR mY3jR6 = mY3jR2;
            th2 = th4;
            mY3jR3 = mY3jR6;
            mY3jR3.dUI84(null);
            throw th2;
        }
    }

    @Override // androidx.datastore.core.AXWzg4r
    public Object ivfTYNl(Continuation continuation) {
        return Boxing.boxInt(this.eLbhX59K.zDWsfFRp());
    }

    @Override // androidx.datastore.core.AXWzg4r
    public Object zDWsfFRp(Continuation continuation) {
        return Boxing.boxInt(this.eLbhX59K.aXYSYCVY());
    }
}
