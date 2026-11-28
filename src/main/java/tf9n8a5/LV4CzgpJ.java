package tf9n8a5;

import android.os.PowerManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LV4CzgpJ extends Lambda implements Function0 {
    public final /* synthetic */ PowerManager ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LV4CzgpJ(PowerManager powerManager) {
        super(0);
        this.ihueSqAL = powerManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PowerManager powerManager = this.ihueSqAL;
        if (powerManager != null) {
            return Boolean.valueOf(powerManager.isDeviceIdleMode());
        }
        return null;
    }
}
