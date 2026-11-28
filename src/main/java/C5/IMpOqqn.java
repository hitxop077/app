package C5;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Result;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements SensorEventListener {
    public final /* synthetic */ kotlinx.coroutines.VI3TfJlk gmzPK;
    public final /* synthetic */ Ref.ObjectRef njNibPNp;
    public final /* synthetic */ String vo5p9AUA;

    public IMpOqqn(Ref.ObjectRef objectRef, String str, kotlinx.coroutines.VI3TfJlk vI3TfJlk) {
        this.njNibPNp = objectRef;
        this.vo5p9AUA = str;
        this.gmzPK = vI3TfJlk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent != null) {
            float[] fArr = (float[]) sensorEvent.values.clone();
            SensorManager sensorManager = (SensorManager) this.njNibPNp.element;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            String strJoinToString$default = ArraysKt.joinToString$default(fArr, (CharSequence) ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) RkdvoZ.njNibPNp, 30, (Object) null);
            MY3jR mY3jR = MY3jR.eszJ2B0a;
            if (this.gmzPK.isActive()) {
                this.gmzPK.resumeWith(Result.m429constructorimpl(strJoinToString$default));
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i10) {
    }
}
