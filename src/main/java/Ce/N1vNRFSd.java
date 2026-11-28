package Ce;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd implements KpPYc30.RFQ3AA8 {
    public final Map aXYSYCVY;

    public N1vNRFSd(Map viewModels) {
        Intrinsics.checkNotNullParameter(viewModels, "viewModels");
        this.aXYSYCVY = viewModels;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        p134eb.MY3jR mY3jR = (p134eb.MY3jR) this.aXYSYCVY.get(modelClass);
        Q5YIo q5YIo = mY3jR != null ? (Q5YIo) mY3jR.get() : null;
        Intrinsics.checkNotNull(q5YIo, "null cannot be cast to non-null type T of net.one97.paytm.moneytransfer.base.di.ViewModelFactory.create");
        return q5YIo;
    }
}
