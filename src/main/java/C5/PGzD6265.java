package C5;

import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 implements Function1 {
    public final /* synthetic */ Ref.ObjectRef njNibPNp;
    public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

    public PGzD6265(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        this.njNibPNp = objectRef;
        this.vo5p9AUA = objectRef2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        try {
            SensorManager sensorManager = (SensorManager) this.njNibPNp.element;
            if (sensorManager != null) {
                sensorManager.unregisterListener((SensorEventListener) this.vo5p9AUA.element);
            }
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
