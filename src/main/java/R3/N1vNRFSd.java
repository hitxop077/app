package R3;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd implements KpPYc30.RFQ3AA8 {
    public final Map aXYSYCVY;

    public N1vNRFSd(Map viewModels) {
        Intrinsics.checkNotNullParameter(viewModels, "viewModels");
        this.aXYSYCVY = viewModels;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Object next;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        p134eb.MY3jR mY3jR = (p134eb.MY3jR) this.aXYSYCVY.get(modelClass);
        if (mY3jR == null) {
            Iterator it2 = this.aXYSYCVY.entrySet().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!modelClass.isAssignableFrom((Class) ((Map.Entry) next).getKey()));
            Map.Entry entry = (Map.Entry) next;
            mY3jR = entry != null ? (p134eb.MY3jR) entry.getValue() : null;
            if (mY3jR == null) {
                throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass + ". Did you forgot to add binding for this ViewModel in ViewModelModule.kt?");
            }
        }
        try {
            Object obj = mY3jR.get();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.paytm.android.pd.di.PDVMFactory.create");
            return (Q5YIo) obj;
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }
}
