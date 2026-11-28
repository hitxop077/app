package org.jetbrains.compose.resources;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CWlPQz9u;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst {
    public final p349lb.MY3jR eszJ2B0a = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public final Map aXYSYCVY = new LinkedHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Object $key;
        final /* synthetic */ Function1<Continuation<Object>, Object> $load;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: org.jetbrains.compose.resources.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2149MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<Continuation<Object>, Object> $load;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C2149MY3jR(Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super C2149MY3jR> continuation) {
                super(2, continuation);
                this.$load = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2149MY3jR(this.$load, continuation);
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
                Function1<Continuation<Object>, Object> function1 = this.$load;
                this.label = 1;
                Object objInvoke = function1.invoke(this);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
                return ((C2149MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Object obj, Function1<? super Continuation<Object>, ? extends Object> function1, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$key = obj;
            this.$load = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = AAnYcst.this.new MY3jR(this.$key, this.$load, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            p349lb.MY3jR mY3jR;
            AAnYcst aAnYcst;
            Function1<Continuation<Object>, Object> function1;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (QLaNltKD) this.L$0;
                    mY3jR = AAnYcst.this.eszJ2B0a;
                    aAnYcst = AAnYcst.this;
                    Object obj3 = this.$key;
                    function1 = this.$load;
                    this.L$0 = qLaNltKD;
                    this.L$1 = mY3jR;
                    this.L$2 = aAnYcst;
                    this.L$3 = obj3;
                    this.L$4 = function1;
                    this.label = 1;
                    if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                        obj2 = obj3;
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                function1 = (Function1) this.L$4;
                obj2 = this.L$3;
                aAnYcst = (AAnYcst) this.L$2;
                mY3jR = (p349lb.MY3jR) this.L$1;
                qLaNltKD = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                ZTkvew3 zTkvew3AXYSYCVY = (ZTkvew3) aAnYcst.aXYSYCVY.get(obj2);
                if (zTkvew3AXYSYCVY == null || zTkvew3AXYSYCVY.isCancelled()) {
                    zTkvew3AXYSYCVY = kotlinx.coroutines.Lx1jI.aXYSYCVY(qLaNltKD, null, CWlPQz9u.LAZY, new C2149MY3jR(function1, null), 1, null);
                    aAnYcst.aXYSYCVY.put(obj2, zTkvew3AXYSYCVY);
                }
                mY3jR.dUI84(null);
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.L$4 = null;
                this.label = 2;
                Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
                return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
            } catch (Throwable th2) {
                mY3jR.dUI84(null);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<Object> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Object eLbhX59K(Object obj, Function1 function1, Continuation continuation) {
        return YcaGN.dUI84(new MY3jR(obj, function1, null), continuation);
    }
}
