package n31mu2;

import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import androidx.camera.core.impl.D4KLUvX;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public static final void eszJ2B0a(n0wir8t.MY3jR.C1570MY3jR options, D4KLUvX.RFQ3AA8 priority) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(priority, "priority");
        if (Build.VERSION.SDK_INT >= 34) {
            options.dUI84(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, priority);
        }
    }
}
