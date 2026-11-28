package p072c8;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytmbank.contactDiscovery.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;

    public Bv3FS(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.aXYSYCVY = application;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(b0.class)) {
            return new b0(this.aXYSYCVY);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
