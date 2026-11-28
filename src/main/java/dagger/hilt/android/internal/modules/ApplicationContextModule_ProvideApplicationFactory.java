package dagger.hilt.android.internal.modules;

import X9.HicDZW;
import X9.N1vNRFSd;
import android.app.Application;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ApplicationContextModule_ProvideApplicationFactory implements N1vNRFSd {
    private final ApplicationContextModule module;

    private ApplicationContextModule_ProvideApplicationFactory(ApplicationContextModule applicationContextModule) {
        this.module = applicationContextModule;
    }

    public static ApplicationContextModule_ProvideApplicationFactory create(ApplicationContextModule applicationContextModule) {
        return new ApplicationContextModule_ProvideApplicationFactory(applicationContextModule);
    }

    public static Application provideApplication(ApplicationContextModule applicationContextModule) {
        return (Application) HicDZW.ivfTYNl(applicationContextModule.provideApplication());
    }

    @Override // p134eb.MY3jR
    public Application get() {
        return provideApplication(this.module);
    }
}
