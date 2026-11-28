package dagger.hilt.android.internal.lifecycle;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.KpPYc30;
import dagger.hilt.EntryPoints;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.internal.Preconditions;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DefaultViewModelFactories {

    /* JADX INFO: compiled from: Obfuscated */
    public interface ActivityEntryPoint {
        InternalFactoryFactory getHiltInternalFactoryFactory();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface ActivityModule {
        Map<Class<?>, Boolean> viewModelKeys();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface FragmentEntryPoint {
        InternalFactoryFactory getHiltInternalFactoryFactory();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class InternalFactoryFactory {
        private final Map<Class<?>, Boolean> keySet;
        private final ViewModelComponentBuilder viewModelComponentBuilder;

        public InternalFactoryFactory(Map<Class<?>, Boolean> map, ViewModelComponentBuilder viewModelComponentBuilder) {
            this.keySet = map;
            this.viewModelComponentBuilder = viewModelComponentBuilder;
        }

        private KpPYc30.RFQ3AA8 getHiltViewModelFactory(KpPYc30.RFQ3AA8 rfq3aa8) {
            return new HiltViewModelFactory(this.keySet, (KpPYc30.RFQ3AA8) Preconditions.checkNotNull(rfq3aa8), this.viewModelComponentBuilder);
        }

        public KpPYc30.RFQ3AA8 fromActivity(ComponentActivity componentActivity, KpPYc30.RFQ3AA8 rfq3aa8) {
            return getHiltViewModelFactory(rfq3aa8);
        }

        public KpPYc30.RFQ3AA8 fromFragment(Fragment fragment, KpPYc30.RFQ3AA8 rfq3aa8) {
            return getHiltViewModelFactory(rfq3aa8);
        }
    }

    private DefaultViewModelFactories() {
    }

    public static KpPYc30.RFQ3AA8 getActivityFactory(ComponentActivity componentActivity, KpPYc30.RFQ3AA8 rfq3aa8) {
        return ((ActivityEntryPoint) EntryPoints.get(componentActivity, ActivityEntryPoint.class)).getHiltInternalFactoryFactory().fromActivity(componentActivity, rfq3aa8);
    }

    public static KpPYc30.RFQ3AA8 getFragmentFactory(Fragment fragment, KpPYc30.RFQ3AA8 rfq3aa8) {
        return ((FragmentEntryPoint) EntryPoints.get(fragment, FragmentEntryPoint.class)).getHiltInternalFactoryFactory().fromFragment(fragment, rfq3aa8);
    }
}
