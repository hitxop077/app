package R3;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final Map eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements KpPYc30.RFQ3AA8 {
        public final /* synthetic */ LNd998w eLbhX59K;

        public MY3jR(LNd998w lNd998w) {
            this.eLbhX59K = lNd998w;
        }

        @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
        public Q5YIo create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return AAnYcst.this.eszJ2B0a(modelClass).eszJ2B0a(this.eLbhX59K);
        }
    }

    public AAnYcst(Map assistedViewModelFactories) {
        Intrinsics.checkNotNullParameter(assistedViewModelFactories, "assistedViewModelFactories");
        this.eszJ2B0a = assistedViewModelFactories;
    }

    public final KpPYc30.RFQ3AA8 aXYSYCVY(LNd998w assistedFields) {
        Intrinsics.checkNotNullParameter(assistedFields, "assistedFields");
        return new MY3jR(assistedFields);
    }

    public final R3.MY3jR eszJ2B0a(Class viewModelClass) {
        Object next;
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        p134eb.MY3jR mY3jR = (p134eb.MY3jR) this.eszJ2B0a.get(viewModelClass);
        if (mY3jR == null) {
            Iterator it2 = this.eszJ2B0a.entrySet().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!viewModelClass.isAssignableFrom((Class) ((Map.Entry) next).getKey()));
            Map.Entry entry = (Map.Entry) next;
            mY3jR = entry != null ? (p134eb.MY3jR) entry.getValue() : null;
            if (mY3jR == null) {
                throw new IllegalArgumentException("Unknown VM Factory class: " + viewModelClass + ". Did you forgot to add binding for this AssistedVMFactory in PDAssistedViewModelFactoryModule.kt");
            }
        }
        try {
            Object obj = mY3jR.get();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type AVF of com.paytm.android.pd.di.AssistedVMFactoryProvider.get");
            return (R3.MY3jR) obj;
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }
}
