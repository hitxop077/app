package com.paytm.android.chat.utils.coroutine;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import p349lb.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final p349lb.MY3jR aXYSYCVY = W7Cnq5.aXYSYCVY(false, 1, null);
    public ZTkvew3 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.ivfTYNl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.utils.coroutine.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1042MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C1042MY3jR(Continuation<? super C1042MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zDWsfFRp(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<QLaNltKD, Continuation<Object>, Object> $block;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super QLaNltKD, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = MY3jR.this.new RFQ3AA8(this.$block, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            ZTkvew3 zTkvew3 = MY3jR.this.eszJ2B0a;
            if (zTkvew3 == null || !zTkvew3.isActive()) {
                ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(qLaNltKD, null, null, this.$block, 3, null);
                MY3jR.this.eszJ2B0a = zTkvew3AXYSYCVY;
                MY3jR mY3jR = MY3jR.this;
                this.label = 2;
                Object objZDWsfFRp = mY3jR.zDWsfFRp(zTkvew3AXYSYCVY, this);
                if (objZDWsfFRp != coroutine_suspended) {
                    return objZDWsfFRp;
                }
            } else {
                MY3jR mY3jR2 = MY3jR.this;
                this.label = 1;
                Object objZDWsfFRp2 = mY3jR2.zDWsfFRp(zTkvew3, this);
                if (objZDWsfFRp2 != coroutine_suspended) {
                    return objZDWsfFRp2;
                }
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(Function2 function2, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        p349lb.MY3jR mY3jR;
        Throwable th2;
        p349lb.MY3jR mY3jR2;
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
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                mY3jR = this.aXYSYCVY;
                aAnYcst.L$0 = function2;
                aAnYcst.L$1 = mY3jR;
                aAnYcst.label = 1;
                if (mY3jR.osx7Pl0E(null, aAnYcst) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR2 = (p349lb.MY3jR) aAnYcst.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mY3jR2.dUI84(null);
                    return obj;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR2.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) aAnYcst.L$1;
            Function2 function3 = (Function2) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR = mY3jR3;
            function2 = function3;
            aAnYcst.L$0 = mY3jR;
            aAnYcst.L$1 = null;
            aAnYcst.label = 2;
            Object objDUI84 = YcaGN.dUI84(function2, aAnYcst);
            if (objDUI84 != coroutine_suspended) {
                p349lb.MY3jR mY3jR4 = mY3jR;
                obj = objDUI84;
                mY3jR2 = mY3jR4;
                mY3jR2.dUI84(null);
                return obj;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            p349lb.MY3jR mY3jR5 = mY3jR;
            th2 = th4;
            mY3jR2 = mY3jR5;
            mY3jR2.dUI84(null);
            throw th2;
        }
    }

    public final Object osx7Pl0E(Function2 function2, Continuation continuation) {
        return YcaGN.dUI84(new RFQ3AA8(function2, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(ZTkvew3 zTkvew3, Continuation continuation) {
        C1042MY3jR c1042MY3jR;
        if (continuation instanceof C1042MY3jR) {
            c1042MY3jR = (C1042MY3jR) continuation;
            int i10 = c1042MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1042MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1042MY3jR = new C1042MY3jR(continuation);
            }
        } else {
            c1042MY3jR = new C1042MY3jR(continuation);
        }
        Object objRjljd6i = c1042MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1042MY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRjljd6i);
            c1042MY3jR.label = 1;
            objRjljd6i = zTkvew3.rjljd6i(c1042MY3jR);
            if (objRjljd6i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRjljd6i);
        }
        this.eszJ2B0a = null;
        return objRjljd6i;
    }
}
