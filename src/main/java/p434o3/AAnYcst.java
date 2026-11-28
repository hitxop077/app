package p434o3;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst implements KpPYc30.RFQ3AA8 {
    public final RFQ3AA8 aXYSYCVY;
    public final MY3jR eLbhX59K;

    public AAnYcst(RFQ3AA8 factoryProvider, MY3jR field) {
        Intrinsics.checkNotNullParameter(factoryProvider, "factoryProvider");
        Intrinsics.checkNotNullParameter(field, "field");
        this.aXYSYCVY = factoryProvider;
        this.eLbhX59K = field;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return this.aXYSYCVY.eszJ2B0a(modelClass).eszJ2B0a(this.eLbhX59K);
    }
}
