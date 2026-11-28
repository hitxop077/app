package Z9;

import android.hardware.SensorManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MHwrO extends Lambda implements Function1 {
    public final /* synthetic */ SensorManager ihueSqAL;
    public final /* synthetic */ AZpXlk8 zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MHwrO(SensorManager sensorManager, AZpXlk8 aZpXlk8) {
        super(1);
        this.ihueSqAL = sensorManager;
        this.zhrt = aZpXlk8;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        try {
            this.ihueSqAL.unregisterListener(this.zhrt);
        } catch (Throwable unused) {
        }
        return Unit.INSTANCE;
    }
}
