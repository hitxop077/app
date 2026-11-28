package com.paytm.scannerx.analyzer.sensor;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.HicDZW;
import kotlinx.coroutines.flow.JQAVH;
import kotlinx.coroutines.flow.Lx1jI;
import kotlinx.coroutines.flow.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements F6.MY3jR {
    public static final C1195MY3jR dUI84 = new C1195MY3jR(null);
    public final Sensor aXYSYCVY;
    public final AliKj1I eLbhX59K;
    public final SensorManager eszJ2B0a;
    public final HicDZW ivfTYNl;
    public final LNd998w osx7Pl0E;
    public final boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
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
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.osx7Pl0E();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.paytm.scannerx.analyzer.sensor.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1195MY3jR {
        public /* synthetic */ C1195MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1195MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.dUI84();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.eszJ2B0a = sensorManager;
        Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(5) : null;
        this.aXYSYCVY = defaultSensor;
        AliKj1I aliKj1IEszJ2B0a = RNKsLmd.eszJ2B0a(0, 1, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST);
        this.eLbhX59K = aliKj1IEszJ2B0a;
        this.zDWsfFRp = defaultSensor != null;
        this.ivfTYNl = Lx1jI.m7KrVcu(Lx1jI.yiLiUsMh(Lx1jI.eszJ2B0a(aliKj1IEszJ2B0a), new AAnYcst(null)), new RFQ3AA8(null));
        this.osx7Pl0E = new LNd998w();
    }

    @Override // F6.MY3jR
    public boolean aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final void dUI84() {
        SensorManager sensorManager;
        if (((Number) this.eLbhX59K.zDWsfFRp().getValue()).intValue() != 0 || (sensorManager = this.eszJ2B0a) == null) {
            return;
        }
        sensorManager.unregisterListener(this.osx7Pl0E, this.aXYSYCVY);
    }

    public final void osx7Pl0E() {
        SensorManager sensorManager;
        if (((Number) this.eLbhX59K.zDWsfFRp().getValue()).intValue() != 1 || (sensorManager = this.eszJ2B0a) == null) {
            return;
        }
        sensorManager.registerListener(this.osx7Pl0E, this.aXYSYCVY, 2);
    }

    @Override // F6.MY3jR
    public HicDZW zDWsfFRp() {
        return this.ivfTYNl;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements SensorEventListener {
        public LNd998w() {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            Object objM429constructorimpl;
            if (sensorEvent != null) {
                boolean z10 = false;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Float.valueOf(sensorEvent.values[0]));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Float f10 = null;
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                Float f11 = (Float) objM429constructorimpl;
                if (f11 != null) {
                    Float fValueOf = Float.valueOf(f11.floatValue());
                    if (fValueOf.floatValue() >= 0.0f) {
                        f10 = fValueOf;
                    }
                }
                if (f10 != null && f10.floatValue() < 10.0f) {
                    z10 = true;
                }
                MY3jR.this.eLbhX59K.eLbhX59K(Boolean.valueOf(z10));
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i10) {
        }
    }
}
