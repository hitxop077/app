package p434o3;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p134eb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final Map eszJ2B0a;

    public RFQ3AA8(Map factories) {
        Intrinsics.checkNotNullParameter(factories, "factories");
        this.eszJ2B0a = factories;
    }

    public final N1vNRFSd eszJ2B0a(Class viewModelClass) {
        Object next;
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        MY3jR mY3jR = (MY3jR) this.eszJ2B0a.get(viewModelClass);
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
            mY3jR = entry != null ? (MY3jR) entry.getValue() : null;
            if (mY3jR == null) {
                throw new IllegalArgumentException("Unknown VM Factory class: " + viewModelClass + ". Did you forgot to add binding for this AssistedVMFactory in ViewModelModule.kt");
            }
        }
        try {
            Object obj = mY3jR.get();
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type AVF of com.paytm.android.chat.viewmodels.factories.AssistedFieldViewModelFactoryProvider.get");
            return (N1vNRFSd) obj;
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }
}
