package com.paytm.scannerx.camera;

import android.content.Context;
import android.util.Size;
import androidx.camera.view.SFMiYa;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.TPlO3;
import androidx.lifecycle.ZKBAd;
import kh5243.N1vNRFSd;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import nuw20tz.AXWzg4r;
import nuw20tz.HUwff;
import nuw20tz.Jg4Z0Io9;
import nuw20tz.RNKsLmd;
import nuw20tz.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final P6.MY3jR rjljd6i;
    public final com.paytm.scannerx.camera.LNd998w aXYSYCVY;
    public final M6.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final CWlPQz9u ivfTYNl;
    public IDClkQ0 osx7Pl0E;
    public final ItX6BnZf zDWsfFRp;
    public static final /* synthetic */ KProperty[] oZ7qYn = {Reflection.property1(new PropertyReference1Impl(RFQ3AA8.class, "cameraController", "getCameraController()Landroidx/camera/view/LifecycleCameraController;", 0))};
    public static final MY3jR dUI84 = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $lifecycleOwner;
        final /* synthetic */ Function2<SFMiYa, Continuation<? super Unit>, Object> $onBind;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(RkdvoZ rkdvoZ, Function2<? super SFMiYa, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$lifecycleOwner = rkdvoZ;
            this.$onBind = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new AAnYcst(this.$lifecycleOwner, this.$onBind, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x008a  */
        /* JADX WARN: Code duplicated, block: B:27:0x008b A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:30:0x0094, B:31:0x0099, B:13:0x0024, B:27:0x008b, B:14:0x0028, B:24:0x0073, B:15:0x002c, B:21:0x0052, B:18:0x003a), top: B:38:0x000a }] */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0091, code lost:
        
            if (kotlinx.coroutines.VX4rr.eszJ2B0a(r6) == r0) goto L29;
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
                if (r1 == 0) goto L30
                if (r1 == r5) goto L2c
                if (r1 == r4) goto L28
                if (r1 == r3) goto L24
                if (r1 == r2) goto L1c
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21
                goto L94
            L21:
                r7 = move-exception
                goto L9a
            L24:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21
                goto L8b
            L28:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21
                goto L73
            L2c:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L21
                goto L52
            L30:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this
                com.paytm.scannerx.camera.MY3jR$AAnYcst r1 = com.paytm.scannerx.camera.MY3jR.AAnYcst.eszJ2B0a
                com.paytm.scannerx.camera.RFQ3AA8.dUI84(r7, r1)
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                androidx.camera.view.SFMiYa r7 = com.paytm.scannerx.camera.RFQ3AA8.eLbhX59K(r7)     // Catch: java.lang.Throwable -> L21
                kh5243.N1vNRFSd r7 = r7.oyaOvpOs()     // Catch: java.lang.Throwable -> L21
                java.lang.String r1 = "getInitializationFuture(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)     // Catch: java.lang.Throwable -> L21
                r6.label = r5     // Catch: java.lang.Throwable -> L21
                java.lang.Object r7 = p226hb.MY3jR.aXYSYCVY(r7, r6)     // Catch: java.lang.Throwable -> L21
                if (r7 != r0) goto L52
                goto L93
            L52:
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.RFQ3AA8.ivfTYNl(r7)     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                androidx.camera.view.SFMiYa r7 = com.paytm.scannerx.camera.RFQ3AA8.eLbhX59K(r7)     // Catch: java.lang.Throwable -> L21
                androidx.lifecycle.RkdvoZ r1 = r6.$lifecycleOwner     // Catch: java.lang.Throwable -> L21
                r7.pGHyP(r1)     // Catch: java.lang.Throwable -> L21
                kotlin.jvm.functions.Function2<androidx.camera.view.SFMiYa, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r6.$onBind     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.RFQ3AA8 r1 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                androidx.camera.view.SFMiYa r1 = com.paytm.scannerx.camera.RFQ3AA8.eLbhX59K(r1)     // Catch: java.lang.Throwable -> L21
                r6.label = r4     // Catch: java.lang.Throwable -> L21
                java.lang.Object r7 = r7.invoke(r1, r6)     // Catch: java.lang.Throwable -> L21
                if (r7 != r0) goto L73
                goto L93
            L73:
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.MY3jR$RFQ3AA8 r1 = com.paytm.scannerx.camera.MY3jR.RFQ3AA8.eszJ2B0a     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.RFQ3AA8.dUI84(r7, r1)     // Catch: java.lang.Throwable -> L21
                com.paytm.scannerx.camera.RFQ3AA8 r7 = com.paytm.scannerx.camera.RFQ3AA8.this     // Catch: java.lang.Throwable -> L21
                androidx.lifecycle.RkdvoZ r1 = r6.$lifecycleOwner     // Catch: java.lang.Throwable -> L21
                androidx.lifecycle.VI3TfJlk r1 = r1.getLifecycle()     // Catch: java.lang.Throwable -> L21
                r6.label = r3     // Catch: java.lang.Throwable -> L21
                java.lang.Object r7 = com.paytm.scannerx.camera.RFQ3AA8.osx7Pl0E(r7, r1, r6)     // Catch: java.lang.Throwable -> L21
                if (r7 != r0) goto L8b
                goto L93
            L8b:
                r6.label = r2     // Catch: java.lang.Throwable -> L21
                java.lang.Object r7 = kotlinx.coroutines.VX4rr.eszJ2B0a(r6)     // Catch: java.lang.Throwable -> L21
                if (r7 != r0) goto L94
            L93:
                return r0
            L94:
                kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L21
                r7.<init>()     // Catch: java.lang.Throwable -> L21
                throw r7     // Catch: java.lang.Throwable -> L21
            L9a:
                boolean r0 = r7 instanceof java.util.concurrent.CancellationException
                if (r0 == 0) goto La1
                com.paytm.scannerx.camera.MY3jR$LNd998w r7 = com.paytm.scannerx.camera.MY3jR.LNd998w.eszJ2B0a
                goto La7
            La1:
                com.paytm.scannerx.camera.MY3jR$MY3jR r0 = new com.paytm.scannerx.camera.MY3jR$MY3jR
                r0.<init>(r7)
                r7 = r0
            La7:
                com.paytm.scannerx.camera.RFQ3AA8 r0 = com.paytm.scannerx.camera.RFQ3AA8.this
                com.paytm.scannerx.camera.RFQ3AA8.dUI84(r0, r7)
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.camera.RFQ3AA8.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements HicDZW {
            public final /* synthetic */ HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements JQAVH {
                public final /* synthetic */ JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.scannerx.camera.RFQ3AA8$LNd998w$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1197MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1197MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1197MY3jR c1197MY3jR;
                    if (continuation instanceof C1197MY3jR) {
                        c1197MY3jR = (C1197MY3jR) continuation;
                        int i10 = c1197MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1197MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1197MY3jR = new C1197MY3jR(continuation);
                        }
                    } else {
                        c1197MY3jR = new C1197MY3jR(continuation);
                    }
                    Object obj2 = c1197MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1197MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        JQAVH jqavh = this.njNibPNp;
                        if (((Jg4Z0Io9) obj).zDWsfFRp() == Jg4Z0Io9.AAnYcst.OPEN) {
                            c1197MY3jR.label = 1;
                            if (jqavh.emit(obj, c1197MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            public AAnYcst(HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements JQAVH {
            public final /* synthetic */ RFQ3AA8 njNibPNp;

            public MY3jR(RFQ3AA8 rfq3aa8) {
                this.njNibPNp = rfq3aa8;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Jg4Z0Io9 jg4Z0Io9, Continuation continuation) {
                this.njNibPNp.oyaOvpOs();
                return Unit.INSTANCE;
            }
        }

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new LNd998w(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
        
            if (r5 == r0) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
        
            if (r1.collect(r5, r4) == r0) goto L20;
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
                goto L62
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3e
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                com.paytm.scannerx.camera.RFQ3AA8 r5 = com.paytm.scannerx.camera.RFQ3AA8.this
                com.paytm.scannerx.camera.LNd998w r5 = com.paytm.scannerx.camera.RFQ3AA8.zDWsfFRp(r5)
                androidx.camera.view.SFMiYa r5 = r5.ivfTYNl()
                if (r5 == 0) goto L33
                nuw20tz.AXWzg4r r5 = r5.mTWLV()
                if (r5 != 0) goto L40
            L33:
                com.paytm.scannerx.camera.RFQ3AA8 r5 = com.paytm.scannerx.camera.RFQ3AA8.this
                r4.label = r3
                java.lang.Object r5 = r5.oZ7qYn(r4)
                if (r5 != r0) goto L3e
                goto L61
            L3e:
                nuw20tz.AXWzg4r r5 = (nuw20tz.AXWzg4r) r5
            L40:
                androidx.lifecycle.ZKBAd r5 = r5.eLbhX59K()
                java.lang.String r1 = "getCameraState(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
                kotlinx.coroutines.flow.HicDZW r5 = androidx.lifecycle.Bv3FS.eszJ2B0a(r5)
                com.paytm.scannerx.camera.RFQ3AA8$LNd998w$AAnYcst r1 = new com.paytm.scannerx.camera.RFQ3AA8$LNd998w$AAnYcst
                r1.<init>(r5)
                com.paytm.scannerx.camera.RFQ3AA8$LNd998w$MY3jR r5 = new com.paytm.scannerx.camera.RFQ3AA8$LNd998w$MY3jR
                com.paytm.scannerx.camera.RFQ3AA8 r3 = com.paytm.scannerx.camera.RFQ3AA8.this
                r5.<init>(r3)
                r4.label = r2
                java.lang.Object r5 = r1.collect(r5, r4)
                if (r5 != r0) goto L62
            L61:
                return r0
            L62:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.camera.RFQ3AA8.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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

    /* JADX INFO: renamed from: com.paytm.scannerx.camera.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1198RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1198RFQ3AA8(Continuation<? super C1198RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.n84TFkA9(null, this);
        }
    }

    static {
        String simpleName = RFQ3AA8.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        rjljd6i = new P6.MY3jR(simpleName);
    }

    public RFQ3AA8(Context context, com.paytm.scannerx.camera.LNd998w cameraControllerDelegate, M6.MY3jR cameraSpecification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraControllerDelegate, "cameraControllerDelegate");
        Intrinsics.checkNotNullParameter(cameraSpecification, "cameraSpecification");
        this.eszJ2B0a = context;
        this.aXYSYCVY = cameraControllerDelegate;
        this.eLbhX59K = cameraSpecification;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(com.paytm.scannerx.camera.MY3jR.LNd998w.eszJ2B0a);
        this.zDWsfFRp = itX6BnZfEszJ2B0a;
        this.ivfTYNl = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
    }

    public static final boolean aXYSYCVY(Integer num) {
        return num != null && num.intValue() == 1;
    }

    public final void bsO5Vo(com.paytm.scannerx.camera.MY3jR mY3jR) {
        Object value;
        ItX6BnZf itX6BnZf = this.zDWsfFRp;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, mY3jR));
    }

    public final N1vNRFSd c1pvtY(VVpVRy vVpVRy, M6.MY3jR.AAnYcst aAnYcst) {
        RNKsLmd rNKsLmdEImdmIyv;
        AXWzg4r aXWzg4rMTWLV = uYRSwDm().mTWLV();
        if (aXWzg4rMTWLV == null || (rNKsLmdEImdmIyv = aXWzg4rMTWLV.eImdmIyv()) == null || !rNKsLmdEImdmIyv.eszJ2B0a()) {
            return null;
        }
        Intrinsics.checkNotNullExpressionValue(rNKsLmdEImdmIyv.aXYSYCVY(), "getExposureCompensationRange(...)");
        if (aAnYcst instanceof M6.MY3jR.AAnYcst.C0118MY3jR) {
            return vVpVRy.rjljd6i(((M6.MY3jR.AAnYcst.C0118MY3jR) aAnYcst).eszJ2B0a());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void eImdmIyv(boolean z10) {
        uYRSwDm().yiLiUsMh(z10);
    }

    public final N1vNRFSd eTQUrp(VVpVRy vVpVRy, M6.MY3jR.RFQ3AA8 rfq3aa8) {
        if (!(rfq3aa8 instanceof M6.MY3jR.RFQ3AA8.C0120MY3jR)) {
            throw new NoWhenBranchMatchedException();
        }
        N1vNRFSd n1vNRFSdOsx7Pl0E = vVpVRy.osx7Pl0E(((M6.MY3jR.RFQ3AA8.C0120MY3jR) rfq3aa8).getValue());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "setZoomRatio(...)");
        return n1vNRFSdOsx7Pl0E;
    }

    public final void jAM6dcNA() {
        androidx.camera.view.Lx1jI.RFQ3AA8 rfq3aa8;
        SFMiYa sFMiYaUYRSwDm = uYRSwDm();
        sFMiYaUYRSwDm.ydGaB1bU(2);
        Size sizeMTWLV = mTWLV();
        androidx.camera.view.Lx1jI.RFQ3AA8 rfq3aa9 = null;
        if (sizeMTWLV != null) {
            rfq3aa8 = new androidx.camera.view.Lx1jI.RFQ3AA8(sizeMTWLV);
        } else {
            Size sizeELbhX59K = this.eLbhX59K.eLbhX59K();
            rfq3aa8 = sizeELbhX59K != null ? new androidx.camera.view.Lx1jI.RFQ3AA8(sizeELbhX59K) : null;
        }
        sFMiYaUYRSwDm.gOqrBax(rfq3aa8);
        if (sizeMTWLV != null) {
            rfq3aa9 = new androidx.camera.view.Lx1jI.RFQ3AA8(sizeMTWLV);
        } else {
            Size sizeAXYSYCVY = this.eLbhX59K.aXYSYCVY();
            if (sizeAXYSYCVY != null) {
                rfq3aa9 = new androidx.camera.view.Lx1jI.RFQ3AA8(sizeAXYSYCVY);
            }
        }
        sFMiYaUYRSwDm.fIz14cTt(rfq3aa9);
    }

    public final N1vNRFSd mK94T(M6.MY3jR.RFQ3AA8 zoom) {
        Intrinsics.checkNotNullParameter(zoom, "zoom");
        VVpVRy vVpVRyYxejkub = uYRSwDm().yxejkub();
        if (vVpVRyYxejkub != null) {
            return eTQUrp(vVpVRyYxejkub, zoom);
        }
        return null;
    }

    public final Size mTWLV() {
        rjljd6i.aXYSYCVY("Using default camera resolution for text recognition");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (androidx.lifecycle.YcaGN.eszJ2B0a(r7, r8, r4, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n84TFkA9(androidx.lifecycle.VI3TfJlk r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.paytm.scannerx.camera.RFQ3AA8.C1198RFQ3AA8
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.scannerx.camera.RFQ3AA8$RFQ3AA8 r0 = (com.paytm.scannerx.camera.RFQ3AA8.C1198RFQ3AA8) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scannerx.camera.RFQ3AA8$RFQ3AA8 r0 = new com.paytm.scannerx.camera.RFQ3AA8$RFQ3AA8
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            java.lang.Object r7 = r0.L$1
            androidx.lifecycle.VI3TfJlk r7 = (androidx.lifecycle.VI3TfJlk) r7
            java.lang.Object r2 = r0.L$0
            com.paytm.scannerx.camera.RFQ3AA8 r2 = (com.paytm.scannerx.camera.RFQ3AA8) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L51
        L40:
            kotlin.ResultKt.throwOnFailure(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DfHk7.eszJ2B0a(r0)
            if (r8 != r1) goto L50
            goto L68
        L50:
            r2 = r6
        L51:
            r2.oyaOvpOs()
            androidx.lifecycle.VI3TfJlk$AAnYcst r8 = androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED
            com.paytm.scannerx.camera.RFQ3AA8$LNd998w r4 = new com.paytm.scannerx.camera.RFQ3AA8$LNd998w
            r5 = 0
            r4.<init>(r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r7 = androidx.lifecycle.YcaGN.eszJ2B0a(r7, r8, r4, r0)
            if (r7 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.camera.RFQ3AA8.n84TFkA9(androidx.lifecycle.VI3TfJlk, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void nyeBEo() {
        wtGiK9b();
    }

    public final Object oZ7qYn(Continuation continuation) {
        return this.aXYSYCVY.aXYSYCVY(continuation);
    }

    public final void oyaOvpOs() {
        VVpVRy vVpVRyYxejkub = uYRSwDm().yxejkub();
        if (vVpVRyYxejkub != null) {
            zPJpxWz(vVpVRyYxejkub);
        }
    }

    public final Object q1ORKN(Continuation continuation) {
        HUwff hUwffEszJ2B0a;
        Size sizeOZ7qYn;
        SFMiYa sFMiYaIvfTYNl = this.aXYSYCVY.ivfTYNl();
        if (sFMiYaIvfTYNl == null || (hUwffEszJ2B0a = Q6.AAnYcst.eszJ2B0a(sFMiYaIvfTYNl)) == null || (sizeOZ7qYn = hUwffEszJ2B0a.oZ7qYn()) == null) {
            return null;
        }
        return TuplesKt.to(Boxing.boxInt(sizeOZ7qYn.getWidth()), Boxing.boxInt(sizeOZ7qYn.getHeight()));
    }

    public final void qLLw0g(boolean z10) {
        uYRSwDm().uYRSwDm(z10);
    }

    public final ZKBAd rJCQt16() {
        ZKBAd zKBAdMK94T = uYRSwDm().mK94T();
        Intrinsics.checkNotNullExpressionValue(zKBAdMK94T, "getZoomState(...)");
        return zKBAdMK94T;
    }

    public final void rjljd6i(RkdvoZ lifecycleOwner, Function2 onBind) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        IDClkQ0 iDClkQ0 = this.osx7Pl0E;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.osx7Pl0E = kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(lifecycleOwner), null, null, new AAnYcst(lifecycleOwner, onBind, null), 3, null);
    }

    public final ZKBAd rtsRj() {
        ZKBAd zKBAdSMxPLer = uYRSwDm().sMxPLer();
        Intrinsics.checkNotNullExpressionValue(zKBAdSMxPLer, "getTorchState(...)");
        return TPlO3.aXYSYCVY(zKBAdSMxPLer, new Function1() { // from class: com.paytm.scannerx.camera.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RFQ3AA8.aXYSYCVY((Integer) obj));
            }
        });
    }

    public final N1vNRFSd sMxPLer(M6.MY3jR.AAnYcst exposure) {
        Intrinsics.checkNotNullParameter(exposure, "exposure");
        VVpVRy vVpVRyYxejkub = uYRSwDm().yxejkub();
        if (vVpVRyYxejkub != null) {
            return c1pvtY(vVpVRyYxejkub, exposure);
        }
        return null;
    }

    public final CWlPQz9u uTIfLNK0() {
        return this.ivfTYNl;
    }

    public final SFMiYa uYRSwDm() {
        return this.aXYSYCVY.getValue(this, oZ7qYn[0]);
    }

    public final void wtGiK9b() {
        IDClkQ0 iDClkQ0 = this.osx7Pl0E;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.aXYSYCVY.zDWsfFRp();
    }

    public final AXWzg4r yxejkub() {
        return uYRSwDm().mTWLV();
    }

    public final void zPJpxWz(VVpVRy vVpVRy) {
        M6.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = this.eLbhX59K.eszJ2B0a();
        if (rfq3aa8EszJ2B0a != null) {
            eTQUrp(vVpVRy, rfq3aa8EszJ2B0a);
        }
        M6.MY3jR.AAnYcst aAnYcstZDWsfFRp = this.eLbhX59K.zDWsfFRp();
        if (aAnYcstZDWsfFRp != null) {
            c1pvtY(vVpVRy, aAnYcstZDWsfFRp);
        }
    }
}
