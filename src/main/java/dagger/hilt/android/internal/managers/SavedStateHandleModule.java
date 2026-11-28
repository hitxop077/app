package dagger.hilt.android.internal.managers;

import androidx.lifecycle.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
abstract class SavedStateHandleModule {
    public static FsJiNjAN provideSavedStateHandle(SavedStateHandleHolder savedStateHandleHolder) {
        return savedStateHandleHolder.getSavedStateHandle();
    }
}
