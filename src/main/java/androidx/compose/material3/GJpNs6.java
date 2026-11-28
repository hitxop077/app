package androidx.compose.material3;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GJpNs6 implements HTDmd {
    public final androidx.compose.foundation.VX4rr aXYSYCVY;
    public final androidx.compose.animation.core.Kuh1mAB7 eLbhX59K;
    public final boolean eszJ2B0a;
    public kotlinx.coroutines.SFMiYa zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GJpNs6.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                GJpNs6 gJpNs6 = GJpNs6.this;
                this.L$0 = gJpNs6;
                this.label = 1;
                kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
                vI3TfJlk.z3luKc();
                gJpNs6.eszJ2B0a().oZ7qYn(Boxing.boxBoolean(true));
                gJpNs6.zDWsfFRp = vI3TfJlk;
                Object objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (objSMxPLer == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $cancellableShow;
        final /* synthetic */ androidx.compose.foundation.ZQB7k $mutatePriority;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.GJpNs6$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0467MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Function1<Continuation<? super Unit>, Object> $cancellableShow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0467MY3jR(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super C0467MY3jR> continuation) {
                super(2, continuation);
                this.$cancellableShow = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0467MY3jR(this.$cancellableShow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super Unit>, Object> function1 = this.$cancellableShow;
                    this.label = 1;
                    if (function1.invoke(this) == coroutine_suspended) {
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
                return ((C0467MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(Function1<? super Continuation<? super Unit>, ? extends Object> function1, androidx.compose.foundation.ZQB7k zQB7k, Continuation<? super MY3jR> continuation) {
            super(1, continuation);
            this.$cancellableShow = function1;
            this.$mutatePriority = zQB7k;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return GJpNs6.this.new MY3jR(this.$cancellableShow, this.$mutatePriority, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
        
            if (kotlinx.coroutines.PxxW8Q1.eLbhX59K(net.one97.storefront.utils.SFConstants.SF_INFO_BAR_SWITCHING_DELAY, r5, r4) == r0) goto L20;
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
                if (r1 == 0) goto L1c
                if (r1 == r3) goto Le
                if (r1 != r2) goto L14
            Le:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L12
                goto L45
            L12:
                r5 = move-exception
                goto L53
            L14:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1c:
                kotlin.ResultKt.throwOnFailure(r5)
                androidx.compose.material3.GJpNs6 r5 = androidx.compose.material3.GJpNs6.this     // Catch: java.lang.Throwable -> L12
                boolean r5 = r5.osx7Pl0E()     // Catch: java.lang.Throwable -> L12
                if (r5 == 0) goto L32
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r5 = r4.$cancellableShow     // Catch: java.lang.Throwable -> L12
                r4.label = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r5 = r5.invoke(r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
                goto L44
            L32:
                androidx.compose.material3.GJpNs6$MY3jR$MY3jR r5 = new androidx.compose.material3.GJpNs6$MY3jR$MY3jR     // Catch: java.lang.Throwable -> L12
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$cancellableShow     // Catch: java.lang.Throwable -> L12
                r3 = 0
                r5.<init>(r1, r3)     // Catch: java.lang.Throwable -> L12
                r4.label = r2     // Catch: java.lang.Throwable -> L12
                r1 = 1500(0x5dc, double:7.41E-321)
                java.lang.Object r5 = kotlinx.coroutines.PxxW8Q1.eLbhX59K(r1, r5, r4)     // Catch: java.lang.Throwable -> L12
                if (r5 != r0) goto L45
            L44:
                return r0
            L45:
                androidx.compose.foundation.ZQB7k r5 = r4.$mutatePriority
                androidx.compose.foundation.ZQB7k r0 = androidx.compose.foundation.ZQB7k.PreventUserInput
                if (r5 == r0) goto L50
                androidx.compose.material3.GJpNs6 r5 = androidx.compose.material3.GJpNs6.this
                r5.dismiss()
            L50:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            L53:
                androidx.compose.foundation.ZQB7k r0 = r4.$mutatePriority
                androidx.compose.foundation.ZQB7k r1 = androidx.compose.foundation.ZQB7k.PreventUserInput
                if (r0 == r1) goto L5e
                androidx.compose.material3.GJpNs6 r0 = androidx.compose.material3.GJpNs6.this
                r0.dismiss()
            L5e:
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.GJpNs6.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public GJpNs6(boolean z10, boolean z11, androidx.compose.foundation.VX4rr vX4rr) {
        this.eszJ2B0a = z11;
        this.aXYSYCVY = vX4rr;
        this.eLbhX59K = new androidx.compose.animation.core.Kuh1mAB7(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.material3.HTDmd
    public void aXYSYCVY() {
        kotlinx.coroutines.SFMiYa sFMiYa = this.zDWsfFRp;
        if (sFMiYa != null) {
            kotlinx.coroutines.SFMiYa.MY3jR.eszJ2B0a(sFMiYa, null, 1, null);
        }
    }

    @Override // androidx.compose.material3.HTDmd
    public void dismiss() {
        eszJ2B0a().oZ7qYn(Boolean.FALSE);
    }

    @Override // androidx.compose.material3.HTDmd
    public Object eLbhX59K(androidx.compose.foundation.ZQB7k zQB7k, Continuation continuation) {
        Object objZDWsfFRp = this.aXYSYCVY.zDWsfFRp(zQB7k, new MY3jR(new AAnYcst(null), zQB7k, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    @Override // androidx.compose.material3.HTDmd
    public androidx.compose.animation.core.Kuh1mAB7 eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.material3.HTDmd
    public boolean isVisible() {
        return ((Boolean) eszJ2B0a().eszJ2B0a()).booleanValue() || ((Boolean) eszJ2B0a().aXYSYCVY()).booleanValue();
    }

    public boolean osx7Pl0E() {
        return this.eszJ2B0a;
    }
}
