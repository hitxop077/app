package p072c8;

import android.app.Application;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import com.paytmbank.contactDiscovery.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH implements KpPYc30.RFQ3AA8 {
    public final Application aXYSYCVY;

    public JQAVH(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.aXYSYCVY = application;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(a0.class)) {
            return new a0(this.aXYSYCVY);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
