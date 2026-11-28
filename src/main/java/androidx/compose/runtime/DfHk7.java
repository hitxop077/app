package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import n6gcj6.sMYe.vCeOCsg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class DfHk7 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<IGmZk, Continuation<? super Unit>, Object> $producer;
        final /* synthetic */ FjjWA4N $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super IGmZk, ? super Continuation<? super Unit>, ? extends Object> function2, FjjWA4N fjjWA4N, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$producer = function2;
            this.$result = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$producer, this.$result, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function2<IGmZk, Continuation<? super Unit>, Object> function2 = this.$producer;
                FtzTzIH2 ftzTzIH2 = new FtzTzIH2(this.$result, qLaNltKD.getCoroutineContext());
                this.label = 1;
                if (function2.invoke(ftzTzIH2, this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<IGmZk, Continuation<? super Unit>, Object> $producer;
        final /* synthetic */ FjjWA4N $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function2<? super IGmZk, ? super Continuation<? super Unit>, ? extends Object> function2, FjjWA4N fjjWA4N, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$producer = function2;
            this.$result = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$producer, this.$result, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function2<IGmZk, Continuation<? super Unit>, Object> function2 = this.$producer;
                FtzTzIH2 ftzTzIH2 = new FtzTzIH2(this.$result, qLaNltKD.getCoroutineContext());
                this.label = 1;
                if (function2.invoke(ftzTzIH2, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<IGmZk, Continuation<? super Unit>, Object> $producer;
        final /* synthetic */ FjjWA4N $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super IGmZk, ? super Continuation<? super Unit>, ? extends Object> function2, FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$producer = function2;
            this.$result = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$producer, this.$result, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException(vCeOCsg.LnpfL);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function2<IGmZk, Continuation<? super Unit>, Object> function2 = this.$producer;
                FtzTzIH2 ftzTzIH2 = new FtzTzIH2(this.$result, qLaNltKD.getCoroutineContext());
                this.label = 1;
                if (function2.invoke(ftzTzIH2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<IGmZk, Continuation<? super Unit>, Object> $producer;
        final /* synthetic */ FjjWA4N $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Function2<? super IGmZk, ? super Continuation<? super Unit>, ? extends Object> function2, FjjWA4N fjjWA4N, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$producer = function2;
            this.$result = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$producer, this.$result, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function2<IGmZk, Continuation<? super Unit>, Object> function2 = this.$producer;
                FtzTzIH2 ftzTzIH2 = new FtzTzIH2(this.$result, qLaNltKD.getCoroutineContext());
                this.label = 1;
                if (function2.invoke(ftzTzIH2, this) == coroutine_suspended) {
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<IGmZk, Continuation<? super Unit>, Object> $producer;
        final /* synthetic */ FjjWA4N $result;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super IGmZk, ? super Continuation<? super Unit>, ? extends Object> function2, FjjWA4N fjjWA4N, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$producer = function2;
            this.$result = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$producer, this.$result, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Function2<IGmZk, Continuation<? super Unit>, Object> function2 = this.$producer;
                FtzTzIH2 ftzTzIH2 = new FtzTzIH2(this.$result, qLaNltKD.getCoroutineContext());
                this.label = 1;
                if (function2.invoke(ftzTzIH2, this) == coroutine_suspended) {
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

    public static final QwG7ExJ aXYSYCVY(Object obj, Object obj2, Object obj3, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1703169085, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:146)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        boolean zANB31q = sFMiYa.aNB31q(function2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new RFQ3AA8(function2, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.osx7Pl0E(obj2, obj3, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 126);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }

    public static final QwG7ExJ eLbhX59K(Object obj, Object obj2, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1928268701, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:112)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        boolean zANB31q = sFMiYa.aNB31q(function2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new AAnYcst(function2, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.dUI84(obj2, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 14);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }

    public static final QwG7ExJ eszJ2B0a(Object obj, Object obj2, Object obj3, Object obj4, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1807205155, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:181)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        boolean zANB31q = sFMiYa.aNB31q(function2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new LNd998w(function2, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.ivfTYNl(obj2, obj3, obj4, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 1022);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }

    public static final QwG7ExJ ivfTYNl(Object obj, Object[] objArr, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(490154582, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:214)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zANB31q = sFMiYa.aNB31q(function2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new N1vNRFSd(function2, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.oZ7qYn(objArrCopyOf, (Function2) objSgXstV2, sFMiYa, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }

    public static final QwG7ExJ zDWsfFRp(Object obj, Function2 function2, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(10454275, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:79)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        Unit unit = Unit.INSTANCE;
        boolean zANB31q = sFMiYa.aNB31q(function2);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(function2, fjjWA4N, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYa, 6);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return fjjWA4N;
    }
}
