package dagger.hilt.android.internal.managers;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import androidx.lifecycle.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SavedStateHandleModule_ProvideSavedStateHandleFactory implements N1vNRFSd {
    private final JQAVH savedStateHandleHolderProvider;

    private SavedStateHandleModule_ProvideSavedStateHandleFactory(JQAVH jqavh) {
        this.savedStateHandleHolderProvider = jqavh;
    }

    public static SavedStateHandleModule_ProvideSavedStateHandleFactory create(JQAVH jqavh) {
        return new SavedStateHandleModule_ProvideSavedStateHandleFactory(jqavh);
    }

    public static FsJiNjAN provideSavedStateHandle(SavedStateHandleHolder savedStateHandleHolder) {
        return (FsJiNjAN) HicDZW.ivfTYNl(SavedStateHandleModule.provideSavedStateHandle(savedStateHandleHolder));
    }

    @Override // p134eb.MY3jR
    public FsJiNjAN get() {
        return provideSavedStateHandle((SavedStateHandleHolder) this.savedStateHandleHolderProvider.get());
    }
}
