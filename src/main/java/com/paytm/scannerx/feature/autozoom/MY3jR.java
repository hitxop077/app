package com.paytm.scannerx.feature.autozoom;

import M6.LNd998w;
import com.paytm.scannerx.usecase.JQAVH;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends com.paytm.scannerx.feature.MY3jR {
    public static final C1203MY3jR zPJpxWz = new C1203MY3jR(null);
    public final JQAVH dUI84;
    public final LNd998w.AAnYcst eLbhX59K;
    public final com.paytm.scannerx.camera.RFQ3AA8 ivfTYNl;
    public final p134eb.MY3jR oZ7qYn;
    public final M6.MY3jR osx7Pl0E;
    public final float rjljd6i;
    public final com.paytm.scannerx.feature.autozoom.AAnYcst zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst implements HicDZW {
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ MY3jR vo5p9AUA;

        /* JADX INFO: renamed from: com.paytm.scannerx.feature.autozoom.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1201MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ MY3jR vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.scannerx.feature.autozoom.MY3jR$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1202MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1202MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C1201MY3jR.this.emit(null, this);
                }
            }

            public C1201MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, MY3jR mY3jR) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1202MY3jR c1202MY3jR;
                if (continuation instanceof C1202MY3jR) {
                    c1202MY3jR = (C1202MY3jR) continuation;
                    int i10 = c1202MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1202MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1202MY3jR = new C1202MY3jR(continuation);
                    }
                } else {
                    c1202MY3jR = new C1202MY3jR(continuation);
                }
                Object obj2 = c1202MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1202MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Float fBoxFloat = Boxing.boxFloat(this.vo5p9AUA.dUI84(((Number) obj).floatValue()));
                    c1202MY3jR.label = 1;
                    if (jqavh.emit(fBoxFloat, c1202MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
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

        public AAnYcst(HicDZW hicDZW, MY3jR mY3jR) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = mY3jR;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new C1201MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.feature.autozoom.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1203MY3jR {
        public /* synthetic */ C1203MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1203MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.JQAVH {
        public RFQ3AA8() {
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return eszJ2B0a(((Number) obj).floatValue(), continuation);
        }

        public final Object eszJ2B0a(float f10, Continuation continuation) {
            MY3jR.this.zPJpxWz(f10);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(LNd998w.AAnYcst autoZoomFeatureConfig, com.paytm.scannerx.feature.autozoom.AAnYcst autoZoomRequestWatcher, com.paytm.scannerx.camera.RFQ3AA8 cameraManager, M6.MY3jR cameraSpecification, JQAVH getMinMaxZoomRatio, p134eb.MY3jR currentEventListenerProvider) {
        super(autoZoomFeatureConfig.eszJ2B0a());
        Intrinsics.checkNotNullParameter(autoZoomFeatureConfig, "autoZoomFeatureConfig");
        Intrinsics.checkNotNullParameter(autoZoomRequestWatcher, "autoZoomRequestWatcher");
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        Intrinsics.checkNotNullParameter(cameraSpecification, "cameraSpecification");
        Intrinsics.checkNotNullParameter(getMinMaxZoomRatio, "getMinMaxZoomRatio");
        Intrinsics.checkNotNullParameter(currentEventListenerProvider, "currentEventListenerProvider");
        this.eLbhX59K = autoZoomFeatureConfig;
        this.zDWsfFRp = autoZoomRequestWatcher;
        this.ivfTYNl = cameraManager;
        this.osx7Pl0E = cameraSpecification;
        this.dUI84 = getMinMaxZoomRatio;
        this.oZ7qYn = currentEventListenerProvider;
        this.rjljd6i = rjljd6i();
    }

    public final float dUI84(float f10) {
        oZ7qYn(f10);
        return RangesKt.coerceAtLeast(f10, this.rjljd6i);
    }

    @Override // com.paytm.scannerx.feature.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        Object objCollect = new AAnYcst(this.zDWsfFRp.eszJ2B0a(), this).collect(new RFQ3AA8(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void oZ7qYn(float f10) {
        D6.AAnYcst aAnYcst = (D6.AAnYcst) this.oZ7qYn.get();
        if (aAnYcst != null) {
            aAnYcst.ivfTYNl(f10);
        }
        ClosedRange closedRangeInvoke = this.dUI84.invoke();
        if (closedRangeInvoke != null) {
            I6.RFQ3AA8.eszJ2B0a().zPJpxWz(new J6.AAnYcst.C0088AAnYcst(f10, closedRangeInvoke));
        }
    }

    public final float rjljd6i() {
        M6.MY3jR.RFQ3AA8 rfq3aa8EszJ2B0a = this.osx7Pl0E.eszJ2B0a();
        if (rfq3aa8EszJ2B0a instanceof M6.MY3jR.RFQ3AA8.C0120MY3jR) {
            return ((M6.MY3jR.RFQ3AA8.C0120MY3jR) rfq3aa8EszJ2B0a).getValue();
        }
        if (rfq3aa8EszJ2B0a == null) {
            return 1.0f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void zPJpxWz(float f10) {
        this.ivfTYNl.mK94T(new M6.MY3jR.RFQ3AA8.C0120MY3jR(f10));
    }
}
