package com.paytm.scannerx.analyzer.camera.image;

import M6.LNd998w;
import android.graphics.Point;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends E6.AAnYcst {
    public final AliKj1I dUI84;
    public final com.paytm.scannerx.scan.barcode.MY3jR eLbhX59K;
    public int ivfTYNl;
    public final HicDZW oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public final Function0 zDWsfFRp;
    public static final C1193MY3jR zPJpxWz = new C1193MY3jR(null);
    public static final P6.MY3jR qLLw0g = new P6.MY3jR("BarcodeAnalyzer");

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        int I$0;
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
            return MY3jR.this.eszJ2B0a(null, this);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.camera.image.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1193MY3jR {
        public /* synthetic */ C1193MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1193MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ E6.AAnYcst.MY3jR $image;
        final /* synthetic */ int $mlkitRotation;
        final /* synthetic */ Object $result;
        int label;
        final /* synthetic */ MY3jR this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj, E6.AAnYcst.MY3jR mY3jR, MY3jR mY3jR2, int i10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$result = obj;
            this.$image = mY3jR;
            this.this$0 = mY3jR2;
            this.$mlkitRotation = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$result, this.$image, this.this$0, this.$mlkitRotation, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = this.$result;
                if (Result.m435isFailureimpl(obj2)) {
                    obj2 = null;
                }
                J6.RFQ3AA8 rfq3aa8 = (J6.RFQ3AA8) obj2;
                if (rfq3aa8 != null) {
                    List<F0.MY3jR> listAXYSYCVY = rfq3aa8.aXYSYCVY();
                    MY3jR mY3jR = this.this$0;
                    E6.AAnYcst.MY3jR mY3jR2 = this.$image;
                    int i11 = this.$mlkitRotation;
                    ArrayList arrayList = new ArrayList();
                    for (F0.MY3jR mY3jR3 : listAXYSYCVY) {
                        Point[] pointArrEszJ2B0a = mY3jR3.eszJ2B0a();
                        if (pointArrEszJ2B0a != null) {
                            pointArrEszJ2B0a = mY3jR.zPJpxWz(pointArrEszJ2B0a, mY3jR2.ivfTYNl(), mY3jR2.eszJ2B0a(), i11);
                        }
                        String strELbhX59K = mY3jR3.eLbhX59K();
                        J6.MY3jR mY3jR4 = strELbhX59K == null ? null : new J6.MY3jR(strELbhX59K, mY3jR3.aXYSYCVY(), pointArrEszJ2B0a);
                        if (mY3jR4 != null) {
                            arrayList.add(mY3jR4);
                        }
                    }
                    J6.AAnYcst.MY3jR mY3jRELbhX59K = I6.RFQ3AA8.eszJ2B0a().eLbhX59K(rfq3aa8.eszJ2B0a(), new J6.AAnYcst.RFQ3AA8(this.$image.ivfTYNl(), this.$image.eszJ2B0a()));
                    AliKj1I aliKj1I = this.this$0.dUI84;
                    J6.AAnYcst aAnYcst = new J6.AAnYcst(arrayList, mY3jRELbhX59K);
                    this.label = 1;
                    if (aliKj1I.emit(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(this.$result);
                    if (thM432exceptionOrNullimpl != null) {
                        I6.RFQ3AA8.eszJ2B0a().aXYSYCVY(thM432exceptionOrNullimpl);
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ MY3jR(com.paytm.scannerx.scan.barcode.MY3jR mY3jR, Function0 function0, UjGBKKw ujGBKKw, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(mY3jR, function0, ujGBKKw, (i12 & 8) != 0 ? 0 : i10, (i12 & 16) != 0 ? 0 : i11);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // E6.AAnYcst
    public Object eszJ2B0a(E6.AAnYcst.MY3jR mY3jR, Continuation continuation) {
        AAnYcst aAnYcst;
        MY3jR mY3jR2;
        E6.AAnYcst.MY3jR mY3jR3;
        int i10;
        Object value;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i11 = aAnYcst.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i11 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = aAnYcst.label;
        if (i12 == 0) {
            ResultKt.throwOnFailure(obj);
            int iELbhX59K = mY3jR.eLbhX59K();
            this.rjljd6i = iELbhX59K;
            qLLw0g.aXYSYCVY("Frame rotation: " + iELbhX59K + "° → ML Kit rotation: 90°");
            I0.MY3jR mY3jRELbhX59K = I0.MY3jR.eLbhX59K(mY3jR.aXYSYCVY(), 90);
            Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "fromMediaImage(...)");
            com.paytm.scannerx.scan.barcode.MY3jR mY3jR4 = this.eLbhX59K;
            LNd998w.RFQ3AA8 rfq3aa8 = (LNd998w.RFQ3AA8) this.zDWsfFRp.invoke();
            aAnYcst.L$0 = this;
            aAnYcst.L$1 = mY3jR;
            aAnYcst.I$0 = 90;
            aAnYcst.label = 1;
            Object objAXYSYCVY = mY3jR4.aXYSYCVY(mY3jRELbhX59K, rfq3aa8, aAnYcst);
            if (objAXYSYCVY == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR2 = this;
            mY3jR3 = mY3jR;
            i10 = 90;
            value = objAXYSYCVY;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = aAnYcst.I$0;
            E6.AAnYcst.MY3jR mY3jR5 = (E6.AAnYcst.MY3jR) aAnYcst.L$1;
            MY3jR mY3jR6 = (MY3jR) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
            i10 = i13;
            value = ((Result) obj).getValue();
            mY3jR2 = mY3jR6;
            mY3jR3 = mY3jR5;
        }
        Lx1jI.zDWsfFRp(mY3jR2.ivfTYNl(), null, null, new RFQ3AA8(value, mY3jR3, mY3jR2, i10, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // E6.AAnYcst
    public boolean osx7Pl0E() {
        return ((Number) this.dUI84.zDWsfFRp().getValue()).intValue() != 0;
    }

    public final void qLLw0g(int i10, int i11) {
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        qLLw0g.aXYSYCVY("Preview dimensions updated: " + i10 + "x" + i11);
    }

    public final HicDZW rjljd6i() {
        return this.oZ7qYn;
    }

    public final Point[] zPJpxWz(Point[] pointArr, int i10, int i11, int i12) {
        if (this.ivfTYNl <= 0 || this.osx7Pl0E <= 0) {
            P6.MY3jR.ivfTYNl(qLLw0g, "Preview dimensions not set, returning raw points", null, 2, null);
            return pointArr;
        }
        P6.MY3jR mY3jR = qLLw0g;
        mY3jR.aXYSYCVY("Using universal solution: ML Kit 90° + SWAPPED dimensions for rotation " + this.rjljd6i + "°");
        int i13 = this.ivfTYNl;
        float f10 = (float) i11;
        float f11 = ((float) i13) / f10;
        int i14 = this.osx7Pl0E;
        float f12 = i10;
        float f13 = i14 / f12;
        float f14 = f10 * f13;
        float f15 = f12 * f13;
        int i15 = (int) ((i13 - f14) / 2.0f);
        int i16 = (int) ((i14 - f15) / 2.0f);
        mY3jR.aXYSYCVY(StringsKt.trimIndent("\n            === COORDINATE TRANSFORMATION ===\n            Rotation: " + i12 + "°\n            RD: " + this.rjljd6i + "°\n            Physical Image: " + i10 + "x" + i11 + "\n            Effective Image (after rotation): " + i11 + "x" + i10 + "\n            Preview: " + i13 + "x" + i14 + "\n            Scale X: " + f11 + ", Scale Y: " + f13 + "\n            Using uniform scale: " + f13 + "\n            Scaled Image: " + ((int) f14) + "x" + ((int) f15) + "\n            Offset: (" + i15 + ", " + i16 + ")\n            ================================\n            "));
        ArrayList arrayList = new ArrayList(pointArr.length);
        for (Point point : pointArr) {
            int i17 = point.x;
            int i18 = ((int) (i17 * f13)) + i15;
            int i19 = point.y;
            int i20 = ((int) (i19 * f13)) + i16;
            qLLw0g.aXYSYCVY("Point: (" + i17 + ", " + i19 + ") -> (" + i18 + ", " + i20 + ")");
            arrayList.add(new Point(i18, i20));
        }
        return (Point[]) arrayList.toArray(new Point[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(com.paytm.scannerx.scan.barcode.MY3jR barcodeScanner, Function0 scanFormat, UjGBKKw dispatcher, int i10, int i11) {
        super(dispatcher);
        Intrinsics.checkNotNullParameter(barcodeScanner, "barcodeScanner");
        Intrinsics.checkNotNullParameter(scanFormat, "scanFormat");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.eLbhX59K = barcodeScanner;
        this.zDWsfFRp = scanFormat;
        this.ivfTYNl = i10;
        this.osx7Pl0E = i11;
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 64, kotlinx.coroutines.channels.MY3jR.SUSPEND);
        this.dUI84 = aliKj1IEszJ2B0a;
        this.oZ7qYn = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a);
        this.rjljd6i = -1;
    }
}
