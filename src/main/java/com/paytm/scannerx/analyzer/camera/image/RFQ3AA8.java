package com.paytm.scannerx.analyzer.camera.image;

import J6.N1vNRFSd;
import android.util.Log;
import com.paytm.scannerx.scan.text.XbU7b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends E6.AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final P6.MY3jR zPJpxWz = new P6.MY3jR("ImageTextRecognitionAnalyzer");
    public long dUI84;
    public final XbU7b eLbhX59K;
    public final AliKj1I ivfTYNl;
    public int oZ7qYn;
    public final HicDZW osx7Pl0E;
    public final M6.RFQ3AA8 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RFQ3AA8 eszJ2B0a(XbU7b textRecognitionScanner, M6.RFQ3AA8 textScannerConfig, UjGBKKw dispatcher) {
            Intrinsics.checkNotNullParameter(textRecognitionScanner, "textRecognitionScanner");
            Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            return new RFQ3AA8(textRecognitionScanner, textScannerConfig, dispatcher);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.camera.image.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1194RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ E6.AAnYcst.MY3jR $image;
        final /* synthetic */ Object $result;
        Object L$0;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1194RFQ3AA8(Object obj, E6.AAnYcst.MY3jR mY3jR, RFQ3AA8 rfq3aa8, Continuation<? super C1194RFQ3AA8> continuation) {
            super(2, continuation);
            this.$result = obj;
            this.$image = mY3jR;
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1194RFQ3AA8(this.$result, this.$image, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            J6.XbU7b xbU7b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$result;
                if (Result.m435isFailureimpl(obj2)) {
                    obj2 = null;
                }
                J6.XbU7b xbU7b2 = (J6.XbU7b) obj2;
                if (xbU7b2 != null) {
                    J6.AAnYcst.MY3jR mY3jRELbhX59K = I6.RFQ3AA8.eszJ2B0a().eLbhX59K(xbU7b2.eszJ2B0a(), new J6.AAnYcst.RFQ3AA8(this.$image.ivfTYNl(), this.$image.eszJ2B0a()));
                    this.this$0.oZ7qYn = 0;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(xbU7b2.ivfTYNl(), xbU7b2.eLbhX59K(), true, mY3jRELbhX59K, xbU7b2.zDWsfFRp(), Boxing.boxFloat(XbU7b.zPJpxWz.eLbhX59K()));
                    AliKj1I aliKj1I = this.this$0.ivfTYNl;
                    this.L$0 = xbU7b2;
                    this.label = 1;
                    if (aliKj1I.emit(n1vNRFSd, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    xbU7b = xbU7b2;
                } else {
                    this.this$0.oZ7qYn++;
                    int unused = this.this$0.oZ7qYn;
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(this.$result);
                    if (thM432exceptionOrNullimpl != null) {
                        I6.RFQ3AA8.eszJ2B0a().aXYSYCVY(thM432exceptionOrNullimpl);
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xbU7b = (J6.XbU7b) this.L$0;
            ResultKt.throwOnFailure(obj);
            xbU7b.ivfTYNl();
            Boxing.boxInt(Log.d("ImageTextRecognition", "📊 ANALYTICS - confidence: " + xbU7b.aXYSYCVY() + ", sampleCount: " + xbU7b.zDWsfFRp()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1194RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(XbU7b textRecognitionScanner, M6.RFQ3AA8 textScannerConfig, UjGBKKw dispatcher) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(textRecognitionScanner, "textRecognitionScanner");
        Intrinsics.checkNotNullParameter(textScannerConfig, "textScannerConfig");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eLbhX59K = textRecognitionScanner;
        this.zDWsfFRp = textScannerConfig;
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 64, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.ivfTYNl = aliKj1IEszJ2B0a;
        this.osx7Pl0E = Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E6.AAnYcst
    public Object eszJ2B0a(E6.AAnYcst.MY3jR mY3jR, Continuation continuation) {
        AAnYcst aAnYcst;
        Object objNyeBEo;
        RFQ3AA8 rfq3aa8;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.dUI84 < this.zDWsfFRp.c1pvtY()) {
                if (this.zDWsfFRp.yxejkub()) {
                    this.zDWsfFRp.c1pvtY();
                }
                return Unit.INSTANCE;
            }
            if (this.oZ7qYn >= this.zDWsfFRp.mTWLV()) {
                this.zDWsfFRp.yxejkub();
                return Unit.INSTANCE;
            }
            this.dUI84 = jCurrentTimeMillis;
            I0.MY3jR mY3jRELbhX59K = mY3jR.zDWsfFRp() == null ? I0.MY3jR.eLbhX59K(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K()) : I0.MY3jR.zDWsfFRp(mY3jR.aXYSYCVY(), mY3jR.eLbhX59K(), mY3jR.zDWsfFRp());
            Intrinsics.checkNotNull(mY3jRELbhX59K);
            qLLw0g(mY3jRELbhX59K);
            XbU7b xbU7b = this.eLbhX59K;
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = mY3jR;
            aAnYcst.label = 1;
            objNyeBEo = xbU7b.nyeBEo(mY3jRELbhX59K, aAnYcst);
            if (objNyeBEo == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (E6.AAnYcst.MY3jR) aAnYcst.L$1;
            rfq3aa8 = (RFQ3AA8) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            objNyeBEo = ((Result) obj).getValue();
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(rfq3aa8.ivfTYNl(), null, null, new C1194RFQ3AA8(objNyeBEo, mY3jR, rfq3aa8, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // E6.AAnYcst
    public boolean osx7Pl0E() {
        return ((Number) this.ivfTYNl.zDWsfFRp().getValue()).intValue() != 0;
    }

    public final void qLLw0g(I0.MY3jR mY3jR) {
        mY3jR.uTIfLNK0();
        mY3jR.rjljd6i();
        mY3jR.q1ORKN();
        this.zDWsfFRp.jAM6dcNA();
        int iN84TFkA9 = this.zDWsfFRp.n84TFkA9() / this.zDWsfFRp.jAM6dcNA();
        this.zDWsfFRp.yxejkub();
    }

    public final HicDZW zPJpxWz() {
        return this.osx7Pl0E;
    }
}
