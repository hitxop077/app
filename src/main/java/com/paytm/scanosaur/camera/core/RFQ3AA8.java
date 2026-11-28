package com.paytm.scanosaur.camera.core;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.SurfaceHolder;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RFQ3AA8 {
    public static final HandlerThread c1pvtY;
    public static final Handler eImdmIyv;
    public static final p195gb.N1vNRFSd mK94T;
    public static final MY3jR sMxPLer = new MY3jR(null);
    public final W6.MY3jR.RFQ3AA8 aXYSYCVY;
    public final QLaNltKD bsO5Vo;
    public final CWlPQz9u dUI84;
    public Camera eLbhX59K;
    public final Context eszJ2B0a;
    public final CWlPQz9u ivfTYNl;
    public com.paytm.scanosaur.camera.analyzer.internal.MY3jR jAM6dcNA;
    public final CWlPQz9u mTWLV;
    public final p101d7.MY3jR n84TFkA9;
    public final p071c7.MY3jR oZ7qYn;
    public final ItX6BnZf osx7Pl0E;
    public S6.MY3jR oyaOvpOs;
    public final CWlPQz9u q1ORKN;
    public final ItX6BnZf qLLw0g;
    public Integer rJCQt16;
    public final ItX6BnZf rjljd6i;
    public boolean rtsRj;
    public final ItX6BnZf uTIfLNK0;
    public final CWlPQz9u uYRSwDm;
    public final ItX6BnZf yxejkub;
    public final ItX6BnZf zDWsfFRp;
    public final CWlPQz9u zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.sMxPLer(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ float $ratio;
        final /* synthetic */ Function2<Integer, Integer, Integer> $selectZoom;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public GU39Hcg(float f10, Function2<? super Integer, ? super Integer, Integer> function2, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$ratio = f10;
            this.$selectZoom = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new GU39Hcg(this.$ratio, this.$selectZoom, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            boolean zBooleanValue = false;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Camera cameraNyeBEo = RFQ3AA8.this.nyeBEo();
                    if (cameraNyeBEo == null) {
                        return Boxing.boxBoolean(false);
                    }
                    Camera.Parameters parameters = cameraNyeBEo.getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    int iZ3luKc = RFQ3AA8.this.z3luKc(parameters, this.$ratio);
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    ZTkvew3 zTkvew3KOOHmYh = rfq3aa8.kOOHmYh(this.$selectZoom.invoke(Boxing.boxInt(((T6.RFQ3AA8) rfq3aa8.fk0tr().getValue()).aXYSYCVY()), Boxing.boxInt(iZ3luKc)).intValue());
                    this.label = 1;
                    obj = zTkvew3KOOHmYh.rjljd6i(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                zBooleanValue = ((Boolean) obj).booleanValue();
            } catch (Throwable th2) {
                RFQ3AA8.this.n84TFkA9.eLbhX59K("Error while setting zoom ratio", th2);
            }
            return Boxing.boxBoolean(zBooleanValue);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ SurfaceHolder $surfaceHolder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(SurfaceHolder surfaceHolder, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$surfaceHolder = surfaceHolder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new HicDZW(this.$surfaceHolder, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Camera cameraNyeBEo = RFQ3AA8.this.nyeBEo();
            if (cameraNyeBEo != null) {
                RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                try {
                    rfq3aa8.baBvqf(cameraNyeBEo, this.$surfaceHolder);
                } catch (Throwable th2) {
                    rfq3aa8.gOqrBax(new T6.MY3jR.C0189MY3jR(th2));
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (RFQ3AA8.this.nyeBEo() == null) {
                return Unit.INSTANCE;
            }
            if (!RFQ3AA8.this.egsKh()) {
                return Unit.INSTANCE;
            }
            RFQ3AA8.this.n84TFkA9.aXYSYCVY("stopPreview");
            if (RFQ3AA8.this.jdF33N().getValue() == T6.AAnYcst.STREAMING) {
                Camera cameraNyeBEo = RFQ3AA8.this.nyeBEo();
                if (cameraNyeBEo != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        cameraNyeBEo.stopPreview();
                        cameraNyeBEo.setPreviewDisplay(null);
                        objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m428boximpl(objM429constructorimpl);
                }
                RFQ3AA8.this.yiLiUsMh(T6.AAnYcst.IDLE);
                RFQ3AA8.this.n84TFkA9.aXYSYCVY("stopPreview: stopped");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function0 {
        public final /* synthetic */ Camera vo5p9AUA;

        public LNd998w(Camera camera) {
            this.vo5p9AUA = camera;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final W6.MY3jR invoke() {
            return RFQ3AA8.this.aXYSYCVY.eszJ2B0a(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p195gb.N1vNRFSd eszJ2B0a() {
            return RFQ3AA8.mK94T;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $enable;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(boolean z10, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$enable = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = RFQ3AA8.this.new N1vNRFSd(this.$enable, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x001f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Camera.Parameters parameters;
            List<String> supportedFlashModes;
            boolean z10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            boolean z11 = this.$enable;
            try {
                Result.Companion companion = Result.INSTANCE;
                Camera cameraNyeBEo = rfq3aa8.nyeBEo();
                if (cameraNyeBEo == null || (parameters = cameraNyeBEo.getParameters()) == null || (supportedFlashModes = parameters.getSupportedFlashModes()) == null || supportedFlashModes.size() == 0) {
                    z10 = false;
                } else {
                    String flashMode = parameters.getFlashMode();
                    z10 = true;
                    if (z11) {
                        if (Intrinsics.areEqual(flashMode, "torch")) {
                            rfq3aa8.oFBLnx7(true);
                        } else if (supportedFlashModes.contains("torch")) {
                            parameters.setFlashMode("torch");
                            cameraNyeBEo.setParameters(parameters);
                            rfq3aa8.oFBLnx7(true);
                        } else {
                            z10 = false;
                        }
                    } else if (Intrinsics.areEqual(flashMode, "off")) {
                        rfq3aa8.oFBLnx7(false);
                    } else if (supportedFlashModes.contains("off")) {
                        parameters.setFlashMode("off");
                        cameraNyeBEo.setParameters(parameters);
                        rfq3aa8.oFBLnx7(false);
                    } else {
                        z10 = false;
                    }
                }
                objM429constructorimpl = Result.m429constructorimpl(Boxing.boxBoolean(z10));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m435isFailureimpl(objM429constructorimpl) ? Boxing.boxBoolean(false) : objM429constructorimpl;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scanosaur.camera.core.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1220RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public C1220RFQ3AA8(Continuation<? super C1220RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new C1220RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (RFQ3AA8.this.nyeBEo() == null) {
                return Unit.INSTANCE;
            }
            RFQ3AA8.this.gOqrBax(T6.MY3jR.RFQ3AA8.eszJ2B0a);
            RFQ3AA8.this.ydGaB1bU();
            RFQ3AA8.this.gOqrBax(T6.MY3jR.AAnYcst.eszJ2B0a);
            RFQ3AA8.this.n84TFkA9.aXYSYCVY("closeCamera");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1220RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(int i10, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$value = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new W7Cnq5(this.$value, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(RFQ3AA8.this.wZvYQ(this.$value));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
                    this.label = 1;
                    if (rfq3aa8.sMxPLer(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                RFQ3AA8.this.gOqrBax(T6.MY3jR.N1vNRFSd.eszJ2B0a);
                Camera cameraOpen = Camera.open();
                if (cameraOpen == null) {
                    throw new IllegalArgumentException("No camera found");
                }
                RFQ3AA8.this.eLbhX59K = cameraOpen;
                RFQ3AA8.this.gOqrBax(T6.MY3jR.LNd998w.eszJ2B0a);
                RFQ3AA8.this.eImdmIyv(cameraOpen);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                if (!(th2 instanceof CancellationException)) {
                    RFQ3AA8.this.gOqrBax(new T6.MY3jR.C0189MY3jR(th2));
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        HandlerThread handlerThread = new HandlerThread("ScanosaurCamera", 10);
        handlerThread.start();
        c1pvtY = handlerThread;
        Handler handler = new Handler(handlerThread.getLooper());
        eImdmIyv = handler;
        mK94T = p195gb.W7Cnq5.oZ7qYn(handler, null, 1, null);
    }

    public RFQ3AA8(Context context, W6.MY3jR.RFQ3AA8 cameraConfigurationProvider, UjGBKKw cameraDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cameraConfigurationProvider, "cameraConfigurationProvider");
        Intrinsics.checkNotNullParameter(cameraDispatcher, "cameraDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = cameraConfigurationProvider;
        ItX6BnZf itX6BnZfEszJ2B0a = FsJiNjAN.eszJ2B0a(T6.MY3jR.XbU7b.eszJ2B0a);
        this.zDWsfFRp = itX6BnZfEszJ2B0a;
        this.ivfTYNl = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        ItX6BnZf itX6BnZfEszJ2B0a2 = FsJiNjAN.eszJ2B0a(T6.AAnYcst.IDLE);
        this.osx7Pl0E = itX6BnZfEszJ2B0a2;
        this.dUI84 = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        this.oZ7qYn = new p071c7.MY3jR();
        ItX6BnZf itX6BnZfEszJ2B0a3 = FsJiNjAN.eszJ2B0a(null);
        this.rjljd6i = itX6BnZfEszJ2B0a3;
        this.zPJpxWz = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3);
        ItX6BnZf itX6BnZfEszJ2B0a4 = FsJiNjAN.eszJ2B0a(null);
        this.qLLw0g = itX6BnZfEszJ2B0a4;
        this.q1ORKN = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a4);
        ItX6BnZf itX6BnZfEszJ2B0a5 = FsJiNjAN.eszJ2B0a(Boolean.FALSE);
        this.uTIfLNK0 = itX6BnZfEszJ2B0a5;
        this.uYRSwDm = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a5);
        ItX6BnZf itX6BnZfEszJ2B0a6 = FsJiNjAN.eszJ2B0a(new T6.RFQ3AA8(0, 0));
        this.yxejkub = itX6BnZfEszJ2B0a6;
        this.mTWLV = Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a6);
        this.rtsRj = true;
        this.n84TFkA9 = new p101d7.MY3jR(getClass().getSimpleName());
        this.bsO5Vo = YcaGN.eszJ2B0a(cameraDispatcher.plus(S104V.aXYSYCVY(null, 1, null)));
    }

    public static /* synthetic */ ZTkvew3 oqgjooY(RFQ3AA8 rfq3aa8, float f10, Function2 function2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setZoomRatio");
        }
        if ((i10 & 2) != 0) {
            function2 = new Function2() { // from class: com.paytm.scanosaur.camera.core.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Integer.valueOf(RFQ3AA8.htsFy(((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
                }
            };
        }
        return rfq3aa8.akPTh9t(f10, function2);
    }

    public final Object aNB31q(List list, List list2, Camera camera, W6.MY3jR mY3jR) {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            Camera.Size size = (Camera.Size) CollectionsKt.first(list);
            Camera.Size size2 = (Camera.Size) CollectionsKt.first(list2);
            Camera.Parameters parameters = camera.getParameters();
            if (parameters != null) {
                parameters.setPreviewSize(size.width, size.height);
                parameters.setPictureSize(size2.width, size2.height);
                parameters.setFocusMode(mY3jR.aXYSYCVY());
                camera.setParameters(parameters);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            return Result.m429constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final ZTkvew3 akPTh9t(float f10, Function2 selectZoom) {
        Intrinsics.checkNotNullParameter(selectZoom, "selectZoom");
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new GU39Hcg(f10, selectZoom, null), 3, null);
    }

    public final void baBvqf(Camera camera, SurfaceHolder surfaceHolder) throws IOException {
        if (this.dUI84.getValue() == T6.AAnYcst.STREAMING) {
            this.n84TFkA9.aXYSYCVY("startPreviewInternal: Already streaming");
            return;
        }
        if (this.ivfTYNl.getValue() != T6.MY3jR.LNd998w.eszJ2B0a) {
            this.n84TFkA9.aXYSYCVY("startPreviewInternal: Camera not open");
            return;
        }
        camera.setPreviewDisplay(surfaceHolder);
        com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR = this.jAM6dcNA;
        if (mY3jR != null) {
            camera.setPreviewCallbackWithBuffer(new com.paytm.scanosaur.camera.core.MY3jR(mY3jR));
        }
        IllegalStateException illegalStateException = null;
        int i10 = 0;
        Exception e10 = null;
        while (true) {
            if (i10 >= 3) {
                illegalStateException = new IllegalStateException("Not able to recover even after 3 attempts for startCameraPreview", e10);
                break;
            }
            try {
                camera.startPreview();
                break;
            } catch (Exception e11) {
                e10 = e11;
                i10++;
            }
        }
        if (illegalStateException != null) {
            this.n84TFkA9.aXYSYCVY("startPreviewInternal: Error occurred while starting a preview, retrying..");
            if (!fIz14cTt()) {
                this.n84TFkA9.aXYSYCVY("startPreviewInternal: Couldn't start camera preview");
                gOqrBax(new T6.MY3jR.C0189MY3jR(illegalStateException));
                return;
            }
        }
        yiLiUsMh(T6.AAnYcst.STREAMING);
        this.n84TFkA9.aXYSYCVY("startPreviewInternal: started");
    }

    public final Object bsO5Vo(Continuation continuation) {
        com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR = this.jAM6dcNA;
        if (mY3jR == null) {
            return Unit.INSTANCE;
        }
        Object objELbhX59K = mY3jR.eLbhX59K(continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public final void bzHsCEa(boolean z10) {
        this.rtsRj = z10;
    }

    public final ZTkvew3 c1pvtY() {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new C1220RFQ3AA8(null), 3, null);
    }

    public final boolean ceTXybVl() {
        return fc6oya3h.RFQ3AA8.eszJ2B0a(this.eszJ2B0a, "android.permission.CAMERA") == 0;
    }

    public final CWlPQz9u d3penA() {
        return this.uYRSwDm;
    }

    public final float dhljW(int i10, float f10) {
        return f10 > 1.0f ? i10 * (((f10 - 1.0f) * 2) + 1.0f) : i10 * (1.0f - ((1.0f - f10) * 2));
    }

    public final void eImdmIyv(Camera camera) {
        Unit unit;
        zsspz4.MY3jR.eLbhX59K("configureCamera");
        try {
            rrOpSI(camera);
            Camera.Parameters parameters = camera.getParameters();
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            if (supportedPreviewSizes == null) {
                supportedPreviewSizes = CollectionsKt.emptyList();
            }
            List<Camera.Size> supportedPictureSizes = parameters.getSupportedPictureSizes();
            if (supportedPictureSizes == null) {
                supportedPictureSizes = CollectionsKt.emptyList();
            }
            Object objAXYSYCVY = this.oZ7qYn.aXYSYCVY(new LNd998w(camera));
            this.n84TFkA9.aXYSYCVY("Selected Configuration -> " + ((W6.MY3jR) objAXYSYCVY));
            W6.MY3jR mY3jR = (W6.MY3jR) objAXYSYCVY;
            parameters.setPreviewSize(mY3jR.eszJ2B0a().aXYSYCVY().aXYSYCVY(), mY3jR.eszJ2B0a().aXYSYCVY().eszJ2B0a());
            W6.MY3jR.AAnYcst.C0217MY3jR c0217MY3jREszJ2B0a = mY3jR.eszJ2B0a().eszJ2B0a();
            if (c0217MY3jREszJ2B0a != null) {
                parameters.setPictureSize(c0217MY3jREszJ2B0a.aXYSYCVY(), c0217MY3jREszJ2B0a.eszJ2B0a());
            }
            Integer numZDWsfFRp = mY3jR.zDWsfFRp();
            if (numZDWsfFRp != null) {
                parameters.setZoom(numZDWsfFRp.intValue());
            }
            parameters.setFocusMode(mY3jR.aXYSYCVY());
            try {
                Result.Companion companion = Result.INSTANCE;
                int[] iArrELbhX59K = mY3jR.eLbhX59K();
                if (iArrELbhX59K != null) {
                    parameters.setPreviewFpsRange(iArrELbhX59K[0], iArrELbhX59K[1]);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m429constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            try {
                camera.setParameters(parameters);
            } catch (Throwable th3) {
                try {
                    this.n84TFkA9.eLbhX59K("Error while configuring camera", th3);
                    aNB31q(supportedPreviewSizes, supportedPictureSizes, camera, mY3jR);
                } catch (Throwable th4) {
                    gbFHS2(camera);
                    throw th4;
                }
            }
            gbFHS2(camera);
            jNLC3lHE(camera);
            Unit unit2 = Unit.INSTANCE;
            zsspz4.MY3jR.osx7Pl0E();
        } catch (Throwable th5) {
            zsspz4.MY3jR.osx7Pl0E();
            throw th5;
        }
    }

    public final CWlPQz9u eTQUrp() {
        return this.zPJpxWz;
    }

    public final boolean egsKh() {
        return this.ivfTYNl.getValue() == T6.MY3jR.LNd998w.eszJ2B0a;
    }

    public final void f4bPf(float f10) {
        Camera cameraNyeBEo;
        Camera.Parameters parameters;
        if (this.rtsRj && (cameraNyeBEo = nyeBEo()) != null && egsKh() && (parameters = cameraNyeBEo.getParameters()) != null && parameters.isZoomSupported()) {
            wZvYQ(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(new BigDecimal(String.valueOf(dhljW(RangesKt.coerceAtLeast(parameters.getZoom(), 1), f10))).setScale(0, f10 > 1.0f ? RoundingMode.CEILING : RoundingMode.FLOOR).intValue(), 1), parameters.getMaxZoom()));
        }
    }

    public final boolean fIz14cTt() {
        Object objM429constructorimpl;
        Camera.Parameters parameters;
        Camera.Parameters parameters2;
        try {
            Result.Companion companion = Result.INSTANCE;
            Camera cameraNyeBEo = nyeBEo();
            Intrinsics.checkNotNull(cameraNyeBEo);
            Object objEszJ2B0a = this.oZ7qYn.eszJ2B0a();
            Intrinsics.checkNotNull(objEszJ2B0a);
            W6.MY3jR mY3jR = (W6.MY3jR) objEszJ2B0a;
            Camera cameraNyeBEo2 = nyeBEo();
            List<Camera.Size> supportedPictureSizes = null;
            List<Camera.Size> supportedPreviewSizes = (cameraNyeBEo2 == null || (parameters2 = cameraNyeBEo2.getParameters()) == null) ? null : parameters2.getSupportedPreviewSizes();
            Intrinsics.checkNotNull(supportedPreviewSizes);
            Camera cameraNyeBEo3 = nyeBEo();
            if (cameraNyeBEo3 != null && (parameters = cameraNyeBEo3.getParameters()) != null) {
                supportedPictureSizes = parameters.getSupportedPictureSizes();
            }
            Intrinsics.checkNotNull(supportedPictureSizes);
            aNB31q(supportedPreviewSizes, supportedPictureSizes, cameraNyeBEo, mY3jR);
            gbFHS2(cameraNyeBEo);
            com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR2 = this.jAM6dcNA;
            if (mY3jR2 != null) {
                mY3jR2.zPJpxWz(cameraNyeBEo);
                cameraNyeBEo.setPreviewCallbackWithBuffer(new com.paytm.scanosaur.camera.core.MY3jR(mY3jR2));
            }
            cameraNyeBEo.startPreview();
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        return Result.m436isSuccessimpl(objM429constructorimpl);
    }

    public final CWlPQz9u fk0tr() {
        return this.mTWLV;
    }

    public final CWlPQz9u gA0EO() {
        return this.ivfTYNl;
    }

    public final void gOqrBax(T6.MY3jR mY3jR) {
        this.zDWsfFRp.setValue(mY3jR);
    }

    public final void gbFHS2(Camera camera) {
        Object objM429constructorimpl;
        Camera.Parameters parameters = camera.getParameters();
        if (parameters != null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                this.rjljd6i.setValue(new Size(previewSize.width, previewSize.height));
            }
            Camera.Size pictureSize = parameters.getPictureSize();
            if (pictureSize != null) {
                this.qLLw0g.setValue(new Size(pictureSize.width, pictureSize.height));
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                this.yxejkub.setValue(new T6.RFQ3AA8(parameters.getZoom(), parameters.getMaxZoom()));
                List<Integer> zoomRatios = parameters.getZoomRatios();
                Intrinsics.checkNotNullExpressionValue(zoomRatios, "getZoomRatios(...)");
                this.rJCQt16 = (Integer) CollectionsKt.last((List) zoomRatios);
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Result.m428boximpl(objM429constructorimpl);
        }
    }

    public final void hOK23P5(S6.MY3jR mY3jR) {
        this.oyaOvpOs = mY3jR;
    }

    public final void jNLC3lHE(Camera camera) {
        S6.MY3jR mY3jR = this.oyaOvpOs;
        if (mY3jR != null) {
            com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR2 = new com.paytm.scanosaur.camera.analyzer.internal.MY3jR(mY3jR, camera);
            camera.setPreviewCallbackWithBuffer(new com.paytm.scanosaur.camera.core.MY3jR(mY3jR2));
            this.jAM6dcNA = mY3jR2;
        }
    }

    public final CWlPQz9u jdF33N() {
        return this.dUI84;
    }

    public final ZTkvew3 kOOHmYh(int i10) {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new W7Cnq5(i10, null), 3, null);
    }

    public final void m7KrVcu() {
        com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR = this.jAM6dcNA;
        if (mY3jR != null) {
            mY3jR.rjljd6i();
        }
    }

    public final ZTkvew3 mK94T(boolean z10) {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new N1vNRFSd(z10, null), 3, null);
    }

    public final ZTkvew3 myMyVU() {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new XbU7b(null), 3, null);
    }

    public final Camera nyeBEo() {
        return this.eLbhX59K;
    }

    public final void oFBLnx7(boolean z10) {
        this.uTIfLNK0.setValue(Boolean.valueOf(z10));
    }

    public final ZTkvew3 pXVfQS(SurfaceHolder surfaceHolder) {
        Intrinsics.checkNotNullParameter(surfaceHolder, "surfaceHolder");
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new HicDZW(surfaceHolder, null), 3, null);
    }

    public final void rrOpSI(Camera camera) {
        if (StringsKt.equals(Build.MODEL, "nexus 5x", true)) {
            camera.setDisplayOrientation(270);
        } else {
            camera.setDisplayOrientation(90);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004c -> B:22:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x004e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sMxPLer(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.paytm.scanosaur.camera.core.RFQ3AA8.AAnYcst
            if (r0 == 0) goto L13
            r0 = r7
            com.paytm.scanosaur.camera.core.RFQ3AA8$AAnYcst r0 = (com.paytm.scanosaur.camera.core.RFQ3AA8.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scanosaur.camera.core.RFQ3AA8$AAnYcst r0 = new com.paytm.scanosaur.camera.core.RFQ3AA8$AAnYcst
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r2 = r0.L$0
            com.paytm.scanosaur.camera.core.RFQ3AA8 r2 = (com.paytm.scanosaur.camera.core.RFQ3AA8) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4f
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r6.ceTXybVl()
            if (r7 == 0) goto L41
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L41:
            r2 = r6
        L42:
            r0.L$0 = r2
            r0.label = r3
            r4 = 50
            java.lang.Object r7 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r0)
            if (r7 != r1) goto L4f
            return r1
        L4f:
            boolean r7 = r2.ceTXybVl()
            if (r7 == 0) goto L42
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scanosaur.camera.core.RFQ3AA8.sMxPLer(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void sVizei() {
        this.yxejkub.setValue(new T6.RFQ3AA8(0, ((T6.RFQ3AA8) this.mTWLV.getValue()).eszJ2B0a()));
        this.uTIfLNK0.setValue(Boolean.FALSE);
        yiLiUsMh(T6.AAnYcst.IDLE);
        this.qLLw0g.setValue(null);
        this.rjljd6i.setValue(null);
    }

    public final void sgXstV() {
        com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR = this.jAM6dcNA;
        if (mY3jR != null) {
            mY3jR.oZ7qYn();
        }
    }

    public final void supclA(Camera.Parameters parameters) {
        this.yxejkub.setValue(new T6.RFQ3AA8(parameters.getZoom(), parameters.getMaxZoom()));
    }

    public final boolean wZvYQ(int i10) {
        Camera cameraNyeBEo = nyeBEo();
        if (cameraNyeBEo == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Camera.Parameters parameters = cameraNyeBEo.getParameters();
            if (!parameters.isZoomSupported() || i10 < 0 || i10 > parameters.getMaxZoom()) {
                return false;
            }
            parameters.setZoom(i10);
            cameraNyeBEo.setParameters(parameters);
            Intrinsics.checkNotNull(parameters);
            supclA(parameters);
            return true;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            Boolean bool = Boolean.FALSE;
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = bool;
            }
            return ((Boolean) objM429constructorimpl).booleanValue();
        }
    }

    public final Integer wtGiK9b() {
        return this.rJCQt16;
    }

    public final void ydGaB1bU() {
        com.paytm.scanosaur.camera.analyzer.internal.MY3jR mY3jR = this.jAM6dcNA;
        if (mY3jR != null) {
            mY3jR.ivfTYNl();
        }
        this.jAM6dcNA = null;
        Camera cameraNyeBEo = nyeBEo();
        if (cameraNyeBEo != null) {
            cameraNyeBEo.setPreviewCallbackWithBuffer(null);
        }
        Camera camera = this.eLbhX59K;
        if (camera != null) {
            camera.release();
        }
        this.eLbhX59K = null;
        sVizei();
    }

    public final void yiLiUsMh(T6.AAnYcst aAnYcst) {
        this.osx7Pl0E.setValue(aAnYcst);
    }

    public final int z3luKc(Camera.Parameters parameters, float f10) {
        int i10;
        int iMax = (int) (Math.max(f10, 1.0d) * ((double) 100));
        List<Integer> zoomRatios = parameters.getZoomRatios();
        int maxZoom = parameters.getMaxZoom();
        Intrinsics.checkNotNull(zoomRatios);
        int lastIndex = CollectionsKt.getLastIndex(zoomRatios);
        if (lastIndex >= 0) {
            int i11 = 0;
            int i12 = maxZoom;
            i10 = -1;
            while (true) {
                int iAbs = Math.abs(zoomRatios.get(i11).intValue() - iMax);
                if (i12 > iAbs) {
                    i10 = i11;
                    i12 = iAbs;
                }
                if ((i10 != -1 && i12 < iAbs) || i11 == lastIndex) {
                    break;
                }
                i11++;
            }
        } else {
            i10 = -1;
        }
        return i10 == -1 ? maxZoom : i10;
    }

    public final ZTkvew3 zlPyDfl() {
        return kotlinx.coroutines.Lx1jI.aXYSYCVY(this.bsO5Vo, null, null, new JQAVH(null), 3, null);
    }

    public static final int htsFy(int i10, int i11) {
        return i11;
    }
}
