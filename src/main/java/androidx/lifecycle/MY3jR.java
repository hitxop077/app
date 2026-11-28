package androidx.lifecycle;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR extends KpPYc30.N1vNRFSd implements KpPYc30.RFQ3AA8 {
    public sw8h7mi.W7Cnq5 aXYSYCVY;
    public VI3TfJlk eLbhX59K;
    public Bundle zDWsfFRp;

    public MY3jR(sw8h7mi.JQAVH owner, Bundle bundle) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.aXYSYCVY = owner.getSavedStateRegistry();
        this.eLbhX59K = owner.getLifecycle();
        this.zDWsfFRp = bundle;
    }

    private final Q5YIo aXYSYCVY(String str, Class cls) {
        sw8h7mi.W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        Intrinsics.checkNotNull(w7Cnq5);
        VI3TfJlk vI3TfJlk = this.eLbhX59K;
        Intrinsics.checkNotNull(vI3TfJlk);
        ECK8f eCK8fAXYSYCVY = U080F.aXYSYCVY(w7Cnq5, vI3TfJlk, str, this.zDWsfFRp);
        Q5YIo q5YIoELbhX59K = eLbhX59K(str, cls, eCK8fAXYSYCVY.osx7Pl0E());
        q5YIoELbhX59K.addCloseable("androidx.lifecycle.savedstate.vm.tag", eCK8fAXYSYCVY);
        return q5YIoELbhX59K;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.eszJ2B0a(KpPYc30.LNd998w.VIEW_MODEL_KEY);
        if (str != null) {
            return this.aXYSYCVY != null ? aXYSYCVY(str, modelClass) : eLbhX59K(str, modelClass, ZTkvew3.eszJ2B0a(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    public abstract Q5YIo eLbhX59K(String str, Class cls, FsJiNjAN fsJiNjAN);

    @Override // androidx.lifecycle.KpPYc30.N1vNRFSd
    public void eszJ2B0a(Q5YIo viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        sw8h7mi.W7Cnq5 w7Cnq5 = this.aXYSYCVY;
        if (w7Cnq5 != null) {
            Intrinsics.checkNotNull(w7Cnq5);
            VI3TfJlk vI3TfJlk = this.eLbhX59K;
            Intrinsics.checkNotNull(vI3TfJlk);
            U080F.eszJ2B0a(viewModel, w7Cnq5, vI3TfJlk);
        }
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            if (this.eLbhX59K != null) {
                return aXYSYCVY(canonicalName, modelClass);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
