package org.jetbrains.compose.resources;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.QwG7ExJ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<U080F, Continuation<Object>, Object> $block;
        final /* synthetic */ U080F $environment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super U080F, ? super Continuation<Object>, ? extends Object> function2, U080F u080f, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$environment = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$block, this.$environment, continuation);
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
            Function2<U080F, Continuation<Object>, Object> function2 = this.$block;
            U080F u080f = this.$environment;
            this.label = 1;
            Object objInvoke = function2.invoke(u080f, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<U080F, Continuation<Object>, Object> $block;
        final /* synthetic */ U080F $environment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function2<? super U080F, ? super Continuation<Object>, ? extends Object> function2, U080F u080f, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$environment = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$block, this.$environment, continuation);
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
            Function2<U080F, Continuation<Object>, Object> function2 = this.$block;
            U080F u080f = this.$environment;
            this.label = 1;
            Object objInvoke = function2.invoke(u080f, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final QwG7ExJ aXYSYCVY(Object key1, Function0 getDefault, Function2 block, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(key1, "key1");
        Intrinsics.checkNotNullParameter(getDefault, "getDefault");
        Intrinsics.checkNotNullParameter(block, "block");
        sFMiYa.rJCQt16(-2043354779);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2043354779, i10, -1, "org.jetbrains.compose.resources.rememberResourceState (ResourceState.blocking.kt:10)");
        }
        U080F u080fEszJ2B0a = ((RFQ3AA8) sFMiYa.gA0EO(VI3TfJlk.ivfTYNl())).eszJ2B0a(sFMiYa, 0);
        sFMiYa.rJCQt16(406036355);
        boolean zMTWLV = sFMiYa.mTWLV(key1) | sFMiYa.mTWLV(u080fEszJ2B0a);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(kotlinx.coroutines.JQAVH.aXYSYCVY(null, new MY3jR(block, u080fEszJ2B0a, null), 1, null), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fjjWA4N;
    }

    public static final QwG7ExJ eszJ2B0a(Object key1, Object key2, Object key3, Function0 getDefault, Function2 block, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(key1, "key1");
        Intrinsics.checkNotNullParameter(key2, "key2");
        Intrinsics.checkNotNullParameter(key3, "key3");
        Intrinsics.checkNotNullParameter(getDefault, "getDefault");
        Intrinsics.checkNotNullParameter(block, "block");
        sFMiYa.rJCQt16(-1116698203);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1116698203, i10, -1, "org.jetbrains.compose.resources.rememberResourceState (ResourceState.blocking.kt:41)");
        }
        U080F u080fEszJ2B0a = ((RFQ3AA8) sFMiYa.gA0EO(VI3TfJlk.ivfTYNl())).eszJ2B0a(sFMiYa, 0);
        sFMiYa.rJCQt16(406061423);
        boolean zMTWLV = sFMiYa.mTWLV(key1) | sFMiYa.mTWLV(key2) | sFMiYa.mTWLV(key3) | sFMiYa.mTWLV(u080fEszJ2B0a);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(kotlinx.coroutines.JQAVH.aXYSYCVY(null, new AAnYcst(block, u080fEszJ2B0a, null), 1, null), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fjjWA4N;
    }
}
