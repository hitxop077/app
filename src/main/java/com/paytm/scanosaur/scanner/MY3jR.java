package com.paytm.scanosaur.scanner;

import android.net.Uri;
import android.util.Size;
import androidx.lifecycle.H8UuVVi;
import androidx.lifecycle.JQAVH;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import androidx.lifecycle.YcaGN;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final com.paytm.scanosaur.camera.core.RFQ3AA8 aXYSYCVY;
    public final com.paytm.scannerx.usecase.MY3jR dUI84;
    public final p134eb.MY3jR eLbhX59K;
    public final com.paytm.scanosaur.camera.core.LNd998w eszJ2B0a;
    public final com.paytm.scannerx.scan.barcode.MY3jR ivfTYNl;
    public final com.paytm.scanosaur.analyzer.barcode.MY3jR oZ7qYn;
    public final p011a7.AAnYcst osx7Pl0E;
    public IDClkQ0 q1ORKN;
    public IDClkQ0 qLLw0g;
    public final UjGBKKw rjljd6i;
    public IDClkQ0 uTIfLNK0;
    public final com.paytm.scanosaur.analyzer.AAnYcst zDWsfFRp;
    public R6.MY3jR zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(T6.AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(((T6.AAnYcst) this.L$0) == T6.AAnYcst.STREAMING);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        int label;

        /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1222MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ VI3TfJlk $lifecycle;
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1223MY3jR extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ MY3jR this$0;

                /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$AAnYcst */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class AAnYcst extends SuspendLambda implements Function2 {
                    int label;
                    final /* synthetic */ MY3jR this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AAnYcst(MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
                        super(2, continuation);
                        this.this$0 = mY3jR;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AAnYcst(this.this$0, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        R6.MY3jR mY3jRQ1ORKN = this.this$0.q1ORKN();
                        if (mY3jRQ1ORKN != null) {
                            mY3jRQ1ORKN.zDWsfFRp();
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                        return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1224MY3jR extends SuspendLambda implements Function2 {
                    /* synthetic */ Object L$0;
                    int label;

                    public C1224MY3jR(Continuation<? super C1224MY3jR> continuation) {
                        super(2, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C1224MY3jR c1224MY3jR = new C1224MY3jR(continuation);
                        c1224MY3jR.L$0 = obj;
                        return c1224MY3jR;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(T6.AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
                        return ((C1224MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(((T6.AAnYcst) this.L$0) == T6.AAnYcst.STREAMING);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1223MY3jR(MY3jR mY3jR, Continuation<? super C1223MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = mY3jR;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C1223MY3jR(this.this$0, continuation);
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x006c, code lost:
                
                    if (kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6) == r0) goto L20;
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
                        r2 = 0
                        r3 = 3
                        r4 = 2
                        r5 = 1
                        if (r1 == 0) goto L26
                        if (r1 == r5) goto L22
                        if (r1 == r4) goto L1e
                        if (r1 != r3) goto L16
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L6f
                    L16:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r0)
                        throw r7
                    L1e:
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L50
                    L22:
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L38
                    L26:
                        kotlin.ResultKt.throwOnFailure(r7)
                        com.paytm.scanosaur.scanner.MY3jR r7 = r6.this$0
                        com.paytm.scannerx.usecase.MY3jR r7 = com.paytm.scanosaur.scanner.MY3jR.aXYSYCVY(r7)
                        r6.label = r5
                        java.lang.Object r7 = r7.eszJ2B0a(r6)
                        if (r7 != r0) goto L38
                        goto L6e
                    L38:
                        com.paytm.scanosaur.scanner.MY3jR r7 = r6.this$0
                        com.paytm.scanosaur.camera.core.RFQ3AA8 r7 = com.paytm.scanosaur.scanner.MY3jR.zDWsfFRp(r7)
                        kotlinx.coroutines.flow.CWlPQz9u r7 = r7.jdF33N()
                        com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$MY3jR r1 = new com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$MY3jR
                        r1.<init>(r2)
                        r6.label = r4
                        java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r7, r1, r6)
                        if (r7 != r0) goto L50
                        goto L6e
                    L50:
                        com.paytm.scanosaur.scanner.MY3jR r7 = r6.this$0
                        com.paytm.scanosaur.camera.core.RFQ3AA8 r7 = com.paytm.scanosaur.scanner.MY3jR.zDWsfFRp(r7)
                        r7.mK94T(r5)
                        com.paytm.scanosaur.scanner.MY3jR r7 = r6.this$0
                        kotlinx.coroutines.UjGBKKw r7 = com.paytm.scanosaur.scanner.MY3jR.osx7Pl0E(r7)
                        com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$AAnYcst r1 = new com.paytm.scanosaur.scanner.MY3jR$LNd998w$MY3jR$MY3jR$AAnYcst
                        com.paytm.scanosaur.scanner.MY3jR r4 = r6.this$0
                        r1.<init>(r4, r2)
                        r6.label = r3
                        java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                        if (r7 != r0) goto L6f
                    L6e:
                        return r0
                    L6f:
                        kotlin.Unit r7 = kotlin.Unit.INSTANCE
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.paytm.scanosaur.scanner.MY3jR.LNd998w.C1222MY3jR.C1223MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C1223MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1222MY3jR(VI3TfJlk vI3TfJlk, MY3jR mY3jR, Continuation<? super C1222MY3jR> continuation) {
                super(2, continuation);
                this.$lifecycle = vI3TfJlk;
                this.this$0 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1222MY3jR c1222MY3jR = new C1222MY3jR(this.$lifecycle, this.this$0, continuation);
                c1222MY3jR.Z$0 = ((Boolean) obj).booleanValue();
                return c1222MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (this.Z$0) {
                        VI3TfJlk vI3TfJlk = this.$lifecycle;
                        VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.RESUMED;
                        C1223MY3jR c1223MY3jR = new C1223MY3jR(this.this$0, null);
                        this.label = 1;
                        if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c1223MY3jR, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((C1222MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(VI3TfJlk vI3TfJlk, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new LNd998w(this.$lifecycle, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                CWlPQz9u cWlPQz9uEszJ2B0a = MY3jR.this.osx7Pl0E.zDWsfFRp().eszJ2B0a();
                C1222MY3jR c1222MY3jR = new C1222MY3jR(this.$lifecycle, MY3jR.this, null);
                this.label = 1;
                if (Lx1jI.qLLw0g(cWlPQz9uEszJ2B0a, c1222MY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1225MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C1225MY3jR(Continuation<? super C1225MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zPJpxWz(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ VI3TfJlk $lifecycle;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1226MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1226MY3jR(MY3jR mY3jR, Continuation<? super C1226MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1226MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = this.this$0;
                    this.label = 1;
                    if (mY3jR.zPJpxWz(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.rJCQt16();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1226MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(VI3TfJlk vI3TfJlk, MY3jR mY3jR, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$lifecycle = vI3TfJlk;
            this.this$0 = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$lifecycle, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk = this.$lifecycle;
                VI3TfJlk.AAnYcst aAnYcst = VI3TfJlk.AAnYcst.STARTED;
                C1226MY3jR c1226MY3jR = new C1226MY3jR(this.this$0, null);
                this.label = 1;
                if (YcaGN.eszJ2B0a(vI3TfJlk, aAnYcst, c1226MY3jR, this) == coroutine_suspended) {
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
        /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = MY3jR.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Z6.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.mTWLV((Z6.AAnYcst) this.L$0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ M6.LNd998w.RFQ3AA8 $scanFormat;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Uri uri, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$scanFormat = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new XbU7b(this.$uri, this.$scanFormat, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objAXYSYCVY;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                I0.MY3jR mY3jREszJ2B0a = MY3jR.this.qLLw0g().eszJ2B0a(this.$uri);
                com.paytm.scannerx.scan.barcode.MY3jR mY3jR = MY3jR.this.ivfTYNl;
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(com.paytm.scanosaur.camera.core.LNd998w cameraController, com.paytm.scanosaur.camera.core.RFQ3AA8 cameraManager, p134eb.MY3jR createInputImageFromUriUseCaseProvider, com.paytm.scanosaur.analyzer.AAnYcst scanosaurImageAnalyzer, com.paytm.scannerx.scan.barcode.MY3jR barcodeScanner, p011a7.AAnYcst scannerSpecification, com.paytm.scannerx.usecase.MY3jR awaitDarknessInImageUseCase, com.paytm.scanosaur.analyzer.barcode.MY3jR imageBarcodeAnalyzer, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(createInputImageFromUriUseCaseProvider, "createInputImageFromUriUseCaseProvider");
        Intrinsics.checkNotNullParameter(scanosaurImageAnalyzer, "scanosaurImageAnalyzer");
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        Intrinsics.checkNotNullParameter(scannerSpecification, "scannerSpecification");
        Intrinsics.checkNotNullParameter(awaitDarknessInImageUseCase, "awaitDarknessInImageUseCase");
        Intrinsics.checkNotNullParameter(imageBarcodeAnalyzer, "imageBarcodeAnalyzer");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = cameraController;
        this.aXYSYCVY = cameraManager;
        this.eLbhX59K = createInputImageFromUriUseCaseProvider;
        this.zDWsfFRp = scanosaurImageAnalyzer;
        this.ivfTYNl = barcodeScanner;
        this.osx7Pl0E = scannerSpecification;
        this.dUI84 = awaitDarknessInImageUseCase;
        this.oZ7qYn = imageBarcodeAnalyzer;
        this.rjljd6i = ioDispatcher;
    }

    public final Object jAM6dcNA(Uri uri, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        return HicDZW.dUI84(this.rjljd6i, new XbU7b(uri, rfq3aa8, null), continuation);
    }

    public final void mTWLV(Z6.AAnYcst aAnYcst) {
        R6.MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(aAnYcst);
        }
    }

    public final void n84TFkA9() {
        this.eszJ2B0a.rjljd6i();
        IDClkQ0 iDClkQ0 = this.qLLw0g;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        IDClkQ0 iDClkQ1 = this.q1ORKN;
        if (iDClkQ1 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
        IDClkQ0 iDClkQ2 = this.uTIfLNK0;
        if (iDClkQ2 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ2, null, 1, null);
        }
    }

    public final void oyaOvpOs(CameraPreviewView previewView, RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(previewView, "previewView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        yxejkub(lifecycleOwner.getLifecycle());
        uTIfLNK0(lifecycleOwner.getLifecycle());
        this.aXYSYCVY.hOK23P5(this.zDWsfFRp);
        this.eszJ2B0a.eLbhX59K(lifecycleOwner);
        previewView.setCameraController(this.eszJ2B0a);
        uYRSwDm(lifecycleOwner.getLifecycle());
    }

    public final R6.MY3jR q1ORKN() {
        return this.zPJpxWz;
    }

    public final com.paytm.scannerx.usecase.N1vNRFSd qLLw0g() {
        Object obj = this.eLbhX59K.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (com.paytm.scannerx.usecase.N1vNRFSd) obj;
    }

    public final void rJCQt16() {
        R6.MY3jR mY3jR = this.zPJpxWz;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
        Size size = (Size) this.aXYSYCVY.eTQUrp().getValue();
        if (size != null) {
            I6.RFQ3AA8.eszJ2B0a().uTIfLNK0(size.getWidth(), size.getHeight());
        }
    }

    public final void rtsRj(R6.MY3jR mY3jR) {
        this.zPJpxWz = mY3jR;
    }

    public final void uTIfLNK0(VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.q1ORKN;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.q1ORKN = Lx1jI.ydGaB1bU(JQAVH.eszJ2B0a(Lx1jI.sgXstV(Lx1jI.rrOpSI(this.oZ7qYn.aXYSYCVY(), new RFQ3AA8(null)), this.rjljd6i), vI3TfJlk, VI3TfJlk.AAnYcst.STARTED), H8UuVVi.eszJ2B0a(vI3TfJlk));
    }

    public final void uYRSwDm(VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.uTIfLNK0;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.uTIfLNK0 = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), null, null, new LNd998w(vI3TfJlk, null), 3, null);
    }

    public final void yxejkub(VI3TfJlk vI3TfJlk) {
        IDClkQ0 iDClkQ0 = this.qLLw0g;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.qLLw0g = kotlinx.coroutines.Lx1jI.zDWsfFRp(H8UuVVi.eszJ2B0a(vI3TfJlk), this.rjljd6i, null, new N1vNRFSd(vI3TfJlk, this, null), 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (r7.bsO5Vo(r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.paytm.scanosaur.scanner.MY3jR.C1225MY3jR
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.scanosaur.scanner.MY3jR$MY3jR r0 = (com.paytm.scanosaur.scanner.MY3jR.C1225MY3jR) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scanosaur.scanner.MY3jR$MY3jR r0 = new com.paytm.scanosaur.scanner.MY3jR$MY3jR
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3d
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L64
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            com.paytm.scanosaur.scanner.MY3jR r2 = (com.paytm.scanosaur.scanner.MY3jR) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.paytm.scanosaur.camera.core.RFQ3AA8 r7 = r6.aXYSYCVY
            kotlinx.coroutines.flow.CWlPQz9u r7 = r7.jdF33N()
            com.paytm.scanosaur.scanner.MY3jR$AAnYcst r2 = new com.paytm.scanosaur.scanner.MY3jR$AAnYcst
            r2.<init>(r3)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r7, r2, r0)
            if (r7 != r1) goto L56
            goto L63
        L56:
            r2 = r6
        L57:
            com.paytm.scanosaur.camera.core.RFQ3AA8 r7 = r2.aXYSYCVY
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.bsO5Vo(r0)
            if (r7 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scanosaur.scanner.MY3jR.zPJpxWz(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
