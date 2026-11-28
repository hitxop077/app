package dagger.hilt.android.internal.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZTkvew3;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import sw8h7mi.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HiltViewModelFactory implements KpPYc30.RFQ3AA8 {
    public static final giothpj5.MY3jR.RFQ3AA8 CREATION_CALLBACK_KEY = new giothpj5.MY3jR.RFQ3AA8() { // from class: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.1
    };
    private final KpPYc30.RFQ3AA8 delegateFactory;
    private final KpPYc30.RFQ3AA8 hiltViewModelFactory;
    private final Map<Class<?>, Boolean> hiltViewModelKeys;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface ActivityCreatorEntryPoint {
        ViewModelComponentBuilder getViewModelComponentBuilder();

        Map<Class<?>, Boolean> getViewModelKeys();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface ViewModelFactoriesEntryPoint {
        Map<Class<?>, Object> getHiltViewModelAssistedMap();

        Map<Class<?>, p134eb.MY3jR> getHiltViewModelMap();
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface ViewModelModule {
        Map<Class<?>, Object> hiltViewModelAssistedMap();

        Map<Class<?>, Q5YIo> hiltViewModelMap();
    }

    public HiltViewModelFactory(Map<Class<?>, Boolean> map, KpPYc30.RFQ3AA8 rfq3aa8, final ViewModelComponentBuilder viewModelComponentBuilder) {
        this.hiltViewModelKeys = map;
        this.delegateFactory = rfq3aa8;
        this.hiltViewModelFactory = new KpPYc30.RFQ3AA8() { // from class: dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.2
            private <T extends Q5YIo> T createViewModel(ViewModelComponent viewModelComponent, Class<T> cls, giothpj5.MY3jR mY3jR) {
                p134eb.MY3jR mY3jR2 = ((ViewModelFactoriesEntryPoint) EntryPoints.get(viewModelComponent, ViewModelFactoriesEntryPoint.class)).getHiltViewModelMap().get(cls);
                Function1 function1 = (Function1) mY3jR.eszJ2B0a(HiltViewModelFactory.CREATION_CALLBACK_KEY);
                Object obj = ((ViewModelFactoriesEntryPoint) EntryPoints.get(viewModelComponent, ViewModelFactoriesEntryPoint.class)).getHiltViewModelAssistedMap().get(cls);
                if (obj == null) {
                    if (function1 != null) {
                        throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                    }
                    if (mY3jR2 != null) {
                        return (T) mY3jR2.get();
                    }
                    throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                }
                if (mY3jR2 != null) {
                    throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                }
                if (function1 != null) {
                    return (T) function1.invoke(obj);
                }
                throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
            }

            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public /* bridge */ /* synthetic */ Q5YIo create(Class cls) {
                return super.create(cls);
            }

            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
                return super.create(kClass, mY3jR);
            }

            @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
            public <T extends Q5YIo> T create(Class<T> cls, giothpj5.MY3jR mY3jR) {
                RetainedLifecycleImpl retainedLifecycleImpl = new RetainedLifecycleImpl();
                T t10 = (T) createViewModel(viewModelComponentBuilder.savedStateHandle(ZTkvew3.eszJ2B0a(mY3jR)).viewModelLifecycle(retainedLifecycleImpl).build(), cls, mY3jR);
                t10.addCloseable(new MY3jR(retainedLifecycleImpl));
                return t10;
            }
        };
    }

    public static KpPYc30.RFQ3AA8 createInternal(Activity activity, JQAVH jqavh, Bundle bundle, KpPYc30.RFQ3AA8 rfq3aa8) {
        return createInternal(activity, rfq3aa8);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public /* bridge */ /* synthetic */ Q5YIo create(KClass kClass, giothpj5.MY3jR mY3jR) {
        return super.create(kClass, mY3jR);
    }

    public static KpPYc30.RFQ3AA8 createInternal(Activity activity, KpPYc30.RFQ3AA8 rfq3aa8) {
        ActivityCreatorEntryPoint activityCreatorEntryPoint = (ActivityCreatorEntryPoint) EntryPoints.get(activity, ActivityCreatorEntryPoint.class);
        return new HiltViewModelFactory(activityCreatorEntryPoint.getViewModelKeys(), rfq3aa8, activityCreatorEntryPoint.getViewModelComponentBuilder());
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> cls, giothpj5.MY3jR mY3jR) {
        return this.hiltViewModelKeys.containsKey(cls) ? (T) this.hiltViewModelFactory.create(cls, mY3jR) : (T) this.delegateFactory.create(cls, mY3jR);
    }

    @Override // androidx.lifecycle.KpPYc30.RFQ3AA8
    public <T extends Q5YIo> T create(Class<T> cls) {
        if (this.hiltViewModelKeys.containsKey(cls)) {
            return (T) this.hiltViewModelFactory.create(cls);
        }
        return (T) this.delegateFactory.create(cls);
    }
}
