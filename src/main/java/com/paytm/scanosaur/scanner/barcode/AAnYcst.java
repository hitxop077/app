package com.paytm.scanosaur.scanner.barcode;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.selects.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final p134eb.MY3jR aXYSYCVY;
    public final p134eb.MY3jR eLbhX59K;
    public final Z6.LNd998w eszJ2B0a;
    public final QLaNltKD zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.scanosaur.scanner.barcode.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1227AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C1227AAnYcst(Continuation<? super C1227AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.eLbhX59K(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.ivfTYNl(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Z6.LNd998w.values().length];
            try {
                iArr[Z6.LNd998w.ZXING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Z6.LNd998w.MLKIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Z6.LNd998w.ZXING_AND_MLKIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Z6.N1vNRFSd n1vNRFSd, Continuation<? super Z6.N1vNRFSd> continuation) {
            return ((N1vNRFSd) create(n1vNRFSd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Z6.N1vNRFSd) this.L$0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ M6.LNd998w.RFQ3AA8 $format;
        final /* synthetic */ U6.MY3jR $imageFrame;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(U6.MY3jR mY3jR, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$imageFrame = mY3jR;
            this.$format = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new RFQ3AA8(this.$imageFrame, this.$format, continuation);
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
            AAnYcst aAnYcst = AAnYcst.this;
            U6.MY3jR mY3jR = this.$imageFrame;
            M6.LNd998w.RFQ3AA8 rfq3aa8 = this.$format;
            this.label = 1;
            Object objZDWsfFRp = aAnYcst.zDWsfFRp(mY3jR, rfq3aa8, this);
            return objZDWsfFRp == coroutine_suspended ? coroutine_suspended : objZDWsfFRp;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Z6.N1vNRFSd> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AAnYcst.this.zDWsfFRp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ M6.LNd998w.RFQ3AA8 $format;
        final /* synthetic */ U6.MY3jR $imageFrame;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(U6.MY3jR mY3jR, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$imageFrame = mY3jR;
            this.$format = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(this.$imageFrame, this.$format, continuation);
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
            AAnYcst aAnYcst = AAnYcst.this;
            U6.MY3jR mY3jR = this.$imageFrame;
            M6.LNd998w.RFQ3AA8 rfq3aa8 = this.$format;
            this.label = 1;
            Object objIvfTYNl = aAnYcst.ivfTYNl(mY3jR, rfq3aa8, this);
            return objIvfTYNl == coroutine_suspended ? coroutine_suspended : objIvfTYNl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Z6.N1vNRFSd> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Z6.LNd998w preferredScanner, p134eb.MY3jR mlkitBarcodeScannerProvider, p134eb.MY3jR zxingBarcodeScannerProvider, UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(preferredScanner, "preferredScanner");
        Intrinsics.checkNotNullParameter(mlkitBarcodeScannerProvider, "mlkitBarcodeScannerProvider");
        Intrinsics.checkNotNullParameter(zxingBarcodeScannerProvider, "zxingBarcodeScannerProvider");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eszJ2B0a = preferredScanner;
        this.aXYSYCVY = mlkitBarcodeScannerProvider;
        this.eLbhX59K = zxingBarcodeScannerProvider;
        this.zDWsfFRp = YcaGN.eszJ2B0a(dispatcher.plus(S104V.aXYSYCVY(null, 1, null)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object eLbhX59K(U6.MY3jR mY3jR, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        C1227AAnYcst c1227AAnYcst;
        ZTkvew3 zTkvew3AXYSYCVY;
        ZTkvew3 zTkvew3;
        if (continuation instanceof C1227AAnYcst) {
            c1227AAnYcst = (C1227AAnYcst) continuation;
            int i10 = c1227AAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1227AAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                c1227AAnYcst = new C1227AAnYcst(continuation);
            }
        } else {
            c1227AAnYcst = new C1227AAnYcst(continuation);
        }
        Object obj = c1227AAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1227AAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            int i12 = MY3jR.eszJ2B0a[this.eszJ2B0a.ordinal()];
            if (i12 == 1) {
                c1227AAnYcst.label = 1;
                Object objIvfTYNl = ivfTYNl(mY3jR, rfq3aa8, c1227AAnYcst);
                if (objIvfTYNl != coroutine_suspended) {
                    return objIvfTYNl;
                }
            } else if (i12 == 2) {
                c1227AAnYcst.label = 2;
                Object objZDWsfFRp = zDWsfFRp(mY3jR, rfq3aa8, c1227AAnYcst);
                if (objZDWsfFRp != coroutine_suspended) {
                    return objZDWsfFRp;
                }
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                ZTkvew3 zTkvew3AXYSYCVY2 = Lx1jI.aXYSYCVY(this.zDWsfFRp, null, null, new RFQ3AA8(mY3jR, rfq3aa8, null), 3, null);
                zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY(this.zDWsfFRp, null, null, new XbU7b(mY3jR, rfq3aa8, null), 3, null);
                JQAVH jqavh = new JQAVH(c1227AAnYcst.get$context());
                jqavh.dUI84(zTkvew3AXYSYCVY2.f4bPf(), new LNd998w(null));
                jqavh.dUI84(zTkvew3AXYSYCVY.f4bPf(), new N1vNRFSd(null));
                c1227AAnYcst.L$0 = zTkvew3AXYSYCVY2;
                c1227AAnYcst.L$1 = zTkvew3AXYSYCVY;
                c1227AAnYcst.label = 3;
                Object objYxejkub = jqavh.yxejkub(c1227AAnYcst);
                if (objYxejkub != coroutine_suspended) {
                    obj = objYxejkub;
                    zTkvew3 = zTkvew3AXYSYCVY2;
                }
            }
            return coroutine_suspended;
        }
        if (i11 == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i11 == 2) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            if (i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        zTkvew3AXYSYCVY = (ZTkvew3) c1227AAnYcst.L$1;
        zTkvew3 = (ZTkvew3) c1227AAnYcst.L$0;
        ResultKt.throwOnFailure(obj);
        Z6.N1vNRFSd n1vNRFSd = (Z6.N1vNRFSd) obj;
        if (n1vNRFSd != null) {
            IDClkQ0.MY3jR.eszJ2B0a(zTkvew3, null, 1, null);
            IDClkQ0.MY3jR.eszJ2B0a(zTkvew3AXYSYCVY, null, 1, null);
            return n1vNRFSd;
        }
        boolean zYxejkub = zTkvew3.yxejkub();
        c1227AAnYcst.L$0 = null;
        c1227AAnYcst.L$1 = null;
        if (zYxejkub) {
            c1227AAnYcst.label = 4;
            Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(c1227AAnYcst);
            if (objRjljd6i != coroutine_suspended) {
                return objRjljd6i;
            }
        } else {
            c1227AAnYcst.label = 5;
            Object objRjljd6i2 = zTkvew3.rjljd6i(c1227AAnYcst);
            if (objRjljd6i2 != coroutine_suspended) {
                return objRjljd6i2;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(U6.MY3jR mY3jR, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        GU39Hcg gU39Hcg;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Result.Companion companion = Result.INSTANCE;
            com.paytm.scanosaur.scanner.barcode.MY3jR mY3jR2 = (com.paytm.scanosaur.scanner.barcode.MY3jR) this.eLbhX59K.get();
            gU39Hcg.label = 1;
            Object objEszJ2B0a = mY3jR2.eszJ2B0a(mY3jR, rfq3aa8, gU39Hcg);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                return null;
            }
            return objM429constructorimpl;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(U6.MY3jR mY3jR, M6.LNd998w.RFQ3AA8 rfq3aa8, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Result.Companion companion = Result.INSTANCE;
            com.paytm.scanosaur.scanner.barcode.MY3jR mY3jR2 = (com.paytm.scanosaur.scanner.barcode.MY3jR) this.aXYSYCVY.get();
            w7Cnq5.label = 1;
            Object objEszJ2B0a = mY3jR2.eszJ2B0a(mY3jR, rfq3aa8, w7Cnq5);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                return null;
            }
            return objM429constructorimpl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Z6.N1vNRFSd n1vNRFSd, Continuation<? super Z6.N1vNRFSd> continuation) {
            return ((LNd998w) create(n1vNRFSd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return (Z6.N1vNRFSd) this.L$0;
            }
            throw new IllegalStateException(DxFIWmn.UZlkjEKkkf);
        }
    }
}
