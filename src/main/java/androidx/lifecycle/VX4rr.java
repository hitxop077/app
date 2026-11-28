package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr extends KpPYc30.N1vNRFSd implements KpPYc30.RFQ3AA8 {
    public Application aXYSYCVY;
    public final KpPYc30.RFQ3AA8 eLbhX59K;
    public VI3TfJlk ivfTYNl;
    public sw8h7mi.W7Cnq5 osx7Pl0E;
    public Bundle zDWsfFRp;

    public VX4rr() {
        this.eLbhX59K = new KpPYc30.MY3jR();
    }

    public final Q5YIo aXYSYCVY(String key, Class modelClass) {
        Q5YIo q5YIoZDWsfFRp;
        Application application;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        VI3TfJlk vI3TfJlk = this.ivfTYNl;
        if (vI3TfJlk == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
        Constructor constructorELbhX59K = (!zIsAssignableFrom || this.aXYSYCVY == null) ? ZnYtB8l.eLbhX59K(modelClass, ZnYtB8l.aXYSYCVY) : ZnYtB8l.eLbhX59K(modelClass, ZnYtB8l.eszJ2B0a);
        if (constructorELbhX59K == null) {
            return this.aXYSYCVY != null ? this.eLbhX59K.create(modelClass) : KpPYc30.LNd998w.Companion.eszJ2B0a().create(modelClass);
        }
        sw8h7mi.W7Cnq5 w7Cnq5 = this.osx7Pl0E;
        Intrinsics.checkNotNull(w7Cnq5);
        ECK8f eCK8fAXYSYCVY = U080F.aXYSYCVY(w7Cnq5, vI3TfJlk, key, this.zDWsfFRp);
        if (!zIsAssignableFrom || (application = this.aXYSYCVY) == null) {
            q5YIoZDWsfFRp = ZnYtB8l.zDWsfFRp(modelClass, constructorELbhX59K, eCK8fAXYSYCVY.osx7Pl0E());
        } else {
            Intrinsics.checkNotNull(application);
            q5YIoZDWsfFRp = ZnYtB8l.zDWsfFRp(modelClass, constructorELbhX59K, application, eCK8fAXYSYCVY.osx7Pl0E());
        }
        q5YIoZDWsfFRp.addCloseable("androidx.lifecycle.savedstate.vm.tag", eCK8fAXYSYCVY);
        return q5YIoZDWsfFRp;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(KClass modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return create(JvmClassMappingKt.getJavaClass(modelClass), extras);
    }

    @Override // androidx.lifecycle.KpPYc30.N1vNRFSd
    public void eszJ2B0a(Q5YIo viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        if (this.ivfTYNl != null) {
            sw8h7mi.W7Cnq5 w7Cnq5 = this.osx7Pl0E;
            Intrinsics.checkNotNull(w7Cnq5);
            VI3TfJlk vI3TfJlk = this.ivfTYNl;
            Intrinsics.checkNotNull(vI3TfJlk);
            U080F.eszJ2B0a(viewModel, w7Cnq5, vI3TfJlk);
        }
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass, giothpj5.MY3jR extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        String str = (String) extras.eszJ2B0a(KpPYc30.eLbhX59K);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (extras.eszJ2B0a(ZTkvew3.eszJ2B0a) == null || extras.eszJ2B0a(ZTkvew3.aXYSYCVY) == null) {
            if (this.ivfTYNl != null) {
                return aXYSYCVY(str, modelClass);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) extras.eszJ2B0a(KpPYc30.MY3jR.APPLICATION_KEY);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(modelClass);
        Constructor constructorELbhX59K = (!zIsAssignableFrom || application == null) ? ZnYtB8l.eLbhX59K(modelClass, ZnYtB8l.aXYSYCVY) : ZnYtB8l.eLbhX59K(modelClass, ZnYtB8l.eszJ2B0a);
        if (constructorELbhX59K == null) {
            return this.eLbhX59K.create(modelClass, extras);
        }
        return (!zIsAssignableFrom || application == null) ? ZnYtB8l.zDWsfFRp(modelClass, constructorELbhX59K, ZTkvew3.eszJ2B0a(extras)) : ZnYtB8l.zDWsfFRp(modelClass, constructorELbhX59K, application, ZTkvew3.eszJ2B0a(extras));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VX4rr(Application application, sw8h7mi.JQAVH owner) {
        this(application, owner, null);
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public VX4rr(Application application, sw8h7mi.JQAVH owner, Bundle bundle) {
        KpPYc30.MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.osx7Pl0E = owner.getSavedStateRegistry();
        this.ivfTYNl = owner.getLifecycle();
        this.zDWsfFRp = bundle;
        this.aXYSYCVY = application;
        if (application != null) {
            mY3jR = KpPYc30.MY3jR.Companion.eszJ2B0a(application);
        } else {
            mY3jR = new KpPYc30.MY3jR();
        }
        this.eLbhX59K = mY3jR;
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public Q5YIo create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return aXYSYCVY(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
