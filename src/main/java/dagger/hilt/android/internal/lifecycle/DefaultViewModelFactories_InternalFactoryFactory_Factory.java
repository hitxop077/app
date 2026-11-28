package dagger.hilt.android.internal.lifecycle;

import X9.JQAVH;
import X9.N1vNRFSd;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class DefaultViewModelFactories_InternalFactoryFactory_Factory implements N1vNRFSd {
    private final JQAVH keySetProvider;
    private final JQAVH viewModelComponentBuilderProvider;

    private DefaultViewModelFactories_InternalFactoryFactory_Factory(JQAVH jqavh, JQAVH jqavh2) {
        this.keySetProvider = jqavh;
        this.viewModelComponentBuilderProvider = jqavh2;
    }

    public static DefaultViewModelFactories_InternalFactoryFactory_Factory create(JQAVH jqavh, JQAVH jqavh2) {
        return new DefaultViewModelFactories_InternalFactoryFactory_Factory(jqavh, jqavh2);
    }

    public static DefaultViewModelFactories.InternalFactoryFactory newInstance(Map<Class<?>, Boolean> map, ViewModelComponentBuilder viewModelComponentBuilder) {
        return new DefaultViewModelFactories.InternalFactoryFactory(map, viewModelComponentBuilder);
    }

    @Override // p134eb.MY3jR
    public DefaultViewModelFactories.InternalFactoryFactory get() {
        return newInstance((Map) this.keySetProvider.get(), (ViewModelComponentBuilder) this.viewModelComponentBuilderProvider.get());
    }
}
