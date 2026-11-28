package C5;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I extends SuspendLambda implements Function2 {
    public int zzzipaaa;
    public final /* synthetic */ Context zzzipaab;
    public final /* synthetic */ int zzzipaac;
    public final /* synthetic */ String zzzipaad;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AliKj1I(Context context, int i10, String str, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = context;
        this.zzzipaac = i10;
        this.zzzipaad = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AliKj1I(this.zzzipaab, this.zzzipaac, this.zzzipaad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AliKj1I) create((QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [T, android.hardware.SensorManager] */
    /* JADX WARN: Type inference failed for: r10v11, types: [C5.IMpOqqn, T, android.hardware.SensorEventListener] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SensorManager sensorManager;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.zzzipaaa;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Context context = this.zzzipaab;
        int i11 = this.zzzipaac;
        String str = this.zzzipaad;
        this.zzzipaaa = 1;
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(this), 1);
        vI3TfJlk.z3luKc();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            Object systemService = context.getSystemService("sensor");
            ?? r10 = systemService instanceof SensorManager ? (SensorManager) systemService : 0;
            objectRef.element = r10;
            Sensor defaultSensor = r10 != 0 ? r10.getDefaultSensor(i11) : null;
            if (defaultSensor == null) {
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                vI3TfJlk.resumeWith(Result.m429constructorimpl("AB"));
            } else {
                ?? iMpOqqn = new IMpOqqn(objectRef, str, vI3TfJlk);
                objectRef2.element = iMpOqqn;
                if (((SensorManager) objectRef.element).registerListener((SensorEventListener) iMpOqqn, defaultSensor, 3)) {
                    vI3TfJlk.wtGiK9b(new PGzD6265(objectRef, objectRef2));
                } else {
                    MY3jR mY3jR2 = MY3jR.eszJ2B0a;
                    vI3TfJlk.resumeWith(Result.m429constructorimpl("NA"));
                }
            }
        } catch (Exception e10) {
            MY3jR mY3jR3 = MY3jR.eszJ2B0a;
            e10.getMessage();
            try {
                SensorEventListener sensorEventListener = (SensorEventListener) objectRef2.element;
                if (sensorEventListener != null && (sensorManager = (SensorManager) objectRef.element) != null) {
                    sensorManager.unregisterListener(sensorEventListener);
                }
            } catch (Exception unused) {
            }
            if (vI3TfJlk.isActive()) {
                vI3TfJlk.resumeWith(Result.m429constructorimpl("NA"));
            }
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objSMxPLer == coroutine_suspended ? coroutine_suspended : objSMxPLer;
    }
}
