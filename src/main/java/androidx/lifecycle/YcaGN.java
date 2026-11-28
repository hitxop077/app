package androidx.lifecycle;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.MNBnd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class YcaGN {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ VI3TfJlk.AAnYcst $state;
        final /* synthetic */ VI3TfJlk $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.YcaGN$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0609MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
            final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
            final /* synthetic */ VI3TfJlk.AAnYcst $state;
            final /* synthetic */ VI3TfJlk $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX INFO: renamed from: androidx.lifecycle.YcaGN$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0610MY3jR implements XR9Xco {
                public final /* synthetic */ p349lb.MY3jR fdmP9GD;
                public final /* synthetic */ kotlinx.coroutines.QLaNltKD gmzPK;
                public final /* synthetic */ VI3TfJlk.MY3jR njNibPNp;
                public final /* synthetic */ Ref.ObjectRef vo5p9AUA;
                public final /* synthetic */ Function2 vskcqLTQ;
                public final /* synthetic */ kotlinx.coroutines.SFMiYa xINpNt2d;
                public final /* synthetic */ VI3TfJlk.MY3jR zYD7SXW6;

                /* JADX INFO: renamed from: androidx.lifecycle.YcaGN$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0611MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
                    final /* synthetic */ p349lb.MY3jR $mutex;
                    Object L$0;
                    Object L$1;
                    int label;

                    /* JADX INFO: renamed from: androidx.lifecycle.YcaGN$MY3jR$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Obfuscated */
                    public static final class C0612MY3jR extends SuspendLambda implements Function2 {
                        final /* synthetic */ Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> $block;
                        private /* synthetic */ Object L$0;
                        int label;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C0612MY3jR(Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0612MY3jR> continuation) {
                            super(2, continuation);
                            this.$block = function2;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0612MY3jR c0612MY3jR = new C0612MY3jR(this.$block, continuation);
                            c0612MY3jR.L$0 = obj;
                            return c0612MY3jR;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i10 = this.label;
                            if (i10 == 0) {
                                ResultKt.throwOnFailure(obj);
                                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                                Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                                this.label = 1;
                                if (function2.invoke(qLaNltKD, this) == coroutine_suspended) {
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
                            return ((C0612MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C0611MY3jR(p349lb.MY3jR mY3jR, Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0611MY3jR> continuation) {
                        super(2, continuation);
                        this.$mutex = mY3jR;
                        this.$block = function2;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0611MY3jR(this.$mutex, this.$block, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        p349lb.MY3jR mY3jR;
                        Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2;
                        p349lb.MY3jR mY3jR2;
                        Throwable th2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        try {
                            if (i10 == 0) {
                                ResultKt.throwOnFailure(obj);
                                mY3jR = this.$mutex;
                                function2 = this.$block;
                                this.L$0 = mY3jR;
                                this.L$1 = function2;
                                this.label = 1;
                                if (mY3jR.osx7Pl0E(null, this) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                mY3jR2 = (p349lb.MY3jR) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    Unit unit = Unit.INSTANCE;
                                    mY3jR2.dUI84(null);
                                    return Unit.INSTANCE;
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    mY3jR2.dUI84(null);
                                    throw th2;
                                }
                            }
                            function2 = (Function2) this.L$1;
                            p349lb.MY3jR mY3jR3 = (p349lb.MY3jR) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            mY3jR = mY3jR3;
                            C0612MY3jR c0612MY3jR = new C0612MY3jR(function2, null);
                            this.L$0 = mY3jR;
                            this.L$1 = null;
                            this.label = 2;
                            if (kotlinx.coroutines.YcaGN.dUI84(c0612MY3jR, this) != coroutine_suspended) {
                                mY3jR2 = mY3jR;
                                Unit unit2 = Unit.INSTANCE;
                                mY3jR2.dUI84(null);
                                return Unit.INSTANCE;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th4) {
                            mY3jR2 = mY3jR;
                            th2 = th4;
                            mY3jR2.dUI84(null);
                            throw th2;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((C0611MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                public C0610MY3jR(VI3TfJlk.MY3jR mY3jR, Ref.ObjectRef objectRef, kotlinx.coroutines.QLaNltKD qLaNltKD, VI3TfJlk.MY3jR mY3jR2, kotlinx.coroutines.SFMiYa sFMiYa, p349lb.MY3jR mY3jR3, Function2 function2) {
                    this.njNibPNp = mY3jR;
                    this.vo5p9AUA = objectRef;
                    this.gmzPK = qLaNltKD;
                    this.zYD7SXW6 = mY3jR2;
                    this.xINpNt2d = sFMiYa;
                    this.fdmP9GD = mY3jR3;
                    this.vskcqLTQ = function2;
                }

                /* JADX WARN: Type inference failed for: r9v5, types: [T, kotlinx.coroutines.IDClkQ0] */
                @Override // androidx.lifecycle.XR9Xco
                public final void onStateChanged(RkdvoZ rkdvoZ, VI3TfJlk.MY3jR event) {
                    Intrinsics.checkNotNullParameter(rkdvoZ, "<unused var>");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == this.njNibPNp) {
                        this.vo5p9AUA.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(this.gmzPK, null, null, new C0611MY3jR(this.fdmP9GD, this.vskcqLTQ, null), 3, null);
                        return;
                    }
                    if (event == this.zYD7SXW6) {
                        IDClkQ0 iDClkQ0 = (IDClkQ0) this.vo5p9AUA.element;
                        if (iDClkQ0 != null) {
                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                        }
                        this.vo5p9AUA.element = null;
                    }
                    if (event == VI3TfJlk.MY3jR.ON_DESTROY) {
                        kotlinx.coroutines.SFMiYa sFMiYa = this.xINpNt2d;
                        Result.Companion companion = Result.INSTANCE;
                        sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0609MY3jR(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, kotlinx.coroutines.QLaNltKD qLaNltKD, Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super C0609MY3jR> continuation) {
                super(2, continuation);
                this.$this_repeatOnLifecycle = vI3TfJlk;
                this.$state = aAnYcst;
                this.$$this$coroutineScope = qLaNltKD;
                this.$block = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0609MY3jR(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00b8  */
            /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
            /* JADX WARN: Code duplicated, block: B:45:? A[SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r4v3, types: [T, androidx.lifecycle.YcaGN$MY3jR$MY3jR$MY3jR, java.lang.Object] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Ref.ObjectRef objectRef;
                Throwable th2;
                Ref.ObjectRef objectRef2;
                IDClkQ0 iDClkQ0;
                XR9Xco xR9Xco;
                IDClkQ0 iDClkQ1;
                XR9Xco xR9Xco2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.L$1;
                    objectRef2 = (Ref.ObjectRef) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        iDClkQ1 = (IDClkQ0) objectRef2.element;
                        if (iDClkQ1 != null) {
                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                        }
                        xR9Xco2 = (XR9Xco) objectRef.element;
                        if (xR9Xco2 != null) {
                            this.$this_repeatOnLifecycle.zDWsfFRp(xR9Xco2);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th2 = th3;
                        iDClkQ0 = (IDClkQ0) objectRef2.element;
                        if (iDClkQ0 != null) {
                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                        }
                        xR9Xco = (XR9Xco) objectRef.element;
                        if (xR9Xco != null) {
                            throw th2;
                        }
                        this.$this_repeatOnLifecycle.zDWsfFRp(xR9Xco);
                        throw th2;
                    }
                }
                ResultKt.throwOnFailure(obj);
                if (this.$this_repeatOnLifecycle.aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
                    return Unit.INSTANCE;
                }
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef = new Ref.ObjectRef();
                try {
                    VI3TfJlk.AAnYcst aAnYcst = this.$state;
                    VI3TfJlk vI3TfJlk = this.$this_repeatOnLifecycle;
                    kotlinx.coroutines.QLaNltKD qLaNltKD = this.$$this$coroutineScope;
                    Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.L$0 = objectRef3;
                    this.L$1 = objectRef;
                    this.L$2 = aAnYcst;
                    this.L$3 = vI3TfJlk;
                    this.L$4 = qLaNltKD;
                    this.L$5 = function2;
                    this.label = 1;
                    kotlinx.coroutines.VI3TfJlk vI3TfJlk2 = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
                    vI3TfJlk2.z3luKc();
                    VI3TfJlk.MY3jR.C0607MY3jR c0607MY3jR = VI3TfJlk.MY3jR.Companion;
                    ?? c0610MY3jR = new C0610MY3jR(c0607MY3jR.zDWsfFRp(aAnYcst), objectRef3, qLaNltKD, c0607MY3jR.eszJ2B0a(aAnYcst), vI3TfJlk2, p349lb.W7Cnq5.aXYSYCVY(false, 1, null), function2);
                    objectRef.element = c0610MY3jR;
                    Intrinsics.checkNotNull(c0610MY3jR, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                    vI3TfJlk.eszJ2B0a((XR9Xco) c0610MY3jR);
                    Object objSMxPLer = vI3TfJlk2.sMxPLer();
                    if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (objSMxPLer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef3;
                    iDClkQ1 = (IDClkQ0) objectRef2.element;
                    if (iDClkQ1 != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
                    }
                    xR9Xco2 = (XR9Xco) objectRef.element;
                    if (xR9Xco2 != null) {
                        this.$this_repeatOnLifecycle.zDWsfFRp(xR9Xco2);
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th4) {
                    th2 = th4;
                    objectRef2 = objectRef3;
                    iDClkQ0 = (IDClkQ0) objectRef2.element;
                    if (iDClkQ0 != null) {
                        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                    }
                    xR9Xco = (XR9Xco) objectRef.element;
                    if (xR9Xco != null) {
                        throw th2;
                    }
                    this.$this_repeatOnLifecycle.zDWsfFRp(xR9Xco);
                    throw th2;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0609MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, Function2<? super kotlinx.coroutines.QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_repeatOnLifecycle = vI3TfJlk;
            this.$state = aAnYcst;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_repeatOnLifecycle, this.$state, this.$block, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
                C0609MY3jR c0609MY3jR = new C0609MY3jR(this.$this_repeatOnLifecycle, this.$state, qLaNltKD, this.$block, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(mNBndCn2fu, c0609MY3jR, this) == coroutine_suspended) {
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

    public static final Object aXYSYCVY(RkdvoZ rkdvoZ, VI3TfJlk.AAnYcst aAnYcst, Function2 function2, Continuation continuation) {
        Object objEszJ2B0a = eszJ2B0a(rkdvoZ.getLifecycle(), aAnYcst, function2, continuation);
        return objEszJ2B0a == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEszJ2B0a : Unit.INSTANCE;
    }

    public static final Object eszJ2B0a(VI3TfJlk vI3TfJlk, VI3TfJlk.AAnYcst aAnYcst, Function2 function2, Continuation continuation) {
        if (aAnYcst == VI3TfJlk.AAnYcst.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (vI3TfJlk.aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
            return Unit.INSTANCE;
        }
        Object objDUI84 = kotlinx.coroutines.YcaGN.dUI84(new MY3jR(vI3TfJlk, aAnYcst, function2, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
