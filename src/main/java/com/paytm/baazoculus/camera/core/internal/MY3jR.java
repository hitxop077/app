package com.paytm.baazoculus.camera.core.internal;

import androidx.camera.view.Lx1jI;
import androidx.camera.view.SFMiYa;
import androidx.lifecycle.Bv3FS;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.JQAVH;
import nuw20tz.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public static final C1165MY3jR oZ7qYn = new C1165MY3jR(null);
    public final ItX6BnZf aXYSYCVY;
    public final CWlPQz9u dUI84;
    public IDClkQ0 eLbhX59K;
    public final com.paytm.baazoculus.camera.core.internal.RFQ3AA8 eszJ2B0a;
    public final ItX6BnZf ivfTYNl;
    public final CWlPQz9u osx7Pl0E;
    public SFMiYa zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[K4.MY3jR.values().length];
            try {
                iArr[K4.MY3jR.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[K4.MY3jR.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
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
            return MY3jR.this.oZ7qYn(this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.baazoculus.camera.core.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1165MY3jR {
        public /* synthetic */ C1165MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1165MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function3 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.ivfTYNl.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return MY3jR.this.new N1vNRFSd(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $lifecycleOwner;
        final /* synthetic */ Function2<SFMiYa, Continuation<? super Unit>, Object> $onBind;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(RkdvoZ rkdvoZ, Function2<? super SFMiYa, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$lifecycleOwner = rkdvoZ;
            this.$onBind = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(this.$lifecycleOwner, this.$onBind, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0071  */
        /* JADX WARN: Code duplicated, block: B:29:0x0072 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:10:0x001c, B:32:0x007b, B:33:0x0080, B:13:0x0022, B:29:0x0072, B:16:0x002a, B:26:0x005d, B:17:0x002e, B:23:0x0040, B:20:0x0035), top: B:40:0x000a }] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0078, code lost:
        
            if (kotlinx.coroutines.VX4rr.eszJ2B0a(r6) == r0) goto L31;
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
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L32
                if (r1 == r5) goto L2e
                if (r1 == r4) goto L26
                if (r1 == r3) goto L22
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L20
                goto L7b
            L20:
                r7 = move-exception
                goto L81
            L22:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L20
                goto L72
            L26:
                java.lang.Object r1 = r6.L$0
                androidx.camera.view.SFMiYa r1 = (androidx.camera.view.SFMiYa) r1
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L20
                goto L5d
            L2e:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L20
                goto L40
            L32:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.baazoculus.camera.core.internal.MY3jR r7 = com.paytm.baazoculus.camera.core.internal.MY3jR.this     // Catch: java.lang.Throwable -> L20
                r6.label = r5     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = com.paytm.baazoculus.camera.core.internal.MY3jR.eszJ2B0a(r7, r6)     // Catch: java.lang.Throwable -> L20
                if (r7 != r0) goto L40
                goto L7a
            L40:
                com.paytm.baazoculus.camera.core.internal.MY3jR r1 = com.paytm.baazoculus.camera.core.internal.MY3jR.this     // Catch: java.lang.Throwable -> L20
                r5 = r7
                androidx.camera.view.SFMiYa r5 = (androidx.camera.view.SFMiYa) r5     // Catch: java.lang.Throwable -> L20
                com.paytm.baazoculus.camera.core.internal.MY3jR.osx7Pl0E(r1, r5)     // Catch: java.lang.Throwable -> L20
                r1 = r7
                androidx.camera.view.SFMiYa r1 = (androidx.camera.view.SFMiYa) r1     // Catch: java.lang.Throwable -> L20
                androidx.lifecycle.RkdvoZ r7 = r6.$lifecycleOwner     // Catch: java.lang.Throwable -> L20
                r1.pGHyP(r7)     // Catch: java.lang.Throwable -> L20
                kotlin.jvm.functions.Function2<androidx.camera.view.SFMiYa, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$onBind     // Catch: java.lang.Throwable -> L20
                r6.L$0 = r1     // Catch: java.lang.Throwable -> L20
                r6.label = r4     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = r7.invoke(r1, r6)     // Catch: java.lang.Throwable -> L20
                if (r7 != r0) goto L5d
                goto L7a
            L5d:
                com.paytm.baazoculus.camera.core.internal.MY3jR r7 = com.paytm.baazoculus.camera.core.internal.MY3jR.this     // Catch: java.lang.Throwable -> L20
                L4.MY3jR$RFQ3AA8 r4 = L4.MY3jR.RFQ3AA8.eszJ2B0a     // Catch: java.lang.Throwable -> L20
                com.paytm.baazoculus.camera.core.internal.MY3jR.ivfTYNl(r7, r4)     // Catch: java.lang.Throwable -> L20
                com.paytm.baazoculus.camera.core.internal.MY3jR r7 = com.paytm.baazoculus.camera.core.internal.MY3jR.this     // Catch: java.lang.Throwable -> L20
                r4 = 0
                r6.L$0 = r4     // Catch: java.lang.Throwable -> L20
                r6.label = r3     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = com.paytm.baazoculus.camera.core.internal.MY3jR.zDWsfFRp(r7, r1, r6)     // Catch: java.lang.Throwable -> L20
                if (r7 != r0) goto L72
                goto L7a
            L72:
                r6.label = r2     // Catch: java.lang.Throwable -> L20
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.eszJ2B0a(r6)     // Catch: java.lang.Throwable -> L20
                if (r7 != r0) goto L7b
            L7a:
                return r0
            L7b:
                kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L20
                r7.<init>()     // Catch: java.lang.Throwable -> L20
                throw r7     // Catch: java.lang.Throwable -> L20
            L81:
                boolean r0 = r7 instanceof java.util.concurrent.CancellationException
                if (r0 == 0) goto L88
                L4.MY3jR$LNd998w r7 = L4.MY3jR.LNd998w.eszJ2B0a
                goto L8e
            L88:
                L4.MY3jR$MY3jR r0 = new L4.MY3jR$MY3jR
                r0.<init>(r7)
                r7 = r0
            L8e:
                com.paytm.baazoculus.camera.core.internal.MY3jR r0 = com.paytm.baazoculus.camera.core.internal.MY3jR.this
                com.paytm.baazoculus.camera.core.internal.MY3jR.ivfTYNl(r0, r7)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.baazoculus.camera.core.internal.MY3jR.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Lx1jI $controller;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.paytm.baazoculus.camera.core.internal.MY3jR$W7Cnq5$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1166MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Lx1jI $controller;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1166MY3jR(MY3jR mY3jR, Lx1jI lx1jI, Continuation<? super C1166MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
                this.$controller = lx1jI;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1166MY3jR(this.this$0, this.$controller, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = this.this$0;
                    Lx1jI lx1jI = this.$controller;
                    this.label = 1;
                    if (mY3jR.zPJpxWz(lx1jI, this) == coroutine_suspended) {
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
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1166MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Lx1jI lx1jI, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$controller = lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = MY3jR.this.new W7Cnq5(this.$controller, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return kotlinx.coroutines.Lx1jI.zDWsfFRp((QLaNltKD) this.L$0, null, null, new C1166MY3jR(MY3jR.this, this.$controller, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super IDClkQ0> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements JQAVH {
        public XbU7b() {
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0011  */
        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Integer num, Continuation continuation) {
            boolean z10;
            ItX6BnZf itX6BnZf = MY3jR.this.ivfTYNl;
            if (num != null) {
                z10 = num.intValue() == 1;
            }
            itX6BnZf.setValue(Boxing.boxBoolean(z10));
            return Unit.INSTANCE;
        }
    }

    public MY3jR(com.paytm.baazoculus.camera.core.internal.RFQ3AA8 lifecycleCameraControllerProvider) {
        Intrinsics.checkNotNullParameter(lifecycleCameraControllerProvider, "lifecycleCameraControllerProvider");
        this.eszJ2B0a = lifecycleCameraControllerProvider;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(L4.MY3jR.LNd998w.eszJ2B0a);
        this.aXYSYCVY = itX6BnZfEszJ2B0a;
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this.ivfTYNl = itX6BnZfEszJ2B0a2;
        this.osx7Pl0E = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this.dUI84 = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
    }

    public final void dUI84(RkdvoZ lifecycleOwner, Function2 onBind) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        IDClkQ0 iDClkQ0 = this.eLbhX59K;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        q1ORKN(L4.MY3jR.AAnYcst.eszJ2B0a);
        this.eLbhX59K = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(lifecycleOwner), null, null, new RFQ3AA8(lifecycleOwner, onBind, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oZ7qYn(Continuation continuation) {
        LNd998w lNd998w;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SFMiYa sFMiYa = (SFMiYa) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            return sFMiYa;
        }
        ResultKt.throwOnFailure(obj);
        SFMiYa sFMiYa2 = this.eszJ2B0a.get();
        kh5243.N1vNRFSd initializationFuture = sFMiYa2.oyaOvpOs();
        Intrinsics.checkNotNullExpressionValue(initializationFuture, "initializationFuture");
        lNd998w.L$0 = sFMiYa2;
        lNd998w.label = 1;
        return p226hb.MY3jR.aXYSYCVY(initializationFuture, lNd998w) == coroutine_suspended ? coroutine_suspended : sFMiYa2;
    }

    public final void q1ORKN(L4.MY3jR mY3jR) {
        Object value;
        ItX6BnZf itX6BnZf = this.aXYSYCVY;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, mY3jR));
    }

    public final Object qLLw0g(Lx1jI lx1jI, Continuation continuation) {
        return YcaGN.dUI84(new W7Cnq5(lx1jI, null), continuation);
    }

    public K4.MY3jR rjljd6i() {
        JmXmcSi jmXmcSiRJCQt16;
        Integer numZDWsfFRp;
        SFMiYa sFMiYa = this.zDWsfFRp;
        if (sFMiYa == null || (jmXmcSiRJCQt16 = sFMiYa.rJCQt16()) == null || (numZDWsfFRp = jmXmcSiRJCQt16.zDWsfFRp()) == null) {
            return null;
        }
        int iIntValue = numZDWsfFRp.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? K4.MY3jR.BACK : K4.MY3jR.BACK;
        }
        return K4.MY3jR.FRONT;
    }

    public void uTIfLNK0(K4.MY3jR facing) {
        JmXmcSi jmXmcSi;
        Intrinsics.checkNotNullParameter(facing, "facing");
        SFMiYa sFMiYa = this.zDWsfFRp;
        if (sFMiYa == null) {
            return;
        }
        int i10 = AAnYcst.eszJ2B0a[facing.ordinal()];
        if (i10 == 1) {
            jmXmcSi = JmXmcSi.eLbhX59K;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            jmXmcSi = JmXmcSi.zDWsfFRp;
        }
        sFMiYa.sgXstV(jmXmcSi);
    }

    public void uYRSwDm(K4.AAnYcst aAnYcst) {
        SFMiYa sFMiYa = this.zDWsfFRp;
        if (sFMiYa == null) {
            return;
        }
        if (aAnYcst != null) {
            throw new NoWhenBranchMatchedException();
        }
        sFMiYa.gOqrBax(null);
    }

    public final Object zPJpxWz(Lx1jI lx1jI, Continuation continuation) {
        ZKBAd zKBAdSMxPLer = lx1jI.sMxPLer();
        Intrinsics.checkNotNullExpressionValue(zKBAdSMxPLer, "controller.torchState");
        Object objCollect = kotlinx.coroutines.flow.Lx1jI.m7KrVcu(Bv3FS.eszJ2B0a(zKBAdSMxPLer), new N1vNRFSd(null)).collect(new XbU7b(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
