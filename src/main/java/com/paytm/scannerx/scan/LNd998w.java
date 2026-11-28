package com.paytm.scannerx.scan;

import android.content.Context;
import android.util.Range;
import android.util.Size;
import androidx.camera.view.PreviewView;
import androidx.camera.view.SFMiYa;
import androidx.lifecycle.H8UuVVi;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import nuw20tz.AXWzg4r;
import nuw20tz.RNKsLmd;
import nuw20tz.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public static final AAnYcst n84TFkA9 = new AAnYcst(null);
    public final com.paytm.scannerx.camera.RFQ3AA8 aXYSYCVY;
    public final UjGBKKw dUI84;
    public final M6.MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final QLaNltKD ivfTYNl;
    public final E6.MY3jR jAM6dcNA;
    public final com.paytm.scannerx.scan.text.XbU7b mTWLV;
    public final com.paytm.scannerx.usecase.N1vNRFSd oZ7qYn;
    public final Set osx7Pl0E;
    public boolean oyaOvpOs;
    public final CoroutineContext q1ORKN;
    public com.paytm.scannerx.scan.XbU7b qLLw0g;
    public final com.paytm.scannerx.analyzer.camera.image.RFQ3AA8 rJCQt16;
    public final Executor rjljd6i;
    public final com.paytm.scannerx.analyzer.camera.MY3jR rtsRj;
    public IDClkQ0 uTIfLNK0;
    public IDClkQ0 uYRSwDm;
    public final L6.MY3jR yxejkub;
    public final UjGBKKw zDWsfFRp;
    public final M6.RFQ3AA8 zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX INFO: renamed from: com.paytm.scannerx.scan.LNd998w$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1206MY3jR extends SuspendLambda implements Function2 {
                private /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ LNd998w this$0;

                /* JADX INFO: renamed from: com.paytm.scannerx.scan.LNd998w$GU39Hcg$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1207MY3jR extends SuspendLambda implements Function2 {
                    final /* synthetic */ com.paytm.scannerx.feature.MY3jR $feature;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C1207MY3jR(com.paytm.scannerx.feature.MY3jR mY3jR, Continuation<? super C1207MY3jR> continuation) {
                        super(2, continuation);
                        this.$feature = mY3jR;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C1207MY3jR(this.$feature, continuation);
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
                        return ((C1207MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1206MY3jR(LNd998w lNd998w, Continuation<? super C1206MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = lNd998w;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1206MY3jR c1206MY3jR = new C1206MY3jR(this.this$0, continuation);
                    c1206MY3jR.L$0 = obj;
                    return c1206MY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    Iterator it2 = this.this$0.osx7Pl0E.iterator();
                    while (it2.hasNext()) {
                        kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new C1207MY3jR((com.paytm.scannerx.feature.MY3jR) it2.next(), null), 3, null);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1206MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    C1206MY3jR c1206MY3jR = new C1206MY3jR(this.this$0, null);
                    this.label = 1;
                    if (S104V.eLbhX59K(c1206MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(VI3TfJlk vI3TfJlk, LNd998w lNd998w, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.this$0 = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$lifecycle, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                MY3jR mY3jR = new MY3jR(this.this$0, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        final /* synthetic */ PreviewView $previewView;
        int label;
        final /* synthetic */ LNd998w this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VI3TfJlk $lifecycle;
            final /* synthetic */ PreviewView $previewView;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w, PreviewView previewView, VI3TfJlk vI3TfJlk, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = lNd998w;
                this.$previewView = previewView;
                this.$lifecycle = vI3TfJlk;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$previewView, this.$lifecycle, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
            
                if (r6.uYRSwDm(r1, r5) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L43
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1a:
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L32
                L1e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    java.lang.Object r6 = r5.L$0
                    kotlinx.coroutines.QLaNltKD r6 = (kotlinx.coroutines.QLaNltKD) r6
                    com.paytm.scannerx.scan.LNd998w r1 = r5.this$0
                    androidx.camera.view.PreviewView r4 = r5.$previewView
                    r5.label = r3
                    java.lang.Object r6 = com.paytm.scannerx.scan.LNd998w.aXYSYCVY(r1, r4, r6, r5)
                    if (r6 != r0) goto L32
                    goto L42
                L32:
                    com.paytm.scannerx.scan.LNd998w r6 = r5.this$0
                    androidx.lifecycle.VI3TfJlk r1 = r5.$lifecycle
                    androidx.lifecycle.O5Z56VT6 r1 = androidx.lifecycle.H8UuVVi.eszJ2B0a(r1)
                    r5.label = r2
                    java.lang.Object r6 = com.paytm.scannerx.scan.LNd998w.dUI84(r6, r1, r5)
                    if (r6 != r0) goto L43
                L42:
                    return r0
                L43:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.scan.LNd998w.HicDZW.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(VI3TfJlk vI3TfJlk, LNd998w lNd998w, PreviewView previewView, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.this$0 = lNd998w;
            this.$previewView = previewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$lifecycle, this.this$0, this.$previewView, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(this.this$0, this.$previewView, vI3TfJlk, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.uYRSwDm(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.scan.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1208LNd998w extends SuspendLambda implements Function1 {
        int label;

        public C1208LNd998w(Continuation<? super C1208LNd998w> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C1208LNd998w(continuation);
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
            return ((C1208LNd998w) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
            Lx1jI lx1jI = LNd998w.this.new Lx1jI(this.$previewView, this.$lifecycleOwner, continuation);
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
            LNd998w.this.rjljd6i(sFMiYa);
            sFMiYa.aNB31q(LNd998w.this.rjljd6i, LNd998w.this.rtsRj);
            this.$previewView.setController(sFMiYa);
            VI3TfJlk lifecycle = this.$lifecycleOwner.getLifecycle();
            final PreviewView previewView = this.$previewView;
            Q6.RFQ3AA8.eszJ2B0a(lifecycle, new Function0() { // from class: com.paytm.scannerx.scan.N1vNRFSd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LNd998w.Lx1jI.invokeSuspend$lambda$0(previewView, sFMiYa);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = LNd998w.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J6.N1vNRFSd n1vNRFSd, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(n1vNRFSd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            J6.N1vNRFSd n1vNRFSd = (J6.N1vNRFSd) this.L$0;
            com.paytm.scannerx.scan.XbU7b xbU7bZPJpxWz = LNd998w.this.zPJpxWz();
            if (xbU7bZPJpxWz != null) {
                xbU7bZPJpxWz.bsO5Vo(n1vNRFSd);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ PreviewView $previewView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(PreviewView previewView, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$previewView = previewView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$previewView, continuation);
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
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return LNd998w.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.scannerx.analyzer.camera.MY3jR mY3jR = LNd998w.this.rtsRj;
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
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements androidx.lifecycle.N1vNRFSd {
        public final /* synthetic */ com.paytm.scannerx.analyzer.camera.MY3jR njNibPNp;
        public final /* synthetic */ VI3TfJlk vo5p9AUA;

        public W7Cnq5(com.paytm.scannerx.analyzer.camera.MY3jR mY3jR, VI3TfJlk vI3TfJlk) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function1 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new XbU7b(continuation);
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
            return ((XbU7b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(Context context, com.paytm.scannerx.camera.RFQ3AA8 cameraManager, M6.MY3jR cameraSpec, UjGBKKw analysisDispatcher, QLaNltKD analysisScope, Set featureExtensions, UjGBKKw scannerDispatcher, com.paytm.scannerx.usecase.N1vNRFSd createInputImageFromUriUseCase, Executor mainExecutor, M6.RFQ3AA8 textScannerConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(cameraSpec, "cameraSpec");
        Intrinsics.checkNotNullParameter(analysisDispatcher, "analysisDispatcher");
        Intrinsics.checkNotNullParameter(analysisScope, "analysisScope");
        Intrinsics.checkNotNullParameter(featureExtensions, "featureExtensions");
        Intrinsics.checkNotNullParameter(scannerDispatcher, "scannerDispatcher");
        Intrinsics.checkNotNullParameter(createInputImageFromUriUseCase, "createInputImageFromUriUseCase");
        Intrinsics.checkNotNullParameter(mainExecutor, "mainExecutor");
        Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
        this.eszJ2B0a = context;
        this.aXYSYCVY = cameraManager;
        this.eLbhX59K = cameraSpec;
        this.zDWsfFRp = analysisDispatcher;
        this.ivfTYNl = analysisScope;
        this.osx7Pl0E = featureExtensions;
        this.dUI84 = scannerDispatcher;
        this.oZ7qYn = createInputImageFromUriUseCase;
        this.rjljd6i = mainExecutor;
        this.zPJpxWz = textScannerConfig;
        this.q1ORKN = scannerDispatcher.plus(S104V.aXYSYCVY(null, 1, null));
        L6.MY3jR mY3jREszJ2B0a = L6.MY3jR.eLbhX59K.eszJ2B0a(context, new Function0() { // from class: com.paytm.scannerx.scan.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.jAM6dcNA(this.njNibPNp);
            }
        });
        this.yxejkub = mY3jREszJ2B0a;
        com.paytm.scannerx.scan.text.XbU7b xbU7bEszJ2B0a = mY3jREszJ2B0a.eszJ2B0a();
        this.mTWLV = xbU7bEszJ2B0a;
        com.paytm.scannerx.analyzer.camera.image.RFQ3AA8 rfq3aa8EszJ2B0a = com.paytm.scannerx.analyzer.camera.image.RFQ3AA8.rjljd6i.eszJ2B0a(xbU7bEszJ2B0a, textScannerConfig, analysisDispatcher);
        this.rJCQt16 = rfq3aa8EszJ2B0a;
        E6.MY3jR mY3jR = new E6.MY3jR(new bi7w9jc.AAnYcst());
        this.jAM6dcNA = mY3jR;
        this.rtsRj = new com.paytm.scannerx.analyzer.camera.MY3jR(new ArrayList(), mY3jR, analysisDispatcher);
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(rfq3aa8EszJ2B0a.zPJpxWz(), new MY3jR(null)), analysisScope);
    }

    public static final M6.RFQ3AA8 jAM6dcNA(LNd998w lNd998w) {
        return lNd998w.zPJpxWz;
    }

    public final void mTWLV(RkdvoZ lifecycleOwner, PreviewView previewView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        if (this.oyaOvpOs) {
            return;
        }
        this.oyaOvpOs = true;
        qLLw0g(lifecycleOwner.getLifecycle());
        uTIfLNK0(previewView, lifecycleOwner.getLifecycle());
        this.aXYSYCVY.rjljd6i(lifecycleOwner, new Lx1jI(previewView, lifecycleOwner, null));
        List listQ1ORKN = this.rtsRj.q1ORKN();
        Intrinsics.checkNotNull(listQ1ORKN, "null cannot be cast to non-null type kotlin.collections.MutableList<com.paytm.scannerx.analyzer.camera.image.base.InputImageAnalyzer>");
        TypeIntrinsics.asMutableList(listQ1ORKN).add(this.rJCQt16);
        q1ORKN(lifecycleOwner.getLifecycle());
    }

    public final Object oZ7qYn(PreviewView previewView, QLaNltKD qLaNltKD, Continuation continuation) {
        kotlinx.coroutines.selects.JQAVH jqavh = new kotlinx.coroutines.selects.JQAVH(continuation.get$context());
        jqavh.eszJ2B0a(kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new RFQ3AA8(null), 3, null).rtsRj(), new C1208LNd998w(null));
        jqavh.eszJ2B0a(kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new N1vNRFSd(previewView, null), 3, null).rtsRj(), new XbU7b(null));
        Object objYxejkub = jqavh.yxejkub(continuation);
        return objYxejkub == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objYxejkub : Unit.INSTANCE;
    }

    public final void q1ORKN(VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.uYRSwDm;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.uYRSwDm = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), null, null, new GU39Hcg(vI3TfJlk, this, null), 3, null);
    }

    public final com.paytm.scannerx.analyzer.camera.MY3jR qLLw0g(VI3TfJlk vI3TfJlk) {
        com.paytm.scannerx.analyzer.camera.MY3jR mY3jR = this.rtsRj;
        vI3TfJlk.eszJ2B0a(new W7Cnq5(mY3jR, vI3TfJlk));
        return mY3jR;
    }

    public final void rJCQt16() {
        if (this.oyaOvpOs) {
            this.oyaOvpOs = false;
            this.aXYSYCVY.nyeBEo();
            List listQ1ORKN = this.rtsRj.q1ORKN();
            Intrinsics.checkNotNull(listQ1ORKN, "null cannot be cast to non-null type kotlin.collections.MutableList<com.paytm.scannerx.analyzer.camera.image.base.InputImageAnalyzer>");
            TypeIntrinsics.asMutableList(listQ1ORKN).remove(this.rJCQt16);
        }
    }

    public final void rjljd6i(SFMiYa sFMiYa) {
        RNKsLmd rNKsLmdEImdmIyv;
        double dDoubleValue;
        double d10;
        try {
            VVpVRy vVpVRyYxejkub = sFMiYa.yxejkub();
            AXWzg4r aXWzg4rMTWLV = sFMiYa.mTWLV();
            if (aXWzg4rMTWLV != null && (rNKsLmdEImdmIyv = aXWzg4rMTWLV.eImdmIyv()) != null && rNKsLmdEImdmIyv.eszJ2B0a()) {
                Range rangeAXYSYCVY = rNKsLmdEImdmIyv.aXYSYCVY();
                Intrinsics.checkNotNullExpressionValue(rangeAXYSYCVY, "getExposureCompensationRange(...)");
                if (((Number) rangeAXYSYCVY.getUpper()).intValue() >= 6) {
                    dDoubleValue = ((Number) rangeAXYSYCVY.getUpper()).doubleValue();
                    d10 = 0.4d;
                } else if (((Number) rangeAXYSYCVY.getUpper()).intValue() >= 3) {
                    dDoubleValue = ((Number) rangeAXYSYCVY.getUpper()).doubleValue();
                    d10 = 0.5d;
                } else {
                    dDoubleValue = ((Number) rangeAXYSYCVY.getUpper()).doubleValue();
                    d10 = 0.6d;
                }
                int i10 = (int) (dDoubleValue * d10);
                if (vVpVRyYxejkub != null) {
                    vVpVRyYxejkub.rjljd6i(i10);
                }
                Comparable lower = rangeAXYSYCVY.getLower();
                Comparable upper = rangeAXYSYCVY.getUpper();
                Objects.toString(lower);
                Objects.toString(upper);
            }
            if (vVpVRyYxejkub != null) {
                vVpVRyYxejkub.osx7Pl0E(1.0f);
            }
            if (vVpVRyYxejkub != null) {
                vVpVRyYxejkub.bsO5Vo(false);
            }
            Size size = new Size(this.zPJpxWz.mK94T(), this.zPJpxWz.eImdmIyv());
            size.getWidth();
            size.getHeight();
            try {
                sFMiYa.fIz14cTt(new androidx.camera.view.Lx1jI.RFQ3AA8(size));
                size.getWidth();
                size.getHeight();
            } catch (Exception unused) {
                Size size2 = new Size(this.zPJpxWz.n84TFkA9(), this.zPJpxWz.oyaOvpOs());
                sFMiYa.fIz14cTt(new androidx.camera.view.Lx1jI.RFQ3AA8(size2));
                size2.getWidth();
                size2.getHeight();
            }
        } catch (Exception unused2) {
        }
    }

    public final void uTIfLNK0(PreviewView previewView, VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.uTIfLNK0;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.uTIfLNK0 = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), null, null, new HicDZW(vI3TfJlk, this, previewView, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uYRSwDm(QLaNltKD qLaNltKD, Continuation continuation) {
        JQAVH jqavh;
        LNd998w lNd998w;
        if (continuation instanceof JQAVH) {
            jqavh = (JQAVH) continuation;
            int i10 = jqavh.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jqavh.label = i10 - Integer.MIN_VALUE;
            } else {
                jqavh = new JQAVH(continuation);
            }
        } else {
            jqavh = new JQAVH(continuation);
        }
        Object objQ1ORKN = jqavh.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jqavh.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQ1ORKN);
            com.paytm.scannerx.camera.RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
            jqavh.L$0 = this;
            jqavh.label = 1;
            objQ1ORKN = rfq3aa8.q1ORKN(jqavh);
            if (objQ1ORKN == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) jqavh.L$0;
            ResultKt.throwOnFailure(objQ1ORKN);
        }
        Pair pair = (Pair) objQ1ORKN;
        if (pair != null) {
            I6.RFQ3AA8.eszJ2B0a().uTIfLNK0(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue());
        }
        com.paytm.scannerx.scan.XbU7b xbU7b = lNd998w.qLLw0g;
        if (xbU7b != null) {
            xbU7b.eLbhX59K();
        }
        return Unit.INSTANCE;
    }

    public final void yxejkub(com.paytm.scannerx.scan.XbU7b xbU7b) {
        this.qLLw0g = xbU7b;
    }

    public final com.paytm.scannerx.scan.XbU7b zPJpxWz() {
        return this.qLLw0g;
    }
}
