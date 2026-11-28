package com.paytm.scannerx.scan;

import android.net.Uri;
import androidx.camera.view.PreviewView;
import androidx.camera.view.SFMiYa;
import androidx.lifecycle.H8UuVVi;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static final C1210MY3jR uTIfLNK0 = new C1210MY3jR(null);
    public final com.paytm.scannerx.scan.barcode.MY3jR aXYSYCVY;
    public final Executor dUI84;
    public final com.paytm.scannerx.analyzer.camera.MY3jR eLbhX59K;
    public final com.paytm.scannerx.camera.RFQ3AA8 eszJ2B0a;
    public final UjGBKKw ivfTYNl;
    public D6.AAnYcst oZ7qYn;
    public final com.paytm.scannerx.usecase.N1vNRFSd osx7Pl0E;
    public boolean q1ORKN;
    public IDClkQ0 qLLw0g;
    public final CoroutineContext rjljd6i;
    public final Set zDWsfFRp;
    public IDClkQ0 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.scannerx.analyzer.camera.MY3jR mY3jR = MY3jR.this.eLbhX59K;
                this.label = 1;
                if (mY3jR.rjljd6i(this) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ PreviewView $previewView;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: com.paytm.scannerx.scan.MY3jR$GU39Hcg$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1209MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VI3TfJlk $lifecycle;
            final /* synthetic */ PreviewView $previewView;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1209MY3jR(MY3jR mY3jR, PreviewView previewView, VI3TfJlk vI3TfJlk, Continuation<? super C1209MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
                this.$previewView = previewView;
                this.$lifecycle = vI3TfJlk;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1209MY3jR c1209MY3jR = new C1209MY3jR(this.this$0, this.$previewView, this.$lifecycle, continuation);
                c1209MY3jR.L$0 = obj;
                return c1209MY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    MY3jR mY3jR = this.this$0;
                    PreviewView previewView = this.$previewView;
                    this.label = 1;
                    if (mY3jR.rjljd6i(previewView, qLaNltKD, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.yxejkub(H8UuVVi.eszJ2B0a(this.$lifecycle));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1209MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(VI3TfJlk vI3TfJlk, MY3jR mY3jR, PreviewView previewView, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.this$0 = mY3jR;
            this.$previewView = previewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$lifecycle, this.this$0, this.$previewView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                C1209MY3jR c1209MY3jR = new C1209MY3jR(this.this$0, this.$previewView, vI3TfJlk, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c1209MY3jR, this) == coroutine_suspended) {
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
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.scannerx.camera.RFQ3AA8 rfq3aa8 = MY3jR.this.eszJ2B0a;
                    this.label = 1;
                    obj = rfq3aa8.q1ORKN(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Intrinsics.checkNotNull(obj);
                Pair pair = (Pair) obj;
                I6.RFQ3AA8.eszJ2B0a().uTIfLNK0(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
            } catch (Throwable th2) {
                th2.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ M6.LNd998w.RFQ3AA8 $scanFormat;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(Uri uri, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$scanFormat = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new JQAVH(this.$uri, this.$scanFormat, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAXYSYCVY;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                I0.MY3jR mY3jREszJ2B0a = MY3jR.this.osx7Pl0E.eszJ2B0a(this.$uri);
                com.paytm.scannerx.scan.barcode.MY3jR mY3jR = MY3jR.this.aXYSYCVY;
                M6.LNd998w.RFQ3AA8 rfq3aa8 = this.$scanFormat;
                this.label = 1;
                objAXYSYCVY = mY3jR.aXYSYCVY(mY3jREszJ2B0a, rfq3aa8, this);
                if (objAXYSYCVY == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objAXYSYCVY = ((Result) obj).getValue();
            }
            if (Result.m435isFailureimpl(objAXYSYCVY)) {
                objAXYSYCVY = null;
            }
            J6.RFQ3AA8 rfq3aa9 = (J6.RFQ3AA8) objAXYSYCVY;
            if (rfq3aa9 == null) {
                return null;
            }
            List listAXYSYCVY = rfq3aa9.aXYSYCVY();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listAXYSYCVY.iterator();
            while (it2.hasNext()) {
                J6.MY3jR mY3jREszJ2B0a2 = J6.MY3jR.zDWsfFRp.eszJ2B0a((F0.MY3jR) it2.next());
                if (mY3jREszJ2B0a2 != null) {
                    arrayList.add(mY3jREszJ2B0a2);
                }
            }
            return new J6.LNd998w(arrayList, rfq3aa9.eszJ2B0a());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super J6.LNd998w> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ PreviewView $previewView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(PreviewView previewView, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$previewView = previewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$previewView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                PreviewView previewView = this.$previewView;
                this.label = 1;
                if (Q6.XbU7b.aXYSYCVY(previewView, this) == coroutine_suspended) {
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
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ RkdvoZ $lifecycleOwner;
        final /* synthetic */ PreviewView $previewView;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(PreviewView previewView, RkdvoZ rkdvoZ, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$previewView = previewView;
            this.$lifecycleOwner = rkdvoZ;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(PreviewView previewView, SFMiYa sFMiYa) {
            androidx.camera.view.Lx1jI controller = previewView.getController();
            if (controller != null && controller.hashCode() == sFMiYa.hashCode()) {
                previewView.setController(null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = MY3jR.this.new Lx1jI(this.$previewView, this.$lifecycleOwner, continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SFMiYa sFMiYa, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(sFMiYa, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final SFMiYa sFMiYa = (SFMiYa) this.L$0;
            sFMiYa.aNB31q(MY3jR.this.dUI84, MY3jR.this.eLbhX59K);
            this.$previewView.setController(sFMiYa);
            VI3TfJlk lifecycle = this.$lifecycleOwner.getLifecycle();
            final PreviewView previewView = this.$previewView;
            Q6.RFQ3AA8.eszJ2B0a(lifecycle, new Function0() { // from class: com.paytm.scannerx.scan.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MY3jR.Lx1jI.invokeSuspend$lambda$0(previewView, sFMiYa);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.scan.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1210MY3jR {
        public /* synthetic */ C1210MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1210MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function1 {
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new N1vNRFSd(continuation);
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: com.paytm.scannerx.scan.MY3jR$W7Cnq5$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1211MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: com.paytm.scannerx.scan.MY3jR$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1212MY3jR extends SuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ MY3jR this$0;

                /* JADX INFO: renamed from: com.paytm.scannerx.scan.MY3jR$W7Cnq5$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1213MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ com.paytm.scannerx.feature.MY3jR $feature;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1213MY3jR(com.paytm.scannerx.feature.MY3jR mY3jR, Continuation<? super C1213MY3jR> continuation) {
                        super(2, continuation);
                        this.$feature = mY3jR;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1213MY3jR(this.$feature, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            com.paytm.scannerx.feature.MY3jR mY3jR = this.$feature;
                            this.label = 1;
                            if (mY3jR.zDWsfFRp(this) == coroutine_suspended) {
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
                        return ((C1213MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1212MY3jR(MY3jR mY3jR, Continuation<? super C1212MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1212MY3jR c1212MY3jR = new C1212MY3jR(this.this$0, continuation);
                    c1212MY3jR.L$0 = obj;
                    return c1212MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    Iterator it2 = this.this$0.zDWsfFRp.iterator();
                    while (it2.hasNext()) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1213MY3jR((com.paytm.scannerx.feature.MY3jR) it2.next(), null), 3, null);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1212MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1211MY3jR(MY3jR mY3jR, Continuation<? super C1211MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1211MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    C1212MY3jR c1212MY3jR = new C1212MY3jR(this.this$0, null);
                    this.label = 1;
                    if (S104V.eLbhX59K(c1212MY3jR, this) == coroutine_suspended) {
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
                return ((C1211MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(VI3TfJlk vI3TfJlk, MY3jR mY3jR, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$lifecycle, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                C1211MY3jR c1211MY3jR = new C1211MY3jR(this.this$0, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c1211MY3jR, this) == coroutine_suspended) {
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
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ com.paytm.scannerx.analyzer.camera.MY3jR njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        public XbU7b(com.paytm.scannerx.analyzer.camera.MY3jR mY3jR, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = mY3jR;
            this.vo5p9AUA = vI3TfJlk;
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.vo5p9AUA.zDWsfFRp(this);
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onStop(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            this.njNibPNp.qLLw0g();
        }
    }

    public MY3jR(com.paytm.scannerx.camera.RFQ3AA8 cameraManager, com.paytm.scannerx.scan.barcode.MY3jR barcodeScanner, com.paytm.scannerx.analyzer.camera.MY3jR cameraImageAnalyzer, Set featureExtensions, UjGBKKw scannerDispatcher, com.paytm.scannerx.usecase.N1vNRFSd createInputImageFromUriUseCase, Executor mainExecutor) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        Intrinsics.checkNotNullParameter(cameraImageAnalyzer, "cameraImageAnalyzer");
        Intrinsics.checkNotNullParameter(featureExtensions, "featureExtensions");
        Intrinsics.checkNotNullParameter(scannerDispatcher, "scannerDispatcher");
        Intrinsics.checkNotNullParameter(createInputImageFromUriUseCase, "createInputImageFromUriUseCase");
        Intrinsics.checkNotNullParameter(mainExecutor, "mainExecutor");
        this.eszJ2B0a = cameraManager;
        this.aXYSYCVY = barcodeScanner;
        this.eLbhX59K = cameraImageAnalyzer;
        this.zDWsfFRp = featureExtensions;
        this.ivfTYNl = scannerDispatcher;
        this.osx7Pl0E = createInputImageFromUriUseCase;
        this.dUI84 = mainExecutor;
        this.rjljd6i = scannerDispatcher.plus(S104V.aXYSYCVY(null, 1, null));
    }

    public final void jAM6dcNA(PreviewView previewView, RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        q1ORKN(lifecycleOwner.getLifecycle());
        uYRSwDm(previewView, lifecycleOwner.getLifecycle());
        this.eszJ2B0a.rjljd6i(lifecycleOwner, new Lx1jI(previewView, lifecycleOwner, null));
        uTIfLNK0(lifecycleOwner.getLifecycle());
    }

    public final Object mTWLV(Uri uri, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.rjljd6i, new JQAVH(uri, rfq3aa8, null), continuation);
    }

    public final com.paytm.scannerx.analyzer.camera.MY3jR q1ORKN(VI3TfJlk vI3TfJlk) {
        com.paytm.scannerx.analyzer.camera.MY3jR mY3jR = this.eLbhX59K;
        vI3TfJlk.eszJ2B0a(new XbU7b(mY3jR, vI3TfJlk));
        return mY3jR;
    }

    public final com.paytm.scannerx.analyzer.camera.MY3jR qLLw0g() {
        return this.eLbhX59K;
    }

    public final void rJCQt16(D6.AAnYcst aAnYcst) {
        this.oZ7qYn = aAnYcst;
    }

    public final Object rjljd6i(PreviewView previewView, QLaNltKD qLaNltKD, Continuation continuation) {
        kotlinx.coroutines.selects.JQAVH jqavh = new kotlinx.coroutines.selects.JQAVH(continuation.get$context());
        jqavh.eszJ2B0a(kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(null), 3, null).rtsRj(), new RFQ3AA8(null));
        jqavh.eszJ2B0a(kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new LNd998w(previewView, null), 3, null).rtsRj(), new N1vNRFSd(null));
        Object objYxejkub = jqavh.yxejkub(continuation);
        return objYxejkub == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYxejkub : Unit.INSTANCE;
    }

    public final void rtsRj() {
        this.q1ORKN = false;
        this.eszJ2B0a.nyeBEo();
    }

    public final void uTIfLNK0(VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.qLLw0g;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.qLLw0g = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), null, null, new W7Cnq5(vI3TfJlk, this, null), 3, null);
    }

    public final void uYRSwDm(PreviewView previewView, VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.zPJpxWz;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.zPJpxWz = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), null, null, new GU39Hcg(vI3TfJlk, this, previewView, null), 3, null);
    }

    public final void yxejkub(QLaNltKD qLaNltKD) {
        D6.AAnYcst aAnYcst = this.oZ7qYn;
        if (aAnYcst != null) {
            aAnYcst.eLbhX59K();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, this.rjljd6i, null, new HicDZW(null), 2, null);
    }

    public final D6.AAnYcst zPJpxWz() {
        return this.oZ7qYn;
    }
}
