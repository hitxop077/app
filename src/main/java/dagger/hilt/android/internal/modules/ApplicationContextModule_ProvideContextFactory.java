package dagger.hilt.android.internal.modules;

import X9.HicDZW;
import X9.N1vNRFSd;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ApplicationContextModule_ProvideContextFactory implements N1vNRFSd {
    private final ApplicationContextModule module;

    private ApplicationContextModule_ProvideContextFactory(ApplicationContextModule applicationContextModule) {
        this.module = applicationContextModule;
    }

    public static ApplicationContextModule_ProvideContextFactory create(ApplicationContextModule applicationContextModule) {
        return new ApplicationContextModule_ProvideContextFactory(applicationContextModule);
    }

    public static Context provideContext(ApplicationContextModule applicationContextModule) {
        return (Context) HicDZW.ivfTYNl(applicationContextModule.provideContext());
    }

    @Override // p134eb.MY3jR
    public Context get() {
        return provideContext(this.module);
    }
}
