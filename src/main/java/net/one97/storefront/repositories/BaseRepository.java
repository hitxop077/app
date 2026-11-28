package net.one97.storefront.repositories;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class BaseRepository<T> {
    private WeakReference<T> navigator;

    public T getNavigator() {
        WeakReference<T> weakReference = this.navigator;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void setNavigator(WeakReference<T> weakReference) {
        this.navigator = weakReference;
    }
}
