package dagger.hilt.android.internal.managers;

import X9.HicDZW;
import X9.N1vNRFSd;
import dagger.hilt.android.ActivityRetainedLifecycle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory implements N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class InstanceHolder {
        static final ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory INSTANCE = new ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory();

        private InstanceHolder() {
        }
    }

    public static ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActivityRetainedLifecycle provideActivityRetainedLifecycle() {
        return (ActivityRetainedLifecycle) HicDZW.ivfTYNl(ActivityRetainedComponentManager.LifecycleModule.provideActivityRetainedLifecycle());
    }

    @Override // p134eb.MY3jR
    public ActivityRetainedLifecycle get() {
        return provideActivityRetainedLifecycle();
    }
}
